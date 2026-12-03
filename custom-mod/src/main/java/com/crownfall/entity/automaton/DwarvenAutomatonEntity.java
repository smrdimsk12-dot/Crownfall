package com.crownfall.entity.automaton;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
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
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.List;

/**
 * Dwarven automatons (dwarven-automaton.md): bronze clockwork guardians of the Deepforge halls. The
 * Warden blocks hits from the front with its shield arm (an axe knocks it aside) and hammers back; the
 * Bolter keeps 8 to 16 blocks away and fires bronze bolts. Crowd one and it vents scalding steam.
 * Natural spawns stand dormant until a player comes within 6 blocks or hits one.
 */
public class DwarvenAutomatonEntity extends CrownfallMob {
    public enum Variant { WARDEN, BOLTER }

    public static final TimedAttack HAMMER = TimedAttack.blockable("hammer_strike", 24, 12, 2.2, 1.0, 0.8, 16);
    public static final TimedAttack BOLT = TimedAttack.melee("fire_bolt", 28, 16, 16, 1.0, 0, 24);
    public static final TimedAttack VENT = TimedAttack.melee("vent", 32, 16, 3.2, 0.6, 1.5, 160);
    public static final int WAKE_TICKS = 48;
    public static final double WAKE_RANGE = 6;
    public static final int BRACE_COOLDOWN = 10;

    private static final EntityDataAccessor<Integer> DATA_VARIANT = SynchedEntityData.defineId(DwarvenAutomatonEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_DORMANT = SynchedEntityData.defineId(DwarvenAutomatonEntity.class, EntityDataSerializers.BOOLEAN);
    private int wakeTicks;
    private int braceTicks;

    public DwarvenAutomatonEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "dwarven_automaton");
        xpReward = 15;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 50)
                .add(Attributes.ATTACK_DAMAGE, 9)
                .add(Attributes.ARMOR, 10)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.6)
                .add(Attributes.MOVEMENT_SPEED, 0.2)
                .add(Attributes.FOLLOW_RANGE, 24);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_VARIANT, 0);
        entityData.define(DATA_DORMANT, false);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new VariantGoal(Variant.WARDEN, 1.0, 0, 0));
        goalSelector.addGoal(2, new VariantGoal(Variant.BOLTER, 1.0, 8, 16));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.6));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 10.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this, DwarvenAutomatonEntity.class).setAlertOthers(DwarvenAutomatonEntity.class));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    public Variant getVariant() { return Variant.values()[Math.floorMod(entityData.get(DATA_VARIANT), 2)]; }
    public void setVariant(Variant v) { entityData.set(DATA_VARIANT, v.ordinal()); }
    public boolean isDormant() { return entityData.get(DATA_DORMANT); }
    public void setDormant(boolean dormant) { entityData.set(DATA_DORMANT, dormant); }
    public boolean isWaking() { return wakeTicks > 0; }
    public String textureName() { return getVariant() == Variant.BOLTER ? "automaton_bolter" : "automaton_warden"; }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setVariant(random.nextBoolean() ? Variant.WARDEN : Variant.BOLTER);
        if (reason == MobSpawnType.NATURAL || reason == MobSpawnType.CHUNK_GENERATION || reason == MobSpawnType.STRUCTURE) setDormant(true);
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("Variant", getVariant() == Variant.BOLTER ? "bolter" : "warden");
        tag.putBoolean("Dormant", isDormant());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setVariant("bolter".equals(tag.getString("Variant")) ? Variant.BOLTER : Variant.WARDEN);
        setDormant(tag.getBoolean("Dormant"));
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/dwarven_automaton");
    }

    @Override public boolean fireImmune() { return true; }
    @Override protected boolean isImmobile() { return super.isImmobile() || isDormant() || wakeTicks > 0; }
    @Override public boolean isPushable() { return !isDormant() && super.isPushable(); }
    @Override public boolean removeWhenFarAway(double distance) { return !isDormant() && super.removeWhenFarAway(distance); }

    // ---------------------------------------------------------------- waking up

    public void wake() {
        if (!isDormant()) return;
        setDormant(false);
        wakeTicks = WAKE_TICKS;
        triggerAnim("action", "wake_up");
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide || !isAlive()) return;
        if (braceTicks > 0) braceTicks--;
        if (wakeTicks > 0) wakeTicks--;
        if (isDormant()) {
            if (tickCount % 10 == 0) {
                Player p = level().getNearestPlayer(this, WAKE_RANGE);
                if (p != null && !p.isCreative() && !p.isSpectator()) wake();
            }
            return;
        }
        if (tickCount % 6 == 0 && level() instanceof ServerLevel sl && getVariant() == Variant.WARDEN) {
            sl.sendParticles(ParticleTypes.SMOKE, getX(), getY() + 2.0, getZ(), 1, 0.05, 0.05, 0.05, 0.01); // the chimney
        }
    }

    // ---------------------------------------------------------------- the Warden's shield

    /** A Warden, awake and not mid-swing, stops hits coming at its front. */
    public boolean shieldCovers(DamageSource source) {
        if (getVariant() != Variant.WARDEN || isDormant() || isAttacking() || source.is(DamageTypeTags.BYPASSES_SHIELD)) return false;
        Vec3 from = source.getSourcePosition();
        if (from == null) return false;
        Vec3 to = new Vec3(from.x - getX(), 0, from.z - getZ());
        Vec3 facing = Vec3.directionFromRotation(0, yBodyRot);
        return to.lengthSqr() < 1.0E-4 || to.normalize().dot(facing) > 0.3;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (level().isClientSide || isInvulnerableTo(source)) return super.hurt(source, amount);
        if (isDormant() && source.getEntity() != null) wake();
        Entity attacker = source.getEntity();
        if (shieldCovers(source) && !(attacker instanceof LivingEntity l && !source.isIndirect() && l.getMainHandItem().getItem() instanceof AxeItem)) {
            level().playSound(null, getX(), getY(), getZ(), SoundEvents.SHIELD_BLOCK, SoundSource.HOSTILE, 1.0f, 0.7f);
            if (source.getDirectEntity() instanceof Projectile p) p.discard();
            if (braceTicks == 0) {
                braceTicks = BRACE_COOLDOWN;
                triggerAnim("action", "shield_brace");
            }
            return false;
        }
        return super.hurt(source, amount);
    }

    // ---------------------------------------------------------------- attacks

    private int crowd() {
        return level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(VENT.reach()), p -> p.isAlive() && !p.isCreative() && !p.isSpectator()).size();
    }

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (distance <= 2.0 && (crowd() >= 2 || getHealth() < getMaxHealth() * 0.5f) && random.nextInt(3) == 0) return VENT;
        if (getVariant() == Variant.BOLTER) return distance <= BOLT.reach() && distance > 2.5 ? BOLT : distance <= 2.0 ? VENT : null;
        return distance <= HAMMER.reach() ? HAMMER : null;
    }

    @Override
    protected void onHit(TimedAttack a, LivingEntity target) {
        if (a == VENT) {
            float dmg = (float) (getAttributeValue(Attributes.ATTACK_DAMAGE) * a.damage());
            for (LivingEntity e : level().getEntitiesOfClass(LivingEntity.class, getBoundingBox().inflate(a.reach(), 1, a.reach()),
                    e -> e != this && e.isAlive() && !(e instanceof DwarvenAutomatonEntity))) {
                if (e.hurt(damageSources().mobAttack(this), dmg)) {
                    e.setSecondsOnFire(3);
                    e.knockback(a.knockback(), getX() - e.getX(), getZ() - e.getZ());
                }
            }
            if (level() instanceof ServerLevel sl) sl.sendParticles(ParticleTypes.CLOUD, getX(), getY() + 0.8, getZ(), 40, 1.5, 0.4, 1.5, 0.08);
            return;
        }
        if (a == BOLT) {
            Arrow bolt = new Arrow(level(), this);
            double dx = target.getX() - getX();
            double dy = target.getY(0.33) - bolt.getY();
            double dz = target.getZ() - getZ();
            double flat = Math.sqrt(dx * dx + dz * dz);
            float speed = 2.2f;
            bolt.shoot(dx, dy + flat * 0.1, dz, speed, 3.0f);
            bolt.setBaseDamage(getAttributeValue(Attributes.ATTACK_DAMAGE) * 0.8 / speed);
            bolt.pickup = AbstractArrow.Pickup.DISALLOWED;
            level().addFreshEntity(bolt);
            return;
        }
        super.onHit(a, target);
    }

    @Override protected List<TimedAttack> attacks() { return List.of(HAMMER, BOLT, VENT); }
    @Override protected List<String> extraAnimations() { return List.of("shield_brace", "wake_up"); }
    @Override protected boolean hasHurtAnimation() { return false; }
    @Override protected int deathTicks() { return 40; }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        return state.isMoving() ? loop("walk") : loop("idle");
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.IRON_GOLEM_HURT; }
    @Override protected SoundEvent getDeathSound() { return null; }
    @Override public float getVoicePitch() { return 1.4f; }

    /** Each variant fights its own way; the Bolter keeps its distance. */
    private final class VariantGoal extends TimedAttackGoal {
        private final Variant variant;

        VariantGoal(Variant variant, double speed, double keepAway, double maxRange) {
            super(DwarvenAutomatonEntity.this, speed, keepAway, maxRange);
            this.variant = variant;
        }

        @Override public boolean canUse() { return getVariant() == variant && !isDormant() && super.canUse(); }
        @Override public boolean canContinueToUse() { return getVariant() == variant && !isDormant() && super.canContinueToUse(); }
    }
}
