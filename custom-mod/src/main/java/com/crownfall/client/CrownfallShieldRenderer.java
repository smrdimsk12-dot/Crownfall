package com.crownfall.client;

import com.crownfall.item.CrownfallShieldItem;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.ShieldModel;
import net.minecraft.client.model.geom.ModelLayers;
import net.minecraft.client.renderer.BlockEntityWithoutLevelRenderer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.ItemRenderer;
import net.minecraft.server.packs.resources.ResourceManager;
import net.minecraft.world.item.ItemDisplayContext;
import net.minecraft.world.item.ItemStack;

/** Draws Crownfall shields with the vanilla shield model and the item's own texture (no banner patterns). */
public final class CrownfallShieldRenderer extends BlockEntityWithoutLevelRenderer {
    private static CrownfallShieldRenderer instance;
    private ShieldModel model;

    private CrownfallShieldRenderer() {
        super(Minecraft.getInstance().getBlockEntityRenderDispatcher(), Minecraft.getInstance().getEntityModels());
    }

    public static CrownfallShieldRenderer get() {
        if (instance == null) instance = new CrownfallShieldRenderer();
        return instance;
    }

    @Override
    public void onResourceManagerReload(ResourceManager manager) {
        model = null;
    }

    @Override
    public void renderByItem(ItemStack stack, ItemDisplayContext context, PoseStack pose, MultiBufferSource buffers, int light, int overlay) {
        if (!(stack.getItem() instanceof CrownfallShieldItem shield)) return;
        if (model == null) model = new ShieldModel(Minecraft.getInstance().getEntityModels().bakeLayer(ModelLayers.SHIELD));
        pose.pushPose();
        pose.scale(1.0f, -1.0f, -1.0f);
        VertexConsumer vc = ItemRenderer.getFoilBufferDirect(buffers, model.renderType(shield.texture()), true, stack.hasFoil());
        model.handle().render(pose, vc, light, overlay, 1.0f, 1.0f, 1.0f, 1.0f);
        model.plate().render(pose, vc, light, overlay, 1.0f, 1.0f, 1.0f, 1.0f);
        pose.popPose();
    }
}
