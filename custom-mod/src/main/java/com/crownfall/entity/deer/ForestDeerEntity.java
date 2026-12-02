package com.crownfall.entity.deer;

import com.crownfall.Crownfall;
import com.crownfall.entity.CrownfallAnimations;
import com.crownfall.registry.ModEntities;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntitySelector;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.AvoidEntityGoal;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowParentGoal;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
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

import java.util.EnumSet;
import java.util.function.Predicate;

/**
 * Forest deer (forest-deer.md): herds of stags, does and fawns at forest edges. They graze, sleep at
 * night, lift their heads when a player walks within 16 blocks and bolt within 8 (3 if the player
 * sneaks). A stag may stand its ground and bellow first. Breeds with wheat; fawns are the babies.
 */
public class ForestDeerEntity extends Animal implements GeoEntity {
    public static final double ALERT_RANGE = 16;
    public static final float FLEE_RANGE = 8;
    public static final float SNEAK_FLEE_RANGE = 3;

    private static final EntityDataAccessor<Boolean> DATA_STAG = SynchedEntityData.defineId(ForestDeerEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Integer> DATA_MOOD = SynchedEntityData.defineId(ForestDeerEntity.class, EntityDataSerializers.INT);
    private static final int CALM = 0, ALERT = 1, GRAZING = 2, SLEEPING = 3;

    private static final Predicate<LivingEntity> SCARY = e -> EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(e) && !e.isDiscrete();
    private static final Predicate<LivingEntity> SNEAKING = e -> EntitySelector.NO_CREATIVE_OR_SPECTATOR.test(e) && e.isDiscrete();

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private int moodTicks;

    public ForestDeerEntity(EntityType<? extends Animal> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createMobAttributes()
                .add(Attributes.MAX_HEALTH, 14)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FOLLOW_RANGE, 20);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_STAG, false);
        entityData.define(DATA_MOOD, CALM);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new PanicGoal(this, 2.0));
        goalSelector.addGoal(2, new AvoidEntityGoal<>(this, Player.class, FLEE_RANGE, 1.6, 2.1, SCARY));
        goalSelector.addGoal(2, new AvoidEntityGoal<>(this, Player.class, SNEAK_FLEE_RANGE, 1.6, 2.1, SNEAKING));
        goalSelector.addGoal(3, new BreedGoal(this, 1.0));
        goalSelector.addGoal(4, new TemptGoal(this, 1.1, Ingredient.of(Items.WHEAT), false));
        goalSelector.addGoal(5, new FollowParentGoal(this, 1.1));
        goalSelector.addGoal(6, new RestGoal());
        goalSelector.addGoal(7, new WaterAvoidingRandomStrollGoal(this, 0.9));
    }

    // ---------------------------------------------------------------- variant and mood

    public boolean isStag() { return entityData.get(DATA_STAG); }
    public void setStag(boolean stag) { entityData.set(DATA_STAG, stag); }

    /** Texture name: forest_deer_stag, _doe or _fawn. */
    public String textureName() { return isBaby() ? "forest_deer_fawn" : isStag() ? "forest_deer_stag" : "forest_deer_doe"; }

    public boolean isAlert() { return entityData.get(DATA_MOOD) == ALERT; }
    public boolean isGrazing() { return entityData.get(DATA_MOOD) == GRAZING; }
    public boolean isSleeping() { return entityData.get(DATA_MOOD) == SLEEPING; }

    private void setMood(int mood) { entityData.set(DATA_MOOD, mood); }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setStag(random.nextFloat() < 0.35f);
        if (data instanceof AgeableMobGroupData) {
            // The rest of the herd: some fawns.
            return super.finalizeSpawn(level, difficulty, reason, data, tag);
        }
        return super.finalizeSpawn(level, difficulty, reason, new AgeableMobGroupData(0.25f), tag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Stag", isStag());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setStag(tag.getBoolean("Stag"));
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/forest_deer");
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide || !isAlive()) return;
        int mood = entityData.get(DATA_MOOD);
        if (mood == SLEEPING || mood == GRAZING) return; // RestGoal runs those
        Player near = level().getNearestPlayer(getX(), getY(), getZ(), ALERT_RANGE, e -> e instanceof LivingEntity l && SCARY.test(l));
        boolean moving = getDeltaMovement().horizontalDistanceSqr() > 0.002;
        if (near != null && !moving) {
            if (mood != ALERT) {
                setMood(ALERT);
                if (isStag() && !isBaby() && random.nextInt(3) == 0) triggerAnim("action", "stag_challenge");
            }
            getLookControl().setLookAt(near, 30, 30);
        } else if (mood == ALERT) {
            setMood(CALM);
        }
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        boolean hurt = super.hurt(source, amount);
        if (hurt && !level().isClientSide) {
            setMood(CALM);
            if (isAlive()) triggerAnim("hurt", "hurt");
        }
        return hurt;
    }

    // ---------------------------------------------------------------- breeding

    @Override
    public boolean isFood(ItemStack stack) { return stack.is(Items.WHEAT); }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
        ForestDeerEntity fawn = ModEntities.FOREST_DEER.get().create(level);
        if (fawn != null) fawn.setStag(random.nextBoolean());
        return fawn;
    }

    // ---------------------------------------------------------------- death

    @Override
    protected void tickDeath() {
        ++deathTime;
        if (deathTime >= 28 && !level().isClientSide && !isRemoved()) {
            level().broadcastEntityEvent(this, (byte) 60);
            remove(RemovalReason.KILLED);
        }
    }

    @Override protected SoundEvent getAmbientSound() { return null; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.GOAT_HURT; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.GOAT_DEATH; }
    @Override public float getVoicePitch() { return super.getVoicePitch() * (isBaby() ? 1.3f : 0.9f); }

    // ---------------------------------------------------------------- GeckoLib

    private static RawAnimation anim(String name, boolean loop) {
        String full = "animation.forest_deer." + name;
        return loop ? RawAnimation.begin().thenLoop(full) : RawAnimation.begin().thenPlayAndHold(full);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<ForestDeerEntity>(this, "base", 5, state -> {
            if (isDeadOrDying()) return state.setAndContinue(anim("death", false));
            if (state.isMoving()) {
                boolean running = getDeltaMovement().horizontalDistanceSqr() > 0.02;
                return state.setAndContinue(anim(running ? "run" : "walk", true));
            }
            if (isSleeping()) return state.setAndContinue(anim("sleep", true));
            if (isGrazing()) return state.setAndContinue(anim("graze", true));
            if (isAlert()) return state.setAndContinue(anim("alert", false));
            return state.setAndContinue(anim("idle", true));
        }).setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
        controllers.add(new AnimationController<>(this, "hurt", 0, state -> PlayState.STOP)
                .triggerableAnim("hurt", RawAnimation.begin().thenPlay("animation.forest_deer.hurt")));
        controllers.add(new AnimationController<>(this, "action", 3, state -> PlayState.STOP)
                .triggerableAnim("stag_challenge", RawAnimation.begin().thenPlay("animation.forest_deer.stag_challenge")));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }

    // ---------------------------------------------------------------- grazing and sleep

    /** Stands still to graze for a few seconds, or lies down to sleep through the night. */
    private final class RestGoal extends Goal {
        RestGoal() { setFlags(EnumSet.of(Flag.MOVE, Flag.LOOK, Flag.JUMP)); }

        @Override
        public boolean canUse() {
            if (!onGround() || isInWater() || isAlert() || getTarget() != null || isInLove()) return false;
            if (!level().isDay()) return random.nextInt(60) == 0;
            return random.nextInt(250) == 0;
        }

        @Override
        public boolean canContinueToUse() {
            if (moodTicks <= 0 || getLastHurtByMob() != null && tickCount - getLastHurtByMobTimestamp() < 100) return false;
            if (isSleeping()) {
                return !level().isDay() && level().getNearestPlayer(getX(), getY(), getZ(), FLEE_RANGE, e -> e instanceof LivingEntity l && SCARY.test(l)) == null;
            }
            return level().getNearestPlayer(getX(), getY(), getZ(), ALERT_RANGE, e -> e instanceof LivingEntity l && SCARY.test(l)) == null;
        }

        @Override
        public void start() {
            getNavigation().stop();
            if (!level().isDay()) {
                setMood(SLEEPING);
                moodTicks = 2400;
            } else {
                setMood(GRAZING);
                moodTicks = 60 + random.nextInt(80);
            }
        }

        @Override public void tick() { moodTicks--; }

        @Override
        public void stop() {
            setMood(CALM);
            moodTicks = 0;
        }
    }
}
