package com.crownfall.entity.glowmoth;

import com.crownfall.Crownfall;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ambient.AmbientCreature;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LightLayer;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

/**
 * Glowmoths (glowmoth.md): harmless night moths that drift over meadows with glowing wing spots.
 * They flutter around like bats, now and then land on the ground or a leaf to rest, and take off
 * when a player comes within 4 blocks. Only the meadow variant spawns for now; the Reach variant
 * waits for the Verdant Reach.
 */
public class GlowmothEntity extends AmbientCreature implements GeoEntity {
    public static final double STARTLE_RANGE = 4;

    private static final EntityDataAccessor<Boolean> DATA_RESTING = SynchedEntityData.defineId(GlowmothEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_REACH = SynchedEntityData.defineId(GlowmothEntity.class, EntityDataSerializers.BOOLEAN);

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    @Nullable private BlockPos targetPosition;
    private boolean landing;
    private int restTicks;

    public GlowmothEntity(EntityType<? extends AmbientCreature> type, Level level) {
        super(type, level);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AmbientCreature.createMobAttributes().add(Attributes.MAX_HEALTH, 2);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_RESTING, false);
        entityData.define(DATA_REACH, false);
    }

    public boolean isResting() { return entityData.get(DATA_RESTING); }
    public boolean isReach() { return entityData.get(DATA_REACH); }
    public void setReach(boolean reach) { entityData.set(DATA_REACH, reach); }

    public String textureName() { return isReach() ? "glowmoth_reach" : "glowmoth_meadow"; }

    private void setResting(boolean resting) {
        entityData.set(DATA_RESTING, resting);
        setNoGravity(!resting);
        if (!resting) triggerAnim("action", "takeoff");
    }

    @Override public boolean isPushable() { return false; }
    @Override protected void doPush(net.minecraft.world.entity.Entity e) {}
    @Override protected void pushEntities() {}
    @Override public boolean isIgnoringBlockTriggers() { return true; }
    @Override protected void checkFallDamage(double y, boolean onGround, BlockState state, BlockPos pos) {}
    @Override public boolean causeFallDamage(float distance, float multiplier, DamageSource source) { return false; }

    @Override
    protected float getStandingEyeHeight(Pose pose, EntityDimensions dims) { return dims.height / 2; }

    @Override
    public void tick() {
        super.tick();
        if (!isResting()) setDeltaMovement(getDeltaMovement().multiply(1, 0.6, 1));
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (isResting()) {
            Player p = level().getNearestPlayer(getX(), getY(), getZ(), STARTLE_RANGE, EntitySelector.NO_CREATIVE_OR_SPECTATOR);
            if (--restTicks <= 0 || p != null || !onGround() && !level().getBlockState(blockPosition().below()).isSolid()) {
                setResting(false);
                setDeltaMovement(getDeltaMovement().add(0, 0.2, 0));
            }
            return;
        }
        // Bat-style flutter towards a random nearby point; sometimes the point is a landing spot.
        if (targetPosition != null && (!level().isEmptyBlock(targetPosition) || targetPosition.getY() <= level().getMinBuildHeight())) {
            targetPosition = null;
        }
        if (targetPosition == null || random.nextInt(30) == 0 || targetPosition.closerToCenterThan(position(), 2.0)) {
            if (landing && targetPosition != null && targetPosition.closerToCenterThan(position(), 1.2)
                    && level().getBlockState(targetPosition.below()).isSolid()) {
                landing = false;
                restTicks = 200 + random.nextInt(400);
                setDeltaMovement(Vec3.ZERO);
                setResting(true);
                return;
            }
            landing = random.nextInt(8) == 0;
            BlockPos next = BlockPos.containing(getX() + random.nextInt(7) - random.nextInt(7),
                    getY() + random.nextInt(5) - (landing ? 4 : 2), getZ() + random.nextInt(7) - random.nextInt(7));
            if (landing) {
                BlockPos.MutableBlockPos m = next.mutable();
                for (int i = 0; i < 6 && level().isEmptyBlock(m.below()); i++) m.move(0, -1, 0);
                next = m.immutable();
            }
            targetPosition = next;
        }
        double dx = targetPosition.getX() + 0.5 - getX();
        double dy = targetPosition.getY() + 0.1 - getY();
        double dz = targetPosition.getZ() + 0.5 - getZ();
        Vec3 v = getDeltaMovement();
        Vec3 nv = v.add((Math.signum(dx) * 0.5 - v.x) * 0.1, (Math.signum(dy) * 0.7 - v.y) * 0.1, (Math.signum(dz) * 0.5 - v.z) * 0.1);
        setDeltaMovement(nv);
        float yaw = (float) (Mth.atan2(nv.z, nv.x) * Mth.RAD_TO_DEG) - 90.0f;
        setYRot(getYRot() + Mth.wrapDegrees(yaw - getYRot()));
        zza = 0.5f;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (isInvulnerableTo(source)) return false;
        if (!level().isClientSide && isResting()) setResting(false);
        return super.hurt(source, amount);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Reach", isReach());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setReach(tag.getBoolean("Reach"));
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/glowmoth");
    }

    /** Spawns in the open at night: some sky above it, no block light needed. */
    public static boolean checkGlowmothSpawnRules(EntityType<GlowmothEntity> type, ServerLevelAccessor level, MobSpawnType reason,
                                                  BlockPos pos, RandomSource random) {
        if (reason == MobSpawnType.SPAWNER) return true;
        return !level.getLevel().isDay() && pos.getY() >= level.getSeaLevel() - 2 && level.getBrightness(LightLayer.SKY, pos) > 8
                && checkMobSpawnRules(type, level, reason, pos, random);
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        if (deathTime >= 16 && !level().isClientSide && !isRemoved()) {
            level().broadcastEntityEvent(this, (byte) 60);
            remove(RemovalReason.KILLED);
        }
    }

    @Override protected float getSoundVolume() { return 0.2f; }
    @Override protected SoundEvent getAmbientSound() { return null; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.BAT_HURT; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.BAT_DEATH; }
    @Override public float getVoicePitch() { return 1.8f; }

    // ---------------------------------------------------------------- GeckoLib

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<GlowmothEntity>(this, "base", 4, state -> {
            if (isDeadOrDying()) return state.setAndContinue(RawAnimation.begin().thenPlayAndHold("animation.glowmoth.death"));
            if (isResting()) return state.setAndContinue(RawAnimation.begin().thenLoop("animation.glowmoth.rest"));
            boolean fast = getDeltaMovement().horizontalDistanceSqr() > 0.01;
            return state.setAndContinue(RawAnimation.begin().thenLoop(fast ? "animation.glowmoth.fly" : "animation.glowmoth.hover"));
        }));
        controllers.add(new AnimationController<>(this, "action", 0, state -> PlayState.STOP)
                .triggerableAnim("takeoff", RawAnimation.begin().thenPlay("animation.glowmoth.takeoff")));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }
}
