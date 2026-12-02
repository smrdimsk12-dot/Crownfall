package com.crownfall.entity.elf;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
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
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.List;

/**
 * Wild elves (wild-elf.md): the Thornmother's proud, graceful followers. Archers keep 12+ blocks away
 * and leap back when you close in; blade-dancers fight with two leaf blades (a quick double slash and a
 * spin that hits everything around them). They come in pairs.
 */
public class WildElfEntity extends CrownfallMob {
    public enum Variant { ARCHER, DANCER }

    /** Draw (18 ticks) then loose; the arrow flies at tick 18 and the release animation plays. */
    public static final TimedAttack SHOOT = TimedAttack.melee("bow_draw", 24, 18, 24, 1.0, 0, 20);
    public static final TimedAttack TWIN_SLASH = new TimedAttack("attack_twin_slash", 20, new int[]{7, 12}, 1.6, 0.6, 0.2, false, 10);
    public static final TimedAttack SPIN = TimedAttack.melee("attack_spin", 24, 14, 2.2, 1.0, 0.6, 30);
    public static final int LEAP_COOLDOWN = 80;
    public static final double LEAP_RANGE = 4;

    private static final EntityDataAccessor<Integer> DATA_VARIANT = SynchedEntityData.defineId(WildElfEntity.class, EntityDataSerializers.INT);
    private int leapCooldown;

    public WildElfEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "wild_elf");
        xpReward = 10;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 30)
                .add(Attributes.ATTACK_DAMAGE, 6)
                .add(Attributes.ARMOR, 2)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_VARIANT, 0);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new VariantGoal(Variant.ARCHER, 1.0, 12, 20));
        goalSelector.addGoal(2, new VariantGoal(Variant.DANCER, 1.25, 0, 0));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 12.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this, WildElfEntity.class).setAlertOthers(WildElfEntity.class));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    public Variant getVariant() { return Variant.values()[Math.floorMod(entityData.get(DATA_VARIANT), 2)]; }
    public void setVariant(Variant v) { entityData.set(DATA_VARIANT, v.ordinal()); }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setVariant(random.nextFloat() < 0.6f ? Variant.ARCHER : Variant.DANCER);
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("Variant", getVariant() == Variant.DANCER ? "dancer" : "archer");
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setVariant("dancer".equals(tag.getString("Variant")) ? Variant.DANCER : Variant.ARCHER);
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, getVariant() == Variant.DANCER ? "entities/wild_elf_dancer" : "entities/wild_elf_archer");
    }

    // ---------------------------------------------------------------- moves

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide || !isAlive()) return;
        if (leapCooldown > 0) leapCooldown--;
        LivingEntity t = getTarget();
        if (t != null && getVariant() == Variant.ARCHER && leapCooldown == 0 && onGround() && !isAttacking() && distanceTo(t) < LEAP_RANGE) leapBack(t);
    }

    /** Springs 4 to 5 blocks away from the target. */
    public void leapBack(LivingEntity from) {
        leapCooldown = LEAP_COOLDOWN;
        Vec3 away = position().subtract(from.position()).multiply(1, 0, 1);
        if (away.lengthSqr() < 1.0E-4) away = new Vec3(random.nextDouble() - 0.5, 0, random.nextDouble() - 0.5);
        away = away.normalize().scale(0.9);
        setDeltaMovement(away.x, 0.45, away.z);
        hasImpulse = true;
        triggerAnim("action", "leap_back");
    }

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (getVariant() == Variant.ARCHER) return distance <= SHOOT.reach() ? SHOOT : null;
        if (distance > TWIN_SLASH.reach()) return null;
        return random.nextInt(3) == 0 ? SPIN : TWIN_SLASH;
    }

    @Override
    protected void onHit(TimedAttack a, LivingEntity target) {
        if (a == SHOOT) {
            triggerAnim("action", "bow_release");
            Arrow arrow = new Arrow(level(), this);
            double dx = target.getX() - getX();
            double dz = target.getZ() - getZ();
            double dy = target.getY(0.33) - arrow.getY();
            arrow.shoot(dx, dy + Math.sqrt(dx * dx + dz * dz) * 0.15, dz, 2.4f, 4.0f);
            arrow.setBaseDamage(getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.45);
            level().addFreshEntity(arrow);
            return;
        }
        if (a == SPIN) {
            // The spin cuts everyone around the elf, not only the target.
            float dmg = (float) getAttributeValue(Attributes.ATTACK_DAMAGE);
            for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(a.reach()),
                    e -> e != this && !(e instanceof WildElfEntity) && e.isAlive() && (e == target || e instanceof Player))) {
                if (e.hurt(damageSources().mobAttack(this), dmg)) e.knockback(a.knockback(), getX() - e.getX(), getZ() - e.getZ());
            }
            return;
        }
        super.onHit(a, target);
    }

    @Override protected List<TimedAttack> attacks() { return List.of(SHOOT, TWIN_SLASH, SPIN); }
    @Override protected List<String> extraAnimations() { return List.of("bow_release", "leap_back"); }
    @Override protected int deathTicks() { return 28; }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        if (state.isMoving()) return isAggressive() ? loop("run") : loop("walk");
        return loop("idle");
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return null; }
    @Override protected SoundEvent getDeathSound() { return null; }

    private final class VariantGoal extends TimedAttackGoal {
        private final Variant variant;

        VariantGoal(Variant variant, double speed, double keepAway, double maxRange) {
            super(WildElfEntity.this, speed, keepAway, maxRange);
            this.variant = variant;
        }

        @Override public boolean canUse() { return getVariant() == variant && super.canUse(); }
        @Override public boolean canContinueToUse() { return getVariant() == variant && super.canContinueToUse(); }
    }
}
