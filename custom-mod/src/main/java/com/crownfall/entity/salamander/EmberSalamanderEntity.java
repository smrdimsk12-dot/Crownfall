package com.crownfall.entity.salamander;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.FluidTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.SmallFireball;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.List;

/**
 * Ember salamanders (ember-salamander.md): pony-sized lizards of the lava rivers. They swim in lava,
 * bite up close and spit globs of fire from range, and bask on hot stone when nothing bothers them.
 */
public class EmberSalamanderEntity extends CrownfallMob {
    public static final TimedAttack BITE = TimedAttack.melee("bite", 16, 9, 1.4, 1.0, 0.4, 10);
    public static final TimedAttack SPIT = TimedAttack.melee("spit", 24, 14, 14, 1.0, 0, 50);

    public EmberSalamanderEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "ember_salamander");
        xpReward = 10;
        setPathfindingMalus(BlockPathTypes.LAVA, 0.0f);
        setPathfindingMalus(BlockPathTypes.DANGER_FIRE, 0.0f);
        setPathfindingMalus(BlockPathTypes.DAMAGE_FIRE, 0.0f);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 30)
                .add(Attributes.ATTACK_DAMAGE, 6)
                .add(Attributes.ARMOR, 2)
                .add(Attributes.MOVEMENT_SPEED, 0.28)
                .add(Attributes.FOLLOW_RANGE, 20);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(2, new TimedAttackGoal(this, 1.2));
        goalSelector.addGoal(5, new RandomStrollGoal(this, 0.8));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/ember_salamander");
    }

    /** On solid ground next to lava, in the dark or not (they're bright themselves). */
    public static boolean checkSalamanderSpawnRules(EntityType<EmberSalamanderEntity> type, ServerLevelAccessor level, MobSpawnType reason,
                                                    BlockPos pos, RandomSource random) {
        if (reason == MobSpawnType.SPAWNER) return true;
        if (!level.getBlockState(pos.below()).isSolid()) return false;
        for (BlockPos p : BlockPos.betweenClosed(pos.offset(-4, -2, -4), pos.offset(4, 1, 4))) {
            if (level.hasChunk(p.getX() >> 4, p.getZ() >> 4) && level.getFluidState(p).is(FluidTags.LAVA)) return true;
        }
        return false;
    }

    @Override public boolean fireImmune() { return true; }
    @Override public boolean canStandOnFluid(net.minecraft.world.level.material.FluidState fluid) { return false; }
    @Override public boolean checkSpawnObstruction(LevelReader level) { return level.isUnobstructed(this); }

    /** Basking: still, out of a fight, on dry ground. */
    public boolean isBasking() { return getTarget() == null && !isInLava() && getDeltaMovement().horizontalDistanceSqr() < 1.0E-4; }

    @Override
    public void travel(net.minecraft.world.phys.Vec3 input) {
        if (isEffectiveAi() && isInLava()) {
            // Swims through lava like water, rising toward the surface.
            moveRelative(0.06f, input);
            move(net.minecraft.world.entity.MoverType.SELF, getDeltaMovement());
            setDeltaMovement(getDeltaMovement().scale(0.8).add(0, getTarget() == null ? 0.01 : 0.0, 0));
            return;
        }
        super.travel(input);
    }

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (distance <= BITE.reach()) return BITE;
        if (distance >= 4 && distance <= SPIT.reach() && hasLineOfSight(target)) return SPIT;
        return null;
    }

    @Override
    protected void onHit(TimedAttack a, LivingEntity target) {
        if (a == SPIT) {
            double dx = target.getX() - getX();
            double dy = target.getY(0.5) - getY(0.6);
            double dz = target.getZ() - getZ();
            SmallFireball glob = new SmallFireball(level(), this, dx, dy, dz);
            glob.setPos(getX() + dx * 0.1, getY(0.6), getZ() + dz * 0.1);
            level().addFreshEntity(glob);
            return;
        }
        super.onHit(a, target);
        target.setSecondsOnFire(2);
    }

    @Override protected List<TimedAttack> attacks() { return List.of(BITE, SPIT); }
    @Override protected boolean hasHurtAnimation() { return false; }
    @Override protected int deathTicks() { return 24; }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        if (isInLava() || isInWater()) return loop("swim");
        if (state.isMoving()) return loop("walk");
        return isBasking() && tickCount % 400 > 120 ? loop("bask") : loop("idle");
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return net.minecraft.sounds.SoundEvents.STRIDER_HURT; }
    @Override protected SoundEvent getDeathSound() { return net.minecraft.sounds.SoundEvents.STRIDER_DEATH; }
}
