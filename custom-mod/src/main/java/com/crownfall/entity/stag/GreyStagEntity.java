package com.crownfall.entity.stag;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ExperienceOrb;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.animal.Animal;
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
 * The Grey Stag (grey-stag.md): a rare forest spirit seen at dawn and dusk. Neutral: it watches you
 * and only fights if attacked. It charges, rears and stamps, and calls on the forest's spirits to mend
 * it once below 60 % health. Beaten, it doesn't die: it bows its head and fades away, leaving its
 * gifts (loot) behind.
 */
public class GreyStagEntity extends CrownfallMob {
    public static final TimedAttack CHARGE = TimedAttack.melee("charge", 32, 22, 2.5, 1.2, 2.0, 30);
    public static final TimedAttack STOMP = TimedAttack.melee("rear_stomp", 36, 24, 3.0, 1.0, 1.0, 30);
    public static final TimedAttack CALL = TimedAttack.melee("call_spirits", 48, 32, 64, 0, 0, 20);
    public static final int BOW_TICKS = 40, FADE_TICKS = 60;
    public static final double WATCH_RANGE = 16;

    private static final EntityDataAccessor<Boolean> DATA_BEATEN = SynchedEntityData.defineId(GreyStagEntity.class, EntityDataSerializers.BOOLEAN);
    private int beatenTicks;
    private boolean called;
    @Nullable private DamageSource lastBlow;

    public GreyStagEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "grey_stag");
        xpReward = 0; // given when it fades
        setMaxUpStep(1.0f);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 150)
                .add(Attributes.ATTACK_DAMAGE, 10)
                .add(Attributes.ARMOR, 6)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.8)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_BEATEN, false);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new TimedAttackGoal(this, 1.3));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.6));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this)); // neutral: only answers an attack
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/grey_stag");
    }

    /** Rare: appears only around dawn and dusk, on grass, in the open. */
    public static boolean checkStagSpawnRules(EntityType<GreyStagEntity> type, ServerLevelAccessor level, MobSpawnType reason,
                                              BlockPos pos, RandomSource random) {
        if (reason == MobSpawnType.SPAWNER) return true;
        long time = level.getLevel().getDayTime() % 24000;
        boolean twilight = (time >= 22500 || time <= 1500) || (time >= 11500 && time <= 13500);
        return twilight && Animal.checkAnimalSpawnRules(null, level, reason, pos, random)
                && level.getEntitiesOfClass(GreyStagEntity.class, new net.minecraft.world.phys.AABB(pos).inflate(128)).isEmpty();
    }

    @Override public boolean removeWhenFarAway(double distance) { return !isBeaten() && getTarget() == null && distance > 128 * 128; }
    @Override public boolean shouldDespawnInPeaceful() { return false; }

    // ---------------------------------------------------------------- being beaten

    public boolean isBeaten() { return entityData.get(DATA_BEATEN); }

    @Override
    protected void actuallyHurt(DamageSource source, float amount) {
        super.actuallyHurt(source, amount);
        if (getHealth() <= 0 && !isBeaten()) {
            lastBlow = source;
            setHealth(1);
            stopAttack();
            entityData.set(DATA_BEATEN, true);
            beatenTicks = 0;
            triggerAnim("action", "bow");
        }
    }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        if (isBeaten() && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return true;
        return super.isInvulnerableTo(source);
    }

    @Override protected boolean isImmobile() { return super.isImmobile() || isBeaten(); }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide || !isAlive()) return;
        if (isBeaten()) {
            beatenTicks++;
            setTarget(null);
            if (beatenTicks == BOW_TICKS) triggerAnim("action", "fade");
            if (beatenTicks >= BOW_TICKS + FADE_TICKS) fadeAway();
            return;
        }
        // Watches players who come close, but leaves them be.
        if (getTarget() == null) {
            Player p = level().getNearestPlayer(getX(), getY(), getZ(), WATCH_RANGE, EntitySelector.NO_CREATIVE_OR_SPECTATOR);
            if (p != null) {
                getNavigation().stop();
                getLookControl().setLookAt(p, 20, 20);
            }
        }
    }

    /** Drops its loot and experience as if killed, then vanishes in a shimmer. */
    private void fadeAway() {
        DamageSource src = lastBlow != null ? lastBlow : damageSources().generic();
        if (lastHurtByPlayerTime > 0 || lastBlow != null) {
            dropFromLootTable(src, lastHurtByPlayer != null);
            if (level() instanceof ServerLevel sl) ExperienceOrb.award(sl, position(), 60);
        }
        if (level() instanceof ServerLevel sl) {
            sl.sendParticles(ParticleTypes.END_ROD, getX(), getY() + 1.5, getZ(), 60, 0.8, 1.2, 0.8, 0.02);
            sl.playSound(null, blockPosition(), SoundEvents.AMETHYST_BLOCK_RESONATE, getSoundSource(), 1.0f, 0.8f);
        }
        discard();
    }

    // ---------------------------------------------------------------- attacks

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (!called && getHealth() < getMaxHealth() * 0.6f) return CALL;
        if (distance <= STOMP.reach() && random.nextBoolean()) return STOMP;
        if (distance <= 10) return CHARGE;
        return null;
    }

    @Override
    public void startAttack(TimedAttack a) {
        if (a == CALL) called = true;
        super.startAttack(a);
    }

    @Override
    public void tickAttack(@Nullable LivingEntity target) {
        // The charge: lunges at the target between the wind-up and the impact.
        if (currentAttack() == CHARGE && target != null && attackTick() >= 12 && attackTick() < 22) {
            Vec3 to = target.position().subtract(position()).multiply(1, 0, 1);
            if (to.lengthSqr() > 1.5) setDeltaMovement(to.normalize().scale(0.55).add(0, getDeltaMovement().y, 0));
        }
        super.tickAttack(target);
    }

    @Override
    protected void onHit(TimedAttack a, LivingEntity target) {
        if (a == CALL) {
            // The forest's spirits mend it.
            addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 1));
            addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 200, 0));
            if (level() instanceof ServerLevel sl) sl.sendParticles(ParticleTypes.END_ROD, getX(), getY() + 2, getZ(), 40, 2, 1, 2, 0.02);
            return;
        }
        if (a == STOMP) {
            float dmg = (float) (getAttributeValue(Attributes.ATTACK_DAMAGE) * a.damage());
            for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(a.reach(), 1, a.reach()),
                    e -> e != this && e.isAlive() && (e == target || e instanceof Player))) {
                if (e.hurt(damageSources().mobAttack(this), dmg)) e.knockback(a.knockback(), getX() - e.getX(), getZ() - e.getZ());
            }
            return;
        }
        super.onHit(a, target);
    }

    @Override protected List<TimedAttack> attacks() { return List.of(CHARGE, STOMP, CALL); }
    @Override protected List<String> extraAnimations() { return List.of("bow", "fade"); }
    @Override protected boolean playsHurtAnimation() { return !isBeaten() && !isAttacking(); }
    @Override protected int deathTicks() { return 20; }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        if (isBeaten()) return hold("bow");
        if (state.isMoving()) return getDeltaMovement().horizontalDistanceSqr() > 0.02 ? loop("run") : loop("walk");
        return loop("idle");
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.GOAT_HURT; }
    @Override protected SoundEvent getDeathSound() { return null; }
}
