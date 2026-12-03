package com.crownfall.client;

import com.crownfall.Crownfall;
import com.crownfall.item.ShortbowItem;
import com.crownfall.registry.ModBlocks;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.ModItems;
import net.minecraft.client.renderer.item.ItemProperties;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CrossbowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;

import java.util.List;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.EntityRenderersEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;

@Mod.EventBusSubscriber(modid = Crownfall.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class ClientSetup {
    private ClientSetup() {}

    @SubscribeEvent
    public static void registerRenderers(EntityRenderersEvent.RegisterRenderers event) {
        event.registerEntityRenderer(ModEntities.BANDIT.get(), BanditRenderer::new);
        event.registerEntityRenderer(ModEntities.BANDIT_LORD.get(), BanditLordRenderer::new);
        event.registerEntityRenderer(ModEntities.FALLEN_PALADIN.get(), FallenPaladinRenderer::new);
        MobRenderers.register(event);
    }

    /** The same item properties vanilla gives its crossbow (pull, pulling, charged, firework). */
    private static void crossbowProperties(Item crossbow) {
        ItemProperties.register(crossbow, ResourceLocation.withDefaultNamespace("pull"), (stack, level, entity, seed) ->
                entity == null || CrossbowItem.isCharged(stack) ? 0.0f
                        : (stack.getUseDuration() - entity.getUseItemRemainingTicks()) / (float) CrossbowItem.getChargeDuration(stack));
        ItemProperties.register(crossbow, ResourceLocation.withDefaultNamespace("pulling"), (stack, level, entity, seed) ->
                entity != null && entity.isUsingItem() && entity.getUseItem() == stack && !CrossbowItem.isCharged(stack) ? 1.0f : 0.0f);
        ItemProperties.register(crossbow, ResourceLocation.withDefaultNamespace("charged"), (stack, level, entity, seed) ->
                CrossbowItem.isCharged(stack) ? 1.0f : 0.0f);
        ItemProperties.register(crossbow, ResourceLocation.withDefaultNamespace("firework"), (stack, level, entity, seed) ->
                CrossbowItem.isCharged(stack) && CrossbowItem.containsChargedProjectile(stack, Items.FIREWORK_ROCKET) ? 1.0f : 0.0f);
    }

    @SubscribeEvent
    public static void clientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            for (var bow : List.of(ModItems.SQUIRES_STEEL_SHORTBOW.get(), ModItems.WILDWOOD_LONGBOW.get(), ModItems.SUNFORGED_BOW.get(),
                    com.crownfall.registry.EndgameItems.CROWNSTEEL_BOW.get(), com.crownfall.registry.EndgameItems.WAYFINDER_BOW.get())) {
            ItemProperties.register(bow, ResourceLocation.withDefaultNamespace("pull"), (stack, level, entity, seed) ->
                    entity == null || entity.getUseItem() != stack ? 0.0f
                            : (stack.getUseDuration() - entity.getUseItemRemainingTicks()) / (float) ((ShortbowItem) stack.getItem()).drawTicks());
            ItemProperties.register(bow, ResourceLocation.withDefaultNamespace("pulling"), (stack, level, entity, seed) ->
                    entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0f : 0.0f);
            }
            for (var shield : List.of(ModItems.KNIGHTSTEEL_SHIELD, ModItems.EMBERFORGED_SHIELD, ModItems.SUNFORGED_SHIELD, ModItems.ABYSSAL_SHIELD,
                    com.crownfall.registry.EndgameItems.CROWNSTEEL_SHIELD, com.crownfall.registry.EndgameItems.ETERNIUM_SHIELD)) {
                ItemProperties.register(shield.get(), ResourceLocation.withDefaultNamespace("blocking"), (stack, level, entity, seed) ->
                        entity != null && entity.isUsingItem() && entity.getUseItem() == stack ? 1.0f : 0.0f);
            }
            for (var crossbow : List.of(ModItems.KNIGHTSTEEL_CROSSBOW, ModItems.EMBERFORGED_CROSSBOW, ModItems.ABYSSAL_CROSSBOW, com.crownfall.registry.EndgameItems.ETERNIUM_CROSSBOW)) crossbowProperties(crossbow.get());
            for (var tabard : com.crownfall.registry.EndgameItems.TABARDS) {
                top.theillusivec4.curios.api.client.CuriosRendererRegistry.register(tabard.get(), TabardCurioRenderer::new);
            }
            // The designer's prop models have see-through pixels.
            net.minecraft.client.renderer.ItemBlockRenderTypes.setRenderLayer(com.crownfall.registry.EmberforgeBlocks.BRONZE_GRILLE.get(), net.minecraft.client.renderer.RenderType.cutout());
            net.minecraft.client.renderer.ItemBlockRenderTypes.setRenderLayer(com.crownfall.registry.EmberforgeBlocks.BRONZE_DOOR.get(), net.minecraft.client.renderer.RenderType.cutout());
            net.minecraft.client.renderer.ItemBlockRenderTypes.setRenderLayer(com.crownfall.registry.NecropolisBlocks.CRYPT_LANTERN.get(), net.minecraft.client.renderer.RenderType.cutout());
            for (var prop : List.of(ModBlocks.SUN_SHRINE, ModBlocks.CANDELABRUM, ModBlocks.RELIQUARY, ModBlocks.KNIGHT_EFFIGY,
                    ModBlocks.GREAT_BELL_CRACKED)) {
                net.minecraft.client.renderer.ItemBlockRenderTypes.setRenderLayer(prop.get(), net.minecraft.client.renderer.RenderType.cutout());
            }
        });
    }
}
