package com.crownfall.entity.cryptlantern;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import com.crownfall.registry.ModSounds;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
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
 * Crypt lanterns (crypt-lantern.md): grave-lights that woke up lonely and grumpy. They fly, keep 6–10
 * blocks away and spit teal bolts. When three or more are near the same player, one flares: a flash that
 * blinds for a moment. With no one near they sulk.
 */
public class CryptLanternEntity extends CrownfallMob {
    public static final TimedAttack BOLT = TimedAttack.melee("bolt", 24, 14, 12, 0.8, 0, 36);
    public static final TimedAttack FLARE = TimedAttack.melee("flare", 32, 20, 10, 0, 0, 240);
    public static final double FLARE_RADIUS = 10;

    public CryptLanternEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "crypt_lantern");
        xpReward = 8;
        moveControl = new FlyingMoveControl(this, 10, true);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 20)
                .add(Attributes.ATTACK_DAMAGE, 7)
                .add(Attributes.ARMOR, 4)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FLYING_SPEED, 0.4)
                .add(Attributes.FOLLOW_RANGE, 20);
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
        goalSelector.addGoal(2, new TimedAttackGoal(this, 1.0, 6, 10));
        goalSelector.addGoal(5, new WaterAvoidingRandomFlyingGoal(this, 0.5));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 10.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override public MobType getMobType() { return MobType.UNDEAD; }
    @Override public boolean causeFallDamage(float distance, float multiplier, DamageSource source) { return false; }
    @Override protected void checkFallDamage(double y, boolean onGround, net.minecraft.world.level.block.state.BlockState state, net.minecraft.core.BlockPos pos) {}
    @Override public boolean fireImmune() { return true; }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/crypt_lantern");
    }

    /** No player within 16: it sulks. */
    public boolean isSulking() {
        return getTarget() == null && level().getNearestPlayer(this, 16) == null;
    }

    /** Lanterns (this one too) within 10 blocks of the target. */
    public int lanternsNear(LivingEntity target) {
        return level().getEntitiesOfClass(CryptLanternEntity.class, target.getBoundingBox().inflate(FLARE_RADIUS), LivingEntity::isAlive).size();
    }

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (!hasLineOfSight(target)) return null;
        if (distance <= FLARE.reach() && lanternsNear(target) >= 3) return FLARE;
        return distance >= 2 && distance <= BOLT.reach() ? BOLT : null;
    }

    @Override
    protected void onHit(TimedAttack a, LivingEntity target) {
        if (!(level() instanceof ServerLevel sl)) return;
        if (a == FLARE) {
            flare(sl);
            return;
        }
        if (!hasLineOfSight(target)) return;
        Vec3 from = position().add(0, 0.4, 0);
        Vec3 step = target.getEyePosition().subtract(0, 0.3, 0).subtract(from);
        for (int i = 1; i <= 10; i++) {
            Vec3 at = from.add(step.scale(i / 10.0));
            sl.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, at.x, at.y, at.z, 1, 0.02, 0.02, 0.02, 0);
        }
        target.hurt(damageSources().indirectMagic(this, this), (float) (getAttributeValue(Attributes.ATTACK_DAMAGE) * a.damage()));
    }

    /** The flash: every player within 10 who can see it is blinded for 2 s. Public for GameTests. */
    public int flare(ServerLevel level) {
        level.sendParticles(ParticleTypes.FLASH, getX(), getY() + 0.4, getZ(), 1, 0, 0, 0, 0);
        int n = 0;
        for (Player p : level.getEntitiesOfClass(Player.class, getBoundingBox().inflate(FLARE_RADIUS), p -> p.isAlive() && !p.isSpectator() && p.hasLineOfSight(this))) {
            p.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 40, 0), this);
            n++;
        }
        return n;
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level() instanceof ServerLevel sl && isAlive() && tickCount % 10 == 0) {
            sl.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, getX(), getY() + 0.35, getZ(), 1, 0.05, 0.05, 0.05, 0);
        }
    }

    @Override protected List<TimedAttack> attacks() { return List.of(BOLT, FLARE); }
    @Override protected int deathTicks() { return 28; }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        if (state.isMoving()) return loop("fly");
        return isSulking() ? hold("sulk") : loop("idle");
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return ModSounds.CRYPT_LANTERN_CREAK.get(); }
    @Override protected SoundEvent getDeathSound() { return ModSounds.CRYPT_LANTERN_FIZZLE.get(); }
    @Override protected SoundEvent getAmbientSound() { return null; } // the idle animation creaks
}
