package com.crownfall.entity.common;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import com.crownfall.registry.ModEntities;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.entity.living.LivingEvent;
import net.minecraftforge.event.entity.living.LivingHurtEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Vector3f;

import javax.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.function.Supplier;

/**
 * Boss Fury (0.6): one layer on top of every custom boss's own fight, so they all get harder the same fair way.
 *
 * <ul>
 *   <li><b>Arena hazards.</b> From phase 2 (from the start for T4+), the boss marks the ground: a ring of coloured
 *   dust that turns white just before it goes off. Patterns: a circle under every player (more players, more
 *   circles), a rain of spots round the boss, a cross of lines out from the boss, and a shockwave ring you jump.</li>
 *   <li><b>Last stand.</b> At 30 % health: a lore line, two seconds of near-immunity, a shockwave that throws
 *   everyone back, +25 % damage, +15 % speed, no knockback, helpers (1 + half the party) and faster hazards.</li>
 *   <li><b>Echoes.</b> A boss made an Echo (rank 1-3) takes less damage, hits harder, uses hazards from the
 *   start and makes its last stand earlier. See {@link #makeEcho}.</li>
 *   <li><b>Enrage.</b> After 5 minutes (T1) up to 12 minutes (T8): +40 % damage and hazards twice as often.</li>
 * </ul>
 *
 * State lives in the boss's persistent data, so a reload mid-fight keeps the last stand and enrage.
 */
@Mod.EventBusSubscriber(modid = Crownfall.MOD_ID)
public final class BossFury {
    public enum Pattern { TARGETED, RAIN, CROSS, RING }

    public enum Theme {
        BANDIT(0.85f, 0.15f, 0.1f, ParticleTypes.CRIT, SoundEvents.ARROW_HIT),
        HOLY(1f, 0.9f, 0.5f, ParticleTypes.END_ROD, SoundEvents.BEACON_DEACTIVATE),
        THORN(0.3f, 0.75f, 0.2f, ParticleTypes.SPORE_BLOSSOM_AIR, SoundEvents.ROOTS_BREAK),
        HEX(0.4f, 0.9f, 0.3f, ParticleTypes.WITCH, SoundEvents.WITCH_THROW),
        FIRE(1f, 0.45f, 0.05f, ParticleTypes.FLAME, SoundEvents.BLAZE_SHOOT),
        TIDE(0.2f, 0.5f, 1f, ParticleTypes.SPLASH, SoundEvents.GENERIC_SPLASH),
        GOLD(1f, 0.8f, 0.2f, ParticleTypes.WAX_ON, SoundEvents.IRON_GOLEM_ATTACK),
        STORM(0.6f, 0.85f, 1f, ParticleTypes.ELECTRIC_SPARK, SoundEvents.TRIDENT_THUNDER),
        HOLLOW(0.35f, 0.25f, 0.55f, ParticleTypes.SOUL, SoundEvents.SOUL_ESCAPE),
        SIEGE(0.6f, 0.45f, 0.3f, ParticleTypes.EXPLOSION, SoundEvents.GENERIC_EXPLODE),
        VOID(0.55f, 0.2f, 0.85f, ParticleTypes.REVERSE_PORTAL, SoundEvents.ENDERMAN_TELEPORT),
        EMPEROR(0.9f, 0.75f, 0.3f, ParticleTypes.SOUL_FIRE_FLAME, SoundEvents.WITHER_SHOOT);

        final Vector3f color;
        final ParticleOptions burst;
        final SoundEvent sound;

        Theme(float r, float g, float b, ParticleOptions burst, SoundEvent sound) {
            this.color = new Vector3f(r, g, b);
            this.burst = burst;
            this.sound = sound;
        }
    }

    /** How one boss uses Fury. id = the entity id path, also the lang key of its last-stand line. */
    public record Profile(String id, int tier, Theme theme, List<Pattern> patterns, @Nullable Supplier<? extends EntityType<?>> add) {
        boolean hazardsFromStart() { return tier >= 4; }
        int enrageTicks() { return (int) ((240 + tier * 60) * 20 * CrownfallConfig.COMMON.furyEnrageScale.get()); }
        float lastStandAt() {
            float at = CrownfallConfig.COMMON.furyLastStandAt.get().floatValue();
            return id.equals("hollow_emperor") ? at * 2 / 3 : at;
        }
    }

    private static final UUID LAST_STAND_SPEED = UUID.fromString("5f0d0c2e-55a1-4a8e-9a65-1c0a7d6b3a02");
    private static final UUID LAST_STAND_KNOCKBACK = UUID.fromString("5f0d0c2e-55a1-4a8e-9a65-1c0a7d6b3a03");
    private static final UUID ENRAGE_SPEED = UUID.fromString("5f0d0c2e-55a1-4a8e-9a65-1c0a7d6b3a04");

    private static final String TAG = "crownfall_fury";
    public static final int STEADY_TICKS = 40;
    public static final int FUSE = 30;
    public static final int RING_WINDUP = 20;
    public static final double RING_SPEED = 0.6;
    public static final double RING_MAX = 16;
    private static final double RANGE = 36;

    private static Map<EntityType<?>, Profile> profiles;
    private static final Map<Mob, State> STATES = new WeakHashMap<>();

    private BossFury() {}

    // ------------------------------------------------------------------ profiles

    private static Map<EntityType<?>, Profile> profiles() {
        if (profiles == null) {
            Map<EntityType<?>, Profile> m = new HashMap<>();
            put(m, ModEntities.BANDIT_LORD.get(), 1, Theme.BANDIT, ModEntities.BANDIT, Pattern.TARGETED, Pattern.RAIN);
            put(m, ModEntities.FALLEN_PALADIN.get(), 2, Theme.HOLY, ModEntities.CURSED_TEMPLAR, Pattern.TARGETED, Pattern.CROSS);
            put(m, ModEntities.THORNMOTHER.get(), 3, Theme.THORN, ModEntities.THORNLING, Pattern.RING, Pattern.TARGETED, Pattern.RAIN);
            put(m, ModEntities.WITCH_QUEEN.get(), 3, Theme.HEX, null, Pattern.RAIN, Pattern.TARGETED, Pattern.RING);
            put(m, ModEntities.FORGEFATHER.get(), 4, Theme.FIRE, ModEntities.EMBER_SALAMANDER, Pattern.RAIN, Pattern.RING, Pattern.TARGETED);
            put(m, ModEntities.DROWNED_KING.get(), 5, Theme.TIDE, ModEntities.TIDE_WRAITH, Pattern.CROSS, Pattern.RING, Pattern.TARGETED);
            put(m, ModEntities.GILDED_COLOSSUS.get(), 5, Theme.GOLD, null, Pattern.RING, Pattern.RAIN, Pattern.TARGETED);
            put(m, ModEntities.STORM_PALADIN.get(), 6, Theme.STORM, ModEntities.STORM_ELEMENTAL, Pattern.TARGETED, Pattern.CROSS, Pattern.RAIN);
            put(m, ModEntities.HOLLOW_KING.get(), 6, Theme.HOLLOW, ModEntities.GRAVE_HOUND, Pattern.CROSS, Pattern.TARGETED, Pattern.RING);
            put(m, ModEntities.SIEGE_WARLORD.get(), 4, Theme.SIEGE, ModEntities.BANDIT, Pattern.RAIN, Pattern.TARGETED);
            put(m, ModEntities.VOID_SOVEREIGN.get(), 7, Theme.VOID, ModEntities.HOLLOW_SOLDIER, Pattern.RAIN, Pattern.RING, Pattern.TARGETED);
            put(m, ModEntities.HOLLOW_EMPEROR.get(), 8, Theme.EMPEROR, ModEntities.HOLLOW_SOLDIER, Pattern.TARGETED, Pattern.CROSS, Pattern.RING, Pattern.RAIN);
            put(m, ModEntities.GOBLIN_KING.get(), 1, Theme.BANDIT, null, Pattern.RAIN, Pattern.TARGETED);
            put(m, ModEntities.BELL_WARDEN.get(), 2, Theme.HOLY, null, Pattern.TARGETED, Pattern.CROSS);
            put(m, ModEntities.ASH_APPRENTICE.get(), 4, Theme.FIRE, null, Pattern.RAIN, Pattern.TARGETED, Pattern.CROSS);
            put(m, ModEntities.GRAVEWARDEN.get(), 6, Theme.HOLLOW, null, Pattern.TARGETED, Pattern.RAIN, Pattern.CROSS);
            profiles = m;
        }
        return profiles;
    }

    private static void put(Map<EntityType<?>, Profile> m, EntityType<?> type, int tier, Theme theme,
                            @Nullable Supplier<? extends EntityType<?>> add, Pattern... patterns) {
        String id = EntityType.getKey(type).getPath();
        m.put(type, new Profile(id, tier, theme, List.of(patterns), add));
    }

    /** Lets a new boss join Fury (the 0.6 bosses register here from their own setup). */
    public static void register(EntityType<?> type, int tier, Theme theme, @Nullable Supplier<? extends EntityType<?>> add, Pattern... patterns) {
        put(profiles(), type, tier, theme, add, patterns);
    }

    @Nullable public static Profile profile(Entity e) { return profiles().get(e.getType()); }

    // ------------------------------------------------------------------ state

    static final class Hazard {
        final Pattern pattern;
        final Vec3 at;
        final double radius;
        int fuse;
        double ring = -1;
        final Set<UUID> hit = new HashSet<>();

        Hazard(Pattern pattern, Vec3 at, double radius, int fuse) {
            this.pattern = pattern;
            this.at = at;
            this.radius = radius;
            this.fuse = fuse;
        }
    }

    static final class State {
        int engagedTicks;
        boolean lastStand;
        boolean enraged;
        int nextHazard = 100;
        int patternIndex;
        int steadyTicks;
        final List<Hazard> hazards = new ArrayList<>();
        final List<UUID> adds = new ArrayList<>();
    }

    private static State state(Mob boss) {
        return STATES.computeIfAbsent(boss, b -> {
            State s = new State();
            var tag = b.getPersistentData().getCompound(TAG);
            s.engagedTicks = tag.getInt("Ticks");
            s.lastStand = tag.getBoolean("LastStand");
            s.enraged = tag.getBoolean("Enraged");
            if (s.lastStand) applyLastStandModifiers(b);
            if (s.enraged) applyEnrageModifiers(b);
            return s;
        });
    }

    private static void save(Mob boss, State s) {
        var tag = boss.getPersistentData().getCompound(TAG);
        tag.putInt("Ticks", s.engagedTicks);
        tag.putBoolean("LastStand", s.lastStand);
        tag.putBoolean("Enraged", s.enraged);
        boss.getPersistentData().put(TAG, tag);
    }

    /** Damage the boss deals, after its last stand, enrage and Echo rank. */
    public static float outgoing(Mob boss) {
        State s = STATES.get(boss);
        float m = 1f;
        if (s != null && s.lastStand) m *= 1.25f;
        if (s != null && s.enraged) m *= 1.4f;
        int rank = echoRank(boss);
        if (rank > 0) m *= (float) echoDamage(rank);
        return m;
    }

    // ------------------------------------------------------------------ Echoes (Ascension rematches)

    public static final String ECHO_TAG = "crownfall_echo";
    public static final int MAX_ECHO_RANK = 3;

    public static int echoRank(Entity boss) { return boss.getPersistentData().getInt(ECHO_TAG); }

    /** Makes this boss an Echo of the given rank (1-3): tougher, harder-hitting, hazards from the start. */
    public static void makeEcho(Mob boss, int rank) {
        rank = Mth.clamp(rank, 1, MAX_ECHO_RANK);
        boss.getPersistentData().putInt(ECHO_TAG, rank);
        boss.setCustomName(Component.translatable("boss.crownfall.echo.name", boss.getType().getDescription(),
                Component.translatable("boss.crownfall.echo.rank." + rank)).withStyle(ChatFormatting.AQUA));
        boss.setGlowingTag(false);
    }

    /** Effective health multiplier of an Echo rank (applied as damage taken, so party scaling still works). */
    public static double echoHealth(int rank) { return rank <= 0 ? 1 : new double[]{1, 1.6, 2.4, 3.5}[Math.min(rank, 3)]; }
    public static double echoDamage(int rank) { return rank <= 0 ? 1 : new double[]{1, 1.25, 1.5, 1.8}[Math.min(rank, 3)]; }

    public static boolean inLastStand(Mob boss) { return STATES.containsKey(boss) && STATES.get(boss).lastStand; }
    public static boolean isEnraged(Mob boss) { return STATES.containsKey(boss) && STATES.get(boss).enraged; }
    public static int pendingHazards(Mob boss) { return STATES.containsKey(boss) ? STATES.get(boss).hazards.size() : 0; }

    // ------------------------------------------------------------------ events

    @SubscribeEvent
    public static void onTick(LivingEvent.LivingTickEvent event) {
        if (!(event.getEntity() instanceof Mob boss) || !(boss instanceof FuryBoss fury)) return;
        if (!(boss.level() instanceof ServerLevel level)) return;
        Profile profile = profile(boss);
        if (profile == null) return;
        if (!CrownfallConfig.COMMON.furyEnabled.get() || boss.isDeadOrDying()) {
            State s = STATES.get(boss);
            if (s != null) s.hazards.clear();
            return;
        }
        if (!fury.isEngaged()) {
            if (STATES.containsKey(boss) || boss.getPersistentData().contains(TAG)) reset(level, boss);
            return;
        }
        tick(level, boss, fury, profile, state(boss));
    }

    @SubscribeEvent
    public static void onHurt(LivingHurtEvent event) {
        if (event.getEntity() instanceof Mob boss && boss instanceof FuryBoss) {
            State s = STATES.get(boss);
            if (s != null && s.steadyTicks > 0) event.setAmount(event.getAmount() * 0.1f);
            int rank = echoRank(boss);
            if (rank > 0) event.setAmount(event.getAmount() / (float) echoHealth(rank));
        }
        if (event.getSource().getEntity() instanceof Mob attacker && attacker instanceof FuryBoss && attacker != event.getEntity()) {
            event.setAmount(event.getAmount() * outgoing(attacker));
        }
    }

    // ------------------------------------------------------------------ the fight

    private static void tick(ServerLevel level, Mob boss, FuryBoss fury, Profile profile, State s) {
        s.engagedTicks++;
        if (s.steadyTicks > 0) s.steadyTicks--;
        float ratio = boss.getHealth() / Math.max(1f, boss.getMaxHealth());

        int rank = echoRank(boss);
        if (!s.lastStand && ratio <= profile.lastStandAt() + 0.1f * rank) lastStand(level, boss, fury, profile, s);
        int enrage = profile.enrageTicks();
        if (!s.enraged && enrage > 0 && s.engagedTicks >= enrage) enrage(level, boss, s);

        boolean active = s.lastStand || s.enraged || ratio <= 0.5f || profile.hazardsFromStart() || rank > 0;
        if (active && --s.nextHazard <= 0) {
            Pattern p = profile.patterns().get(s.patternIndex++ % profile.patterns().size());
            spawnPattern(level, boss, profile, p);
            s.nextHazard = (int) (interval(profile, s, ratio) * (1 - 0.15 * rank));
        }
        tickHazards(level, boss, profile, s);
        if (s.engagedTicks % 100 == 0) save(boss, s);
    }

    private static int interval(Profile profile, State s, float ratio) {
        double ticks = s.enraged ? 70 : s.lastStand ? 130 : ratio <= 0.5f ? 220 : 300;
        if (profile.tier() <= 2) ticks *= 1.2;
        return Math.max(20, (int) (ticks * CrownfallConfig.COMMON.furyHazardInterval.get()));
    }

    private static void lastStand(ServerLevel level, Mob boss, FuryBoss fury, Profile profile, State s) {
        s.lastStand = true;
        s.steadyTicks = STEADY_TICKS;
        s.nextHazard = 50;
        applyLastStandModifiers(boss);
        save(boss, s);

        Component line = Component.translatable("boss.crownfall." + profile.id() + ".last_stand").withStyle(ChatFormatting.GOLD, ChatFormatting.ITALIC);
        for (Player p : targets(level, boss)) {
            p.displayClientMessage(line, true);
            p.sendSystemMessage(line);
            Vec3 away = p.position().subtract(boss.position()).multiply(1, 0, 1);
            if (away.lengthSqr() < 49) {
                away = away.lengthSqr() < 0.01 ? new Vec3(1, 0, 0) : away.normalize();
                p.push(away.x * 1.4, 0.5, away.z * 1.4);
                p.hurtMarked = true;
            }
        }
        level.playSound(null, boss.blockPosition(), SoundEvents.RAVAGER_ROAR, SoundSource.HOSTILE, 2f, 0.7f);
        level.sendParticles(profile.theme().burst, boss.getX(), boss.getY() + 1, boss.getZ(), 80, 3, 1, 3, 0.1);

        if (profile.add() != null) {
            int count = Math.min(CrownfallConfig.COMMON.furyMaxAdds.get(), 1 + Math.max(1, fury.getPartySize()) / 2);
            List<Player> players = targets(level, boss);
            for (int i = 0; i < count; i++) {
                Entity e = profile.add().get().create(level);
                if (e == null) continue;
                double a = boss.getRandom().nextDouble() * Math.PI * 2;
                double d = 3 + boss.getRandom().nextDouble() * 2;
                e.moveTo(boss.getX() + Math.cos(a) * d, boss.getY(), boss.getZ() + Math.sin(a) * d, boss.getYRot(), 0);
                if (e instanceof Mob m) {
                    m.finalizeSpawn(level, level.getCurrentDifficultyAt(m.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                    if (!players.isEmpty()) m.setTarget(players.get(i % players.size()));
                }
                e.addTag("crownfall_fury_add");
                level.addFreshEntity(e);
                level.sendParticles(ParticleTypes.POOF, e.getX(), e.getY() + 0.5, e.getZ(), 12, 0.3, 0.5, 0.3, 0.02);
                s.adds.add(e.getUUID());
            }
        }
    }

    private static void enrage(ServerLevel level, Mob boss, State s) {
        s.enraged = true;
        s.nextHazard = Math.min(s.nextHazard, 40);
        applyEnrageModifiers(boss);
        save(boss, s);
        Component line = Component.translatable("boss.crownfall.fury.enraged", boss.getDisplayName()).withStyle(ChatFormatting.RED, ChatFormatting.BOLD);
        for (Player p : targets(level, boss)) p.displayClientMessage(line, true);
        level.playSound(null, boss.blockPosition(), SoundEvents.WITHER_SPAWN, SoundSource.HOSTILE, 1.2f, 1.3f);
    }

    private static void applyLastStandModifiers(Mob boss) {
        addModifier(boss.getAttribute(Attributes.MOVEMENT_SPEED), LAST_STAND_SPEED, "Crownfall last stand", 0.15, AttributeModifier.Operation.MULTIPLY_TOTAL);
        addModifier(boss.getAttribute(Attributes.KNOCKBACK_RESISTANCE), LAST_STAND_KNOCKBACK, "Crownfall last stand", 1.0, AttributeModifier.Operation.ADDITION);
    }

    private static void applyEnrageModifiers(Mob boss) {
        addModifier(boss.getAttribute(Attributes.MOVEMENT_SPEED), ENRAGE_SPEED, "Crownfall enrage", 0.1, AttributeModifier.Operation.MULTIPLY_TOTAL);
    }

    private static void addModifier(@Nullable AttributeInstance attr, UUID id, String name, double amount, AttributeModifier.Operation op) {
        if (attr != null && attr.getModifier(id) == null) attr.addTransientModifier(new AttributeModifier(id, name, amount, op));
    }

    /** A wipe or reset: modifiers off, hazards gone, helpers sent home. */
    public static void reset(ServerLevel level, Mob boss) {
        State s = STATES.remove(boss);
        boss.getPersistentData().remove(TAG);
        for (UUID id : new UUID[]{LAST_STAND_SPEED, LAST_STAND_KNOCKBACK, ENRAGE_SPEED}) {
            for (var attr : new AttributeInstance[]{boss.getAttribute(Attributes.MOVEMENT_SPEED), boss.getAttribute(Attributes.KNOCKBACK_RESISTANCE)}) {
                if (attr != null) attr.removeModifier(id);
            }
        }
        if (s != null) {
            for (UUID id : s.adds) {
                Entity e = level.getEntity(id);
                if (e != null && e.isAlive()) e.discard();
            }
        }
    }

    // ------------------------------------------------------------------ hazards

    static List<Player> targets(ServerLevel level, Mob boss) {
        return level.getEntitiesOfClass(Player.class, boss.getBoundingBox().inflate(RANGE),
                p -> p.isAlive() && !p.isSpectator() && !p.isCreative());
    }

    private static void spawnPattern(ServerLevel level, Mob boss, Profile profile, Pattern p) {
        State s = state(boss);
        int fuse = profile.tier() <= 2 ? FUSE + 10 : FUSE;
        switch (p) {
            case TARGETED -> {
                List<Player> players = targets(level, boss);
                for (Player pl : players) s.hazards.add(new Hazard(p, pl.position(), 2.0, fuse));
                // Ranged players don't get a free fight: one more circle on whoever stands farthest away.
                players.stream().filter(pl -> pl.distanceToSqr(boss) > 144).findFirst()
                        .ifPresent(pl -> s.hazards.add(new Hazard(p, pl.position().add(pl.getDeltaMovement().scale(fuse)), 2.0, fuse + 6)));
            }
            case RAIN -> {
                int count = 4 + 2 * Math.max(1, ((FuryBoss) boss).getPartySize());
                for (int i = 0; i < count; i++) {
                    double a = boss.getRandom().nextDouble() * Math.PI * 2;
                    double d = 2 + boss.getRandom().nextDouble() * 10;
                    Vec3 at = ground(level, boss.getX() + Math.cos(a) * d, boss.getY(), boss.getZ() + Math.sin(a) * d);
                    s.hazards.add(new Hazard(p, at, 1.6, fuse + boss.getRandom().nextInt(25)));
                }
            }
            case CROSS -> {
                double base = boss.getRandom().nextBoolean() ? 0 : Math.PI / 4;
                for (int arm = 0; arm < 4; arm++) {
                    double a = base + arm * Math.PI / 2;
                    for (double d = 2; d <= 14; d += 2) {
                        Vec3 at = ground(level, boss.getX() + Math.cos(a) * d, boss.getY(), boss.getZ() + Math.sin(a) * d);
                        s.hazards.add(new Hazard(p, at, 1.2, fuse + (int) d));
                    }
                }
            }
            case RING -> s.hazards.add(new Hazard(p, boss.position(), 0, RING_WINDUP));
        }
        level.playSound(null, boss.blockPosition(), SoundEvents.NOTE_BLOCK_BELL.value(), SoundSource.HOSTILE, 1.5f, 0.6f);
    }

    /** GameTest hook: a hazard of one pattern at a spot (TARGETED/RAIN/CROSS) or from the boss (RING). */
    public static void forceHazard(Mob boss, Pattern p, Vec3 at, int fuse) {
        State s = state(boss);
        s.hazards.add(p == Pattern.RING ? new Hazard(p, boss.position(), 0, fuse) : new Hazard(p, at, 2.0, fuse));
    }

    private static Vec3 ground(ServerLevel level, double x, double y, double z) {
        BlockPos start = BlockPos.containing(x, y + 2, z);
        for (int dy = 0; dy <= 6; dy++) {
            BlockPos at = start.below(dy);
            if (!level.getBlockState(at).blocksMotion() && level.getBlockState(at.below()).blocksMotion()) return new Vec3(x, at.getY(), z);
        }
        return new Vec3(x, y, z);
    }

    private static void tickHazards(ServerLevel level, Mob boss, Profile profile, State s) {
        Iterator<Hazard> it = s.hazards.iterator();
        while (it.hasNext()) {
            Hazard h = it.next();
            if (h.pattern == Pattern.RING) {
                if (tickRing(level, boss, profile, h)) it.remove();
                continue;
            }
            h.fuse--;
            if (h.fuse % 4 == 0 && h.fuse > 0) {
                Vector3f c = h.fuse <= 10 ? new Vector3f(1, 1, 1) : profile.theme().color;
                circle(level, h.at, h.radius, c);
            }
            if (h.fuse <= 0) {
                detonate(level, boss, profile, h);
                it.remove();
            }
        }
    }

    /** The shockwave: winds up at the boss, then a ring rolls out; players on the ground in its path are hit. */
    private static boolean tickRing(ServerLevel level, Mob boss, Profile profile, Hazard h) {
        if (h.fuse > 0) {
            h.fuse--;
            if (h.fuse % 4 == 0) circle(level, h.at, 1.5 + (RING_WINDUP - h.fuse) * 0.1, profile.theme().color);
            if (h.fuse == 0) {
                h.ring = 1;
                level.playSound(null, BlockPos.containing(h.at), profile.theme().sound, SoundSource.HOSTILE, 1.5f, 0.6f);
            }
            return false;
        }
        h.ring += RING_SPEED;
        circle(level, h.at, h.ring, new Vector3f(1, 1, 1));
        for (LivingEntity v : victims(level, boss, new AABB(h.at, h.at).inflate(h.ring + 1, 3, h.ring + 1))) {
            if (h.hit.contains(v.getUUID()) || !v.onGround()) continue;
            double d = Math.sqrt(Mth.square(v.getX() - h.at.x) + Mth.square(v.getZ() - h.at.z));
            if (Math.abs(d - h.ring) < 0.8 && Math.abs(v.getY() - h.at.y) < 2.5) {
                h.hit.add(v.getUUID());
                hit(level, boss, profile, v, 0.8);
            }
        }
        return h.ring >= RING_MAX;
    }

    private static void detonate(ServerLevel level, Mob boss, Profile profile, Hazard h) {
        Theme t = profile.theme();
        level.sendParticles(t.burst, h.at.x, h.at.y + 0.3, h.at.z, 20, h.radius * 0.4, 0.4, h.radius * 0.4, 0.05);
        level.playSound(null, BlockPos.containing(h.at), t.sound, SoundSource.HOSTILE, 0.8f, 0.9f + boss.getRandom().nextFloat() * 0.2f);
        if (t == Theme.STORM && boss.getRandom().nextInt(3) == 0) {
            LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(level);
            if (bolt != null) {
                bolt.moveTo(h.at);
                bolt.setVisualOnly(true);
                level.addFreshEntity(bolt);
            }
        }
        for (LivingEntity v : victims(level, boss, new AABB(h.at, h.at).inflate(h.radius, 3, h.radius))) {
            double dx = v.getX() - h.at.x, dz = v.getZ() - h.at.z;
            if (dx * dx + dz * dz <= h.radius * h.radius && v.getY() > h.at.y - 1.5 && v.getY() < h.at.y + 2.5) hit(level, boss, profile, v, 1.0);
        }
    }

    private static List<LivingEntity> victims(ServerLevel level, Mob boss, AABB box) {
        return level.getEntitiesOfClass(LivingEntity.class, box, v -> v != boss && v.isAlive() && !(v instanceof Enemy)
                && !(v instanceof Player p && (p.isCreative() || p.isSpectator())));
    }

    public static float hazardDamage(Mob boss) {
        double atk = boss.getAttribute(Attributes.ATTACK_DAMAGE) != null ? boss.getAttributeValue(Attributes.ATTACK_DAMAGE) : 8;
        return (float) (atk * CrownfallConfig.COMMON.furyHazardDamage.get());
    }

    private static void hit(ServerLevel level, Mob boss, Profile profile, LivingEntity v, double scale) {
        v.hurt(level.damageSources().mobAttack(boss), (float) (hazardDamage(boss) * scale));
        switch (profile.theme()) {
            case THORN -> {
                v.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1));
                v.addEffect(new MobEffectInstance(MobEffects.POISON, 40, 0));
            }
            case HEX -> v.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 80, 0));
            case FIRE -> v.setSecondsOnFire(3);
            case TIDE -> {
                v.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 0));
                Vec3 pull = boss.position().subtract(v.position()).multiply(1, 0, 1);
                if (pull.lengthSqr() > 0.01) v.push(pull.normalize().x * 0.6, 0.1, pull.normalize().z * 0.6);
            }
            case GOLD, SIEGE -> v.push(0, 0.6, 0);
            case HOLLOW -> v.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 60, 0));
            case VOID -> v.addEffect(new MobEffectInstance(MobEffects.LEVITATION, 25, 0));
            case EMPEROR -> v.addEffect(new MobEffectInstance(MobEffects.WITHER, 60, 0));
            default -> { }
        }
        v.hurtMarked = true;
    }

    private static void circle(ServerLevel level, Vec3 at, double radius, Vector3f color) {
        DustParticleOptions dust = new DustParticleOptions(color, 1.3f);
        int points = Math.max(8, (int) (radius * 7));
        for (int i = 0; i < points; i++) {
            double a = i * Math.PI * 2 / points;
            level.sendParticles(dust, at.x + Math.cos(a) * radius, at.y + 0.15, at.z + Math.sin(a) * radius, 1, 0, 0, 0, 0);
        }
        if (radius > 0.5) level.sendParticles(dust, at.x, at.y + 0.15, at.z, 3, radius * 0.4, 0, radius * 0.4, 0);
    }
}
