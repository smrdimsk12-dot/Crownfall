package com.crownfall.client;

import com.crownfall.Crownfall;
import com.mojang.blaze3d.systems.RenderSystem;
import com.mojang.blaze3d.vertex.BufferBuilder;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.Tesselator;
import com.mojang.blaze3d.vertex.VertexFormat;
import com.mojang.math.Axis;
import net.minecraft.client.Camera;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.DimensionSpecialEffects;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterDimensionSpecialEffectsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Matrix4f;

/** Client sky effects for the dimensions that need more than biome colours: the Shattered Sky (no ground, high clouds) and the Throne Realm's frozen eclipse. */
@Mod.EventBusSubscriber(modid = Crownfall.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
public final class DimensionSkies {
    private DimensionSkies() {}

    private static final ResourceLocation ECLIPSE = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "textures/environment/eclipse_sun.png");
    private static final ResourceLocation HEALED = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "textures/environment/eclipse_sun_healed.png");
    /** Flipped by the Hollow Emperor's defeat once that boss exists. */
    public static volatile boolean eclipseHealed = false;

    @SubscribeEvent
    public static void register(RegisterDimensionSpecialEffectsEvent event) {
        event.register(ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "shattered_sky"), new Sky());
        event.register(ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "throne_realm"), new Eclipse());
    }

    private static Vec3 fog(Vec3 colour, float brightness) {
        return colour.multiply(brightness * 0.94f + 0.06f, brightness * 0.94f + 0.06f, brightness * 0.91f + 0.09f);
    }

    private static final class Sky extends DimensionSpecialEffects {
        Sky() {
            super(170.0f, false, SkyType.NORMAL, false, false);
        }

        @Override
        public Vec3 getBrightnessDependentFogColor(Vec3 colour, float brightness) {
            return fog(colour, brightness);
        }

        @Override
        public boolean isFoggyAt(int x, int z) {
            return false;
        }
    }

    private static final class Eclipse extends DimensionSpecialEffects {
        Eclipse() {
            super(Float.NaN, true, SkyType.NORMAL, false, false);
        }

        @Override
        public Vec3 getBrightnessDependentFogColor(Vec3 colour, float brightness) {
            return colour;
        }

        @Override
        public boolean isFoggyAt(int x, int z) {
            return false;
        }

        /** The sky is the fog colour with one dark sun hanging still in it. */
        @Override
        public boolean renderSky(ClientLevel level, int ticks, float partialTick, PoseStack poseStack, Camera camera, Matrix4f projection,
                                 boolean foggy, Runnable setupFog) {
            setupFog.run();
            RenderSystem.enableBlend();
            RenderSystem.defaultBlendFunc();
            RenderSystem.depthMask(false);
            RenderSystem.setShader(GameRenderer::getPositionTexShader);
            RenderSystem.setShaderTexture(0, eclipseHealed ? HEALED : ECLIPSE);
            poseStack.pushPose();
            poseStack.mulPose(Axis.YP.rotationDegrees(-90.0f));
            poseStack.mulPose(Axis.XP.rotationDegrees(-60.0f));
            Matrix4f m = poseStack.last().pose();
            float s = 42.0f;
            BufferBuilder b = Tesselator.getInstance().getBuilder();
            b.begin(VertexFormat.Mode.QUADS, DefaultVertexFormat.POSITION_TEX);
            b.vertex(m, -s, 100.0f, -s).uv(0.0f, 0.0f).endVertex();
            b.vertex(m, s, 100.0f, -s).uv(1.0f, 0.0f).endVertex();
            b.vertex(m, s, 100.0f, s).uv(1.0f, 1.0f).endVertex();
            b.vertex(m, -s, 100.0f, s).uv(0.0f, 1.0f).endVertex();
            Tesselator.getInstance().end();
            poseStack.popPose();
            RenderSystem.depthMask(true);
            RenderSystem.disableBlend();
            return true;
        }
    }
}
