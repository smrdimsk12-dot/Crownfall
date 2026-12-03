package com.crownfall.world;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import com.crownfall.entity.bandit.BanditEntity;
import com.crownfall.entity.warlord.SiegeWarlordEntity;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.ModSounds;
import com.crownfall.scaling.MobLevelEngine;
import com.crownfall.scaling.ScalingPreset;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.Difficulty;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.saveddata.SavedData;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.fml.ModList;
import net.minecraftforge.server.ServerLifecycleHooks;
import org.jetbrains.annotations.Nullable;

import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/**
 * Kingdom Siege events (spec §6.7), in their simplest robust form. When a player's kingdom is big enough to be
 * worth taking (they own a MineColonies colony), every {@code kingdomSiege.intervalDays} in-game days a siege
 * starts at nightfall while they are home: a few waves of Free Company bandits gather {@code spawnDistance}
 * blocks out and march on the colony centre, then the Siege Warlord comes with a captain. Everything scales with
 * the player's gate stage (tier = stage + 1; from tier 6 the Warlord is Hollow-bought). {@code /crownfall siege
 * start} starts one at once round the player, colony or not. Never in Peaceful; off with {@code enabled = false}.
 *
 * <p>Sieges live in memory (a restart ends them; the last-siege day per player is saved). A siege nobody defends
 * ends after {@code maxMinutes}, and the raiders withdraw. The Banner of the Realm is an item only for now, so it
 * is not a base marker (KI).
 */
public final class KingdomSiege {
    public static final String RAIDER_TAG = "crownfall_siege";
    private static final Map<UUID, Siege> ACTIVE = new HashMap<>();

    private KingdomSiege() {}

    /** One running siege on one player's base. */
    public static final class Siege {
        public final UUID player;
        public final ResourceKey<Level> dimension;
        public final BlockPos base;
        public final int tier;
        public final double angle;
        public final List<UUID> raiders = new ArrayList<>();
        @Nullable public UUID warlord;
        /** 0 = gathering, 1..waves = bandit waves, waves + 1 = the Warlord. */
        public int stage;
        int lull = 10, seconds, away;
        boolean warlordFalling;
        final ServerBossEvent bar;

        Siege(UUID player, ResourceKey<Level> dimension, BlockPos base, int tier, double angle) {
            this.player = player;
            this.dimension = dimension;
            this.base = base.immutable();
            this.tier = tier;
            this.angle = angle;
            this.bar = new ServerBossEvent(Component.translatable("siege.crownfall.bar.gathering"), BossEvent.BossBarColor.RED, BossEvent.BossBarOverlay.PROGRESS);
        }
    }

    private static CrownfallConfig.Common cfg() { return CrownfallConfig.COMMON; }

    @Nullable public static Siege active(UUID player) { return ACTIVE.get(player); }

    // ================================================================ events

    public static void onServerTick(TickEvent.ServerTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        MinecraftServer server = ServerLifecycleHooks.getCurrentServer();
        if (server == null || server.getTickCount() % 20 != 0) return;
        tickActive(server);
        if (server.getTickCount() % 200 == 0) tryAutoStart(server);
    }

    public static void onServerStopped(ServerStoppedEvent event) {
        for (Siege s : ACTIVE.values()) s.bar.removeAllPlayers();
        ACTIVE.clear();
    }

    // ================================================================ starting

    private static void tryAutoStart(MinecraftServer server) {
        if (!cfg().siegesEnabled.get()) return;
        ServerLevel overworld = server.overworld();
        long time = overworld.getDayTime();
        long day = time / 24000L;
        long clock = time % 24000L;
        if (day < cfg().siegeFirstDay.get() || clock < 13000 || clock > 22000) return;
        State state = State.get(server);
        for (ServerPlayer p : server.getPlayerList().getPlayers()) {
            if (ACTIVE.containsKey(p.getUUID()) || p.isSpectator() || p.isCreative()) continue;
            ServerLevel level = p.serverLevel();
            if (level.getDifficulty() == Difficulty.PEACEFUL) continue;
            Long last = state.lastSiegeDay.get(p.getUUID());
            if (last != null && day - last < cfg().siegeIntervalDays.get()) continue;
            BlockPos colony = colonyCenter(level, p);
            if (colony == null || p.blockPosition().distSqr(colony) > Math.pow(cfg().siegeBaseRange.get(), 2)) continue;
            start(p, colony, tierFor(p));
        }
    }

    /**
     * Starts a siege on {@code base} against {@code player} now. Null if one is already running or in Peaceful.
     * Public for the command and GameTests.
     */
    @Nullable
    public static Siege start(ServerPlayer player, BlockPos base, int tier) {
        ServerLevel level = player.serverLevel();
        if (ACTIVE.containsKey(player.getUUID()) || level.getDifficulty() == Difficulty.PEACEFUL) return null;
        Siege s = new Siege(player.getUUID(), level.dimension(), base, Math.max(1, Math.min(8, tier)), level.random.nextDouble() * Math.PI * 2);
        ACTIVE.put(player.getUUID(), s);
        State.get(level.getServer()).setLastSiegeDay(player.getUUID(), level.getServer().overworld().getDayTime() / 24000L);
        boolean hollow = s.tier >= SiegeWarlordEntity.HOLLOW_TIER;
        title(level, s, Component.translatable("siege.crownfall.title").withStyle(hollow ? ChatFormatting.DARK_PURPLE : ChatFormatting.RED),
                Component.translatable(hollow ? "siege.crownfall.subtitle.hollow" : "siege.crownfall.subtitle"));
        level.playSound(null, base, ModSounds.SIEGE_WARLORD_HORN.get(), SoundSource.HOSTILE, 6.0f, 0.8f);
        Crownfall.LOGGER.info("Kingdom Siege (tier {}) started on {} at {}", s.tier, player.getGameProfile().getName(), base);
        return s;
    }

    /** Ends a running siege; the raiders still standing withdraw. */
    public static boolean stop(MinecraftServer server, UUID player) {
        Siege s = ACTIVE.get(player);
        if (s == null) return false;
        end(server, s, false);
        return true;
    }

    // ================================================================ running

    private static void tickActive(MinecraftServer server) {
        for (Iterator<Siege> it = new ArrayList<>(ACTIVE.values()).iterator(); it.hasNext(); ) {
            Siege s = it.next();
            ServerLevel level = server.getLevel(s.dimension);
            if (level == null || level.getDifficulty() == Difficulty.PEACEFUL) {
                end(server, s, false);
                continue;
            }
            tickSiege(server, level, s);
        }
    }

    private static void tickSiege(MinecraftServer server, ServerLevel level, Siege s) {
        s.seconds++;
        ServerPlayer player = server.getPlayerList().getPlayer(s.player);
        boolean home = player != null && player.level() == level && player.blockPosition().distSqr(s.base) < 160 * 160;
        s.away = home ? 0 : s.away + 1;
        if (s.away > 60 || s.seconds > cfg().siegeMaxMinutes.get() * 60) {
            end(server, s, false);
            return;
        }
        s.raiders.removeIf(id -> !(level.getEntity(id) instanceof LivingEntity e) || !e.isAlive());
        for (UUID id : s.raiders) {
            if (level.getEntity(id) instanceof Mob m && (m.getTarget() == null || !m.getTarget().isAlive()) && player != null && home) m.setTarget(player);
        }
        updateBar(level, s);

        int waves = cfg().siegeWaves.get();
        if (s.lull > 0) {
            s.lull--;
            return;
        }
        if (s.stage < waves) {
            if (s.raiders.size() <= 1) {
                s.stage++;
                spawnWave(level, s, player);
                s.lull = 10;
            }
        } else if (s.stage == waves) {
            if (s.raiders.size() <= 1) {
                s.stage++;
                spawnWarlord(level, s, player);
                s.lull = 5;
            }
        } else {
            Entity w = s.warlord != null ? level.getEntity(s.warlord) : null;
            if (w instanceof SiegeWarlordEntity sw && sw.isDeadOrDying()) s.warlordFalling = true;
            if ((w == null || w.isRemoved()) && s.warlordFalling) end(server, s, true);
            else if (w == null && s.warlord == null) end(server, s, true); // no Warlord could be placed: the waves were the siege
        }
    }

    private static Siege spawnWave(ServerLevel level, Siege s, @Nullable ServerPlayer player) {
        int size = cfg().siegeWaveBaseSize.get() + (s.stage - 1) + (s.tier - 1) / 2;
        BlockPos gather = gatherPoint(s, cfg().siegeSpawnDistance.get());
        boolean last = s.stage == cfg().siegeWaves.get();
        for (int i = 0; i < size; i++) {
            Mob m = spawnRaider(level, gather, s.tier, last && i == 0, player);
            if (m != null) s.raiders.add(m.getUUID());
        }
        title(level, s, Component.empty(), Component.translatable("siege.crownfall.wave", s.stage, cfg().siegeWaves.get()).withStyle(ChatFormatting.GOLD));
        level.playSound(null, gather, ModSounds.SIEGE_WARLORD_ORDER.get(), SoundSource.HOSTILE, 4.0f, 1.0f);
        return s;
    }

    private static void spawnWarlord(ServerLevel level, Siege s, @Nullable ServerPlayer player) {
        int distance = Math.min(cfg().siegeSpawnDistance.get(), cfg().warlordArenaRadius.get() - 4);
        BlockPos at = surface(level, gatherPoint(s, distance));
        SiegeWarlordEntity w = spawnWarlordAt(level, at, s.base, s.tier);
        if (w == null) return;
        s.warlord = w.getUUID();
        Mob captain = spawnRaider(level, at, s.tier, true, player);
        if (captain != null) {
            s.raiders.add(captain.getUUID());
            w.troops().add(captain.getUUID());
        }
        title(level, s, Component.translatable("entity.crownfall.siege_warlord").withStyle(w.isHollow() ? ChatFormatting.DARK_PURPLE : ChatFormatting.RED),
                Component.translatable("siege.crownfall.warlord_comes"));
    }

    /** Places the Siege Warlord at {@code at}, leashed round {@code base}. Public for the command and GameTests. */
    @Nullable
    public static SiegeWarlordEntity spawnWarlordAt(ServerLevel level, BlockPos at, BlockPos base, int tier) {
        SiegeWarlordEntity w = ModEntities.SIEGE_WARLORD.get().create(level);
        if (w == null) return null;
        w.moveTo(at.getX() + 0.5, at.getY(), at.getZ() + 0.5, 0, 0);
        float yaw = (float) (Math.atan2(base.getZ() - at.getZ(), base.getX() - at.getX()) * 180 / Math.PI) - 90f;
        w.setYRot(yaw);
        w.setYHeadRot(yaw);
        w.setTier(tier);
        w.setHome(at);
        w.setArenaCenter(base);
        w.finalizeSpawn(level, level.getCurrentDifficultyAt(at), MobSpawnType.EVENT, null, null);
        level.addFreshEntity(w);
        return w;
    }

    private static void end(MinecraftServer server, Siege s, boolean won) {
        ACTIVE.remove(s.player);
        s.bar.removeAllPlayers();
        ServerLevel level = server.getLevel(s.dimension);
        if (level == null) return;
        if (won) {
            title(level, s, Component.translatable("siege.crownfall.won").withStyle(ChatFormatting.GOLD), Component.translatable("siege.crownfall.won.subtitle"));
        } else {
            List<UUID> leaving = new ArrayList<>(s.raiders);
            if (s.warlord != null) leaving.add(s.warlord);
            for (UUID id : leaving) {
                Entity e = level.getEntity(id);
                if (e instanceof LivingEntity l && l.isAlive()) {
                    level.sendParticles(net.minecraft.core.particles.ParticleTypes.POOF, l.getX(), l.getY() + 1, l.getZ(), 10, 0.3, 0.5, 0.3, 0.02);
                    l.discard();
                }
            }
            for (ServerPlayer p : playersNear(level, s)) {
                p.sendSystemMessage(Component.translatable("siege.crownfall.withdraw").withStyle(ChatFormatting.GRAY));
            }
        }
    }

    // ================================================================ raiders

    /**
     * One Free Company raider (a bandit, or a bandit captain) near {@code near}, levelled for {@code tier} and
     * aimed at {@code target}. Used by the siege waves and the Warlord's horn.
     */
    @Nullable
    public static Mob spawnRaider(ServerLevel level, BlockPos near, int tier, boolean captain, @Nullable LivingEntity target) {
        Mob m = captain ? ModEntities.BANDIT_CAPTAIN.get().create(level) : ModEntities.BANDIT.get().create(level);
        if (m == null) return null;
        BlockPos at = surface(level, near.offset(level.random.nextInt(9) - 4, 0, level.random.nextInt(9) - 4));
        m.moveTo(at.getX() + 0.5, at.getY(), at.getZ() + 0.5, level.random.nextFloat() * 360, 0);
        m.finalizeSpawn(level, level.getCurrentDifficultyAt(at), MobSpawnType.EVENT, null, null);
        if (m instanceof BanditEntity b) b.setVariant(BanditEntity.randomVariant(level.random));
        if (MobLevelEngine.isActive()) {
            ScalingPreset p = CrownfallConfig.COMMON.preset.get();
            MobLevelEngine.applyStats(m, p, p.baseLevel(tier) + level.random.nextInt(3), 1);
        } else {
            m.setHealth(m.getMaxHealth());
        }
        m.setPersistenceRequired();
        m.getPersistentData().putBoolean(RAIDER_TAG, true);
        if (target != null) m.setTarget(target);
        level.addFreshEntity(m);
        level.sendParticles(net.minecraft.core.particles.ParticleTypes.POOF, m.getX(), m.getY() + 0.5, m.getZ(), 6, 0.3, 0.3, 0.3, 0.01);
        return m;
    }

    private static BlockPos gatherPoint(Siege s, int distance) {
        double a = s.angle + (s.stage % 3 - 1) * 0.35;
        return s.base.offset((int) Math.round(Math.sin(a) * distance), 0, (int) Math.round(-Math.cos(a) * distance));
    }

    private static BlockPos surface(ServerLevel level, BlockPos p) {
        int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, p.getX(), p.getZ());
        return new BlockPos(p.getX(), y > level.getMinBuildHeight() ? y : p.getY(), p.getZ());
    }

    // ================================================================ feedback

    private static List<ServerPlayer> playersNear(ServerLevel level, Siege s) {
        List<ServerPlayer> out = new ArrayList<>();
        for (ServerPlayer p : level.players()) if (p.blockPosition().distSqr(s.base) < 96 * 96) out.add(p);
        return out;
    }

    private static void title(ServerLevel level, Siege s, Component title, Component subtitle) {
        for (ServerPlayer p : playersNear(level, s)) {
            p.connection.send(new ClientboundSetTitlesAnimationPacket(10, 60, 20));
            p.connection.send(new ClientboundSetTitleTextPacket(title));
            p.connection.send(new ClientboundSetSubtitleTextPacket(subtitle));
        }
    }

    private static void updateBar(ServerLevel level, Siege s) {
        int waves = cfg().siegeWaves.get();
        if (s.stage == 0) s.bar.setName(Component.translatable("siege.crownfall.bar.gathering"));
        else if (s.stage <= waves) s.bar.setName(Component.translatable("siege.crownfall.bar.wave", s.stage, waves));
        else s.bar.setName(Component.translatable("siege.crownfall.bar.warlord"));
        s.bar.setProgress(Math.max(0f, Math.min(1f, 1f - (float) s.stage / (waves + 1))));
        List<ServerPlayer> near = playersNear(level, s);
        for (ServerPlayer p : near) s.bar.addPlayer(p);
        for (ServerPlayer p : List.copyOf(s.bar.getPlayers())) if (!near.contains(p)) s.bar.removePlayer(p);
    }

    // ================================================================ tiers and colonies

    /** The siege tier for a player: their gate stage + 1, from 1 to 8. */
    public static int tierFor(ServerPlayer p) {
        return Math.max(1, Math.min(8, gateStage(p) + 1));
    }

    private static Method hasStage;
    private static boolean stagesLooked;
    private static final String[][] GATE_ADVANCEMENTS = {
            {"bandit_lord"}, {"fallen_paladin"}, {"thornmother"}, {"forgefather"}, {"drowned_king"},
            {"hollow_king", "storm_paladin"}, {"void_sovereign"}, {"story/hollow_emperor"}};

    /**
     * The highest tier gate a player has passed (0-8): the Game Stages {@code crownfall:gate_N} stages when the
     * mod is there, else the first-kill advancements of the gate bosses.
     */
    public static int gateStage(ServerPlayer p) {
        if (ModList.get() != null && ModList.get().isLoaded("gamestages")) {
            try {
                if (!stagesLooked) {
                    stagesLooked = true;
                    for (Method m : Class.forName("net.darkhax.gamestages.GameStageHelper").getMethods()) {
                        Class<?>[] t = m.getParameterTypes();
                        if (m.getName().equals("hasStage") && t.length == 2 && t[0].isAssignableFrom(ServerPlayer.class) && t[1] == String.class) hasStage = m;
                    }
                }
                if (hasStage != null) {
                    for (int n = 8; n >= 1; n--) if (Boolean.TRUE.equals(hasStage.invoke(null, p, "crownfall:gate_" + n))) return n;
                    return 0;
                }
            } catch (ReflectiveOperationException | LinkageError e) {
                Crownfall.LOGGER.warn("Kingdom Siege: could not read Game Stages, using advancements instead: {}", e.toString());
                hasStage = null;
            }
        }
        var advancements = p.getServer().getAdvancements();
        for (int n = GATE_ADVANCEMENTS.length; n >= 1; n--) {
            for (String id : GATE_ADVANCEMENTS[n - 1]) {
                var adv = advancements.getAdvancement(ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, id));
                if (adv != null && p.getAdvancements().getOrStartProgress(adv).isDone()) return n;
            }
        }
        return 0;
    }

    private static boolean colonyWarned;

    /** The centre of the MineColonies colony the player owns in this level, or null (read by reflection: optional). */
    @Nullable
    public static BlockPos colonyCenter(ServerLevel level, ServerPlayer player) {
        if (ModList.get() == null || !ModList.get().isLoaded("minecolonies")) return null;
        try {
            Class<?> api = Class.forName("com.minecolonies.api.IMinecoloniesAPI");
            Object instance = api.getMethod("getInstance").invoke(null);
            Object manager = api.getMethod("getColonyManager").invoke(instance);
            Method byOwner = null;
            for (Method m : manager.getClass().getMethods()) {
                Class<?>[] t = m.getParameterTypes();
                if (m.getName().equals("getIColonyByOwner") && t.length == 2 && t[0].isAssignableFrom(ServerLevel.class) && t[1].isAssignableFrom(ServerPlayer.class)) byOwner = m;
            }
            if (byOwner == null) return null;
            Object colony = byOwner.invoke(manager, level, player);
            if (colony == null) return null;
            Object center = colony.getClass().getMethod("getCenter").invoke(colony);
            return center instanceof BlockPos pos ? pos : null;
        } catch (ReflectiveOperationException | LinkageError | RuntimeException e) {
            if (!colonyWarned) {
                colonyWarned = true;
                Crownfall.LOGGER.warn("Kingdom Siege: could not read MineColonies colonies; automatic sieges are off: {}", e.toString());
            }
            return null;
        }
    }

    // ================================================================ saved state

    /** When each player was last besieged (world days), so sieges keep their rhythm over restarts. */
    public static final class State extends SavedData {
        private static final String NAME = "crownfall_kingdom_siege";
        final Map<UUID, Long> lastSiegeDay = new HashMap<>();

        static State get(MinecraftServer server) {
            return server.overworld().getDataStorage().computeIfAbsent(State::load, State::new, NAME);
        }

        static State load(CompoundTag tag) {
            State s = new State();
            CompoundTag days = tag.getCompound("LastSiegeDay");
            for (String k : days.getAllKeys()) {
                try {
                    s.lastSiegeDay.put(UUID.fromString(k), days.getLong(k));
                } catch (IllegalArgumentException ignored) {
                }
            }
            return s;
        }

        void setLastSiegeDay(UUID player, long day) {
            lastSiegeDay.put(player, day);
            setDirty();
        }

        @Override
        public CompoundTag save(CompoundTag tag) {
            CompoundTag days = new CompoundTag();
            lastSiegeDay.forEach((k, v) -> days.putLong(k.toString(), v));
            tag.put("LastSiegeDay", days);
            return tag;
        }
    }
}
