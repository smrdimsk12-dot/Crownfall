package com.crownfall.entity.coralknight;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import com.crownfall.registry.ModItems;
import com.crownfall.registry.ModSounds;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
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
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.AxeItem;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.List;

/**
 * Coral knights (coral-knight.md): Port Halcyon's drowned harbour guard, still at their posts on the
 * sea floor. Shellguards block frontal hits with a scallop shield (an axe gets through) and slash with
 * a cutlass; pikemen thrust from long reach and hook players in. Every strike glints first. They
 * salute, and leave alone, anyone who carries the Shard of Water: the King's war is over for them.
 */
public class CoralKnightEntity extends CrownfallMob {
    public enum Variant { SHELLGUARD, PIKEMAN }

    public static final TimedAttack SLASH = TimedAttack.blockable("cutlass_slash", 20, 10, 2.0, 1.0, 0.3, 14);
    public static final TimedAttack THRUST = TimedAttack.blockable("pike_thrust", 22, 12, 3.4, 1.0, 0.2, 16);
    public static final TimedAttack HOOK = TimedAttack.melee("pike_hook", 28, 14, 4.5, 0.5, 0, 80);
    public static final int BLOCK_TICKS = 16;
    public static final int SALUTE_COOLDOWN = 600;

    private static final EntityDataAccessor<Integer> DATA_VARIANT = SynchedEntityData.defineId(CoralKnightEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_BLOCKING = SynchedEntityData.defineId(CoralKnightEntity.class, EntityDataSerializers.BOOLEAN);

    private int blockTicks;
    private int saluteCooldown;

    public CoralKnightEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "coral_knight");
        xpReward = 14;
    }

    /** Like a drowned: dark water over a solid floor (they walk the sea bed). */
    public static boolean checkCoralKnightSpawnRules(net.minecraft.world.entity.EntityType<CoralKnightEntity> type, net.minecraft.world.level.ServerLevelAccessor level,
                                                     net.minecraft.world.entity.MobSpawnType reason, net.minecraft.core.BlockPos pos, net.minecraft.util.RandomSource random) {
        if (level.getDifficulty() == net.minecraft.world.Difficulty.PEACEFUL) return false;
        if (reason == net.minecraft.world.entity.MobSpawnType.SPAWNER) return true;
        return level.getFluidState(pos).is(net.minecraft.tags.FluidTags.WATER)
                && level.getBlockState(pos.below()).isFaceSturdy(level, pos.below(), net.minecraft.core.Direction.UP)
                && net.minecraft.world.entity.monster.Monster.isDarkEnoughToSpawn(level, pos, random);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 60)
                .add(Attributes.ATTACK_DAMAGE, 10)
                .add(Attributes.ARMOR, 10)
                .add(Attributes.ARMOR_TOUGHNESS, 2)
                .add(Attributes.MOVEMENT_SPEED, 0.24)
                .add(Attributes.FOLLOW_RANGE, 24)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.4);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_VARIANT, 0);
        entityData.define(DATA_BLOCKING, false);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(2, new TimedAttackGoal(this, 1.0));
        goalSelector.addGoal(5, new RandomStrollGoal(this, 0.6));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false, p -> !carriesShard(p)));
    }

    /** The Shard of Water anywhere in the inventory: the King is at rest, and so are they. */
    public static boolean carriesShard(LivingEntity e) {
        return e instanceof Player p && p.getInventory().contains(ModItems.SHARD_OF_WATER.get().getDefaultInstance());
    }

    @Override public MobType getMobType() { return MobType.UNDEAD; }
    @Override public boolean canBreatheUnderwater() { return true; }
    @Override public boolean isPushedByFluid() { return false; } // they walk on the sea floor

    public Variant getVariant() { return Variant.values()[Math.floorMod(entityData.get(DATA_VARIANT), 2)]; }
    public void setVariant(Variant v) { entityData.set(DATA_VARIANT, v.ordinal()); }
    public boolean isBlocking() { return entityData.get(DATA_BLOCKING); }
    public String textureName() { return getVariant() == Variant.PIKEMAN ? "coral_knight_pikeman" : "coral_knight_shellguard"; }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setVariant(random.nextBoolean() ? Variant.SHELLGUARD : Variant.PIKEMAN);
        if (reason == MobSpawnType.STRUCTURE) setPersistenceRequired(); // guards at their posts
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("Variant", getVariant() == Variant.PIKEMAN ? "pikeman" : "shellguard");
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setVariant("pikeman".equals(tag.getString("Variant")) ? Variant.PIKEMAN : Variant.SHELLGUARD);
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/coral_knight");
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide || !isAlive()) return;
        if (blockTicks > 0 && --blockTicks == 0) entityData.set(DATA_BLOCKING, false);
        if (saluteCooldown > 0) saluteCooldown--;
        if (getTarget() instanceof Player p && carriesShard(p) && getLastHurtByMob() != p) setTarget(null);
        if (saluteCooldown == 0 && getTarget() == null && tickCount % 20 == 0) {
            Player near = level().getNearestPlayer(this, 8);
            if (near != null && carriesShard(near)) {
                saluteCooldown = SALUTE_COOLDOWN;
                getLookControl().setLookAt(near);
                triggerAnim("action", "salute");
            }
        }
    }

    // ---------------------------------------------------------------- the shell shield

    /** A Shellguard, not mid-swing, stops hits coming at its front. Public for GameTests. */
    public boolean shieldCovers(DamageSource source) {
        if (getVariant() != Variant.SHELLGUARD || isAttacking() || source.is(DamageTypeTags.BYPASSES_SHIELD) || source.is(DamageTypeTags.BYPASSES_ARMOR)) return false;
        Vec3 from = source.getSourcePosition();
        if (from == null) return false;
        Vec3 to = new Vec3(from.x - getX(), 0, from.z - getZ());
        Vec3 facing = Vec3.directionFromRotation(0, yBodyRot);
        return to.lengthSqr() < 1.0E-4 || to.normalize().dot(facing) > 0.35;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (level().isClientSide || isInvulnerableTo(source)) return super.hurt(source, amount);
        Entity attacker = source.getEntity();
        if (shieldCovers(source) && !(attacker instanceof LivingEntity l && !source.isIndirect() && l.getMainHandItem().getItem() instanceof AxeItem)) {
            level().playSound(null, getX(), getY(), getZ(), SoundEvents.SHIELD_BLOCK, SoundSource.HOSTILE, 1.0f, 1.1f);
            entityData.set(DATA_BLOCKING, true);
            blockTicks = BLOCK_TICKS;
            if (attacker instanceof LivingEntity l && getTarget() == null) setTarget(l);
            return false;
        }
        return super.hurt(source, amount);
    }

    // ---------------------------------------------------------------- attacks

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (getVariant() == Variant.SHELLGUARD) return distance <= SLASH.reach() ? SLASH : null;
        if (distance > 3.0 && distance <= HOOK.reach() && attackReadyFor(HOOK)) return HOOK;
        return distance <= THRUST.reach() ? THRUST : null;
    }

    private int hookCooldown;

    private boolean attackReadyFor(TimedAttack a) { return a != HOOK || hookCooldown <= 0; }

    @Override
    public void startAttack(TimedAttack a) {
        entityData.set(DATA_BLOCKING, false);
        blockTicks = 0;
        if (a == HOOK) hookCooldown = HOOK.cooldown();
        super.startAttack(a);
    }

    @Override
    public void tickAttack(@Nullable LivingEntity target) {
        if (hookCooldown > 0) hookCooldown--;
        super.tickAttack(target);
    }

    @Override
    protected void onHit(TimedAttack a, LivingEntity target) {
        super.onHit(a, target);
        if (a == HOOK && target.isAlive() && distanceTo(target) <= HOOK.reach() + 0.5) {
            // The boarding hook drags the target in to the pike's point.
            Vec3 pull = position().subtract(target.position()).normalize().scale(0.9);
            target.setDeltaMovement(pull.x, 0.2, pull.z);
            target.hurtMarked = true;
        }
    }

    @Override protected List<TimedAttack> attacks() { return List.of(SLASH, THRUST, HOOK); }
    @Override protected List<String> extraAnimations() { return List.of("salute"); }
    @Override protected int deathTicks() { return 36; }
    @Override protected boolean hasHurtAnimation() { return false; }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        if (isBlocking()) return hold("shell_block");
        if (state.isMoving()) return loop("walk");
        return isPersistenceRequired() && getTarget() == null ? loop("stand_guard") : loop("idle");
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.DROWNED_HURT_WATER; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.DROWNED_DEATH_WATER; }
    @Override protected SoundEvent getAmbientSound() { return null; } // the idle animation bubbles
    @Override protected void playStepSound(net.minecraft.core.BlockPos pos, net.minecraft.world.level.block.state.BlockState state) {
        playSound(ModSounds.CORAL_KNIGHT_STEP.get(), 0.4f, 1.0f);
    }
}
