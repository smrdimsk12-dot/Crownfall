package com.crownfall.client;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import net.minecraft.client.renderer.MultiBufferSource;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.LivingEntity;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.cache.object.BakedGeoModel;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.renderer.GeoEntityRenderer;
import software.bernie.geckolib.renderer.GeoRenderer;
import software.bernie.geckolib.renderer.layer.GeoRenderLayer;

import java.util.function.Function;

/**
 * Renders a SimpleGeoModel: per-entity scale, no vanilla tip-over (the death animations do the
 * falling), and an optional glow layer drawn full-bright from a second texture (&lt;texture&gt;_glow).
 */
public class SimpleGeoRenderer<T extends LivingEntity & GeoAnimatable> extends GeoEntityRenderer<T> {
    private final Function<T, Float> scale;

    public SimpleGeoRenderer(EntityRendererProvider.Context ctx, SimpleGeoModel<T> model, float shadow, Function<T, Float> scale,
                             @Nullable Function<T, String> glowTexture) {
        super(ctx, model);
        this.shadowRadius = shadow;
        this.scale = scale;
        if (glowTexture != null) addRenderLayer(new GlowLayer<>(this, glowTexture));
    }

    @Override
    public void preRender(PoseStack pose, T e, BakedGeoModel model, MultiBufferSource buffers, VertexConsumer buffer, boolean isReRender,
                          float partialTick, int light, int overlay, float r, float g, float b, float a) {
        float s = scale.apply(e);
        if (!isReRender && s != 1.0f) pose.scale(s, s, s);
        super.preRender(pose, e, model, buffers, buffer, isReRender, partialTick, light, overlay, r, g, b, a);
    }

    @Override
    protected float getDeathMaxRotation(T e) {
        return 0;
    }

    @Override
    public int getPackedOverlay(T e, float u, float partialTick) {
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(e.hurtTime > 0 && !e.isDeadOrDying()));
    }

    /** Draws the glow texture over the model at full brightness (RenderType.eyes). */
    static final class GlowLayer<T extends LivingEntity & GeoAnimatable> extends GeoRenderLayer<T> {
        private final Function<T, String> texture;

        GlowLayer(GeoRenderer<T> renderer, Function<T, String> texture) {
            super(renderer);
            this.texture = texture;
        }

        @Override
        public void render(PoseStack pose, T e, BakedGeoModel model, RenderType renderType, MultiBufferSource buffers, VertexConsumer buffer,
                           float partialTick, int light, int overlay) {
            String name = texture.apply(e);
            if (name == null) return;
            ResourceLocation tex = SimpleGeoModel.entityTexture(name);
            RenderType glow = RenderType.eyes(tex);
            getRenderer().reRender(model, pose, buffers, e, glow, buffers.getBuffer(glow), partialTick, 15728640,
                    OverlayTexture.NO_OVERLAY, 1, 1, 1, 1);
        }
    }
}
