package com.crownfall.entity.stormelemental;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import com.crownfall.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.List;

/**
 * Storm elementals (storm-elemental.md): small angry thunderclouds with two rock fists. They drift
 * slowly, keep 4–10 blocks away (over gaps where they can) and try to blow the player off the island:
 * the gust (a strong push away), the zap (a short lightning bolt) and, up close, the rock slam.
 * Lightning doesn't hurt them.
 */
public class StormElementalEntity extends CrownfallMob {
    /** Push 1.00 s: a strong gust away from the cloud. */
    public static final TimedAttack GUST = TimedAttack.melee("gust", 32, 20, 7, 0.3, 0, 60);
    /** Bolt 0.70 s. */
    public static final TimedAttack ZAP = TimedAttack.melee("zap", 24, 14, 14, 1.0, 0, 40);
    /** Hit 0.85 s: the right fist slams down in front. */
    public static final TimedAttack ROCK_SLAM = TimedAttack.melee("rock_slam", 28, 17, 2.5, 1.3, 0.8, 30);
    public static final double GUST_PUSH = 1.6;

    public StormElementalEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "storm_elemental");
        xpReward = 10;
        moveControl = new FlyingMoveControl(this, 10, true);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 45)
                .add(Attributes.ATTACK_DAMAGE, 10)
                .add(Attributes.ARMOR, 6)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.5)
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.FLYING_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 24);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        FlyingPathNavigation nav = new FlyingPathNavigation(this, level);
        nav.setCanOpenDoors(false);
        nav.setCanFloat(true);
        nav.setCanPassDoors(true);
        return nav;
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(2, new TimedAttackGoal(this, 1.0, 4, 10));
        goalSelector.addGoal(5, new WaterAvoidingRandomFlyingGoal(this, 0.6));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 12.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override public boolean causeFallDamage(float distance, float multiplier, DamageSource source) { return false; }
    @Override protected void checkFallDamage(double y, boolean onGround, net.minecraft.world.level.block.state.BlockState state, BlockPos pos) {}

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (source.is(DamageTypes.LIGHTNING_BOLT) || source.is(DamageTypeTags.IS_FALL)) return false; // it is the storm
        return super.hurt(source, amount);
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/storm_elemental");
    }

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (distance <= ROCK_SLAM.reach()) return random.nextBoolean() ? ROCK_SLAM : GUST;
        if (distance <= GUST.reach() && random.nextFloat() < 0.4f) return GUST;
        return distance <= ZAP.reach() ? ZAP : null;
    }

    @Override
    protected void onHit(TimedAttack a, LivingEntity target) {
        if (!(level() instanceof ServerLevel sl)) return;
        if (a == GUST) {
            gust(sl, target);
        } else if (a == ZAP) {
            zap(sl, target);
        } else {
            super.onHit(a, target);
        }
    }

    /** The gust: a strong push away from the cloud (and a little up). Public for GameTests. */
    public boolean gust(ServerLevel level, LivingEntity target) {
        double dist = distanceTo(target) - getBbWidth() / 2 - target.getBbWidth() / 2;
        if (dist > GUST.reach() + HIT_GRACE) return false;
        Vec3 away = target.position().subtract(position()).multiply(1, 0, 1);
        if (away.lengthSqr() < 1.0E-4) away = Vec3.directionFromRotation(0, getYRot());
        away = away.normalize();
        target.hurt(damageSources().mobAttack(this), (float) (getAttributeValue(Attributes.ATTACK_DAMAGE) * GUST.damage()));
        double resist = 1 - target.getAttributeValue(Attributes.KNOCKBACK_RESISTANCE) * 0.5;
        target.setDeltaMovement(target.getDeltaMovement().add(away.x * GUST_PUSH * resist, 0.35, away.z * GUST_PUSH * resist));
        target.hurtMarked = true;
        for (int i = 1; i <= 8; i++) {
            Vec3 at = position().add(0, 0.8, 0).add(away.scale(i));
            level.sendParticles(ParticleTypes.CLOUD, at.x, at.y, at.z, 2, 0.2, 0.2, 0.2, 0.05);
        }
        return true;
    }

    /** The zap: a short bolt from the core to the target (magic damage, a harmless flash where it lands). */
    private void zap(ServerLevel level, LivingEntity target) {
        if (!hasLineOfSight(target) || distanceTo(target) > ZAP.reach() + 2) return;
        Vec3 from = position().add(0, 1.0, 0);
        Vec3 step = target.getEyePosition().subtract(0, 0.4, 0).subtract(from);
        for (int i = 1; i <= 12; i++) {
            Vec3 at = from.add(step.scale(i / 12.0));
            level.sendParticles(ParticleTypes.ELECTRIC_SPARK, at.x, at.y, at.z, 2, 0.05, 0.05, 0.05, 0.02);
        }
        target.hurt(damageSources().indirectMagic(this, this), (float) (getAttributeValue(Attributes.ATTACK_DAMAGE) * ZAP.damage()));
        LightningBolt bolt = EntityType.LIGHTNING_BOLT.create(level);
        if (bolt != null) {
            bolt.moveTo(target.getX(), target.getY(), target.getZ());
            bolt.setVisualOnly(true);
            level.addFreshEntity(bolt);
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level() instanceof ServerLevel sl && isAlive()) {
            if (tickCount % 4 == 0) sl.sendParticles(ParticleTypes.FALLING_WATER, getX(), getY() + 0.5, getZ(), 2, 0.5, 0.1, 0.5, 0);
            if (getTarget() == null && !isAttacking() && random.nextInt(600) == 0) triggerAnim("action", "rumble");
        }
    }

    @Override protected List<TimedAttack> attacks() { return List.of(GUST, ZAP, ROCK_SLAM); }
    @Override protected List<String> extraAnimations() { return List.of("rumble"); }
    @Override protected int deathTicks() { return 32; }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        return state.isMoving() ? loop("drift") : loop("idle");
    }

    @Override protected SoundEvent getAmbientSound() { return null; } // the rumble animation grumbles
    @Override protected SoundEvent getHurtSound(DamageSource source) { return ModSounds.STORM_ELEMENTAL_RUMBLE.get(); }
    @Override protected SoundEvent getDeathSound() { return null; } // the death animation rains itself out
}
