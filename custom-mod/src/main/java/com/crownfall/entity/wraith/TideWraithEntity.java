package com.crownfall.entity.wraith;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import com.crownfall.registry.ModSounds;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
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
 * Tide-wraiths (tide-wraith.md): the lost sailors of Port Halcyon, hooded oilskins over a spinning
 * column of water. They drift (no gravity, in water or air), throw water bolts from range (they slow
 * you), and up close lunge to drag you under (you lose breath). When one finds a player it lifts its
 * lantern and calls the others nearby. Lost, not evil: with no one near they wander, searching.
 */
public class TideWraithEntity extends CrownfallMob {
    public static final TimedAttack WATER_BOLT = TimedAttack.melee("water_bolt", 24, 14, 12, 0.7, 0, 30);
    public static final TimedAttack DRAG_UNDER = TimedAttack.melee("drag_under", 40, 16, 2.2, 1.0, 0, 100);
    public static final double CALL_RANGE = 24;
    public static final int CALL_COOLDOWN = 400;
    public static final int DRAG_AIR = 60;

    private int callCooldown;
    @Nullable private LivingEntity lastTarget;

    public TideWraithEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "tide_wraith");
        xpReward = 12;
        moveControl = new FlyingMoveControl(this, 10, true);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 36)
                .add(Attributes.ATTACK_DAMAGE, 8)
                .add(Attributes.ARMOR, 2)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FLYING_SPEED, 0.35)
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
        goalSelector.addGoal(2, new TimedAttackGoal(this, 1.0, 5, 12));
        goalSelector.addGoal(5, new WaterAvoidingRandomFlyingGoal(this, 0.6));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 10.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override public MobType getMobType() { return MobType.UNDEAD; }
    @Override public boolean canBreatheUnderwater() { return true; }
    @Override public boolean causeFallDamage(float distance, float multiplier, DamageSource source) { return false; }
    @Override protected void checkFallDamage(double y, boolean onGround, net.minecraft.world.level.block.state.BlockState state, net.minecraft.core.BlockPos pos) {}
    @Override public boolean isPushedByFluid() { return false; }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/tide_wraith");
    }

    /** No player within 16 and nothing to fight: it searches. */
    public boolean isLost() {
        return getTarget() == null && level().getNearestPlayer(this, 16) == null;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide || !isAlive()) return;
        if (callCooldown > 0) callCooldown--;
        LivingEntity target = getTarget();
        if (target != null && target != lastTarget && callCooldown <= 0 && !isAttacking()) {
            callCooldown = CALL_COOLDOWN;
            triggerAnim("action", "lantern_call");
            callOthers(target);
        }
        lastTarget = target;
        if (level() instanceof ServerLevel sl && tickCount % 8 == 0) {
            sl.sendParticles(ParticleTypes.DRIPPING_WATER, getX(), getY() + 1.6, getZ(), 1, 0.2, 0, 0.2, 0);
        }
    }

    /** The lantern call: every other wraith within 24 blocks turns on the same player. Public for GameTests. */
    public int callOthers(LivingEntity target) {
        int n = 0;
        for (TideWraithEntity w : level().getEntitiesOfClass(TideWraithEntity.class, getBoundingBox().inflate(CALL_RANGE), w -> w != this && w.isAlive())) {
            if (w.getTarget() == null) {
                w.setTarget(target);
                n++;
            }
        }
        return n;
    }

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (distance <= DRAG_UNDER.reach()) return DRAG_UNDER;
        if (distance >= 3 && distance <= WATER_BOLT.reach() && hasLineOfSight(target)) return WATER_BOLT;
        return null;
    }

    @Override
    protected void onHit(TimedAttack a, LivingEntity target) {
        if (a == WATER_BOLT) {
            if (!hasLineOfSight(target)) return;
            Vec3 from = getEyePosition();
            Vec3 to = target.getEyePosition().subtract(0, 0.3, 0);
            if (level() instanceof ServerLevel sl) {
                Vec3 step = to.subtract(from);
                for (int i = 1; i <= 10; i++) {
                    Vec3 at = from.add(step.scale(i / 10.0));
                    sl.sendParticles(ParticleTypes.SPLASH, at.x, at.y, at.z, 3, 0.05, 0.05, 0.05, 0);
                }
            }
            if (target.hurt(damageSources().indirectMagic(this, this), (float) (getAttributeValue(Attributes.ATTACK_DAMAGE) * a.damage()))) {
                target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 40, 1));
            }
            return;
        }
        super.onHit(a, target);
        // Drag under: pulled down, and the breath goes out of you.
        target.setDeltaMovement(target.getDeltaMovement().x * 0.3, -0.8, target.getDeltaMovement().z * 0.3);
        target.hurtMarked = true;
        target.setAirSupply(Math.max(-19, target.getAirSupply() - DRAG_AIR));
    }

    @Override
    protected void tickDeath() {
        super.tickDeath();
        if (level() instanceof ServerLevel sl && deathTime == deathTicks() - 1) {
            sl.sendParticles(ParticleTypes.SPLASH, getX(), getY() + 0.8, getZ(), 40, 0.4, 0.6, 0.4, 0.1);
            sl.sendParticles(ParticleTypes.BUBBLE_POP, getX(), getY() + 0.8, getZ(), 20, 0.4, 0.6, 0.4, 0.05);
        }
    }

    @Override protected List<TimedAttack> attacks() { return List.of(WATER_BOLT, DRAG_UNDER); }
    @Override protected List<String> extraAnimations() { return List.of("lantern_call"); }
    @Override protected int deathTicks() { return 32; }
    @Override protected boolean hasHurtAnimation() { return false; }
    @Override protected RawAnimation deathAnimation() { return RawAnimation.begin().thenPlay("animation.tide_wraith.death"); }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        if (state.isMoving()) return loop("drift");
        return isLost() ? loop("lost") : loop("idle");
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.DROWNED_HURT_WATER; }
    @Override protected SoundEvent getDeathSound() { return ModSounds.TIDE_WRAITH_SPLASH.get(); }
    @Override protected SoundEvent getAmbientSound() { return null; } // the lost animation moans
}
