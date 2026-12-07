package com.crownfall.entity.drownedking;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import com.crownfall.entity.CrownfallAnimations;
import com.crownfall.registry.ModSounds;
import com.crownfall.scaling.MobLevels;
import com.crownfall.scaling.ScalingFormula;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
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
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.monster.Drowned;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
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
 * The Drowned King, T5 story boss and third of the Pentarchy (docs/art/specs/drowned-king.md). Admiral
 * Corwen Tidesworn, Princess Elowen's godfather, who drowned Port Halcyon to keep a promise to bring her
 * to the sea. His fight teaches moving in water.
 *
 * <p>Phase 1 (100 % to 50 %), on the deck: the halberd chop (a circle in front), the halberd sweep (a
 * wide arc) and the hook pull (a strip in front that drags you in). At 50 % he calls the tide (he can't
 * be hurt while he does): the arena floods to waist height. Phase 2, in the water: he moves faster, adds
 * the wave slam (a wave rolls out across the arena, knocks you back and takes your breath) and rings the
 * bell (drowned sailors rise beside the players).
 *
 * <p>Arena rules match the Forgefather. The water is placed only in empty space at deck level inside the
 * arena and drained again on a wipe and when he dies. Everyone who fought gets the Shard of Water (the T5
 * gate) and his Keepsake, the child's drawing of a ship.
 */
public class DrownedKingEntity extends Monster implements GeoEntity, com.crownfall.entity.common.FuryBoss {
    private static final EntityDataAccessor<Integer> DATA_PHASE = SynchedEntityData.defineId(DrownedKingEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_ACTION = SynchedEntityData.defineId(DrownedKingEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_ENGAGED = SynchedEntityData.defineId(DrownedKingEntity.class, EntityDataSerializers.BOOLEAN);

    public static final int DEATH_TICKS = 180;        // death animation: 9.0 s
    public static final int DRAIN_TICK = 20;          // the tide goes out over 0.0–3.0 s
    public static final int DRAWING_TICK = 88;        // 4.4 s: he takes the drawing out of the bottle
    public static final int LAST_WORDS_TICK = 132;    // 6.6 s: a tiny smile, the last line
    public static final ResourceLocation PERSONAL_LOOT = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bosses/drowned_king");

    private static final double PHASE1_SPEED = 0.22, PHASE2_SPEED = 0.3;
    private static final double CHOP_REACH = 3.0, CHOP_RADIUS = 2.2;
    private static final double SWEEP_RADIUS = 5.5, SWEEP_HALF_ANGLE = 100;
    private static final double HOOK_LENGTH = 7.0, HOOK_HALF_WIDTH = 1.2;
    private static final double WAVE_LENGTH = 16.0, WAVE_HALF_WIDTH = 4.0;

    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.drowned_king.idle");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("animation.drowned_king.walk");
    private static final RawAnimation IDLE_TIDE = RawAnimation.begin().thenLoop("animation.drowned_king.idle_tide");
    private static final RawAnimation SWIM = RawAnimation.begin().thenLoop("animation.drowned_king.swim");
    private static final RawAnimation DEATH = RawAnimation.begin().thenPlayAndHold("animation.drowned_king.death");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bossEvent = new ServerBossEvent(
            Component.translatable("entity.crownfall.drowned_king"), BossEvent.BossBarColor.BLUE, BossEvent.BossBarOverlay.NOTCHED_10);

    // ---- server-side fight state ----
    @Nullable private BlockPos home;
    private boolean initialized;
    private boolean introDone;
    private boolean flooded;
    private int actionTick;
    private int idleGap;
    private int noPlayerTicks;
    private int partySize = 1;
    private int chopCooldown;
    private int sweepCooldown;
    private int hookCooldown;
    private int waveCooldown;
    private int bellCooldown;
    private final List<UUID> sailors = new ArrayList<>();
    private final Set<UUID> participants = new HashSet<>();
    @Nullable private DamageSource deathSource;
    private int wipeTicksOverride = -1;

    public DrownedKingEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 1000;
        setPersistenceRequired();
        setMaxUpStep(1.0f);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 2600.0)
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
    public boolean isTide() { return getPhase() == 2; }
    public DrownedKingAction getAction() { return DrownedKingAction.byOrdinal(entityData.get(DATA_ACTION)); }
    public boolean isEngaged() { return entityData.get(DATA_ENGAGED); }
    public boolean isFlooded() { return flooded; }
    public int getPartySize() { return partySize; }
    @Nullable public BlockPos getHome() { return home; }
    public void setHome(BlockPos pos) { this.home = pos.immutable(); }
    public void setWipeTicksOverride(int ticks) { this.wipeTicksOverride = ticks; }
    public int livingSailors() { return (int) sailors.stream().filter(this::sailorAlive).count(); }

    /** Death scene bone toggles (drowned-king.md §7, death): the bottle gives up the drawing at 4.4 s. */
    /** At 6.6 s into the death scene the designer's smile patch replaces his mouth (art/handoff-notes/drowned_king_notes.md). */
    public String textureName() { return isDeadOrDying() && deathTime >= LAST_WORDS_TICK ? "drowned_king_smile" : "drowned_king"; }
    public boolean holdsDrawing() { return isDeadOrDying() && deathTime >= DRAWING_TICK; }

    /** Starts the fight without the intro (GameTests, or a server admin). */
    public void forceEngage() {
        ensureInitialized();
        entityData.set(DATA_ENGAGED, true);
        introDone = true;
    }

    /** GameTest hook: start an action now. */
    public void testStartAction(DrownedKingAction action) {
        ensureInitialized();
        startAction(action);
    }

    private static CrownfallConfig.Common cfg() { return CrownfallConfig.COMMON; }
    private int arenaRadius() { return cfg().drownedKingArenaRadius.get(); }

    private int wipeTicks() {
        return wipeTicksOverride > 0 ? wipeTicksOverride : cfg().drownedKingWipeResetSeconds.get() * 20;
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
        getAttribute(Attributes.ARMOR).setBaseValue(cfg().drownedKingArmor.get());
        setPartySize(1);
        setHealth(getMaxHealth());
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (home != null) tag.put("Home", NbtUtils.writeBlockPos(home));
        tag.putBoolean("Initialized", initialized);
        tag.putInt("Phase", getPhase());
        tag.putBoolean("IntroDone", introDone);
        tag.putBoolean("Flooded", flooded);
        tag.putInt("PartySize", partySize);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Home")) home = NbtUtils.readBlockPos(tag.getCompound("Home"));
        initialized = tag.getBoolean("Initialized");
        setPhase(Math.max(1, tag.getInt("Phase")));
        introDone = tag.getBoolean("IntroDone");
        flooded = tag.getBoolean("Flooded");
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
    @Override public boolean canBreatheUnderwater() { return true; }
    @Override public MobType getMobType() { return MobType.UNDEAD; }

    @Override
    public void travel(Vec3 input) {
        if (isEffectiveAi() && isInWater()) {
            // He moves through the water like a big fish: no sinking, no drag.
            moveRelative(isTide() ? 0.08f : 0.04f, input);
            move(net.minecraft.world.entity.MoverType.SELF, getDeltaMovement());
            setDeltaMovement(getDeltaMovement().multiply(0.8, 0.6, 0.8));
            return;
        }
        super.travel(input);
    }

    private boolean inArena(Entity e) {
        if (home == null) return true;
        double r = arenaRadius();
        double dx = e.getX() - (home.getX() + 0.5);
        double dz = e.getZ() - (home.getZ() + 0.5);
        return dx * dx + dz * dz <= r * r && Math.abs(e.getY() - home.getY()) <= 16;
    }

    private List<Player> playersInArena() {
        if (home == null) return List.of();
        double r = arenaRadius();
        AABB box = new AABB(home).inflate(r, 16, r);
        return level().getEntitiesOfClass(Player.class, box, p -> p.isAlive() && !p.isSpectator() && !p.isCreative() && inArena(p));
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (level().isClientSide) return super.hurt(source, amount);
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return super.hurt(source, amount);
        if (getAction().invulnerable()) return false;
        if (source.is(DamageTypeTags.IS_FALL) || source.is(DamageTypeTags.IS_DROWNING) || source.is(DamageTypes.IN_WALL)
                || source.is(DamageTypes.CRAMMING) || source.is(DamageTypes.CACTUS)) {
            return false;
        }
        Entity attacker = source.getEntity();
        if (attacker instanceof Drowned) return false;
        if (attacker instanceof Player p) {
            if (!inArena(p)) return false;                                         // no damage from outside the arena
            if (source.isIndirect() && p.distanceTo(this) > 24) return false;       // no sniping from the far edge
            participants.add(p.getUUID());
            if (!isEngaged()) engage();
        }
        boolean hurt = super.hurt(source, amount);
        if (hurt && getPhase() == 1 && getHealth() > 0 && getHealth() <= getMaxHealth() * 0.5f) {
            startAction(DrownedKingAction.CALL_THE_TIDE);
        }
        return hurt;
    }

    // ================================================================ the fight

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        ensureInitialized();
        if (!MobLevels.has(this)) MobLevels.setFixed(this, cfg().drownedKingLevel.get());
        ServerLevel level = (ServerLevel) level();

        if (home != null) {
            double d2 = distanceToSqr(Vec3.atBottomCenterOf(home));
            if (d2 > Math.pow(arenaRadius() + 6, 2) || isInWall()) teleportHome();
        }

        List<Player> players = playersInArena();
        updateBossBar(players);
        tickCooldowns();

        if (!isEngaged()) {
            if (!players.isEmpty()) engage();
            else if (getAction() == DrownedKingAction.NONE && home != null && distanceToSqr(Vec3.atBottomCenterOf(home)) > 4) {
                getNavigation().moveTo(home.getX() + 0.5, home.getY(), home.getZ() + 0.5, 0.8);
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
        }

        if (getAction() != DrownedKingAction.NONE) {
            tickAction(level);
        } else if (isEngaged() && getTarget() != null) {
            chooseNext();
        }
    }

    private void engage() {
        entityData.set(DATA_ENGAGED, true);
        noPlayerTicks = 0;
        setPartySize(Math.max(1, playersInArena().size()));
        if (!introDone) {
            com.crownfall.entity.common.BossHealth.freshStart(this);
            introDone = true;
            startAction(DrownedKingAction.INTRO);
        }
    }

    private void setPartySize(int players) {
        partySize = players;
        double ratio = getMaxHealth() > 0 ? getHealth() / getMaxHealth() : 1;
        double max = cfg().drownedKingBaseHealth.get() * ScalingFormula.partyMultiplier(cfg().drownedKingPartyPerPlayer.get(), players);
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
        setAction(DrownedKingAction.NONE);
        setTarget(null);
        clearSailors();
        drain();
        partySize = 1;
        setPartySize(1);
        setHealth(getMaxHealth());
        bossEvent.removeAllPlayers();
        teleportHome();
    }

    private void teleportHome() {
        if (home == null) return;
        getNavigation().stop();
        teleportTo(home.getX() + 0.5, home.getY(), home.getZ() + 0.5);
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
        if (chopCooldown > 0) chopCooldown--;
        if (sweepCooldown > 0) sweepCooldown--;
        if (hookCooldown > 0) hookCooldown--;
        if (waveCooldown > 0) waveCooldown--;
        if (bellCooldown > 0) bellCooldown--;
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
        double dist = distanceTo(target) - getBbWidth() / 2;
        boolean p2 = isTide();
        int maxSailors = Math.min(cfg().drownedKingMaxSailors.get(), 2 + partySize);

        if (p2 && bellCooldown <= 0 && livingSailors() < maxSailors) {
            startAction(DrownedKingAction.RING_THE_BELL);
        } else if (p2 && waveCooldown <= 0 && dist < WAVE_LENGTH - 4) {
            startAction(DrownedKingAction.WAVE_SLAM);
        } else if (hookCooldown <= 0 && dist > 3.5 && dist < HOOK_LENGTH - 0.5) {
            startAction(DrownedKingAction.HOOK_PULL);
        } else if (sweepCooldown <= 0 && dist < SWEEP_RADIUS - 1 && (playersNear(SWEEP_RADIUS) > 1 || random.nextFloat() < 0.4f)) {
            startAction(DrownedKingAction.HALBERD_SWEEP);
        } else if (chopCooldown <= 0 && dist < CHOP_REACH + CHOP_RADIUS - 0.5) {
            startAction(DrownedKingAction.HALBERD_CHOP);
        } else if (dist > 2.5) {
            getNavigation().moveTo(target, 1.0);
        } else if (sweepCooldown <= 0) {
            startAction(DrownedKingAction.HALBERD_SWEEP);
        }
    }

    private int playersNear(double radius) {
        int n = 0;
        for (Player p : playersInArena()) if (p.distanceTo(this) - getBbWidth() / 2 < radius) n++;
        return n;
    }

    private void setAction(DrownedKingAction action) {
        entityData.set(DATA_ACTION, action.ordinal());
        actionTick = 0;
    }

    private void startAction(DrownedKingAction action) {
        if (getAction() != DrownedKingAction.NONE) stopTriggeredAnimation("action", null);
        setAction(action);
        getNavigation().stop();
        if (action.anim != null) triggerAnim("action", action.anim);
    }

    private void endAction(int gap) {
        setAction(DrownedKingAction.NONE);
        idleGap = gap;
    }

    private void tickAction(ServerLevel level) {
        DrownedKingAction a = getAction();
        int t = ++actionTick;
        LivingEntity target = getTarget();
        boolean p2 = isTide();
        int gap = p2 ? 8 : 14;

        switch (a) {
            case INTRO -> {
                if (target != null) faceTarget(target);
                if (t == 2) {
                    playSound(ModSounds.DROWNED_KING_BELL.get(), 3.0f, 0.8f);
                    showTitle();
                }
                if (t >= a.length) {
                    showHint();
                    endAction(10);
                }
            }
            case HALBERD_CHOP -> {
                if (target != null && t < 12) faceTarget(target);
                Vec3 impact = position().add(forward().scale(CHOP_REACH));
                if (t >= 6 && t < a.hitTicks[0] && t % 3 == 0) markCircle(level, impact, CHOP_RADIUS);
                if (t == a.hitTicks[0]) hitCircle(level, impact, CHOP_RADIUS, cfg().drownedKingChopDamage.get(), 0.8);
                if (t >= a.length) {
                    chopCooldown = p2 ? 40 : 55;
                    endAction(gap);
                }
            }
            case HALBERD_SWEEP -> {
                if (target != null && t < 10) faceTarget(target);
                if (t >= 6 && t < a.hitTicks[0] && t % 3 == 0) markArc(level, SWEEP_RADIUS, SWEEP_HALF_ANGLE);
                if (t == a.hitTicks[0]) hitArc(level, SWEEP_RADIUS, SWEEP_HALF_ANGLE, cfg().drownedKingSweepDamage.get(), 1.2);
                if (t >= a.length) {
                    sweepCooldown = p2 ? 60 : 80;
                    endAction(gap);
                }
            }
            case HOOK_PULL -> {
                if (target != null && t < 10) faceTarget(target);
                if (t >= 4 && t < a.hitTicks[0] && t % 3 == 0) markLine(level, position(), forward(), HOOK_LENGTH);
                if (t == a.hitTicks[0]) hookPull(level);
                if (t >= a.length) {
                    hookCooldown = p2 ? 70 : 90;
                    endAction(gap);
                }
            }
            case CALL_THE_TIDE -> {
                if (t == 40) playSound(ModSounds.DROWNED_KING_WAVE.get(), 3.0f, 0.8f);
                if (t == a.hitTicks[0]) {
                    setPhase(2);
                    flood(level);
                }
                if (t >= a.length) {
                    setPhase(2);
                    waveCooldown = 40;
                    bellCooldown = 80;
                    endAction(8);
                }
            }
            case WAVE_SLAM -> {
                if (target != null && t < 16) faceTarget(target);
                if (t >= 8 && t < a.hitTicks[0] && t % 3 == 0) markBand(level, WAVE_LENGTH, WAVE_HALF_WIDTH);
                if (t == a.hitTicks[0]) waveSlam(level);
                if (t >= a.length) {
                    waveCooldown = 120;
                    endAction(gap);
                }
            }
            case RING_THE_BELL -> {
                if (t == a.hitTicks[0]) raiseSailors(level);
                if (t >= a.length) {
                    bellCooldown = 360;
                    endAction(gap);
                }
            }
            default -> endAction(0);
        }
    }

    // ---- the tide ----

    /** The water level: one block of water at deck level, waist-deep on a player. */
    private int floodY() { return home == null ? getBlockY() : home.getY(); }

    /** Fills every empty space at deck level in the arena with water. Public for GameTests. */
    public int flood(ServerLevel level) {
        flooded = true;
        if (home == null || !cfg().drownedKingFloods.get()) return 0;
        int r = arenaRadius(), n = 0;
        BlockState water = Blocks.WATER.defaultBlockState();
        for (int dx = -r; dx <= r; dx++) {
            for (int dz = -r; dz <= r; dz++) {
                if (dx * dx + dz * dz > r * r) continue;
                BlockPos p = new BlockPos(home.getX() + dx, floodY(), home.getZ() + dz);
                if (level.getBlockState(p).isAir() && level.getBlockState(p.below()).isFaceSturdy(level, p.below(), net.minecraft.core.Direction.UP)) {
                    level.setBlock(p, water, 2);
                    n++;
                }
            }
        }
        level.sendParticles(ParticleTypes.SPLASH, getX(), getY() + 1, getZ(), 200, r / 3.0, 0.5, r / 3.0, 0.2);
        return n;
    }

    /** The tide goes out: every water source at deck level in the arena goes. Public for GameTests. */
    public void drain() {
        if (!flooded || home == null || !(level() instanceof ServerLevel level)) return;
        flooded = false;
        int r = arenaRadius() + 2;
        BlockState air = Blocks.AIR.defaultBlockState();
        for (int dx = -r; dx <= r; dx++) {
            for (int dz = -r; dz <= r; dz++) {
                BlockPos p = new BlockPos(home.getX() + dx, floodY(), home.getZ() + dz);
                if (level.getFluidState(p).is(Fluids.WATER) && level.getBlockState(p).is(Blocks.WATER)) level.setBlock(p, air, 2);
            }
        }
    }

    // ---- hook pull ----

    private void hookPull(ServerLevel level) {
        Vec3 fwd = forward();
        Vec3 side = new Vec3(-fwd.z, 0, fwd.x);
        for (LivingEntity e : victims(getBoundingBox().inflate(HOOK_LENGTH, 2, HOOK_LENGTH))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            double along = to.dot(fwd);
            if (along < 0 || along > HOOK_LENGTH + e.getBbWidth() / 2 || Math.abs(to.dot(side)) > HOOK_HALF_WIDTH + e.getBbWidth() / 2) continue;
            if (e.hurt(damageSources().mobAttack(this), cfg().drownedKingHookDamage.get().floatValue())) {
                Vec3 pull = fwd.scale(-Math.min(1.4, along * 0.25));
                e.setDeltaMovement(pull.x, 0.25, pull.z);
                e.hurtMarked = true;
            }
        }
    }

    // ---- wave slam (phase 2) ----

    /** A wave rolls out in front of him: everyone in the band is hit, thrown back and loses breath. Public for GameTests. */
    public int waveSlam(ServerLevel level) {
        Vec3 fwd = forward();
        Vec3 side = new Vec3(-fwd.z, 0, fwd.x);
        float dmg = cfg().drownedKingWaveDamage.get().floatValue();
        int hits = 0;
        for (LivingEntity e : victims(getBoundingBox().inflate(WAVE_LENGTH, 3, WAVE_LENGTH))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            double along = to.dot(fwd);
            if (along < 0 || along > WAVE_LENGTH || Math.abs(to.dot(side)) > WAVE_HALF_WIDTH + e.getBbWidth() / 2) continue;
            if (e.hurt(damageSources().mobAttack(this), dmg)) {
                hits++;
                e.knockback(1.6, -fwd.x, -fwd.z);
                e.setAirSupply(Math.max(-19, e.getAirSupply() - 60));
            }
        }
        for (double d = 1.5; d <= WAVE_LENGTH; d += 1.0) {
            Vec3 at = position().add(fwd.scale(d));
            level.sendParticles(ParticleTypes.SPLASH, at.x, getY() + 0.8, at.z, 20, side.x * WAVE_HALF_WIDTH / 2 + 0.2, 0.4, side.z * WAVE_HALF_WIDTH / 2 + 0.2, 0.2);
        }
        return hits;
    }

    // ---- ring the bell (phase 2) ----

    private void raiseSailors(ServerLevel level) {
        int maxSailors = Math.min(cfg().drownedKingMaxSailors.get(), 2 + partySize);
        int toSpawn = Math.max(0, Math.min(1 + partySize, maxSailors - livingSailors()));
        sailors.removeIf(id -> !sailorAlive(id));
        List<Player> players = playersInArena();
        for (int i = 0; i < toSpawn && !players.isEmpty(); i++) {
            Player near = players.get(i % players.size());
            Drowned d = EntityType.DROWNED.create(level);
            if (d == null) return;
            Vec3 at = null;
            for (int tries = 0; tries < 8 && at == null; tries++) {
                double ang = random.nextDouble() * Math.PI * 2;
                double r = 2.5 + random.nextDouble() * 2.5;
                int x = Mth.floor(near.getX() + Math.cos(ang) * r);
                int z = Mth.floor(near.getZ() + Math.sin(ang) * r);
                int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
                if (Math.abs(y - near.getY()) > 3) y = near.getBlockY();
                Vec3 c = new Vec3(x + 0.5, y, z + 0.5);
                d.moveTo(c.x, c.y, c.z, random.nextFloat() * 360, 0);
                if (level.noCollision(d) && inArena(d)) at = c;
            }
            if (at == null) continue;
            d.finalizeSpawn(level, level.getCurrentDifficultyAt(BlockPos.containing(at)), MobSpawnType.MOB_SUMMONED, null, null);
            d.setItemSlot(net.minecraft.world.entity.EquipmentSlot.MAINHAND, ItemStack.EMPTY);
            d.setPersistenceRequired();
            level.addFreshEntity(d);
            d.setTarget(near);
            level.sendParticles(ParticleTypes.BUBBLE_COLUMN_UP, at.x, at.y + 0.5, at.z, 20, 0.3, 0.6, 0.3, 0.05);
            sailors.add(d.getUUID());
        }
    }

    private boolean sailorAlive(UUID id) {
        return level() instanceof ServerLevel sl && sl.getEntity(id) instanceof Drowned d && d.isAlive();
    }

    private void clearSailors() {
        if (level() instanceof ServerLevel sl) {
            for (UUID id : sailors) if (sl.getEntity(id) instanceof Drowned d) d.discard();
        }
        sailors.clear();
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

    /** The hammer lands: a circle where its head hits. Public for GameTests. */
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
        groundCrackAt(level, at, radius);
        level.sendParticles(ParticleTypes.EXPLOSION, at.x, at.y + 0.3, at.z, 1, 0, 0, 0, 0);
        return hits;
    }

    /** The hammer sweeps a wide pie slice in front of him. Public for GameTests. */
    public int hitArc(ServerLevel level, double radius, double halfAngleDeg, double damage, double knockback) {
        Vec3 fwd = forward();
        double cos = Math.cos(Math.toRadians(halfAngleDeg));
        int hits = 0;
        for (LivingEntity e : victims(getBoundingBox().inflate(radius, 2, radius))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            if (to.length() - e.getBbWidth() / 2 - getBbWidth() / 2 > radius) continue;
            if (to.lengthSqr() > 0.01 && to.normalize().dot(fwd) < cos) continue;
            if (e.hurt(damageSources().mobAttack(this), (float) damage)) {
                hits++;
                if (knockback > 0) e.knockback(knockback, -to.normalize().x, -to.normalize().z);
            }
        }
        return hits;
    }

    // ---- telegraphs and effects ----

    private static final DustParticleOptions MARKER = new DustParticleOptions(new Vector3f(0.4f, 0.85f, 0.8f), 1.6f);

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
        for (double d = 1.5; d <= length; d += 1.0) {
            for (double s : new double[]{-halfWidth, halfWidth}) {
                Vec3 at = position().add(fwd.scale(d)).add(side.scale(s));
                level.sendParticles(MARKER, at.x, getY() + 0.15, at.z, 1, 0.02, 0, 0.02, 0);
            }
        }
    }

    private void markLine(ServerLevel level, Vec3 from, Vec3 dir, double length) {
        for (double d = 1.0; d <= length; d += 0.75) {
            Vec3 at = from.add(dir.scale(d));
            level.sendParticles(MARKER, at.x, at.y + 0.15, at.z, 1, 0.05, 0, 0.05, 0);
        }
    }

    private void groundCrackAt(ServerLevel level, Vec3 at, double radius) {
        BlockState ground = level.getBlockState(BlockPos.containing(at.x, at.y - 0.5, at.z));
        if (!ground.isAir()) {
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, ground), at.x, at.y + 0.1, at.z, 40, radius / 2, 0.1, radius / 2, 0.2);
        }
    }

    // ---- set pieces ----

    private void showTitle() {
        for (Player p : playersInArena()) {
            if (p instanceof ServerPlayer sp) {
                sp.connection.send(new ClientboundSetTitlesAnimationPacket(10, 50, 20));
                sp.connection.send(new ClientboundSetTitleTextPacket(Component.translatable("entity.crownfall.drowned_king").withStyle(ChatFormatting.AQUA)));
                sp.connection.send(new ClientboundSetSubtitleTextPacket(Component.translatable("boss.crownfall.drowned_king.subtitle").withStyle(ChatFormatting.GRAY)));
            }
        }
    }

    /** One line that teaches the lesson the first time: the tide will come, learn to move in it. */
    private void showHint() {
        Component hint = Component.translatable("boss.crownfall.drowned_king.hint").withStyle(ChatFormatting.GOLD);
        for (Player p : playersInArena()) p.displayClientMessage(hint, true);
    }

    // ================================================================ death scene and loot

    @Override
    public void die(DamageSource source) {
        deathSource = source;
        stopTriggeredAnimation("action", null);
        setAction(DrownedKingAction.NONE);
        super.die(source);
        bossEvent.setProgress(0);
        clearSailors();
        if (source.getEntity() instanceof Player p) participants.add(p.getUUID());
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        setDeltaMovement(0, getDeltaMovement().y, 0);
        if (level().isClientSide) return;
        ServerLevel level = (ServerLevel) level();
        if (deathTime == DRAIN_TICK) drain();
        if (deathTime == LAST_WORDS_TICK) say("boss.crownfall.drowned_king.last_words");
        if (deathTime >= DEATH_TICKS && !isRemoved()) {
            level.sendParticles(ParticleTypes.BUBBLE_POP, getX(), getY() + 2, getZ(), 120, 1.0, 1.6, 1.0, 0.05);
            level.sendParticles(ParticleTypes.SPLASH, getX(), getY() + 1, getZ(), 80, 1.0, 0.6, 1.0, 0.1);
            givePersonalLoot();
            bossEvent.removeAllPlayers();
            remove(RemovalReason.KILLED);
        }
    }

    private void say(String key) {
        Component line = Component.translatable(key).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC);
        for (Player p : level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(32))) p.displayClientMessage(line, true);
    }

    /** Every player who fought gets their own roll: the Shard of Water, his Keepsake and the rest. */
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
        super.remove(reason);
        bossEvent.removeAllPlayers();
        if (reason.shouldDestroy()) {
            drain();
            clearSailors();
        }
    }

    @Override protected SoundEvent getAmbientSound() { return null; } // the idle animation bubbles
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.DROWNED_HURT_WATER; }
    @Override protected SoundEvent getDeathSound() { return null; } // the death animation sighs
    @Override protected float getSoundVolume() { return 1.4f; }
    @Override public float getVoicePitch() { return 0.6f; }

    // ================================================================ GeckoLib

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "base", 6, state -> {
            if (isDeadOrDying()) return state.setAndContinue(DEATH);
            if (isTide()) return state.setAndContinue(state.isMoving() ? SWIM : IDLE_TIDE);
            return state.setAndContinue(state.isMoving() ? WALK : IDLE);
        }).setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
        AnimationController<DrownedKingEntity> action = new AnimationController<>(this, "action", 4, state -> PlayState.STOP);
        for (DrownedKingAction a : DrownedKingAction.values()) {
            if (a.anim != null) action.triggerableAnim(a.anim, RawAnimation.begin().thenPlay("animation.drowned_king." + a.anim));
        }
        action.setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound);
        controllers.add(action);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
