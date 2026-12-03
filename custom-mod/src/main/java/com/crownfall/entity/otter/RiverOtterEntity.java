package com.crownfall.entity.otter;

import com.crownfall.Crownfall;
import com.crownfall.entity.CrownfallAnimations;
import com.crownfall.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.BreedGoal;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.FollowOwnerGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.PanicGoal;
import net.minecraft.world.entity.ai.goal.SitWhenOrderedToGoal;
import net.minecraft.world.entity.ai.goal.TemptGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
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
 * River otters (river-otter.md): playful river animals. They swim and float on their backs, play with
 * pebbles, and can be tamed with raw fish (1 in 3). A tamed otter follows you, sits when told, and now
 * and then brings you a fish (or, rarely, something shiny). 5 % are the pale cream variant.
 */
public class RiverOtterEntity extends TamableAnimal implements GeoEntity {
    public static final int GIFT_MIN_TICKS = 6000;
    private static final Ingredient FISH = Ingredient.of(Items.COD, Items.SALMON);
    private static final EntityDataAccessor<Boolean> DATA_PALE = SynchedEntityData.defineId(RiverOtterEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_PEBBLE = SynchedEntityData.defineId(RiverOtterEntity.class, EntityDataSerializers.BOOLEAN);
    public static final int PEBBLE_TICKS = 48;

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private int giftTimer = GIFT_MIN_TICKS;
    private int pebbleTicks;

    public RiverOtterEntity(EntityType<? extends TamableAnimal> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Animal.createMobAttributes().add(Attributes.MAX_HEALTH, 10).add(Attributes.MOVEMENT_SPEED, 0.3);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_PALE, false);
        entityData.define(DATA_PEBBLE, false);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new PanicGoal(this, 1.6));
        goalSelector.addGoal(2, new SitWhenOrderedToGoal(this));
        goalSelector.addGoal(3, new BreedGoal(this, 1.0));
        goalSelector.addGoal(4, new TemptGoal(this, 1.1, FISH, false));
        goalSelector.addGoal(5, new FollowOwnerGoal(this, 1.2, 8, 3, false));
        goalSelector.addGoal(6, new WaterAvoidingRandomStrollGoal(this, 0.9));
        goalSelector.addGoal(7, new LookAtPlayerGoal(this, Player.class, 6.0f));
    }

    public boolean isPale() { return entityData.get(DATA_PALE); }
    public void setPale(boolean pale) { entityData.set(DATA_PALE, pale); }
    /** The pebble bone shows only while it plays with one. */
    public boolean hasPebble() { return entityData.get(DATA_PEBBLE); }
    public String textureName() { return isPale() ? "river_otter_pale" : "river_otter"; }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setPale(random.nextFloat() < 0.05f);
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Pale", isPale());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setPale(tag.getBoolean("Pale"));
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/river_otter");
    }

    /** Near water: on grass, sand or gravel by a river or lake. */
    public static boolean checkOtterSpawnRules(EntityType<RiverOtterEntity> type, LevelAccessor level, MobSpawnType reason,
                                               BlockPos pos, RandomSource random) {
        if (reason == MobSpawnType.SPAWNER) return true;
        boolean water = false;
        for (BlockPos p : BlockPos.betweenClosed(pos.offset(-3, -2, -3), pos.offset(3, 1, 3))) {
            // During world generation the level is a one-chunk region: reading outside it crashes the server.
            if (!level.hasChunk(p.getX() >> 4, p.getZ() >> 4)) continue;
            if (level.getFluidState(p).is(FluidTags.WATER)) {
                water = true;
                break;
            }
        }
        return water && level.getBlockState(pos.below()).isSolid() && level.getRawBrightness(pos, 0) > 8;
    }

    @Override public boolean canBreatheUnderwater() { return true; }
    @Override public boolean isFood(ItemStack stack) { return FISH.test(stack); }

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!isTame() && FISH.test(stack)) {
            if (!player.getAbilities().instabuild) stack.shrink(1);
            if (!level().isClientSide) {
                if (random.nextInt(3) == 0 && !net.minecraftforge.event.ForgeEventFactory.onAnimalTame(this, player)) {
                    tame(player);
                    navigation.stop();
                    setOrderedToSit(true);
                    level().broadcastEntityEvent(this, (byte) 7);
                } else {
                    level().broadcastEntityEvent(this, (byte) 6);
                }
            }
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        if (isTame() && isOwnedBy(player) && !isFood(stack)) {
            if (!level().isClientSide) setOrderedToSit(!isOrderedToSit());
            return InteractionResult.sidedSuccess(level().isClientSide);
        }
        return super.mobInteract(player, hand);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide || !isAlive()) return;
        // Floating on its back, it now and then juggles a pebble on its belly.
        if (pebbleTicks > 0 && --pebbleTicks == 0) entityData.set(DATA_PEBBLE, false);
        if (pebbleTicks == 0 && isInWater() && getDeltaMovement().horizontalDistanceSqr() < 1.0E-3 && random.nextInt(400) == 0) {
            pebbleTicks = PEBBLE_TICKS;
            entityData.set(DATA_PEBBLE, true);
            triggerAnim("action", "play_pebble");
        }
        if (isTame() && getOwner() instanceof Player owner && --giftTimer <= 0) {
            giftTimer = GIFT_MIN_TICKS + random.nextInt(GIFT_MIN_TICKS);
            if (distanceTo(owner) < 8) {
                ItemStack gift = random.nextInt(20) == 0 ? new ItemStack(Items.EMERALD)
                        : new ItemStack(random.nextBoolean() ? Items.COD : Items.SALMON);
                spawnAtLocation(gift);
                if (level() instanceof ServerLevel sl) sl.sendParticles(ParticleTypes.HEART, getX(), getY() + 0.6, getZ(), 2, 0.2, 0.2, 0.2, 0);
            }
        }
    }

    @Override
    public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) {
        RiverOtterEntity pup = ModEntities.RIVER_OTTER.get().create(level);
        if (pup != null && getOwnerUUID() != null) pup.setOwnerUUID(getOwnerUUID());
        if (pup != null) pup.setTame(getOwnerUUID() != null);
        return pup;
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        if (deathTime >= 16 && !level().isClientSide && !isRemoved()) {
            level().broadcastEntityEvent(this, (byte) 60);
            remove(RemovalReason.KILLED);
        }
    }

    @Override protected SoundEvent getAmbientSound() { return null; } // the idle animation chirps
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.FOX_HURT; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.FOX_DEATH; }
    @Override public float getVoicePitch() { return super.getVoicePitch() * 1.3f; }

    // ---------------------------------------------------------------- GeckoLib

    private static RawAnimation anim(String name) { return RawAnimation.begin().thenLoop("animation.river_otter." + name); }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<RiverOtterEntity>(this, "base", 4, state -> {
            if (isDeadOrDying()) return state.setAndContinue(RawAnimation.begin().thenPlayAndHold("animation.river_otter.death"));
            if (isInWater()) return state.setAndContinue(anim(state.isMoving() ? "swim" : "float_back"));
            if (state.isMoving()) return state.setAndContinue(anim("walk"));
            return state.setAndContinue(anim("idle"));
        }).setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
        controllers.add(new AnimationController<>(this, "action", 3, state -> PlayState.STOP)
                .triggerableAnim("play_pebble", RawAnimation.begin().thenPlay("animation.river_otter.play_pebble"))
                .triggerableAnim("sit_up", RawAnimation.begin().thenPlay("animation.river_otter.sit_up"))
                .setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }
}
