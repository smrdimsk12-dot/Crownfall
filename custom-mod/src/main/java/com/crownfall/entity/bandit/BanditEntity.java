package com.crownfall.entity.bandit;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import com.crownfall.entity.CrownfallAnimations;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityDimensions;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.Pose;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.animal.IronGolem;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.RangedAttackMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

/**
 * A Free Company bandit (bandit.md). Raiders slash, rogues stab and flank, brutes slam, archers keep
 * their distance. The first bandit to spot a player whistles and nearby bandits join the fight.
 */
public class BanditEntity extends Monster implements GeoEntity, RangedAttackMob {
    private static final EntityDataAccessor<Integer> DATA_VARIANT = SynchedEntityData.defineId(BanditEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_DRAWING = SynchedEntityData.defineId(BanditEntity.class, EntityDataSerializers.BOOLEAN);
    public static final int DEATH_TICKS = 24; // death animation: 1.2 s

    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.bandit.idle");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("animation.bandit.walk");
    private static final RawAnimation RUN = RawAnimation.begin().thenLoop("animation.bandit.run");
    private static final RawAnimation DEATH = RawAnimation.begin().thenPlayAndHold("animation.bandit.death");
    private static final RawAnimation BOW_DRAW = RawAnimation.begin().thenPlayAndHold("animation.bandit.bow_draw");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    /** Set once this bandit has whistled, so each bandit calls for help at most once. */
    boolean hasCalledForHelp;

    public BanditEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 8;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 22.0)
                .add(Attributes.ATTACK_DAMAGE, 4.0)
                .add(Attributes.MOVEMENT_SPEED, 0.26)
                .add(Attributes.ARMOR, 2.0)
                .add(Attributes.FOLLOW_RANGE, 32.0);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_VARIANT, 0);
        entityData.define(DATA_DRAWING, false);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new BanditCallForHelpGoal(this));
        goalSelector.addGoal(2, new BanditMeleeGoal(this));
        goalSelector.addGoal(2, new BanditBowGoal(this));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.8));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 10.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this, BanditEntity.class).setAlertOthers(BanditEntity.class));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
        targetSelector.addGoal(3, new NearestAttackableTargetGoal<>(this, IronGolem.class, true));
    }

    // ---------------------------------------------------------------- variant

    public BanditVariant getVariant() {
        return BanditVariant.byOrdinal(entityData.get(DATA_VARIANT));
    }

    public void setVariant(BanditVariant variant) {
        entityData.set(DATA_VARIANT, variant.ordinal());
        applyVariantStats(variant);
        refreshDimensions();
    }

    private void applyVariantStats(BanditVariant v) {
        var cfg = CrownfallConfig.COMMON;
        double hp = switch (v) {
            case RAIDER -> cfg.banditHealthRaider.get();
            case ARCHER -> cfg.banditHealthArcher.get();
            case ROGUE -> cfg.banditHealthRogue.get();
            case BRUTE -> cfg.banditHealthBrute.get();
        };
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(hp);
        getAttribute(Attributes.ATTACK_DAMAGE).setBaseValue(v.damage);
        getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(v.speed);
        getAttribute(Attributes.ARMOR).setBaseValue(v.armor);
        getAttribute(Attributes.KNOCKBACK_RESISTANCE).setBaseValue(v.knockbackResistance);
    }

    public static BanditVariant randomVariant(net.minecraft.util.RandomSource random) {
        int total = 0;
        for (BanditVariant v : BanditVariant.values()) total += v.weight;
        int r = random.nextInt(total);
        for (BanditVariant v : BanditVariant.values()) {
            r -= v.weight;
            if (r < 0) return v;
        }
        return BanditVariant.RAIDER;
    }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        SpawnGroupData result = super.finalizeSpawn(level, difficulty, reason, data, tag);
        setVariant(randomVariant(random));
        setHealth(getMaxHealth());
        return result;
    }

    @Override
    public void onSyncedDataUpdated(EntityDataAccessor<?> key) {
        super.onSyncedDataUpdated(key);
        if (DATA_VARIANT.equals(key)) refreshDimensions();
    }

    @Override
    public EntityDimensions getDimensions(Pose pose) {
        return super.getDimensions(pose).scale(getVariant().scale);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("Variant", getVariant().id());
        tag.putBoolean("CalledForHelp", hasCalledForHelp);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Variant")) setVariant(BanditVariant.byId(tag.getString("Variant")));
        hasCalledForHelp = tag.getBoolean("CalledForHelp");
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/bandit/" + getVariant().id());
    }

    // ---------------------------------------------------------------- archery

    public boolean isDrawing() {
        return entityData.get(DATA_DRAWING);
    }

    public void setDrawing(boolean drawing) {
        entityData.set(DATA_DRAWING, drawing);
    }

    @Override
    public void performRangedAttack(LivingEntity target, float power) {
        AbstractArrow arrow = ProjectileUtil.getMobArrow(this, new ItemStack(Items.ARROW), power);
        double dx = target.getX() - getX();
        double dy = target.getY(0.3333) - arrow.getY();
        double dz = target.getZ() - getZ();
        double d = Math.sqrt(dx * dx + dz * dz);
        arrow.shoot(dx, dy + d * 0.2, dz, 1.6f, 14 - level().getDifficulty().getId() * 4);
        arrow.pickup = AbstractArrow.Pickup.DISALLOWED;
        level().addFreshEntity(arrow);
    }

    // ---------------------------------------------------------------- combat feedback

    @Override
    public boolean hurt(DamageSource source, float amount) {
        boolean hurt = super.hurt(source, amount);
        if (hurt && !level().isClientSide && isAlive()) triggerAnim("hurt", "hurt");
        return hurt;
    }

    @Override
    public void die(DamageSource source) {
        super.die(source);
        setDrawing(false);
        if (!level().isClientSide) stopTriggeredAnimation("action", null);
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        if (deathTime >= DEATH_TICKS && !level().isClientSide && !isRemoved()) {
            level().broadcastEntityEvent(this, (byte) 60); // puff of smoke
            remove(RemovalReason.KILLED);
        }
    }

    @Override protected SoundEvent getAmbientSound() { return SoundEvents.PILLAGER_AMBIENT; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.PILLAGER_HURT; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.PILLAGER_DEATH; }

    // ---------------------------------------------------------------- GeckoLib

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "base", 4, state -> {
            if (isDeadOrDying()) return state.setAndContinue(DEATH);
            if (isDrawing()) return state.setAndContinue(BOW_DRAW);
            if (state.isMoving()) return state.setAndContinue(isAggressive() ? RUN : WALK);
            return state.setAndContinue(IDLE);
        }));
        controllers.add(new AnimationController<>(this, "hurt", 0, state -> PlayState.STOP)
                .triggerableAnim("hurt", RawAnimation.begin().thenPlay("animation.bandit.hurt")));
        controllers.add(new AnimationController<>(this, "action", 1, state -> PlayState.STOP)
                .triggerableAnim("attack_slash", RawAnimation.begin().thenPlay("animation.bandit.attack_slash"))
                .triggerableAnim("attack_heavy", RawAnimation.begin().thenPlay("animation.bandit.attack_heavy"))
                .triggerableAnim("attack_stab", RawAnimation.begin().thenPlay("animation.bandit.attack_stab"))
                .triggerableAnim("bow_release", RawAnimation.begin().thenPlay("animation.bandit.bow_release"))
                .triggerableAnim("call_for_help", RawAnimation.begin().thenPlay("animation.bandit.call_for_help"))
                .setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
