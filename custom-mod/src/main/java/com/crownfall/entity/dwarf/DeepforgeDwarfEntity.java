package com.crownfall.entity.dwarf;

import com.crownfall.entity.CrownfallAnimations;
import com.crownfall.registry.EmberforgeBlocks;
import com.crownfall.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.LookAtTradingPlayerGoal;
import net.minecraft.world.entity.ai.goal.TradeWithPlayerGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.npc.AbstractVillager;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.AnvilBlock;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

/**
 * Deepforge dwarves (deepforge-dwarf.md): Brannoc's clan, camped outside the Highlands, waiting for
 * someone to free him. Neutral, never fight, and crouch with their arms over their heads when monsters
 * come near. The Smith re-forges Wildwood gear into Emberforged and smelts raw ember ore; the Trader
 * sells ore, coal and the Emberforge's building blocks.
 */
public class DeepforgeDwarfEntity extends AbstractVillager implements GeoEntity {
    public enum Variant { SMITH, TRADER }

    public static final double HIDE_RANGE = 8;
    private static final EntityDataAccessor<Integer> DATA_VARIANT = SynchedEntityData.defineId(DeepforgeDwarfEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_HIDING = SynchedEntityData.defineId(DeepforgeDwarfEntity.class, EntityDataSerializers.BOOLEAN);
    private static final EntityDataAccessor<Boolean> DATA_AT_ANVIL = SynchedEntityData.defineId(DeepforgeDwarfEntity.class, EntityDataSerializers.BOOLEAN);

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);

    public DeepforgeDwarfEntity(EntityType<? extends AbstractVillager> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return AbstractVillager.createMobAttributes().add(Attributes.MAX_HEALTH, 30).add(Attributes.MOVEMENT_SPEED, 0.45)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.4);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_VARIANT, 0);
        entityData.define(DATA_HIDING, false);
        entityData.define(DATA_AT_ANVIL, false);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(1, new TradeWithPlayerGoal(this));
        goalSelector.addGoal(1, new LookAtTradingPlayerGoal(this));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.35) {
            @Override public boolean canUse() { return !isHiding() && !isAtAnvil() && super.canUse(); }
        });
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 8.0f));
    }

    public Variant getVariant() { return Variant.values()[Math.floorMod(entityData.get(DATA_VARIANT), 2)]; }
    public void setVariant(Variant v) { entityData.set(DATA_VARIANT, v.ordinal()); offers = null; }
    public boolean isHiding() { return entityData.get(DATA_HIDING); }
    public boolean isAtAnvil() { return entityData.get(DATA_AT_ANVIL); }
    public String textureName() { return getVariant() == Variant.TRADER ? "deepforge_trader" : "deepforge_smith"; }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setVariant(random.nextBoolean() ? Variant.SMITH : Variant.TRADER);
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putString("Variant", getVariant() == Variant.TRADER ? "trader" : "smith");
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        entityData.set(DATA_VARIANT, "trader".equals(tag.getString("Variant")) ? 1 : 0);
        super.readAdditionalSaveData(tag);
    }

    @Override public boolean removeWhenFarAway(double distance) { return false; }
    @Override protected boolean isImmobile() { return super.isImmobile() || isHiding(); }
    @Override public boolean showProgressBar() { return false; }
    @Override public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) { return null; }

    // ---------------------------------------------------------------- trading

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!isAlive() || isTrading() || isHiding() || isBaby()) return super.mobInteract(player, hand);
        if (!level().isClientSide) {
            if (getOffers().isEmpty()) return InteractionResult.CONSUME;
            setTradingPlayer(player);
            openTradingScreen(player, getDisplayName(), 1);
            triggerAnim("action", getVariant() == Variant.TRADER ? "show_ore" : "greet");
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    @Override
    protected void updateTrades() {
        MerchantOffers out = getOffers();
        if (getVariant() == Variant.SMITH) {
            out.add(offer(new ItemStack(ModItems.RAW_EMBER_ORE.get(), 2), new ItemStack(Items.EMERALD, 2), new ItemStack(ModItems.EMBERFORGED_INGOT.get()), 16));
            // The upgrade: the Wildwood piece plus Emberforged ingots, as at the forge but without the blast furnace.
            out.add(offer(new ItemStack(ModItems.WILDWOOD_HELMET.get()), new ItemStack(ModItems.EMBERFORGED_INGOT.get(), 3), new ItemStack(ModItems.EMBERFORGED_HELMET.get()), 3));
            out.add(offer(new ItemStack(ModItems.WILDWOOD_CHESTPLATE.get()), new ItemStack(ModItems.EMBERFORGED_INGOT.get(), 5), new ItemStack(ModItems.EMBERFORGED_CHESTPLATE.get()), 3));
            out.add(offer(new ItemStack(ModItems.WILDWOOD_LEGGINGS.get()), new ItemStack(ModItems.EMBERFORGED_INGOT.get(), 4), new ItemStack(ModItems.EMBERFORGED_LEGGINGS.get()), 3));
            out.add(offer(new ItemStack(ModItems.WILDWOOD_BOOTS.get()), new ItemStack(ModItems.EMBERFORGED_INGOT.get(), 2), new ItemStack(ModItems.EMBERFORGED_BOOTS.get()), 3));
            out.add(offer(new ItemStack(ModItems.WILDWOOD_LONGSWORD.get()), new ItemStack(ModItems.EMBERFORGED_INGOT.get(), 2), new ItemStack(ModItems.EMBERFORGED_LONGSWORD.get()), 3));
            out.add(offer(new ItemStack(ModItems.WILDWOOD_WAR_AXE.get()), new ItemStack(ModItems.EMBERFORGED_INGOT.get(), 3), new ItemStack(ModItems.EMBERFORGED_WARHAMMER.get()), 3));
            out.add(offer(new ItemStack(Items.EMERALD, 24), new ItemStack(ModItems.EMBERFORGED_INGOT.get(), 1), new ItemStack(ModItems.SMITHS_APRON_BELT.get()), 1));
        } else {
            out.add(offer(new ItemStack(Items.EMERALD, 6), ItemStack.EMPTY, new ItemStack(ModItems.RAW_EMBER_ORE.get(), 1), 8));
            out.add(offer(new ItemStack(Items.EMERALD, 1), ItemStack.EMPTY, new ItemStack(Items.COAL, 8), 16));
            out.add(offer(new ItemStack(Items.EMERALD, 2), ItemStack.EMPTY, new ItemStack(EmberforgeBlocks.BASALT_BRICKS.get(), 16), 16));
            out.add(offer(new ItemStack(Items.EMERALD, 3), ItemStack.EMPTY, new ItemStack(EmberforgeBlocks.CHISELED_BASALT.get(), 8), 12));
            out.add(offer(new ItemStack(Items.EMERALD, 8), ItemStack.EMPTY, new ItemStack(EmberforgeBlocks.BRONZE_BLOCK.get(), 2), 8));
            out.add(offer(new ItemStack(Items.EMERALD, 4), ItemStack.EMPTY, new ItemStack(EmberforgeBlocks.BRONZE_GRILLE.get(), 8), 8));
            out.add(offer(new ItemStack(Items.IRON_INGOT, 6), ItemStack.EMPTY, new ItemStack(Items.EMERALD, 1), 16));
            out.add(offer(new ItemStack(Items.EMERALD, 20), ItemStack.EMPTY, new ItemStack(ModItems.BEARD_CLASP.get()), 1));
        }
    }

    private static MerchantOffer offer(ItemStack a, ItemStack b, ItemStack result, int uses) {
        return new MerchantOffer(a, b, result, uses, 2, 0.05f);
    }

    @Override
    protected void rewardTradeXp(MerchantOffer offer) {
        if (offer.shouldRewardExp()) {
            level().addFreshEntity(new net.minecraft.world.entity.ExperienceOrb(level(), getX(), getY() + 0.5, getZ(), 2 + random.nextInt(3)));
        }
        if (getVariant() == Variant.SMITH) triggerAnim("action", "upgrade_done");
    }

    // ---------------------------------------------------------------- hiding and the anvil

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide || !isAlive() || tickCount % 10 != 0) return;
        boolean monsters = !level().getEntitiesOfClass(net.minecraft.world.entity.Mob.class, getBoundingBox().inflate(HIDE_RANGE),
                m -> m instanceof Enemy && m.isAlive()).isEmpty();
        entityData.set(DATA_HIDING, monsters);
        if (monsters) getNavigation().stop();
        boolean anvil = false;
        if (getVariant() == Variant.SMITH) {
            for (BlockPos p : BlockPos.betweenClosed(blockPosition().offset(-1, -1, -1), blockPosition().offset(1, 0, 1))) {
                if (level().getBlockState(p).getBlock() instanceof AnvilBlock) {
                    anvil = true;
                    break;
                }
            }
        }
        entityData.set(DATA_AT_ANVIL, anvil);
        if (!monsters && !isTrading() && random.nextInt(60) == 0) {
            triggerAnim("action", getVariant() == Variant.TRADER ? "whistle" : random.nextInt(4) == 0 ? "remember" : "greet");
        }
    }

    @Override protected SoundEvent getAmbientSound() { return null; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.VILLAGER_HURT; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.VILLAGER_DEATH; }
    @Override protected SoundEvent getTradeUpdatedSound(boolean yes) { return yes ? SoundEvents.VILLAGER_YES : SoundEvents.VILLAGER_NO; }
    @Override public SoundEvent getNotifyTradeSound() { return SoundEvents.VILLAGER_YES; }
    @Override public float getVoicePitch() { return 0.8f; }

    // ---------------------------------------------------------------- GeckoLib

    private static RawAnimation anim(String name) { return RawAnimation.begin().thenLoop("animation.deepforge_dwarf." + name); }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<DeepforgeDwarfEntity>(this, "base", 4, state -> {
            if (isHiding()) return state.setAndContinue(anim("hide"));
            if (state.isMoving()) return state.setAndContinue(anim("walk"));
            if (isAtAnvil()) return state.setAndContinue(anim("hammer"));
            return state.setAndContinue(anim("idle"));
        }).setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
        AnimationController<DeepforgeDwarfEntity> action = new AnimationController<>(this, "action", 3, state -> PlayState.STOP);
        for (String a : new String[]{"greet", "upgrade_done", "show_ore", "whistle", "remember"}) {
            action.triggerableAnim(a, RawAnimation.begin().thenPlay("animation.deepforge_dwarf." + a));
        }
        action.setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound);
        controllers.add(action);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }
}
