package com.crownfall.client;

import com.crownfall.entity.bandit.BanditEntity;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class BanditRenderer extends GeoEntityRenderer<BanditEntity> {
    public BanditRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new BanditModel());
        this.shadowRadius = 0.5f;
    }

    @Override
    public void render(BanditEntity bandit, float yaw, float partialTick, PoseStack poseStack, MultiBufferSource buffers, int light) {
        float scale = bandit.getVariant().scale; // brute 1.2, rogue 0.95
        poseStack.pushPose();
        poseStack.scale(scale, scale, scale);
        super.render(bandit, yaw, partialTick, poseStack, buffers, light);
        poseStack.popPose();
    }

    @Override
    protected float getDeathMaxRotation(BanditEntity bandit) {
        return 0; // the death animation does the falling
    }
}
