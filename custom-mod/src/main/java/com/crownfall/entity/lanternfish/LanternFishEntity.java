package com.crownfall.entity.lanternfish;

import com.crownfall.Crownfall;
import com.crownfall.registry.ModItems;
import com.crownfall.registry.ModSounds;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.AbstractSchoolingFish;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.util.GeckoLibUtil;

/**
 * Lantern fish (lantern-fish.md): plump, big-eyed fish with a glowing lure, swimming in schools of 4–8
 * in the Sunken Kingdom. Three colours (teal and coral common, gold rare). Catch one in a bucket and
 * keep it; the colour stays with it. Now and then one carries a Pearl of Breath.
 */
public class LanternFishEntity extends AbstractSchoolingFish implements GeoEntity {
    public enum Variant { TEAL, CORAL, GOLD }

    private static final EntityDataAccessor<Integer> DATA_VARIANT = SynchedEntityData.defineId(LanternFishEntity.class, EntityDataSerializers.INT);
    private static final RawAnimation SWIM = RawAnimation.begin().thenLoop("animation.lantern_fish.swim");
    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.lantern_fish.idle");
    private static final RawAnimation FLOP = RawAnimation.begin().thenLoop("animation.lantern_fish.flop");
    private static final RawAnimation DART = RawAnimation.begin().thenLoop("animation.lantern_fish.dart");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public LanternFishEntity(EntityType<? extends AbstractSchoolingFish> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AbstractSchoolingFish.createAttributes().add(Attributes.MAX_HEALTH, 4);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_VARIANT, 0);
    }

    public Variant getVariant() { return Variant.values()[Math.floorMod(entityData.get(DATA_VARIANT), 3)]; }
    public void setVariant(Variant v) { entityData.set(DATA_VARIANT, v.ordinal()); }
    public String textureName() { return "lantern_fish_" + getVariant().name().toLowerCase(java.util.Locale.ROOT); }

    @Override public int getMaxSchoolSize() { return 8; }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        if (reason != MobSpawnType.BUCKET) {
            float r = random.nextFloat();
            setVariant(r < 0.1f ? Variant.GOLD : r < 0.55f ? Variant.CORAL : Variant.TEAL);
        }
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Variant", getVariant().ordinal());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setVariant(Variant.values()[Math.floorMod(tag.getInt("Variant"), 3)]);
    }

    @Override
    public void saveToBucketTag(ItemStack bucket) {
        super.saveToBucketTag(bucket);
        bucket.getOrCreateTag().putInt("Variant", getVariant().ordinal());
    }

    @Override
    public void loadFromBucketTag(CompoundTag tag) {
        super.loadFromBucketTag(tag);
        if (tag.contains("Variant")) setVariant(Variant.values()[Math.floorMod(tag.getInt("Variant"), 3)]);
    }

    @Override public ItemStack getBucketItemStack() { return new ItemStack(ModItems.LANTERN_FISH_BUCKET.get()); }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/lantern_fish");
    }

    @Override protected SoundEvent getAmbientSound() { return null; } // the idle animation blubs
    @Override protected SoundEvent getDeathSound() { return SoundEvents.TROPICAL_FISH_DEATH; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.TROPICAL_FISH_HURT; }
    @Override protected SoundEvent getFlopSound() { return ModSounds.LANTERN_FISH_FLOP.get(); }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "base", 4, state -> {
            if (!isInWater()) return state.setAndContinue(FLOP);
            if (getDeltaMovement().horizontalDistanceSqr() > 0.01) return state.setAndContinue(DART);
            return state.setAndContinue(state.isMoving() ? SWIM : IDLE);
        }));
    }

    @Override public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }
}
