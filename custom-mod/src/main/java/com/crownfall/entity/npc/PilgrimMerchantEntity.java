package com.crownfall.entity.npc;

import com.crownfall.Crownfall;
import com.crownfall.entity.CrownfallAnimations;
import com.crownfall.registry.EndgameItems;
import com.crownfall.registry.ModItems;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.AgeableMob;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.npc.WanderingTrader;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.item.trading.MerchantOffers;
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

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * The travelling pilgrim and merchant (pilgrim-merchant.md): one wandering-trader variant, two looks.
 * The merchant (about 3 in 4) sells Crownfall odds and ends for emeralds (Lightman's Currency owns real
 * money, so Crownfall's coins are goods, not prices). The pilgrim trades nothing: right-click for a lore line
 * and, once in a while, a small blessing. Both spawn like the vanilla wandering trader, rarely, and leave
 * again after two days.
 */
public class PilgrimMerchantEntity extends WanderingTrader implements GeoEntity {
    public static final int PILGRIM_LINES = 5;
    private static final EntityDataAccessor<Boolean> DATA_PILGRIM = SynchedEntityData.defineId(PilgrimMerchantEntity.class, EntityDataSerializers.BOOLEAN);

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private int blessCooldown;
    private int lineIndex;

    public PilgrimMerchantEntity(EntityType<? extends WanderingTrader> type, Level level) {
        super(type, level);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return net.minecraft.world.entity.Mob.createMobAttributes().add(Attributes.MOVEMENT_SPEED, 0.5).add(Attributes.FOLLOW_RANGE, 48);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_PILGRIM, false);
    }

    public boolean isPilgrim() { return entityData.get(DATA_PILGRIM); }
    public void setPilgrim(boolean pilgrim) { entityData.set(DATA_PILGRIM, pilgrim); }
    @Override
    protected Component getTypeName() {
        return isPilgrim() ? Component.translatable("entity.crownfall.pilgrim") : super.getTypeName();
    }

    public String textureName() { return isPilgrim() ? "traveller_pilgrim" : "traveller_merchant"; }

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        setPilgrim(random.nextFloat() < 0.25f);
        if (reason == MobSpawnType.NATURAL || reason == MobSpawnType.CHUNK_GENERATION) setDespawnDelay(48000);
        return super.finalizeSpawn(level, difficulty, reason, data, tag);
    }

    // ---------------------------------------------------------------- trades

    /** The merchant's stock: the atlas always, five more from the shelf. Emerald prices; each sells out. */
    @Override
    protected void updateTrades() {
        if (isPilgrim()) return;
        MerchantOffers offers = getOffers();
        offers.add(offer(new ItemStack(Items.EMERALD, 4), new ItemStack(EndgameItems.DUNGEON_ATLAS.get()), 1, 8));
        List<MerchantOffer> shelf = new ArrayList<>();
        shelf.add(offer(new ItemStack(Items.EMERALD, 1), new ItemStack(EndgameItems.COPPER_COIN.get(), 6), 8, 1));
        shelf.add(offer(new ItemStack(Items.EMERALD, 2), new ItemStack(EndgameItems.SILVER_COIN.get(), 3), 8, 1));
        shelf.add(offer(new ItemStack(Items.EMERALD, 6), new ItemStack(EndgameItems.COIN_POUCH.get()), 2, 5));
        shelf.add(offer(new ItemStack(Items.EMERALD, 5), new ItemStack(EndgameItems.RECIPE_SCROLL.get()), 2, 5));
        shelf.add(offer(new ItemStack(Items.EMERALD, 9), new ItemStack(EndgameItems.RESPEC_SCROLL.get()), 1, 10));
        shelf.add(offer(new ItemStack(Items.EMERALD, 14), new ItemStack(EndgameItems.SKILL_TOME.get()), 1, 12));
        shelf.add(offer(new ItemStack(Items.EMERALD, 12), new ItemStack(ModItems.COPPER_BAND.get()), 1, 10));
        shelf.add(offer(new ItemStack(Items.EMERALD, 14), new ItemStack(ModItems.PILGRIMS_PENDANT.get()), 1, 10));
        shelf.add(offer(new ItemStack(Items.EMERALD, 16), new ItemStack(ModItems.LUCKY_HORSESHOE.get()), 1, 10));
        shelf.add(offer(new ItemStack(Items.EMERALD, 16), new ItemStack(ModItems.WAYWATCHER_LANTERN.get()), 1, 10));
        shelf.add(offer(new ItemStack(Items.EMERALD, 1), new ItemStack(Items.BREAD, 4), 12, 1));
        shelf.add(offer(new ItemStack(Items.EMERALD, 2), new ItemStack(Items.ARROW, 16), 8, 1));
        Collections.shuffle(shelf, new java.util.Random(random.nextLong()));
        offers.addAll(shelf.subList(0, 5));
    }

    private static MerchantOffer offer(ItemStack cost, ItemStack result, int maxUses, int xp) {
        return new MerchantOffer(cost, result, maxUses, xp, 0.05f);
    }

    // ---------------------------------------------------------------- talking

    @Override
    public InteractionResult mobInteract(Player player, InteractionHand hand) {
        if (!isPilgrim()) {
            InteractionResult r = super.mobInteract(player, hand);
            if (r.consumesAction() && !level().isClientSide && isTrading()) triggerAnim("action", "show_wares");
            return r;
        }
        if (hand != InteractionHand.MAIN_HAND || !isAlive()) return InteractionResult.PASS;
        if (!level().isClientSide) {
            player.sendSystemMessage(Component.translatable("dialogue.crownfall.speaker", getName(), Component.translatable(
                    "dialogue.crownfall.pilgrim." + (lineIndex++ % PILGRIM_LINES + 1))));
            getLookControl().setLookAt(player, 30, 30);
            if (blessCooldown <= 0) {
                blessCooldown = 6000;
                player.addEffect(new MobEffectInstance(MobEffects.REGENERATION, 200, 0));
                player.addEffect(new MobEffectInstance(MobEffects.DAMAGE_RESISTANCE, 600, 0));
                triggerAnim("action", "bless");
            } else {
                triggerAnim("action", "greet");
            }
        }
        return InteractionResult.sidedSuccess(level().isClientSide);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (blessCooldown > 0) blessCooldown--;
    }

    @Override public @Nullable AgeableMob getBreedOffspring(ServerLevel level, AgeableMob other) { return null; }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putBoolean("Pilgrim", isPilgrim());
        tag.putInt("BlessCooldown", blessCooldown);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        setPilgrim(tag.getBoolean("Pilgrim"));
        blessCooldown = tag.getInt("BlessCooldown");
    }

    // ---------------------------------------------------------------- GeckoLib

    private static RawAnimation anim(String name, boolean loop) {
        String full = "animation.traveller." + name;
        return loop ? RawAnimation.begin().thenLoop(full) : RawAnimation.begin().thenPlayAndHold(full);
    }

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<PilgrimMerchantEntity>(this, "base", 5, state -> {
            if (state.isMoving()) {
                boolean fleeing = getDeltaMovement().horizontalDistanceSqr() > 0.02;
                return state.setAndContinue(anim(fleeing ? "flee" : "walk", true));
            }
            return state.setAndContinue(anim(!isPilgrim() && (tickCount / 200) % 3 == 2 ? "count_coins" : "idle", true));
        }).setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
        controllers.add(new AnimationController<PilgrimMerchantEntity>(this, "action", 3, state -> PlayState.STOP)
                .triggerableAnim("greet", RawAnimation.begin().then("animation.traveller.greet", software.bernie.geckolib.core.animation.Animation.LoopType.PLAY_ONCE))
                .triggerableAnim("bless", RawAnimation.begin().then("animation.traveller.bless", software.bernie.geckolib.core.animation.Animation.LoopType.PLAY_ONCE))
                .triggerableAnim("show_wares", RawAnimation.begin().then("animation.traveller.show_wares", software.bernie.geckolib.core.animation.Animation.LoopType.PLAY_ONCE))
                .setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() { return cache; }
}
