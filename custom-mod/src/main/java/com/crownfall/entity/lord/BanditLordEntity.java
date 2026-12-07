package com.crownfall.entity.lord;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import com.crownfall.entity.CrownfallAnimations;
import com.crownfall.entity.bandit.BanditEntity;
import com.crownfall.entity.bandit.BanditVariant;
import com.crownfall.registry.ModEntities;
import com.crownfall.scaling.MobLevels;
import com.crownfall.scaling.ScalingFormula;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.core.registries.Registries;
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
import net.minecraft.tags.TagKey;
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
import net.minecraft.world.level.block.Block;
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
 * The Bandit Lord, T1 story boss (bandit-lord.md, spec §6.4). Teaches dodging: every attack has a
 * long wind-up, a red ground marker and a punish window.
 *
 * <p>Phase 1 (100–50 %): cleave, overhead slam, shield bash; whistles for bandits at 75 %.
 * Phase 2 (50–0 %): two-handed combo, faster overhead, and a charge that stuns him if it ends in a
 * wall or pillar. The fight lives in an arena around his home point (where he spawned): he leashes
 * back to it, ignores damage from outside it, breaks pillars players build to escape him, scales
 * his health with the number of players and resets if everyone dies or leaves.
 */
public class BanditLordEntity extends Monster implements GeoEntity, com.crownfall.entity.common.FuryBoss {
    private static final EntityDataAccessor<Integer> DATA_PHASE = SynchedEntityData.defineId(BanditLordEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_ACTION = SynchedEntityData.defineId(BanditLordEntity.class, EntityDataSerializers.INT);

    public static final int DEATH_TICKS = 120;       // death animation: 6.0 s
    public static final int LAST_WORDS_TICK = 88;    // 4.4 s: he looks up, his line appears
    public static final ResourceLocation PERSONAL_LOOT = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bosses/bandit_lord");
    /** Blocks the Lord may break when a player pillars up out of reach (anti-cheese). */
    public static final TagKey<Block> PILLAR_BREAKABLE = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "boss_pillar_breakable"));

    private static final double PHASE1_SPEED = 0.24;
    private static final double PHASE2_SPEED = 0.30;
    private static final double OVERHEAD_PHASE2_SPEED = 1.25;
    private static final double CHARGE_SPEED = 0.55;

    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.bandit_lord.idle");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("animation.bandit_lord.walk");
    private static final RawAnimation IDLE_P2 = RawAnimation.begin().thenLoop("animation.bandit_lord.idle_phase2");
    private static final RawAnimation WALK_P2 = RawAnimation.begin().thenLoop("animation.bandit_lord.walk_phase2");
    private static final RawAnimation CHARGE_RUN = RawAnimation.begin().thenLoop("animation.bandit_lord.charge_run");
    private static final RawAnimation DEATH = RawAnimation.begin().thenPlayAndHold("animation.bandit_lord.death");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bossEvent = new ServerBossEvent(
            Component.translatable("entity.crownfall.bandit_lord"), BossEvent.BossBarColor.RED, BossEvent.BossBarOverlay.NOTCHED_10);

    // ---- server-side fight state ----
    @Nullable private BlockPos home;
    private boolean initialized;
    private boolean engaged;
    private boolean introDone;
    private boolean calledBandits;
    private int actionTick;
    private int idleGap;
    private int noPlayerTicks;
    private int partySize = 1;
    private int bashCooldown;
    private int overheadCooldown;
    private int chargeCooldown;
    private int pillarTicks;
    private Vec3 chargeDir = Vec3.ZERO;
    private final Set<UUID> chargeHit = new HashSet<>();
    private final Set<UUID> participants = new HashSet<>();
    private final List<UUID> adds = new ArrayList<>();
    @Nullable private DamageSource deathSource;
    private int wipeTicksOverride = -1;

    public BanditLordEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 200;
        setPersistenceRequired();
        setMaxUpStep(1.0f);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 500.0)
                .add(Attributes.ARMOR, 6.0)
                .add(Attributes.ARMOR_TOUGHNESS, 2.0)
                .add(Attributes.ATTACK_DAMAGE, 9.0)
                .add(Attributes.MOVEMENT_SPEED, PHASE1_SPEED)
                .add(Attributes.FOLLOW_RANGE, 40.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_PHASE, 1);
        entityData.define(DATA_ACTION, 0);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        // Movement, targeting and attacks are driven by customServerAiStep so they follow the arena rules.
    }

    // ================================================================ accessors (also used by GameTests)

    public int getPhase() { return entityData.get(DATA_PHASE); }
    public LordAction getAction() { return LordAction.byOrdinal(entityData.get(DATA_ACTION)); }
    public boolean isEngaged() { return engaged; }
    public int getPartySize() { return partySize; }
    @Nullable public BlockPos getHome() { return home; }
    public void setHome(BlockPos pos) { this.home = pos.immutable(); }
    public void setWipeTicksOverride(int ticks) { this.wipeTicksOverride = ticks; }

    /** Starts the fight without the intro (GameTests, or a server admin). */
    public void forceEngage() {
        ensureInitialized();
        engaged = true;
        introDone = true;
    }

    private int arenaRadius() { return CrownfallConfig.COMMON.lordArenaRadius.get(); }

    private int wipeTicks() {
        return wipeTicksOverride > 0 ? wipeTicksOverride : CrownfallConfig.COMMON.lordWipeResetSeconds.get() * 20;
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
        getAttribute(Attributes.ARMOR).setBaseValue(CrownfallConfig.COMMON.lordArmor.get());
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
        tag.putBoolean("CalledBandits", calledBandits);
        tag.putInt("PartySize", partySize);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Home")) home = NbtUtils.readBlockPos(tag.getCompound("Home"));
        initialized = tag.getBoolean("Initialized");
        entityData.set(DATA_PHASE, Math.max(1, tag.getInt("Phase")));
        introDone = tag.getBoolean("IntroDone");
        calledBandits = tag.getBoolean("CalledBandits");
        partySize = Math.max(1, tag.getInt("PartySize"));
        if (getPhase() == 2) getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(PHASE2_SPEED);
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

    private boolean inArena(Entity e) {
        if (home == null) return true;
        double r = arenaRadius();
        double dx = e.getX() - (home.getX() + 0.5);
        double dz = e.getZ() - (home.getZ() + 0.5);
        return dx * dx + dz * dz <= r * r && Math.abs(e.getY() - home.getY()) <= 12;
    }

    private List<Player> playersInArena() {
        if (home == null) return List.of();
        double r = arenaRadius();
        AABB box = new AABB(home).inflate(r, 12, r);
        return level().getEntitiesOfClass(Player.class, box, p -> p.isAlive() && !p.isSpectator() && !p.isCreative() && inArena(p));
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (level().isClientSide) return super.hurt(source, amount);
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return super.hurt(source, amount);
        if (getAction().invulnerable()) return false;
        if (source.is(DamageTypeTags.IS_FALL) || source.is(DamageTypes.IN_WALL) || source.is(DamageTypes.DROWN)
                || source.is(DamageTypes.CRAMMING) || source.is(DamageTypes.CACTUS) || source.is(DamageTypes.SWEET_BERRY_BUSH)) {
            return false;
        }
        Entity attacker = source.getEntity();
        if (attacker instanceof Player p) {
            if (!inArena(p)) return false;                                         // no damage from outside the arena
            if (source.isIndirect() && p.distanceTo(this) > 24) return false;       // no sniping from the far wall
            participants.add(p.getUUID());
            if (!engaged) engage();
        }
        if (getAction() == LordAction.CHARGE_CRASH) amount *= CrownfallConfig.COMMON.lordStunnedDamageMultiplier.get().floatValue();
        boolean hurt = super.hurt(source, amount);
        if (hurt && getPhase() == 1 && getHealth() > 0 && getHealth() <= getMaxHealth() * 0.5f) {
            startAction(LordAction.PHASE_TRANSITION);
        }
        return hurt;
    }

    // ================================================================ the fight

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        ensureInitialized();
        if (!MobLevels.has(this)) MobLevels.setFixed(this, CrownfallConfig.COMMON.lordLevel.get());
        ServerLevel level = (ServerLevel) level();

        // Leash: never far from home, never stuck in a wall.
        if (home != null && (distanceToSqr(Vec3.atBottomCenterOf(home)) > Math.pow(arenaRadius() + 8, 2) || isInWall())) {
            teleportHome();
        }

        List<Player> players = playersInArena();
        updateBossBar(players);
        tickCooldowns();

        if (!engaged) {
            if (!players.isEmpty()) engage();
            else if (getAction() == LordAction.NONE && home != null && distanceToSqr(Vec3.atBottomCenterOf(home)) > 4) {
                getNavigation().moveTo(home.getX() + 0.5, home.getY(), home.getZ() + 0.5, 0.8);
            }
        }

        if (engaged) {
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
            tickPillarBreaking();
        }

        if (getAction() != LordAction.NONE) {
            tickAction(level);
        } else if (engaged && getTarget() != null) {
            chooseNext();
        }
    }

    private void engage() {
        engaged = true;
        noPlayerTicks = 0;
        setPartySize(Math.max(1, playersInArena().size()));
        if (!introDone) {
            com.crownfall.entity.common.BossHealth.freshStart(this);
            introDone = true;
            startAction(LordAction.INTRO);
        }
    }

    private void setPartySize(int players) {
        partySize = players;
        double ratio = getMaxHealth() > 0 ? getHealth() / getMaxHealth() : 1;
        double max = CrownfallConfig.COMMON.lordBaseHealth.get()
                * ScalingFormula.partyMultiplier(CrownfallConfig.COMMON.lordPartyPerPlayer.get(), players);
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(max);
        if (initialized && isAlive()) setHealth((float) (max * ratio));
    }

    private void resetFight() {
        for (UUID id : adds) {
            Entity e = ((ServerLevel) level()).getEntity(id);
            if (e != null) e.discard();
        }
        adds.clear();
        participants.clear();
        engaged = false;
        introDone = false;
        calledBandits = false;
        noPlayerTicks = 0;
        entityData.set(DATA_PHASE, 1);
        getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(PHASE1_SPEED);
        setAction(LordAction.NONE);
        setTarget(null);
        partySize = 1;
        setPartySize(1);
        setHealth(getMaxHealth());
        bossEvent.removeAllPlayers();
        if (home != null) teleportHome();
    }

    private void teleportHome() {
        if (home == null) return;
        getNavigation().stop();
        teleportTo(home.getX() + 0.5, home.getY(), home.getZ() + 0.5);
        setDeltaMovement(Vec3.ZERO);
        if (getAction() == LordAction.CHARGE_RUN) setAction(LordAction.NONE);
    }

    private void updateBossBar(List<Player> players) {
        bossEvent.setProgress(getHealth() / getMaxHealth());
        if (!engaged) {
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
        if (bashCooldown > 0) bashCooldown--;
        if (overheadCooldown > 0) overheadCooldown--;
        if (chargeCooldown > 0) chargeCooldown--;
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

        if (getPhase() == 1) {
            if (!calledBandits && getHealth() <= getMaxHealth() * 0.75f) {
                startAction(LordAction.CALL_BANDITS);
            } else if (dist < 2.2 && bashCooldown <= 0) {
                startAction(LordAction.SHIELD_BASH);
            } else if (dist < 3.8) {
                startAction(overheadCooldown <= 0 && random.nextFloat() < 0.4f ? LordAction.OVERHEAD : LordAction.CLEAVE);
            } else {
                getNavigation().moveTo(target, 1.0);
            }
        } else {
            if (dist > 7 && chargeCooldown <= 0 && hasLineOfSight(target)) {
                startAction(LordAction.CHARGE_WINDUP);
            } else if (dist < 3.6) {
                startAction(overheadCooldown <= 0 && random.nextFloat() < 0.35f ? LordAction.OVERHEAD : LordAction.COMBO);
            } else {
                getNavigation().moveTo(target, 1.0);
            }
        }
    }

    private void setAction(LordAction action) {
        entityData.set(DATA_ACTION, action.ordinal());
        actionTick = 0;
    }

    private void startAction(LordAction action) {
        if (getAction() != LordAction.NONE && action == LordAction.PHASE_TRANSITION) stopTriggeredAnimation("action", null);
        setAction(action);
        getNavigation().stop();
        if (action == LordAction.CALL_BANDITS) calledBandits = true;
        if (action.anim != null) triggerAnim("action", action.anim);
    }

    private void endAction(int gap) {
        setAction(LordAction.NONE);
        idleGap = gap;
    }

    /** Overhead runs 1.25x faster in phase 2. */
    private int scaled(int ticks) {
        return getAction() == LordAction.OVERHEAD && getPhase() == 2 ? (int) Math.round(ticks / OVERHEAD_PHASE2_SPEED) : ticks;
    }

    private void tickAction(ServerLevel level) {
        LordAction a = getAction();
        int t = ++actionTick;
        LivingEntity target = getTarget();
        var cfg = CrownfallConfig.COMMON;
        int gap = getPhase() == 1 ? 14 : 8;

        switch (a) {
            case INTRO -> {
                if (target != null) faceTarget(target);
                if (t == 20) showTitle();
                if (t >= a.length) endAction(10);
            }
            case CLEAVE -> {
                trackUntil(target, a.hitTicks[0] - 4);
                if (t < a.hitTicks[0] && t % 3 == 0) markArc(level, 4.2, 75);
                if (t == a.hitTicks[0]) hitArc(4.2, 75, cfg.lordCleaveDamage.get(), 0.6);
                if (t >= a.length) endAction(gap);
            }
            case OVERHEAD -> {
                int hit = scaled(a.hitTicks[0]);
                trackUntil(target, hit - 4);
                if (t < hit && t % 3 == 0) markLine(level, 5.5, 1.3);
                if (t == hit) {
                    hitLine(5.5, 1.3, cfg.lordOverheadDamage.get(), 0.4);
                    impactDust(level, 2.5);
                }
                if (t >= scaled(a.length)) {
                    overheadCooldown = 60;
                    endAction(gap);
                }
            }
            case SHIELD_BASH -> {
                trackUntil(target, a.hitTicks[0] - 3);
                if (t < a.hitTicks[0] && t % 3 == 0) markArc(level, 3.0, 50);
                if (t == a.hitTicks[0]) hitArc(3.0, 50, cfg.lordShieldBashDamage.get(), 1.6);
                if (t >= a.length) {
                    bashCooldown = 80;
                    endAction(gap);
                }
            }
            case CALL_BANDITS -> {
                if (t == 28) summonBandits(level);
                if (t >= a.length) endAction(10);
            }
            case PHASE_TRANSITION -> {
                if (t >= a.length) {
                    entityData.set(DATA_PHASE, 2);
                    getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(PHASE2_SPEED);
                    chargeCooldown = 40;
                    endAction(10);
                }
            }
            case COMBO -> {
                int[] hits = a.hitTicks;
                int next = t <= hits[0] ? hits[0] : t <= hits[1] ? hits[1] : hits[2];
                trackUntil(target, next - 3);
                if (t % 3 == 0 && t < hits[2]) {
                    if (next == hits[2]) markLine(level, 5.5, 1.3);
                    else markArc(level, 3.8, 80);
                }
                if (t == hits[0] || t == hits[1]) hitArc(3.8, 80, cfg.lordComboDamage.get(), 0.5);
                if (t == hits[2]) {
                    hitLine(5.5, 1.3, cfg.lordComboFinisherDamage.get(), 0.6);
                    impactDust(level, 2.5);
                }
                if (t >= a.length) endAction(gap + 6);
            }
            case CHARGE_WINDUP -> {
                if (target != null) {
                    faceTarget(target);
                    chargeDir = new Vec3(target.getX() - getX(), 0, target.getZ() - getZ()).normalize();
                }
                if (t % 3 == 0) markCharge(level, 10);
                if (t >= a.length) {
                    chargeHit.clear();
                    setAction(LordAction.CHARGE_RUN);
                }
            }
            case CHARGE_RUN -> {
                float yaw = (float) (Mth.atan2(chargeDir.z, chargeDir.x) * Mth.RAD_TO_DEG) - 90f;
                setYRot(yaw);
                yBodyRot = yaw;
                yHeadRot = yaw;
                setDeltaMovement(chargeDir.x * CHARGE_SPEED, getDeltaMovement().y, chargeDir.z * CHARGE_SPEED);
                for (LivingEntity e : victims(getBoundingBox().inflate(0.4))) {
                    if (chargeHit.add(e.getUUID())) {
                        e.hurt(damageSources().mobAttack(this), cfg.lordChargeDamage.get().floatValue());
                        e.knockback(1.4, -chargeDir.x, -chargeDir.z);
                    }
                }
                if (t > 2 && horizontalCollision) {
                    setDeltaMovement(Vec3.ZERO);
                    impactDust(level, 1.5);
                    startAction(LordAction.CHARGE_CRASH);
                } else if (t >= a.length || (home != null && !inArena(this))) {
                    setDeltaMovement(Vec3.ZERO);
                    chargeCooldown = 100;
                    endAction(16);
                }
            }
            case CHARGE_CRASH -> {
                if (t >= a.length) {
                    chargeCooldown = 120;
                    endAction(gap);
                }
            }
            default -> endAction(0);
        }
    }

    /** Turn toward the target while winding up; stop turning a few ticks before the hit, so a late sidestep works. */
    private void trackUntil(@Nullable LivingEntity target, int lockTick) {
        if (target != null && actionTick < lockTick) faceTarget(target);
        else {
            setYRot(yBodyRot);
            yHeadRot = yBodyRot;
        }
    }

    private void faceTarget(LivingEntity target) {
        float yaw = (float) (Mth.atan2(target.getZ() - getZ(), target.getX() - getX()) * Mth.RAD_TO_DEG) - 90f;
        setYRot(yaw);
        yBodyRot = yaw;
        yHeadRot = yaw;
        getLookControl().setLookAt(target, 30, 30);
    }

    private Vec3 forward() {
        float yaw = yBodyRot * Mth.DEG_TO_RAD;
        return new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
    }

    private List<LivingEntity> victims(AABB box) {
        return level().getEntitiesOfClass(LivingEntity.class, box, e -> e != this && e.isAlive() && !(e instanceof BanditEntity)
                && !(e instanceof Player p && (p.isCreative() || p.isSpectator())));
    }

    /** GameTest hook: one cleave-shaped hit with no knockback. */
    public void testHitArc(double radius, double halfAngleDeg, double damage) {
        hitArc(radius, halfAngleDeg, damage, 0);
    }

    /** Hits everything in a pie slice in front of him (cleave, shield bash, combo swings). */
    void hitArc(double radius, double halfAngleDeg, double damage, double knockback) {
        Vec3 fwd = forward();
        double cos = Math.cos(Math.toRadians(halfAngleDeg));
        for (LivingEntity e : victims(getBoundingBox().inflate(radius, 1.5, radius))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            double d = to.length() - e.getBbWidth() / 2;
            if (d > radius) continue;
            if (to.lengthSqr() > 0.01 && to.normalize().dot(fwd) < cos) continue;
            if (e.hurt(damageSources().mobAttack(this), (float) damage) && knockback > 0) e.knockback(knockback, -fwd.x, -fwd.z);
        }
    }

    /** Hits everything along a strip in front of him (overhead slam, combo finisher). */
    void hitLine(double length, double halfWidth, double damage, double knockback) {
        Vec3 fwd = forward();
        Vec3 side = new Vec3(-fwd.z, 0, fwd.x);
        for (LivingEntity e : victims(getBoundingBox().inflate(length, 1.5, length))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            double along = to.dot(fwd);
            double across = Math.abs(to.dot(side));
            if (along < 0 || along > length + e.getBbWidth() / 2 || across > halfWidth + e.getBbWidth() / 2) continue;
            if (e.hurt(damageSources().mobAttack(this), (float) damage) && knockback > 0) e.knockback(knockback, -fwd.x, -fwd.z);
        }
    }

    // ---- telegraphs: red dust on the ground where the next hit lands ----

    private static final DustParticleOptions MARKER = new DustParticleOptions(new Vector3f(0.9f, 0.1f, 0.08f), 1.6f);

    private void marker(ServerLevel level, double x, double z) {
        level.sendParticles(MARKER, x, getY() + 0.15, z, 1, 0.05, 0, 0.05, 0);
    }

    private void markArc(ServerLevel level, double radius, double halfAngleDeg) {
        float base = yBodyRot;
        for (double a = -halfAngleDeg; a <= halfAngleDeg; a += 15) {
            float yaw = (float) (base + a) * Mth.DEG_TO_RAD;
            double fx = -Mth.sin(yaw), fz = Mth.cos(yaw);
            for (double r = 1.5; r <= radius; r += 1.3) marker(level, getX() + fx * r, getZ() + fz * r);
        }
    }

    private void markLine(ServerLevel level, double length, double halfWidth) {
        Vec3 fwd = forward();
        Vec3 side = new Vec3(-fwd.z, 0, fwd.x);
        for (double d = 1; d <= length; d += 0.8) {
            for (double w = -halfWidth; w <= halfWidth; w += halfWidth) {
                marker(level, getX() + fwd.x * d + side.x * w, getZ() + fwd.z * d + side.z * w);
            }
        }
    }

    private void markCharge(ServerLevel level, double length) {
        for (double d = 1; d <= length; d += 1) marker(level, getX() + chargeDir.x * d, getZ() + chargeDir.z * d);
    }

    private void impactDust(ServerLevel level, double distance) {
        Vec3 at = position().add(forward().scale(distance));
        BlockState ground = level.getBlockState(BlockPos.containing(at.x, getY() - 0.5, at.z));
        if (!ground.isAir()) {
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, ground), at.x, getY() + 0.1, at.z, 40, 0.8, 0.1, 0.8, 0.15);
        }
        level.sendParticles(ParticleTypes.POOF, at.x, getY() + 0.2, at.z, 8, 0.6, 0.1, 0.6, 0.02);
    }

    // ---- set pieces ----

    private void showTitle() {
        for (Player p : playersInArena()) {
            if (p instanceof ServerPlayer sp) {
                sp.connection.send(new ClientboundSetTitlesAnimationPacket(10, 50, 20));
                sp.connection.send(new ClientboundSetTitleTextPacket(Component.translatable("entity.crownfall.bandit_lord").withStyle(ChatFormatting.DARK_RED)));
                sp.connection.send(new ClientboundSetSubtitleTextPacket(Component.translatable("boss.crownfall.bandit_lord.subtitle").withStyle(ChatFormatting.GRAY)));
            }
        }
    }

    private void summonBandits(ServerLevel level) {
        int count = CrownfallConfig.COMMON.lordCallBanditsCount.get() + (partySize > 1 ? 1 : 0);
        BlockPos center = home != null ? home : blockPosition();
        int r = Math.max(4, arenaRadius() - 4);
        for (int i = 0; i < count; i++) {
            double angle = random.nextDouble() * Math.PI * 2;
            BlockPos pos = center.offset((int) (Math.cos(angle) * r), 0, (int) (Math.sin(angle) * r));
            for (int up = 0; up < 4 && !level.noCollision(ModEntities.BANDIT.get().getAABB(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5)); up++) {
                pos = pos.above();
            }
            BanditEntity bandit = ModEntities.BANDIT.get().create(level);
            if (bandit == null) continue;
            bandit.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, random.nextFloat() * 360, 0);
            bandit.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), MobSpawnType.MOB_SUMMONED, null, null);
            if (bandit.getVariant() == BanditVariant.BRUTE && i == 0) bandit.setVariant(BanditVariant.RAIDER);
            bandit.setHealth(bandit.getMaxHealth());
            bandit.setTarget(getTarget());
            level.addFreshEntity(bandit);
            level.sendParticles(ParticleTypes.CLOUD, bandit.getX(), bandit.getY() + 0.5, bandit.getZ(), 10, 0.3, 0.5, 0.3, 0.02);
            adds.add(bandit.getUUID());
        }
    }

    /** Anti-cheese: a player who pillars up out of reach gets their pillar knocked out from under them. */
    private void tickPillarBreaking() {
        LivingEntity target = getTarget();
        if (target == null || getAction() != LordAction.NONE) {
            pillarTicks = 0;
            return;
        }
        double horiz = Math.sqrt(Math.pow(target.getX() - getX(), 2) + Math.pow(target.getZ() - getZ(), 2));
        boolean outOfReach = target.getY() > getY() + 3.0 && horiz < 6;
        pillarTicks = outOfReach ? pillarTicks + 1 : 0;
        if (pillarTicks < 60 || !ForgeEventFactory.getMobGriefingEvent(level(), this)) return;
        pillarTicks = 0;
        BlockPos.MutableBlockPos pos = target.blockPosition().below().mutable();
        int broken = 0;
        while (pos.getY() >= getBlockY() && broken < 12) {
            BlockState state = level().getBlockState(pos);
            if (state.is(PILLAR_BREAKABLE)) {
                level().destroyBlock(pos, true, this);
                broken++;
            } else if (!state.isAir()) {
                break;
            }
            pos.move(0, -1, 0);
        }
        if (broken > 0) triggerAnim("action", "attack_shield_bash");
    }

    // ================================================================ death scene and loot

    @Override
    public void die(DamageSource source) {
        deathSource = source;
        stopTriggeredAnimation("action", null);
        setAction(LordAction.NONE);
        super.die(source);
        bossEvent.setProgress(0);
        if (source.getEntity() instanceof Player p) participants.add(p.getUUID());
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        setDeltaMovement(0, getDeltaMovement().y, 0);
        if (level().isClientSide) return;
        if (deathTime == LAST_WORDS_TICK) {
            Component line = Component.translatable("boss.crownfall.bandit_lord.last_words").withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC);
            for (Player p : level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(32))) p.displayClientMessage(line, true);
        }
        if (deathTime >= DEATH_TICKS && !isRemoved()) {
            ((ServerLevel) level()).sendParticles(ParticleTypes.CLOUD, getX(), getY() + 1.2, getZ(), 40, 0.6, 1.0, 0.6, 0.02);
            givePersonalLoot();
            bossEvent.removeAllPlayers();
            remove(RemovalReason.KILLED);
        }
    }

    /** Every player who fought gets their own roll of the loot table (spec §6.4: loot per player). */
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

    @Override protected SoundEvent getAmbientSound() { return SoundEvents.VINDICATOR_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.VINDICATOR_HURT; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.VINDICATOR_DEATH; }
    @Override protected float getSoundVolume() { return 1.5f; }
    @Override public float getVoicePitch() { return 0.7f; }

    // ================================================================ GeckoLib

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "base", 5, state -> {
            if (isDeadOrDying()) return state.setAndContinue(DEATH);
            if (getAction() == LordAction.CHARGE_RUN) return state.setAndContinue(CHARGE_RUN);
            boolean p2 = getPhase() == 2;
            if (state.isMoving()) return state.setAndContinue(p2 ? WALK_P2 : WALK);
            return state.setAndContinue(p2 ? IDLE_P2 : IDLE);
        }));
        AnimationController<BanditLordEntity> action = new AnimationController<>(this, "action", 3, state -> PlayState.STOP);
        for (LordAction a : LordAction.values()) {
            if (a.anim != null) action.triggerableAnim(a.anim, RawAnimation.begin().thenPlay("animation.bandit_lord." + a.anim));
        }
        action.setAnimationSpeedHandler(lord -> lord.getAction() == LordAction.OVERHEAD && lord.getPhase() == 2 ? OVERHEAD_PHASE2_SPEED : 1.0);
        action.setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound);
        controllers.add(action);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
