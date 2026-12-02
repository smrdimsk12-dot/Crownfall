package com.crownfall.entity.treant;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import net.minecraft.core.particles.BlockParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.List;

/**
 * Treants (treant.md): old trees woken by the Thornmother's grief. Slow, huge, and every attack has a
 * long wind-up: the slam (1.2 s) hits the ground in front, the sweep (1.1 s) swings across a wide arc.
 * Don't stand in front of it. Fire hurts it double. Autumn treants are older and tougher.
 */
public class TreantEntity extends CrownfallMob {
    public static final TimedAttack SLAM = TimedAttack.melee("attack_slam", 44, 24, 2.6, 1.0, 0.6, 30);
    public static final TimedAttack SWEEP = TimedAttack.melee("attack_sweep", 40, 22, 3.4, 0.8, 1.6, 30);
    public static final int RISE_TICKS = 52;
    /** Half-angle (degrees) of the cone in front that the slam and sweep cover. */
    public static final float SLAM_CONE = 35, SWEEP_CONE = 80;

    private static final EntityDataAccessor<Boolean> DATA_AUTUMN = SynchedEntityData.defineId(TreantEntity.class, EntityDataSerializers.BOOLEAN);
    private int riseTicks;
    private boolean roared;

    public TreantEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "treant");
        xpReward = 30;
        setMaxUpStep(1.0f);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 120)
                .add(Attributes.ATTACK_DAMAGE, 14)
                .add(Attributes.ARMOR, 6)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0)
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.FOLLOW_RANGE, 24);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_AUTUMN, false);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new TimedAttackGoal(this, 1.0));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.6));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 12.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    public boolean isAutumn() { return entityData.get(DATA_AUTUMN); }

    public void setAutumn(boolean autumn) {
        entityData.set(DATA_AUTUMN, autumn);
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(autumn ? 180 : 120);
        setHealth(getMaxHealth());
    }

    /** Pulls itself out of the ground (the Thornmother's summons): 2.6 s that it can't be hurt or act. */
    public void rise() {
        riseTicks = RISE_TICKS;
        triggerAnim("action", "rise");
    }

    public boolean isRising() { return riseTicks > 0; }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setAutumn(random.nextFloat() < 0.2f);
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Autumn", isAutumn());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Autumn")) {
            float hp = getHealth();
            setAutumn(tag.getBoolean("Autumn"));
            if (tag.contains("Health")) setHealth(hp);
        }
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/treant");
    }

    @Override protected boolean isImmobile() { return super.isImmobile() || riseTicks > 0; }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        if (riseTicks > 0 && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return true;
        return super.isInvulnerableTo(source);
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypeTags.IS_FIRE)) amount *= 2; // dry old wood
        return super.hurt(source, amount);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide || !isAlive()) return;
        if (riseTicks > 0) riseTicks--;
        if (getTarget() == null) roared = false;
        else if (!roared && !isAttacking() && riseTicks == 0) {
            roared = true;
            triggerAnim("action", "roar");
        }
    }

    // ---------------------------------------------------------------- attacks

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (distance <= SLAM.reach() && random.nextBoolean()) return SLAM;
        if (distance <= SWEEP.reach()) return SWEEP;
        return null;
    }

    /** Both attacks hit everyone (except other treants) in a cone in front, not only the target. */
    @Override
    protected void onHit(TimedAttack a, LivingEntity target) {
        float cone = a == SLAM ? SLAM_CONE : SWEEP_CONE;
        float dmg = (float) (getAttributeValue(Attributes.ATTACK_DAMAGE) * a.damage());
        Vec3 facing = Vec3.directionFromRotation(0, yBodyRot);
        for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(a.reach() + HIT_GRACE, 1, a.reach() + HIT_GRACE),
                e -> e != this && e.isAlive() && !(e instanceof TreantEntity))) {
            Vec3 to = e.position().subtract(position()).multiply(1, 0, 1);
            double dist = to.length() - getBbWidth() / 2 - e.getBbWidth() / 2;
            if (dist > a.reach() + HIT_GRACE) continue;
            if (to.lengthSqr() > 1.0E-4 && Math.toDegrees(Math.acos(Mth.clamp(to.normalize().dot(facing), -1, 1))) > cone) continue;
            if (e.hurt(damageSources().mobAttack(this), dmg)) e.knockback(a.knockback(), getX() - e.getX(), getZ() - e.getZ());
        }
        if (a == SLAM && level() instanceof ServerLevel sl) {
            Vec3 at = position().add(facing.scale(2));
            sl.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, getBlockStateOn()), at.x, at.y + 0.1, at.z, 40, 1.0, 0.1, 1.0, 0.2);
        }
    }

    @Override protected List<TimedAttack> attacks() { return List.of(SLAM, SWEEP); }
    @Override protected List<String> extraAnimations() { return List.of("rise", "roar"); }
    @Override protected boolean playsHurtAnimation() { return riseTicks == 0 && !isAttacking(); }
    @Override protected int deathTicks() { return 48; }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        return state.isMoving() ? loop("walk") : loop("idle");
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return net.minecraft.sounds.SoundEvents.WOOD_HIT; }
    @Override protected SoundEvent getDeathSound() { return null; }
}
