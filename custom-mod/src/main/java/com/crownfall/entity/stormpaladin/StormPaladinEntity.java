package com.crownfall.entity.stormpaladin;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import com.crownfall.entity.CrownfallAnimations;
import com.crownfall.entity.lord.BanditLordEntity;
import com.crownfall.registry.ModSounds;
import com.crownfall.scaling.MobLevels;
import com.crownfall.scaling.ScalingFormula;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * The Storm Paladin, T6 story boss and fifth of the Pentarchy (docs/art/specs/storm-paladin.md). Dame
 * Seraphine Vale was Aldric's squire; when he walked away she followed the king and took the Shard of Sky
 * to prove she was stronger. Her fight teaches moving under pressure.
 *
 * <p>Phase 1 (100 % to 50 %), the duel on the citadel's top: the glaive thrust (a strip in front), the
 * glaive spin (a ring round her, two hits) and the rising cut (throws the player up). At 50 % she breaks the
 * sky (she can't be hurt while she does): the floor splits into platforms along its seams (see StormArena).
 * Phase 2, the storm: she dashes between platforms as lightning, calls lightning down on the platform the
 * player stands on (get off it), taunts from out of reach (open), the wedges rise and sink, and the wind
 * gusts across the arena. Lightning strikes the rods round the edge.
 *
 * <p>Arena rules match the other Pentarchs (leash, no damage from outside, pillars broken, party scaling,
 * wipe reset). The floor mends on a wipe and when she dies. Everyone who fought gets the Shard of Sky and
 * her Keepsake, the squire's ribbon.
 */
public class StormPaladinEntity extends Monster implements GeoEntity, com.crownfall.entity.common.FuryBoss {
    private static final EntityDataAccessor<Integer> DATA_PHASE = SynchedEntityData.defineId(StormPaladinEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_ACTION = SynchedEntityData.defineId(StormPaladinEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_ENGAGED = SynchedEntityData.defineId(StormPaladinEntity.class, EntityDataSerializers.BOOLEAN);

    public static final int DEATH_TICKS = 200;          // death animation: 10.0 s
    public static final int WIND_STOPS_TICK = 30;       // 1.5 s: the wind stops; the floor mends
    public static final int CALM_TICK = 60;             // 3.0 s: calm texture, no glow
    public static final int RIBBON_TICK = 108;          // 5.4 s: the ribbon leaves her arm
    public static final int LAST_WORDS_TICK = 152;      // 7.6 s: the last line
    public static final ResourceLocation PERSONAL_LOOT = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bosses/storm_paladin");

    private static final double PHASE1_SPEED = 0.32, PHASE2_SPEED = 0.36;
    public static final double THRUST_LENGTH = 5.5, THRUST_HALF_WIDTH = 1.0;
    public static final double SPIN_RADIUS = 3.6;
    public static final double CUT_RADIUS = 3.5, CUT_HALF_ANGLE = 55;
    public static final double DASH_SHOCK_RADIUS = 2.0;
    public static final double STRIKE_RADIUS = 3.0;
    /** Phase 2: the wedges swap heights this often, and the wind gusts this often. */
    public static final int DRIFT_TICKS = 300, WIND_TICKS = 220, WARN_TICKS = 30;

    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.storm_paladin.idle");
    private static final RawAnimation RUN = RawAnimation.begin().thenLoop("animation.storm_paladin.run");
    private static final RawAnimation DEATH = RawAnimation.begin().thenPlayAndHold("animation.storm_paladin.death");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bossEvent = new ServerBossEvent(
            Component.translatable("entity.crownfall.storm_paladin"), BossEvent.BossBarColor.BLUE, BossEvent.BossBarOverlay.NOTCHED_10);

    // ---- server-side fight state ----
    @Nullable private BlockPos home;
    @Nullable private StormArena arena;
    private boolean initialized;
    private boolean introDone;
    private int actionTick;
    private int idleGap;
    private int noPlayerTicks;
    private int partySize = 1;
    private int thrustCooldown, spinCooldown, cutCooldown, dashCooldown, lightningCooldown, tauntCooldown;
    private int driftTimer = DRIFT_TICKS, windTimer = WIND_TICKS;
    private int pillarTicks;
    @Nullable private Vec3 strikeAt;
    @Nullable private StormArena.Section strikeSection;
    @Nullable private Vec3 dashTo;
    private final Set<UUID> participants = new HashSet<>();
    @Nullable private DamageSource deathSource;
    private int wipeTicksOverride = -1;

    public StormPaladinEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 1200;
        setPersistenceRequired();
        setMaxUpStep(1.0f);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 3000.0)
                .add(Attributes.ARMOR, 12.0)
                .add(Attributes.ARMOR_TOUGHNESS, 6.0)
                .add(Attributes.ATTACK_DAMAGE, 18.0)
                .add(Attributes.MOVEMENT_SPEED, PHASE1_SPEED)
                .add(Attributes.FOLLOW_RANGE, 48.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_PHASE, 1);
        entityData.define(DATA_ACTION, 0);
        entityData.define(DATA_ENGAGED, false);
    }

    @Override
    protected void registerGoals() {
        // Movement, targeting and attacks are driven by customServerAiStep so they follow the arena rules.
    }

    // ================================================================ accessors (also used by GameTests and the renderer)

    public int getPhase() { return entityData.get(DATA_PHASE); }
    public boolean isStorm() { return getPhase() == 2; }
    public StormPaladinAction getAction() { return StormPaladinAction.byOrdinal(entityData.get(DATA_ACTION)); }
    public boolean isEngaged() { return entityData.get(DATA_ENGAGED); }
    public int getPartySize() { return partySize; }
    @Nullable public BlockPos getHome() { return home; }
    @Nullable public StormArena arena() { return arena; }
    public void setHome(BlockPos pos) { this.home = pos.immutable(); }
    public void setWipeTicksOverride(int ticks) { this.wipeTicksOverride = ticks; }

    /** At 3.0 s into the death scene the storm leaves her: the calm texture and no glow. */
    public boolean isCalm() { return isDeadOrDying() && deathTime >= CALM_TICK; }
    public String textureName() { return isCalm() ? "storm_paladin_calm" : "storm_paladin"; }
    @Nullable public String glowTexture() { return isCalm() ? null : "storm_paladin_glow"; }
    /** At 5.4 s she unties the ribbon from her arm. */
    public boolean showsRibbon() { return !(isDeadOrDying() && deathTime >= RIBBON_TICK); }

    /** Starts the fight without the intro (GameTests, or a server admin). */
    public void forceEngage() {
        ensureInitialized();
        entityData.set(DATA_ENGAGED, true);
        introDone = true;
        if (arena == null) scanArena();
    }

    /** GameTest hook: start an action now. */
    public void testStartAction(StormPaladinAction action) {
        ensureInitialized();
        startAction(action);
    }

    private static CrownfallConfig.Common cfg() { return CrownfallConfig.COMMON; }
    private int arenaRadius() { return cfg().stormPaladinArenaRadius.get(); }

    private int wipeTicks() {
        return wipeTicksOverride > 0 ? wipeTicksOverride : cfg().stormPaladinWipeResetSeconds.get() * 20;
    }

    /** The middle of the fight: the arena:center marker once read, else her home point. */
    private BlockPos centre() {
        if (arena != null) return arena.center;
        return home != null ? home : blockPosition();
    }

    // ================================================================ spawning and saving

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        SpawnGroupData result = super.finalizeSpawn(level, difficulty, reason, data, tag);
        ensureInitialized();
        return result;
    }

    private void ensureInitialized() {
        if (home == null) home = blockPosition();
        if (initialized) return;
        initialized = true;
        getAttribute(Attributes.ARMOR).setBaseValue(cfg().stormPaladinArmor.get());
        setPartySize(1);
        setHealth(getMaxHealth());
    }

    /** Reads the arena's markers, sections and seams round her home. Public for GameTests and the arena command. */
    public void scanArena() {
        if (!(level() instanceof ServerLevel sl) || home == null) return;
        arena = StormArena.scan(sl, home, arenaRadius());
        if (arena != null) home = arena.center;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (home != null) tag.put("Home", NbtUtils.writeBlockPos(home));
        if (arena != null) tag.put("Arena", arena.save());
        tag.putBoolean("Initialized", initialized);
        tag.putInt("Phase", getPhase());
        tag.putBoolean("IntroDone", introDone);
        tag.putInt("PartySize", partySize);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Home")) home = NbtUtils.readBlockPos(tag.getCompound("Home"));
        if (tag.contains("Arena")) arena = StormArena.load(level(), tag.getCompound("Arena"));
        initialized = tag.getBoolean("Initialized");
        setPhase(Math.max(1, tag.getInt("Phase")));
        introDone = tag.getBoolean("IntroDone");
        partySize = Math.max(1, tag.getInt("PartySize"));
    }

    private void setPhase(int phase) {
        entityData.set(DATA_PHASE, phase);
        getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(phase == 2 ? PHASE2_SPEED : PHASE1_SPEED);
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return BuiltInLootTables.EMPTY; // loot is rolled per player at the end of the death scene
    }

    // ================================================================ anti-cheese

    @Override public boolean removeWhenFarAway(double distance) { return false; }
    @Override public boolean canBeLeashed(Player player) { return false; }
    @Override public boolean startRiding(Entity vehicle, boolean force) { return false; }
    @Override public boolean isPushable() { return false; }
    @Override public boolean canChangeDimensions() { return false; }
    @Override public boolean causeFallDamage(float distance, float multiplier, DamageSource source) { return false; }
    @Override protected boolean canRide(Entity vehicle) { return false; }
    @Override public boolean isPushedByFluid() { return false; }
    @Override public boolean fireImmune() { return true; }
    @Override public void thunderHit(ServerLevel level, LightningBolt bolt) {} // she is the storm

    private boolean inArena(Entity e) {
        BlockPos c = centre();
        double r = arenaRadius();
        double dx = e.getX() - (c.getX() + 0.5);
        double dz = e.getZ() - (c.getZ() + 0.5);
        return dx * dx + dz * dz <= r * r && Math.abs(e.getY() - c.getY()) <= 16;
    }

    private List<Player> playersInArena() {
        BlockPos c = centre();
        double r = arenaRadius();
        AABB box = new AABB(c).inflate(r, 16, r);
        return level().getEntitiesOfClass(Player.class, box, p -> p.isAlive() && !p.isSpectator() && !p.isCreative() && inArena(p));
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (level().isClientSide) return super.hurt(source, amount);
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return super.hurt(source, amount);
        if (getAction().invulnerable() || isLightning()) return false;
        if (source.is(DamageTypeTags.IS_FALL) || source.is(DamageTypeTags.IS_DROWNING) || source.is(DamageTypes.IN_WALL)
                || source.is(DamageTypes.CRAMMING) || source.is(DamageTypes.CACTUS) || source.is(DamageTypeTags.IS_FIRE)
                || source.is(DamageTypes.LIGHTNING_BOLT) || source.is(DamageTypes.FELL_OUT_OF_WORLD)) {
            return false;
        }
        Entity attacker = source.getEntity();
        if (attacker instanceof Player p) {
            if (!inArena(p)) return false;                                         // no damage from outside the arena
            if (source.isIndirect() && p.distanceTo(this) > 24) return false;       // no sniping from the far edge
            participants.add(p.getUUID());
            if (!isEngaged()) engage();
        }
        if (!isEngaged()) return false;
        if (getAction() == StormPaladinAction.HOVER_TAUNT) amount *= 1.25f;           // she's open: punish her
        boolean hurt = super.hurt(source, amount);
        if (hurt && getPhase() == 1 && getHealth() > 0 && getHealth() <= getMaxHealth() * 0.5f) {
            startAction(StormPaladinAction.BREAK_THE_SKY);
        }
        return hurt;
    }

    /** Between 0.2 and 0.55 s of the bolt dash she is lightning and can't be hit. */
    public boolean isLightning() {
        StormPaladinAction a = getAction();
        return a == StormPaladinAction.BOLT_DASH && actionTick >= a.hitTicks[0] && actionTick < a.hitTicks[1];
    }

    // ================================================================ the fight

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        ensureInitialized();
        if (!MobLevels.has(this)) MobLevels.setFixed(this, cfg().stormPaladinLevel.get());
        ServerLevel level = (ServerLevel) level();

        BlockPos c = centre();
        double d2 = distanceToSqr(Vec3.atBottomCenterOf(c));
        if (d2 > Math.pow(arenaRadius() + 6, 2) || isInWall() || getY() < c.getY() - 6) teleportHome();

        List<Player> players = playersInArena();
        updateBossBar(players);
        tickCooldowns();

        if (!isEngaged()) {
            if (!players.isEmpty()) engage();
            else if (getAction() == StormPaladinAction.NONE && home != null && arena != null && arena.spawn != null
                    && distanceToSqr(Vec3.atBottomCenterOf(arena.spawn)) > 4) {
                getNavigation().moveTo(arena.spawn.getX() + 0.5, arena.spawn.getY(), arena.spawn.getZ() + 0.5, 0.8);
            }
        }

        if (isEngaged()) {
            if (players.isEmpty()) {
                if (++noPlayerTicks >= wipeTicks()) resetFight();
            } else {
                noPlayerTicks = 0;
                if (players.size() > partySize) setPartySize(players.size());
            }
            LivingEntity target = getTarget();
            if (target == null || !target.isAlive() || !inArena(target) || (target instanceof Player p && (p.isCreative() || p.isSpectator()))) {
                setTarget(nearest(players));
            }
            if (isStorm()) tickStorm(level, players);
            tickPillarBreaking();
            if (arena != null && arena.door != null && tickCount % 10 == 0) {
                level.sendParticles(ParticleTypes.CLOUD, arena.door.getX() + 0.5, arena.door.getY() + 1, arena.door.getZ() + 0.5, 6, 1.0, 1.0, 0.2, 0.02);
            }
        }

        if (getAction() != StormPaladinAction.NONE) {
            tickAction(level);
        } else if (isEngaged() && getTarget() != null) {
            chooseNext();
        }
    }

    private void engage() {
        entityData.set(DATA_ENGAGED, true);
        noPlayerTicks = 0;
        if (arena == null) scanArena();
        setPartySize(Math.max(1, playersInArena().size()));
        if (!introDone) {
            com.crownfall.entity.common.BossHealth.freshStart(this);
            introDone = true;
            playSound(ModSounds.STORM_PALADIN_THUNDER.get(), 3.0f, 1.0f);
            showTitle();
            idleGap = 30;
        }
    }

    private void setPartySize(int players) {
        partySize = players;
        double ratio = getMaxHealth() > 0 ? getHealth() / getMaxHealth() : 1;
        double max = cfg().stormPaladinBaseHealth.get() * ScalingFormula.partyMultiplier(cfg().stormPaladinPartyPerPlayer.get(), players);
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(max);
        if (initialized && isAlive()) setHealth((float) (max * ratio));
    }

    private void resetFight() {
        participants.clear();
        entityData.set(DATA_ENGAGED, false);
        introDone = false;
        noPlayerTicks = 0;
        setPhase(1);
        stopTriggeredAnimation("action", null);
        setAction(StormPaladinAction.NONE);
        setTarget(null);
        mendFloor();
        partySize = 1;
        setPartySize(1);
        setHealth(getMaxHealth());
        bossEvent.removeAllPlayers();
        teleportHome();
    }

    private void mendFloor() {
        if (arena != null && arena.isBroken() && level() instanceof ServerLevel sl) arena.restore(sl);
    }

    private void teleportHome() {
        BlockPos to = arena != null && arena.spawn != null && !isEngaged() ? arena.spawn : centre();
        getNavigation().stop();
        teleportTo(to.getX() + 0.5, to.getY(), to.getZ() + 0.5);
        setDeltaMovement(Vec3.ZERO);
    }

    private void updateBossBar(List<Player> players) {
        bossEvent.setProgress(getHealth() / getMaxHealth());
        if (!isEngaged()) {
            if (!bossEvent.getPlayers().isEmpty()) bossEvent.removeAllPlayers();
            return;
        }
        for (Player p : players) if (p instanceof ServerPlayer sp) bossEvent.addPlayer(sp);
        for (ServerPlayer sp : List.copyOf(bossEvent.getPlayers())) {
            if (!sp.isAlive() || sp.level() != level() || sp.distanceToSqr(this) > Math.pow(arenaRadius() + 16, 2)) bossEvent.removePlayer(sp);
        }
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        bossEvent.removePlayer(player);
    }

    private void tickCooldowns() {
        if (idleGap > 0) idleGap--;
        if (thrustCooldown > 0) thrustCooldown--;
        if (spinCooldown > 0) spinCooldown--;
        if (cutCooldown > 0) cutCooldown--;
        if (dashCooldown > 0) dashCooldown--;
        if (lightningCooldown > 0) lightningCooldown--;
        if (tauntCooldown > 0) tauntCooldown--;
    }

    @Nullable
    private Player nearest(List<Player> players) {
        Player best = null;
        double bestD = Double.MAX_VALUE;
        for (Player p : players) {
            double d = distanceToSqr(p);
            if (d < bestD) {
                bestD = d;
                best = p;
            }
        }
        return best;
    }

    private void chooseNext() {
        LivingEntity target = getTarget();
        if (target == null) return;
        faceTarget(target);
        if (idleGap > 0) return;
        double dist = distanceTo(target) - getBbWidth() / 2 - target.getBbWidth() / 2;
        boolean p2 = isStorm();
        boolean apart = p2 && arena != null && arena.isBroken() && arena.sectionAt(target.position()) != arena.sectionAt(position());

        if (p2 && dashCooldown <= 0 && (dist > 7 || apart)) {
            startAction(StormPaladinAction.BOLT_DASH);
        } else if (p2 && lightningCooldown <= 0 && dist > 3) {
            startAction(StormPaladinAction.CALL_LIGHTNING);
        } else if (spinCooldown <= 0 && dist < SPIN_RADIUS - 0.8) {
            startAction(StormPaladinAction.GLAIVE_SPIN);
        } else if (!p2 && cutCooldown <= 0 && dist < CUT_RADIUS - 0.5) {
            startAction(StormPaladinAction.RISING_CUT);
        } else if (thrustCooldown <= 0 && dist < THRUST_LENGTH - 0.5) {
            startAction(StormPaladinAction.GLAIVE_THRUST);
        } else if (p2 && tauntCooldown <= 0 && dist > 8) {
            startAction(StormPaladinAction.HOVER_TAUNT);
        } else if (dist > 2.0) {
            getNavigation().moveTo(target, 1.0);
        }
    }

    private void setAction(StormPaladinAction action) {
        entityData.set(DATA_ACTION, action.ordinal());
        actionTick = 0;
    }

    private void startAction(StormPaladinAction action) {
        if (getAction() != StormPaladinAction.NONE) stopTriggeredAnimation("action", null);
        setAction(action);
        getNavigation().stop();
        if (action.anim != null) triggerAnim("action", action.anim);
    }

    private void endAction(int gap) {
        setAction(StormPaladinAction.NONE);
        idleGap = gap;
    }

    private void tickAction(ServerLevel level) {
        StormPaladinAction a = getAction();
        int t = ++actionTick;
        LivingEntity target = getTarget();
        boolean p2 = isStorm();
        int gap = p2 ? 6 : 10;

        switch (a) {
            case GLAIVE_THRUST -> {
                if (target != null && t < 10) faceTarget(target);
                if (t >= 4 && t < a.hitTicks[0] && t % 3 == 0) markBand(level, THRUST_LENGTH, THRUST_HALF_WIDTH);
                if (t == a.hitTicks[0]) thrust(level);
                if (t >= a.length) {
                    thrustCooldown = p2 ? 30 : 40;
                    endAction(gap);
                }
            }
            case GLAIVE_SPIN -> {
                if (t >= 4 && t < a.hitTicks[0] && t % 3 == 0) markCircle(level, position(), SPIN_RADIUS);
                if (t == a.hitTicks[0] || t == a.hitTicks[1]) spin(level);
                if (t >= a.length) {
                    spinCooldown = p2 ? 60 : 80;
                    endAction(gap);
                }
            }
            case RISING_CUT -> {
                if (target != null && t < 11) faceTarget(target);
                if (t >= 4 && t < a.hitTicks[0] && t % 3 == 0) markArc(level, CUT_RADIUS, CUT_HALF_ANGLE);
                if (t == a.hitTicks[0]) risingCut(level);
                if (t >= a.length) {
                    cutCooldown = 70;
                    endAction(gap);
                }
            }
            case BREAK_THE_SKY -> {
                if (t == 20) say("boss.crownfall.storm_paladin.break");
                if (t == a.hitTicks[0]) breakTheSky(level);
                if (t >= a.length) {
                    setPhase(2);
                    dashCooldown = 20;
                    lightningCooldown = 40;
                    endAction(6);
                }
            }
            case BOLT_DASH -> {
                if (t == 1) dashTo = pickDashDestination();
                if (t == a.hitTicks[0]) {
                    level.sendParticles(ParticleTypes.ELECTRIC_SPARK, getX(), getY() + 1.4, getZ(), 30, 0.3, 0.8, 0.3, 0.2);
                }
                if (t == a.hitTicks[1]) arrive(level);
                if (t >= a.length) {
                    dashCooldown = 70;
                    endAction(4);
                }
            }
            case CALL_LIGHTNING -> {
                if (t == 8) lockStrike(target);
                if (t > 8 && t < a.hitTicks[0] && t % 3 == 0) markStrike(level);
                if (t == a.hitTicks[0]) strike(level);
                if (t >= a.length) {
                    lightningCooldown = 100;
                    endAction(gap);
                }
            }
            case HOVER_TAUNT -> {
                if (target != null) faceTarget(target);
                if (t >= a.length) {
                    tauntCooldown = 300;
                    endAction(gap);
                }
            }
            default -> endAction(0);
        }
    }

    // ---- phase 2: the storm ----

    /** She drives the glaive into the floor and it breaks into platforms. Public for GameTests. */
    public int breakTheSky(ServerLevel level) {
        setPhase(2);
        driftTimer = DRIFT_TICKS;
        windTimer = WIND_TICKS;
        level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, getX(), getY() + 0.5, getZ(), 1, 0, 0, 0, 0);
        strikeRods(level, 6);
        if (arena == null || !cfg().stormPaladinBreaksFloor.get()) return 0;
        return arena.breakFloor(level);
    }

    private void tickStorm(ServerLevel level, List<Player> players) {
        if (getAction().invulnerable()) return;
        if (arena != null && arena.isBroken()) {
            driftTimer--;
            if (driftTimer <= WARN_TICKS && driftTimer % 4 == 0) {
                for (StormArena.Section s : arena.risingNext()) {
                    BlockPos p = s.randomTop(random);
                    level.sendParticles(ParticleTypes.CLOUD, p.getX() + 0.5, p.getY() + 1.1, p.getZ() + 0.5, 3, 0.4, 0.05, 0.4, 0.01);
                }
            }
            if (driftTimer <= 0) {
                driftTimer = DRIFT_TICKS;
                arena.driftWedges(level);
                playSound(ModSounds.STORM_PALADIN_CRACK.get(), 2.0f, 0.7f);
            }
        }
        // The wind blows from her right to her left; it gusts across the arena now and then.
        windTimer--;
        Vec3 wind = rotate(forward(), -90);
        if (windTimer <= WARN_TICKS && windTimer % 3 == 0) {
            for (Player p : players) {
                level.sendParticles(ParticleTypes.CLOUD, p.getX() - wind.x * 3, p.getY() + 1, p.getZ() - wind.z * 3, 4, 0.3, 0.4, 0.3, 0.05);
            }
        }
        if (windTimer == WARN_TICKS) playSound(ModSounds.STORM_PALADIN_WIND.get(), 2.0f, 1.0f);
        if (windTimer <= 0) {
            windTimer = WIND_TICKS;
            gust(players, wind);
        }
    }

    /** The wind gusts: everyone in the arena is pushed one way. Public for GameTests. */
    public int gust(List<Player> players, Vec3 wind) {
        double push = cfg().stormPaladinWindPush.get();
        for (Player p : players) {
            double resist = 1 - p.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE) * 0.5;
            p.setDeltaMovement(p.getDeltaMovement().add(wind.x * push * resist, 0.1, wind.z * push * resist));
            p.hurtMarked = true;
        }
        return players.size();
    }

    @Nullable
    private Vec3 pickDashDestination() {
        LivingEntity target = getTarget();
        if (target == null) return null;
        if (arena != null && arena.isBroken() && !arena.sections().isEmpty()) {
            StormArena.Section theirs = arena.sectionAt(target.position());
            StormArena.Section best = null;
            double bestD = Double.MAX_VALUE;
            for (StormArena.Section s : arena.sections()) {
                Vec3 at = s.standAt(arena.floorTop);
                double d = at.distanceToSqr(target.position());
                // Land on the player's platform if it is big, else the nearest other one.
                if (s == theirs && d < 6.25) continue;
                if (d < bestD) {
                    bestD = d;
                    best = s;
                }
            }
            if (best != null) {
                Vec3 at = best.standAt(arena.floorTop);
                Vec3 toward = target.position().subtract(at).multiply(1, 0, 1);
                if (best == theirs && toward.length() > 3) at = at.add(toward.normalize().scale(toward.length() - 2.5));
                return at;
            }
        }
        Vec3 from = target.position().subtract(position()).multiply(1, 0, 1);
        if (from.lengthSqr() < 1.0E-4) return target.position();
        return target.position().subtract(from.normalize().scale(3));
    }

    /** She lands as lightning: a small shock round where she arrives. */
    private void arrive(ServerLevel level) {
        Vec3 to = dashTo != null ? dashTo : position();
        Vec3 from = position();
        for (int i = 0; i <= 10; i++) {
            Vec3 at = from.lerp(to, i / 10.0).add(0, 1.2, 0);
            level.sendParticles(ParticleTypes.ELECTRIC_SPARK, at.x, at.y, at.z, 4, 0.1, 0.3, 0.1, 0.05);
        }
        teleportTo(to.x, to.y, to.z);
        if (!level.noCollision(this)) teleportTo(to.x, to.y + 1, to.z);
        LivingEntity target = getTarget();
        if (target != null) faceTarget(target);
        hitCircle(level, position(), DASH_SHOCK_RADIUS, cfg().stormPaladinDashDamage.get(), 0.6);
        level.sendParticles(ParticleTypes.FLASH, getX(), getY() + 1, getZ(), 1, 0, 0, 0, 0);
    }

    private void lockStrike(@Nullable LivingEntity target) {
        strikeSection = null;
        strikeAt = target != null ? target.position() : position();
        if (target != null && arena != null && arena.isBroken()) strikeSection = arena.sectionAt(target.position());
    }

    private void markStrike(ServerLevel level) {
        if (strikeSection != null) {
            for (int i = 0; i < 10; i++) {
                BlockPos p = strikeSection.randomTop(random);
                level.sendParticles(MARKER, p.getX() + 0.5, p.getY() + 1.15, p.getZ() + 0.5, 1, 0.2, 0, 0.2, 0);
            }
            BlockPos p = strikeSection.randomTop(random);
            level.sendParticles(ParticleTypes.ELECTRIC_SPARK, p.getX() + 0.5, p.getY() + 1.5, p.getZ() + 0.5, 3, 0.3, 0.3, 0.3, 0.05);
        } else if (strikeAt != null) {
            markCircle(level, strikeAt, STRIKE_RADIUS);
        }
    }

    /** The strike: lightning on the platform she pointed at (or a circle where the player stood). Public for GameTests. */
    public int strike(ServerLevel level) {
        float dmg = cfg().stormPaladinLightningDamage.get().floatValue();
        int hits = 0;
        if (strikeSection != null && arena != null) {
            StormArena.Section s = strikeSection;
            for (LivingEntity e : victims(new AABB(arena.center).inflate(StormArena.FLOOR_RADIUS + 3, 8, StormArena.FLOOR_RADIUS + 3))) {
                if (arena.sectionAt(e.position()) == s && e.getY() < arena.floorTop + s.offsetY() + 4 && e.hurt(damageSources().mobAttack(this), dmg)) hits++;
            }
            for (int i = 0; i < 3; i++) visualBolt(level, Vec3.atBottomCenterOf(s.randomTop(random).above()));
        } else if (strikeAt != null) {
            hits = hitCircle(level, strikeAt, STRIKE_RADIUS, dmg, 0.3);
            visualBolt(level, strikeAt);
        }
        strikeRods(level, 1);
        return hits;
    }

    /** GameTest hook: aim the strike at a point (no platform). */
    public void testAimStrike(Vec3 at) {
        strikeSection = null;
        strikeAt = at;
    }

    private void strikeRods(ServerLevel level, int count) {
        if (arena == null || arena.rods().isEmpty()) return;
        for (int i = 0; i < count; i++) {
            BlockPos rod = arena.rods().get(random.nextInt(arena.rods().size()));
            visualBolt(level, Vec3.atBottomCenterOf(rod.above()));
        }
    }

    private static void visualBolt(ServerLevel level, Vec3 at) {
        LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(level);
        if (bolt == null) return;
        bolt.moveTo(at.x, at.y, at.z);
        bolt.setVisualOnly(true);
        level.addFreshEntity(bolt);
    }

    // ---- attacks ----

    /** The thrust: a strip straight in front of her. Public for GameTests. */
    public int thrust(ServerLevel level) {
        Vec3 fwd = forward();
        Vec3 side = new Vec3(-fwd.z, 0, fwd.x);
        float dmg = cfg().stormPaladinThrustDamage.get().floatValue();
        int hits = 0;
        for (LivingEntity e : victims(getBoundingBox().inflate(THRUST_LENGTH, 2, THRUST_LENGTH))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            double along = to.dot(fwd);
            if (along < 0 || along > THRUST_LENGTH + e.getBbWidth() / 2 || Math.abs(to.dot(side)) > THRUST_HALF_WIDTH + e.getBbWidth() / 2) continue;
            if (e.hurt(damageSources().mobAttack(this), dmg)) {
                hits++;
                e.knockback(0.5, -fwd.x, -fwd.z);
            }
        }
        return hits;
    }

    /** The spin: a ring round her. Public for GameTests. */
    public int spin(ServerLevel level) {
        level.sendParticles(ParticleTypes.SWEEP_ATTACK, getX(), getY() + 1.2, getZ(), 6, SPIN_RADIUS / 2, 0.1, SPIN_RADIUS / 2, 0);
        return hitCircle(level, position(), SPIN_RADIUS + getBbWidth() / 2, cfg().stormPaladinSpinDamage.get(), 0.8);
    }

    /** The rising cut: a sweep in front that throws whoever it hits up into the air. Public for GameTests. */
    public int risingCut(ServerLevel level) {
        Vec3 fwd = forward();
        double cos = Math.cos(Math.toRadians(CUT_HALF_ANGLE));
        int hits = 0;
        for (LivingEntity e : victims(getBoundingBox().inflate(CUT_RADIUS, 2, CUT_RADIUS))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            if (to.length() - e.getBbWidth() / 2 - getBbWidth() / 2 > CUT_RADIUS) continue;
            if (to.lengthSqr() > 0.01 && to.normalize().dot(fwd) < cos) continue;
            if (e.hurt(damageSources().mobAttack(this), cfg().stormPaladinRisingCutDamage.get().floatValue())) {
                hits++;
                e.setDeltaMovement(e.getDeltaMovement().x, 0.9, e.getDeltaMovement().z);
                e.hurtMarked = true;
            }
        }
        level.sendParticles(ParticleTypes.ELECTRIC_SPARK, getX() + fwd.x * 2, getY() + 1, getZ() + fwd.z * 2, 20, 0.6, 1.0, 0.6, 0.1);
        return hits;
    }

    /** Anti-cheese: a player who pillars up out of reach gets their pillar knocked out from under them. */
    private void tickPillarBreaking() {
        LivingEntity target = getTarget();
        if (target == null || getAction() != StormPaladinAction.NONE) {
            pillarTicks = 0;
            return;
        }
        int floor = arena != null ? arena.floorTop + 1 : centre().getY();
        boolean outOfReach = target.getY() > floor + 4.0 && target.onGround();
        pillarTicks = outOfReach ? pillarTicks + 1 : 0;
        if (pillarTicks < 60 || !ForgeEventFactory.getMobGriefingEvent(level(), this)) return;
        pillarTicks = 0;
        BlockPos.MutableBlockPos pos = target.blockPosition().below().mutable();
        int broken = 0;
        while (pos.getY() >= floor && broken < 12) {
            BlockState state = level().getBlockState(pos);
            if (state.is(BanditLordEntity.PILLAR_BREAKABLE)) {
                level().destroyBlock(pos, true, this);
                broken++;
            } else if (!state.isAir()) {
                break;
            }
            pos.move(0, -1, 0);
        }
        if (broken > 0 && level() instanceof ServerLevel sl) visualBolt(sl, target.position());
    }

    // ---- area hits ----

    private Vec3 forward() {
        float yaw = yBodyRot * Mth.DEG_TO_RAD;
        return new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
    }

    private static Vec3 rotate(Vec3 v, double degrees) {
        double r = Math.toRadians(degrees);
        double c = Math.cos(r), s = Math.sin(r);
        return new Vec3(v.x * c - v.z * s, 0, v.x * s + v.z * c);
    }

    private void faceTarget(LivingEntity target) {
        float yaw = (float) (Mth.atan2(target.getZ() - getZ(), target.getX() - getX()) * Mth.RAD_TO_DEG) - 90f;
        setYRot(yaw);
        yBodyRot = yaw;
        yHeadRot = yaw;
        getLookControl().setLookAt(target, 30, 30);
    }

    private List<LivingEntity> victims(AABB box) {
        return level().getEntitiesOfClass(LivingEntity.class, box, e -> e != this && e.isAlive()
                && !(e instanceof Player p && (p.isCreative() || p.isSpectator())));
    }

    /** A circle of damage. Public for GameTests. */
    public int hitCircle(ServerLevel level, Vec3 at, double radius, double damage, double knockback) {
        int hits = 0;
        for (LivingEntity e : victims(new AABB(at, at).inflate(radius + 1, 2.5, radius + 1))) {
            Vec3 to = new Vec3(e.getX() - at.x, 0, e.getZ() - at.z);
            if (to.length() - e.getBbWidth() / 2 > radius) continue;
            if (e.hurt(damageSources().mobAttack(this), (float) damage)) {
                hits++;
                Vec3 push = to.lengthSqr() > 1.0E-4 ? to.normalize() : forward();
                if (knockback > 0) e.knockback(knockback, -push.x, -push.z);
            }
        }
        return hits;
    }

    // ---- telegraphs ----

    private static final DustParticleOptions MARKER = new DustParticleOptions(new Vector3f(0.61f, 0.71f, 0.96f), 1.6f);

    private void markCircle(ServerLevel level, Vec3 at, double radius) {
        level.sendParticles(MARKER, at.x, at.y + 0.15, at.z, 1, 0.05, 0, 0.05, 0);
        int points = (int) Math.max(8, radius * 6);
        for (int i = 0; i < points; i++) {
            double ang = i * Math.PI * 2 / points;
            level.sendParticles(MARKER, at.x + Math.cos(ang) * radius, at.y + 0.15, at.z + Math.sin(ang) * radius, 1, 0.02, 0, 0.02, 0);
        }
    }

    private void markArc(ServerLevel level, double radius, double halfAngleDeg) {
        Vec3 fwd = forward();
        double base = Math.atan2(fwd.z, fwd.x);
        double half = Math.toRadians(halfAngleDeg);
        double r = radius + getBbWidth() / 2;
        int points = (int) (r * half * 3);
        for (int i = 0; i <= points; i++) {
            double ang = base - half + 2 * half * i / points;
            level.sendParticles(MARKER, getX() + Math.cos(ang) * r, getY() + 0.15, getZ() + Math.sin(ang) * r, 1, 0.02, 0, 0.02, 0);
        }
    }

    private void markBand(ServerLevel level, double length, double halfWidth) {
        Vec3 fwd = forward();
        Vec3 side = new Vec3(-fwd.z, 0, fwd.x);
        for (double d = 1.0; d <= length; d += 1.0) {
            for (double s : new double[]{-halfWidth, halfWidth}) {
                Vec3 at = position().add(fwd.scale(d)).add(side.scale(s));
                level.sendParticles(MARKER, at.x, getY() + 0.15, at.z, 1, 0.02, 0, 0.02, 0);
            }
        }
    }

    // ---- set pieces ----

    private void showTitle() {
        for (Player p : playersInArena()) {
            if (p instanceof ServerPlayer sp) {
                sp.connection.send(new ClientboundSetTitlesAnimationPacket(10, 50, 20));
                sp.connection.send(new ClientboundSetTitleTextPacket(Component.translatable("entity.crownfall.storm_paladin").withStyle(ChatFormatting.AQUA)));
                sp.connection.send(new ClientboundSetSubtitleTextPacket(Component.translatable("boss.crownfall.storm_paladin.subtitle").withStyle(ChatFormatting.GRAY)));
            }
        }
        Component hint = Component.translatable("boss.crownfall.storm_paladin.hint").withStyle(ChatFormatting.GOLD);
        for (Player p : playersInArena()) p.displayClientMessage(hint, true);
    }

    private void say(String key) {
        Component line = Component.translatable(key).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC);
        for (Player p : level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(32))) p.displayClientMessage(line, true);
    }

    // ================================================================ death scene and loot

    @Override
    public void die(DamageSource source) {
        deathSource = source;
        stopTriggeredAnimation("action", null);
        setAction(StormPaladinAction.NONE);
        super.die(source);
        bossEvent.setProgress(0);
        if (source.getEntity() instanceof Player p) participants.add(p.getUUID());
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        setDeltaMovement(0, getDeltaMovement().y, 0);
        if (level().isClientSide) return;
        ServerLevel level = (ServerLevel) level();
        if (deathTime == WIND_STOPS_TICK) mendFloor(); // the storm clears and the floor knits back
        if (deathTime == LAST_WORDS_TICK) say("boss.crownfall.storm_paladin.last_words");
        if (deathTime >= DEATH_TICKS && !isRemoved()) {
            level.sendParticles(ParticleTypes.CLOUD, getX(), getY() + 1.5, getZ(), 60, 0.6, 1.0, 0.6, 0.05);
            level.sendParticles(ParticleTypes.END_ROD, getX(), getY() + 1.5, getZ(), 20, 0.4, 0.8, 0.4, 0.02);
            givePersonalLoot();
            bossEvent.removeAllPlayers();
            remove(RemovalReason.KILLED);
        }
    }

    /** Every player who fought gets their own roll: the Shard of Sky, her Keepsake and the rest. */
    private void givePersonalLoot() {
        ServerLevel level = (ServerLevel) level();
        LootTable table = level.getServer().getLootData().getLootTable(PERSONAL_LOOT);
        DamageSource source = deathSource != null ? deathSource : damageSources().generic();
        for (UUID id : participants) {
            Player player = level.getPlayerByUUID(id);
            if (!(player instanceof ServerPlayer sp) || sp.distanceToSqr(this) > 64 * 64) continue;
            LootParams params = new LootParams.Builder(level)
                    .withParameter(LootContextParams.THIS_ENTITY, this)
                    .withParameter(LootContextParams.ORIGIN, position())
                    .withParameter(LootContextParams.DAMAGE_SOURCE, source)
                    .withOptionalParameter(LootContextParams.KILLER_ENTITY, source.getEntity())
                    .withOptionalParameter(LootContextParams.DIRECT_KILLER_ENTITY, source.getDirectEntity())
                    .withParameter(LootContextParams.LAST_DAMAGE_PLAYER, sp)
                    .withLuck(sp.getLuck())
                    .create(LootContextParamSets.ENTITY);
            for (ItemStack stack : table.getRandomItems(params)) ItemHandlerHelper.giveItemToPlayer(sp, stack);
        }
    }

    @Override
    public void remove(RemovalReason reason) {
        if (reason.shouldDestroy()) mendFloor();
        super.remove(reason);
        bossEvent.removeAllPlayers();
    }

    @Override protected SoundEvent getAmbientSound() { return null; } // the idle animation is never still
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.PLAYER_HURT; }
    @Override protected SoundEvent getDeathSound() { return null; } // the death animation speaks
    @Override protected float getSoundVolume() { return 1.2f; }

    // ================================================================ GeckoLib

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "base", 4, state -> {
            if (isDeadOrDying()) return state.setAndContinue(DEATH);
            return state.setAndContinue(state.isMoving() ? RUN : IDLE);
        }).setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
        AnimationController<StormPaladinEntity> action = new AnimationController<>(this, "action", 3, state -> PlayState.STOP);
        for (StormPaladinAction a : StormPaladinAction.values()) {
            if (a.anim != null) action.triggerableAnim(a.anim, RawAnimation.begin().thenPlay("animation.storm_paladin." + a.anim));
        }
        action.setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound);
        controllers.add(action);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
