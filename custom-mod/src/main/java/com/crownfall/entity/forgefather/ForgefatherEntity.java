package com.crownfall.entity.forgefather;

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
import net.minecraft.world.level.block.state.BlockState;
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
 * The Forgefather, T4 story boss and second of the Pentarchy (docs/art/specs/forgefather.md). Brannoc
 * Deepforge, who forged the Crown of Dawn, welded into his own war-golem in the Great Forge. His fight
 * teaches reading the arena: every hammer slam sends lava running out along the floor in lines that
 * burn for a few seconds, so the player has to keep moving to cool stone.
 *
 * <p>Phase 1 (100 % to 50 %) he is forging: the hammer slam, the anvil punch and a wide sweep. At 50 %
 * he overheats (he can't be hurt while he does): the chest plates and vents open, he walks faster, the
 * slams send out more lava, the ground near him scorches, and he adds the forge quake (three slams,
 * stepping forward) and the bellows vent (he turns his back and blasts fire; hit his back while it's open
 * for extra damage).
 *
 * <p>Arena rules match the Thornmother: leash to his home point, no damage from outside the arena,
 * party health scaling, wipe reset, and loot rolled per player: everyone who fought gets the Shard of
 * Fire (the T4 gate) and his Keepsake, the unfinished ring.
 */
public class ForgefatherEntity extends Monster implements GeoEntity, com.crownfall.entity.common.FuryBoss {
    private static final EntityDataAccessor<Integer> DATA_PHASE = SynchedEntityData.defineId(ForgefatherEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_ACTION = SynchedEntityData.defineId(ForgefatherEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_ENGAGED = SynchedEntityData.defineId(ForgefatherEntity.class, EntityDataSerializers.BOOLEAN);

    public static final int DEATH_TICKS = 180;        // death animation: 9.0 s
    public static final int OVERHEAT_FADE_TICK = 40;  // the glow fades over 0.0–4.0 s
    public static final int GLOW_OFF_TICK = 80;
    public static final int GRILLE_TICK = 104;        // 5.2 s: the grille swings open
    public static final int HAND_TICK = 120;          // 6.0 s: Brannoc's hand reaches out with the ring
    public static final int LAST_WORDS_TICK = 144;    // 7.2 s: his eyes open, the last line
    public static final ResourceLocation PERSONAL_LOOT = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bosses/forgefather");

    private static final double PHASE1_SPEED = 0.2, PHASE2_SPEED = 0.27;
    private static final double SLAM_REACH = 3.6, SLAM_RADIUS = 2.8;
    private static final double PUNCH_LENGTH = 5.0, PUNCH_HALF_WIDTH = 1.3;
    private static final double SWEEP_RADIUS = 6.0, SWEEP_HALF_ANGLE = 100;
    private static final double QUAKE_RADIUS = 2.6;
    private static final double VENT_RADIUS = 9.0, VENT_HALF_ANGLE = 32;
    private static final double LINE_HALF_WIDTH = 0.8;
    private static final double AURA_RADIUS = 3.5;

    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.forgefather.idle");
    private static final RawAnimation IDLE_OVERHEAT = RawAnimation.begin().thenLoop("animation.forgefather.idle_overheat");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("animation.forgefather.walk");
    private static final RawAnimation DEATH = RawAnimation.begin().thenPlayAndHold("animation.forgefather.death");

    /** A line of lava out of a channel: burns whoever stands on it until it cools. */
    public record EmberLine(Vec3 from, Vec3 dir, double length, int endsAt) {
        boolean covers(Vec3 at, double extra) {
            Vec3 to = new Vec3(at.x - from.x, 0, at.z - from.z);
            double along = to.dot(dir);
            if (along < -0.5 || along > length + 0.5) return false;
            Vec3 side = new Vec3(-dir.z, 0, dir.x);
            return Math.abs(to.dot(side)) <= LINE_HALF_WIDTH + extra;
        }
    }

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bossEvent = new ServerBossEvent(
            Component.translatable("entity.crownfall.forgefather"), BossEvent.BossBarColor.RED, BossEvent.BossBarOverlay.NOTCHED_10);

    // ---- server-side fight state ----
    @Nullable private BlockPos home;
    private boolean initialized;
    private boolean introDone;
    private int actionTick;
    private int idleGap;
    private int noPlayerTicks;
    private int partySize = 1;
    private int slamCooldown;
    private int punchCooldown;
    private int sweepCooldown;
    private int quakeCooldown;
    private int ventCooldown;
    private Vec3 ventDir = Vec3.ZERO;
    private final List<EmberLine> emberLines = new ArrayList<>();
    private final Set<UUID> participants = new HashSet<>();
    @Nullable private DamageSource deathSource;
    private int wipeTicksOverride = -1;

    public ForgefatherEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 800;
        setPersistenceRequired();
        setMaxUpStep(1.0f);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 2000.0)
                .add(Attributes.ARMOR, 12.0)
                .add(Attributes.ARMOR_TOUGHNESS, 6.0)
                .add(Attributes.ATTACK_DAMAGE, 16.0)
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
        goalSelector.addGoal(0, new FloatGoal(this));
        // Movement, targeting and attacks are driven by customServerAiStep so they follow the arena rules.
    }

    // ================================================================ accessors (also used by GameTests and the renderer)

    public int getPhase() { return entityData.get(DATA_PHASE); }
    public boolean isOverheated() { return getPhase() == 2; }
    public ForgefatherAction getAction() { return ForgefatherAction.byOrdinal(entityData.get(DATA_ACTION)); }
    public boolean isEngaged() { return entityData.get(DATA_ENGAGED); }
    public int getPartySize() { return partySize; }
    @Nullable public BlockPos getHome() { return home; }
    public void setHome(BlockPos pos) { this.home = pos.immutable(); }
    public void setWipeTicksOverride(int ticks) { this.wipeTicksOverride = ticks; }
    public List<EmberLine> emberLines() { return List.copyOf(emberLines); }

    /** Death scene bone toggles (forgefather.md §7, death): Brannoc's hand and the ring appear at 6.0 s. */
    public boolean showsBrannocHand() { return isDeadOrDying() && deathTime >= HAND_TICK; }

    /** Which glow texture to draw: phase 1, overheated, or none once he has cooled. */
    @Nullable
    /** At 7.2 s into the death scene Brannoc opens his eyes (art/handoff-notes/forgefather_notes.md). */
    public String textureName() { return isDeadOrDying() && deathTime >= LAST_WORDS_TICK ? "forgefather_eyes_open" : "forgefather"; }

    public String glowTexture() {
        if (isDeadOrDying()) {
            if (deathTime < OVERHEAT_FADE_TICK) return "forgefather_overheat_glow";
            return deathTime < GLOW_OFF_TICK ? "forgefather_glow" : null;
        }
        // The phase flips to 2 when the plates burst open (2.0 s into the transition), so the glow swaps then.
        return isOverheated() ? "forgefather_overheat_glow" : "forgefather_glow";
    }

    /** Starts the fight without the intro (GameTests, or a server admin). */
    public void forceEngage() {
        ensureInitialized();
        entityData.set(DATA_ENGAGED, true);
        introDone = true;
    }

    /** GameTest hook: start an action now. */
    public void testStartAction(ForgefatherAction action) {
        ensureInitialized();
        startAction(action);
    }

    /** GameTest hook: lay a line of lava from a point. */
    public void testAddEmberLine(Vec3 from, Vec3 dir, double length, int ticks) {
        emberLines.add(new EmberLine(from, dir.normalize(), length, tickCount + ticks));
    }

    private static CrownfallConfig.Common cfg() { return CrownfallConfig.COMMON; }
    private int arenaRadius() { return cfg().forgefatherArenaRadius.get(); }

    private int wipeTicks() {
        return wipeTicksOverride > 0 ? wipeTicksOverride : cfg().forgefatherWipeResetSeconds.get() * 20;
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
        getAttribute(Attributes.ARMOR).setBaseValue(cfg().forgefatherArmor.get());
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
        tag.putInt("PartySize", partySize);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Home")) home = NbtUtils.readBlockPos(tag.getCompound("Home"));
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

    /** True while the bellows vent has his back open (1.40–2.30 s) and the hit comes from behind. Public for GameTests. */
    public boolean backIsOpenTo(Vec3 from) {
        if (getAction() != ForgefatherAction.BELLOWS_VENT || actionTick < 28 || actionTick > 46) return false;
        Vec3 to = new Vec3(from.x - getX(), 0, from.z - getZ());
        // He turns his back toward the player he blasts: the vents face ventDir.
        return to.lengthSqr() < 1.0E-4 || to.normalize().dot(ventDir) > 0.2;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (level().isClientSide) return super.hurt(source, amount);
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return super.hurt(source, amount);
        if (getAction().invulnerable()) return false;
        if (source.is(DamageTypeTags.IS_FALL) || source.is(DamageTypeTags.IS_FIRE) || source.is(DamageTypes.IN_WALL) || source.is(DamageTypes.DROWN)
                || source.is(DamageTypes.CRAMMING) || source.is(DamageTypes.CACTUS) || source.is(DamageTypes.HOT_FLOOR)) {
            return false;
        }
        Entity attacker = source.getEntity();
        if (attacker instanceof Player p) {
            if (!inArena(p)) return false;                                         // no damage from outside the arena
            if (source.isIndirect() && p.distanceTo(this) > 24) return false;       // no sniping from the far edge
            participants.add(p.getUUID());
            if (!isEngaged()) engage();
        }
        Vec3 from = source.getSourcePosition();
        if (from != null && backIsOpenTo(from)) amount *= cfg().forgefatherBackMultiplier.get().floatValue();
        boolean hurt = super.hurt(source, amount);
        if (hurt && getPhase() == 1 && getHealth() > 0 && getHealth() <= getMaxHealth() * 0.5f) {
            startAction(ForgefatherAction.PHASE_TRANSITION);
        }
        return hurt;
    }

    // ================================================================ the fight

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide && !isDeadOrDying() && tickCount % 4 == 0) {
            // The chimney on his back puffs smoke; overheated, the vents spit sparks.
            Vec3 back = forward().scale(-0.45);
            level().addParticle(ParticleTypes.LARGE_SMOKE, getX() + back.x, getY() + 4.5, getZ() + back.z, 0, 0.08, 0);
            if (isOverheated()) {
                level().addParticle(ParticleTypes.FLAME, getX() + back.x * 1.4 + (random.nextDouble() - 0.5), getY() + 2.4,
                        getZ() + back.z * 1.4 + (random.nextDouble() - 0.5), 0, 0.03, 0);
            }
        }
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        ensureInitialized();
        if (!MobLevels.has(this)) MobLevels.setFixed(this, cfg().forgefatherLevel.get());
        ServerLevel level = (ServerLevel) level();

        if (home != null) {
            double d2 = distanceToSqr(Vec3.atBottomCenterOf(home));
            if (d2 > Math.pow(arenaRadius() + 6, 2) || isInWall()) teleportHome();
        }

        List<Player> players = playersInArena();
        updateBossBar(players);
        tickCooldowns();
        tickEmberLines(level);

        if (!isEngaged()) {
            if (!players.isEmpty()) engage();
            else if (getAction() == ForgefatherAction.NONE && home != null && distanceToSqr(Vec3.atBottomCenterOf(home)) > 4) {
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
            if (isOverheated() && tickCount % 20 == 0) heatAura(level);
        }

        if (getAction() != ForgefatherAction.NONE) {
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
            startAction(ForgefatherAction.INTRO);
        }
    }

    private void setPartySize(int players) {
        partySize = players;
        double ratio = getMaxHealth() > 0 ? getHealth() / getMaxHealth() : 1;
        double max = cfg().forgefatherBaseHealth.get() * ScalingFormula.partyMultiplier(cfg().forgefatherPartyPerPlayer.get(), players);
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
        setAction(ForgefatherAction.NONE);
        setTarget(null);
        emberLines.clear();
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
        if (slamCooldown > 0) slamCooldown--;
        if (punchCooldown > 0) punchCooldown--;
        if (sweepCooldown > 0) sweepCooldown--;
        if (quakeCooldown > 0) quakeCooldown--;
        if (ventCooldown > 0) ventCooldown--;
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
        boolean p2 = isOverheated();

        if (p2 && ventCooldown <= 0 && dist > 2 && dist < VENT_RADIUS - 1.5) {
            startAction(ForgefatherAction.BELLOWS_VENT);
        } else if (p2 && quakeCooldown <= 0 && dist < 7) {
            startAction(ForgefatherAction.FORGE_QUAKE);
        } else if (sweepCooldown <= 0 && dist < SWEEP_RADIUS - 1 && playersNear(SWEEP_RADIUS) > 1) {
            startAction(ForgefatherAction.HAMMER_SWEEP);
        } else if (punchCooldown <= 0 && dist < PUNCH_LENGTH - 1.5 && random.nextFloat() < 0.5f) {
            startAction(ForgefatherAction.ANVIL_PUNCH);
        } else if (slamCooldown <= 0 && dist < SLAM_REACH + SLAM_RADIUS - 0.5) {
            startAction(ForgefatherAction.HAMMER_SLAM);
        } else if (sweepCooldown <= 0 && dist < SWEEP_RADIUS - 1) {
            startAction(ForgefatherAction.HAMMER_SWEEP);
        } else if (dist > 2.5) {
            getNavigation().moveTo(target, 1.0);
        } else if (punchCooldown <= 0) {
            startAction(ForgefatherAction.ANVIL_PUNCH);
        }
    }

    private int playersNear(double radius) {
        int n = 0;
        for (Player p : playersInArena()) if (p.distanceTo(this) - getBbWidth() / 2 < radius) n++;
        return n;
    }

    private void setAction(ForgefatherAction action) {
        entityData.set(DATA_ACTION, action.ordinal());
        actionTick = 0;
    }

    private void startAction(ForgefatherAction action) {
        if (getAction() != ForgefatherAction.NONE) stopTriggeredAnimation("action", null);
        setAction(action);
        getNavigation().stop();
        if (action.anim != null) triggerAnim("action", action.anim);
    }

    private void endAction(int gap) {
        setAction(ForgefatherAction.NONE);
        idleGap = gap;
    }

    private void tickAction(ServerLevel level) {
        ForgefatherAction a = getAction();
        int t = ++actionTick;
        LivingEntity target = getTarget();
        boolean p2 = isOverheated();
        int gap = p2 ? 8 : 14;

        switch (a) {
            case INTRO -> {
                if (target != null) faceTarget(target);
                if (t == 2) {
                    playSound(ModSounds.FORGEFATHER_ROAR.get(), 3.0f, 0.9f);
                    showTitle();
                }
                if (t >= a.length) {
                    showHint();
                    endAction(10);
                }
            }
            case HAMMER_SLAM -> {
                if (target != null && t < 14) faceTarget(target);
                Vec3 impact = position().add(forward().scale(SLAM_REACH));
                if (t >= 6 && t < a.hitTicks[0] && t % 3 == 0) {
                    markCircle(level, impact, SLAM_RADIUS);
                    for (double ang : slamFan()) markLine(level, impact, rotate(forward(), ang), slamLineLength());
                }
                if (t == a.hitTicks[0]) {
                    hitCircle(level, impact, SLAM_RADIUS, cfg().forgefatherSlamDamage.get(), 1.0);
                    for (double ang : slamFan()) addEmberLine(impact, rotate(forward(), ang), slamLineLength(), p2 ? 80 : 60);
                }
                if (t >= a.length) {
                    slamCooldown = p2 ? 50 : 70;
                    endAction(gap);
                }
            }
            case ANVIL_PUNCH -> {
                if (target != null && t < 10) faceTarget(target);
                if (t >= 4 && t < a.hitTicks[0] && t % 3 == 0) markLine(level, position(), forward(), PUNCH_LENGTH);
                if (t == a.hitTicks[0]) hitLine(level, PUNCH_LENGTH, PUNCH_HALF_WIDTH, cfg().forgefatherPunchDamage.get(), 2.0);
                if (t >= a.length) {
                    punchCooldown = p2 ? 30 : 45;
                    endAction(gap);
                }
            }
            case HAMMER_SWEEP -> {
                if (target != null && t < 10) faceTarget(target);
                if (t >= 6 && t < a.hitTicks[0] && t % 3 == 0) markArc(level, SWEEP_RADIUS, SWEEP_HALF_ANGLE);
                if (t == a.hitTicks[0]) hitArc(level, SWEEP_RADIUS, SWEEP_HALF_ANGLE, cfg().forgefatherSweepDamage.get(), 1.4);
                if (t >= a.length) {
                    sweepCooldown = p2 ? 60 : 80;
                    endAction(gap);
                }
            }
            case PHASE_TRANSITION -> {
                if (t == 16) level.sendParticles(ParticleTypes.CLOUD, getX(), getY() + 2.5, getZ(), 30, 1.0, 1.0, 1.0, 0.05);
                if (t == 40) {
                    // The plates burst open: a wave of heat throws everyone back.
                    setPhase(2);
                    for (LivingEntity e : victims(getBoundingBox().inflate(6, 2, 6))) {
                        Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
                        Vec3 push = to.lengthSqr() > 1.0E-4 ? to.normalize() : forward();
                        e.knockback(1.6, -push.x, -push.z);
                        e.setSecondsOnFire(3);
                    }
                    level.sendParticles(ParticleTypes.FLAME, getX(), getY() + 2.5, getZ(), 120, 2.0, 1.2, 2.0, 0.15);
                    level.sendParticles(ParticleTypes.LAVA, getX(), getY() + 2.5, getZ(), 30, 1.5, 1.0, 1.5, 0.0);
                }
                if (t >= a.length) {
                    setPhase(2);
                    quakeCooldown = 30;
                    ventCooldown = 80;
                    endAction(8);
                }
            }
            case FORGE_QUAKE -> {
                int[] hits = a.hitTicks;
                if (target != null && t < hits[2] - 6) faceTarget(target);
                for (int hit : hits) {
                    // Each slam a step further: he lurches forward just before it lands.
                    if (t == hit - 6) setDeltaMovement(forward().scale(0.45).add(0, getDeltaMovement().y, 0));
                    if (t >= hit - 12 && t < hit && t % 3 == 0) markCircle(level, position().add(forward().scale(SLAM_REACH)), QUAKE_RADIUS);
                    if (t == hit) {
                        Vec3 impact = position().add(forward().scale(SLAM_REACH));
                        hitCircle(level, impact, QUAKE_RADIUS, cfg().forgefatherQuakeDamage.get(), 0.6);
                        addEmberLine(impact, forward(), 6.0, 60);
                    }
                }
                if (t >= a.length) {
                    quakeCooldown = 140;
                    endAction(gap);
                }
            }
            case BELLOWS_VENT -> {
                if (t == 12 && target != null) {
                    // He turns his back to the player and the vents lock on where they stand.
                    Vec3 to = new Vec3(target.getX() - getX(), 0, target.getZ() - getZ());
                    ventDir = to.lengthSqr() > 1.0E-4 ? to.normalize() : forward();
                }
                if (t >= 12 && t < a.hitTicks[0] && t % 3 == 0) markCone(level, ventDir, VENT_RADIUS, VENT_HALF_ANGLE);
                if (t == a.hitTicks[0]) ventBlast(level);
                if (t >= a.length) {
                    ventCooldown = 160;
                    endAction(gap);
                }
            }
            default -> endAction(0);
        }
    }

    private double[] slamFan() {
        return isOverheated() ? new double[]{-60, -30, 0, 30, 60} : new double[]{-35, 0, 35};
    }

    private double slamLineLength() {
        return isOverheated() ? 11.0 : 9.0;
    }

    // ---- lava lines ----

    private void addEmberLine(Vec3 from, Vec3 dir, double length, int ticks) {
        emberLines.add(new EmberLine(from, dir.normalize(), length, tickCount + ticks));
        if (level() instanceof ServerLevel sl) {
            sl.playSound(null, from.x, from.y, from.z, SoundEvents.LAVA_POP, SoundSource.HOSTILE, 1.5f, 0.8f);
        }
    }

    private void tickEmberLines(ServerLevel level) {
        emberLines.removeIf(l -> tickCount >= l.endsAt());
        if (emberLines.isEmpty()) return;
        if (tickCount % 4 == 0) {
            for (EmberLine l : emberLines) {
                for (double d = 0; d <= l.length(); d += 1.0) {
                    Vec3 at = l.from().add(l.dir().scale(d));
                    level.sendParticles(ParticleTypes.FLAME, at.x, at.y + 0.1, at.z, 2, 0.35, 0.02, 0.35, 0.01);
                    if (random.nextInt(4) == 0) level.sendParticles(ParticleTypes.LAVA, at.x, at.y + 0.1, at.z, 1, 0.3, 0, 0.3, 0);
                }
            }
        }
        if (tickCount % 10 == 0) {
            float dmg = cfg().forgefatherEmberLineDamage.get().floatValue();
            double reach = arenaRadius() + 12;
            for (LivingEntity e : victims(getBoundingBox().inflate(reach, 4, reach))) {
                for (EmberLine l : emberLines) {
                    if (Math.abs(e.getY() - l.from().y) > 1.5 || !l.covers(e.position(), e.getBbWidth() / 2)) continue;
                    if (e.hurt(damageSources().hotFloor(), dmg)) e.setSecondsOnFire(3);
                    break;
                }
            }
        }
    }

    /** Overheated, the ground right around him scorches: don't hug him for long. */
    private void heatAura(ServerLevel level) {
        float dmg = cfg().forgefatherHeatAuraDamage.get().floatValue();
        if (dmg <= 0) return;
        for (LivingEntity e : victims(getBoundingBox().inflate(AURA_RADIUS, 1, AURA_RADIUS))) {
            e.hurt(damageSources().hotFloor(), dmg);
        }
    }

    // ---- bellows vent (phase 2) ----

    private void ventBlast(ServerLevel level) {
        float dmg = cfg().forgefatherVentDamage.get().floatValue();
        double cos = Math.cos(Math.toRadians(VENT_HALF_ANGLE));
        for (LivingEntity e : victims(getBoundingBox().inflate(VENT_RADIUS, 3, VENT_RADIUS))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            if (to.length() - e.getBbWidth() / 2 - getBbWidth() / 2 > VENT_RADIUS) continue;
            if (to.lengthSqr() > 0.01 && to.normalize().dot(ventDir) < cos) continue;
            if (e.hurt(damageSources().mobAttack(this), dmg)) {
                e.setSecondsOnFire(5);
                e.knockback(1.0, -ventDir.x, -ventDir.z);
            }
        }
        for (double d = 1.5; d <= VENT_RADIUS; d += 1.0) {
            Vec3 at = position().add(ventDir.scale(d));
            level.sendParticles(ParticleTypes.FLAME, at.x, getY() + 2.0, at.z, 10, d * 0.15, 0.4, d * 0.15, 0.05);
        }
        level.sendParticles(ParticleTypes.LARGE_SMOKE, getX(), getY() + 4.5, getZ(), 20, 0.4, 0.4, 0.4, 0.05);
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

    /** The anvil punch: a strip straight out in front of him. */
    private void hitLine(ServerLevel level, double length, double halfWidth, double damage, double knockback) {
        Vec3 fwd = forward();
        Vec3 side = new Vec3(-fwd.z, 0, fwd.x);
        for (LivingEntity e : victims(getBoundingBox().inflate(length, 2, length))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            double along = to.dot(fwd);
            double across = Math.abs(to.dot(side));
            if (along < 0 || along > length + e.getBbWidth() / 2 || across > halfWidth + e.getBbWidth() / 2) continue;
            if (e.hurt(damageSources().mobAttack(this), (float) damage)) e.knockback(knockback, -fwd.x, -fwd.z);
        }
    }

    // ---- telegraphs and effects ----

    private static final DustParticleOptions MARKER = new DustParticleOptions(new Vector3f(1.0f, 0.45f, 0.05f), 1.6f);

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

    private void markCone(ServerLevel level, Vec3 dir, double radius, double halfAngleDeg) {
        for (double d = 2; d <= radius; d += 1.0) {
            for (double ang : new double[]{-halfAngleDeg, halfAngleDeg}) {
                Vec3 at = position().add(rotate(dir, ang).scale(d));
                level.sendParticles(MARKER, at.x, getY() + 0.15, at.z, 1, 0.02, 0, 0.02, 0);
            }
        }
        level.sendParticles(ParticleTypes.SMOKE, getX(), getY() + 2.4, getZ(), 6, 0.6, 0.6, 0.6, 0.02);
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
                sp.connection.send(new ClientboundSetTitleTextPacket(Component.translatable("entity.crownfall.forgefather").withStyle(ChatFormatting.GOLD)));
                sp.connection.send(new ClientboundSetSubtitleTextPacket(Component.translatable("boss.crownfall.forgefather.subtitle").withStyle(ChatFormatting.GRAY)));
            }
        }
    }

    /** One line that teaches the lesson the first time: read the floor, keep to cool stone. */
    private void showHint() {
        Component hint = Component.translatable("boss.crownfall.forgefather.hint").withStyle(ChatFormatting.GOLD);
        for (Player p : playersInArena()) p.displayClientMessage(hint, true);
    }

    // ================================================================ death scene and loot

    @Override
    public void die(DamageSource source) {
        deathSource = source;
        stopTriggeredAnimation("action", null);
        setAction(ForgefatherAction.NONE);
        super.die(source);
        bossEvent.setProgress(0);
        emberLines.clear();
        if (source.getEntity() instanceof Player p) participants.add(p.getUUID());
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        setDeltaMovement(0, getDeltaMovement().y, 0);
        if (level().isClientSide) return;
        ServerLevel level = (ServerLevel) level();
        if (deathTime % 10 == 0 && deathTime < GLOW_OFF_TICK) {
            level.sendParticles(ParticleTypes.CLOUD, getX(), getY() + 2.5, getZ(), 6, 1.0, 1.0, 1.0, 0.02); // steam as he cools
        }
        if (deathTime == GRILLE_TICK) playSound(SoundEvents.IRON_DOOR_OPEN, 1.0f, 0.7f);
        if (deathTime == LAST_WORDS_TICK) say("boss.crownfall.forgefather.last_words");
        if (deathTime >= DEATH_TICKS && !isRemoved()) {
            level.sendParticles(ParticleTypes.LARGE_SMOKE, getX(), getY() + 2, getZ(), 80, 1.2, 1.6, 1.2, 0.03);
            level.sendParticles(ParticleTypes.SMALL_FLAME, getX(), getY() + 2, getZ(), 40, 0.6, 0.6, 0.6, 0.01);
            givePersonalLoot();
            bossEvent.removeAllPlayers();
            remove(RemovalReason.KILLED);
        }
    }

    private void say(String key) {
        Component line = Component.translatable(key).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC);
        for (Player p : level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(32))) p.displayClientMessage(line, true);
    }

    /** Every player who fought gets their own roll: the Shard of Fire, his Keepsake and the rest. */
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
    }

    @Override protected SoundEvent getAmbientSound() { return null; } // the idle animation works the bellows
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.ANVIL_LAND; }
    @Override protected SoundEvent getDeathSound() { return null; } // the death animation cools
    @Override protected float getSoundVolume() { return 1.4f; }
    @Override public float getVoicePitch() { return 0.6f; }

    // ================================================================ GeckoLib

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "base", 6, state -> {
            if (isDeadOrDying()) return state.setAndContinue(DEATH);
            if (state.isMoving()) return state.setAndContinue(WALK);
            return state.setAndContinue(isOverheated() ? IDLE_OVERHEAT : IDLE);
        }).setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
        AnimationController<ForgefatherEntity> action = new AnimationController<>(this, "action", 4, state -> PlayState.STOP);
        for (ForgefatherAction a : ForgefatherAction.values()) {
            if (a.anim != null) action.triggerableAnim(a.anim, RawAnimation.begin().thenPlay("animation.forgefather." + a.anim));
        }
        action.setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound);
        controllers.add(action);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
