package com.crownfall.client;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.RenderLivingEvent;
import net.minecraftforge.event.entity.EntityLeaveLevelEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.joml.Matrix4f;

/** Draws "Lv N" above levelled mobs (spec §6.7: levels shown on nameplates). Colours follow the tier ladder. */
@Mod.EventBusSubscriber(modid = Crownfall.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
public final class MobLevelHud {
    private MobLevelHud() {}

    /** Colour per level band: T0-T2 grey-white, T3 green, T4 orange, T5 sky, T6 teal, T7 purple, T8 white-gold. */
    public static int colour(int level) {
        if (level < 20) return 0xE0E0E0;
        if (level < 32) return 0x7FD46B;
        if (level < 44) return 0xFF9A3C;
        if (level < 56) return 0x7CC8FF;
        if (level < 68) return 0x4FD1C5;
        if (level < 82) return 0xC07CFF;
        return 0xFFF1B0;
    }

    @SubscribeEvent
    public static void onRender(RenderLivingEvent.Post<?, ?> event) {
        LivingEntity entity = event.getEntity();
        if (entity instanceof Player || !CrownfallConfig.CLIENT.showMobLevels.get()) return;
        int level = ClientMobLevels.get(entity.getId());
        if (level <= 0 || entity.isInvisible() || !entity.isAlive()) return;
        Minecraft mc = Minecraft.getInstance();
        if (mc.player == null) return;
        double range = CrownfallConfig.CLIENT.mobLevelRange.get();
        if (mc.player.distanceToSqr(entity) > range * range) return;

        PoseStack pose = event.getPoseStack();
        pose.pushPose();
        float nameOffset = entity.hasCustomName() || entity.shouldShowName() ? 0.25f : 0f;
        pose.translate(0, entity.getBbHeight() + 0.5f + nameOffset, 0);
        pose.mulPose(mc.getEntityRenderDispatcher().cameraOrientation());
        pose.scale(-0.025f, -0.025f, 0.025f);
        Matrix4f matrix = pose.last().pose();
        Font font = mc.font;
        Component text = Component.translatable("hud.crownfall.level", level);
        float x = -font.width(text) / 2f;
        int bg = (int) (mc.options.getBackgroundOpacity(0.25f) * 255f) << 24;
        font.drawInBatch(text, x, 0, colour(level), false, matrix, event.getMultiBufferSource(), Font.DisplayMode.NORMAL, bg, event.getPackedLight());
        pose.popPose();
    }

    @SubscribeEvent
    public static void onLeave(EntityLeaveLevelEvent event) {
        if (event.getLevel().isClientSide) ClientMobLevels.remove(event.getEntity().getId());
    }

    @SubscribeEvent
    public static void onLogout(ClientPlayerNetworkEvent.LoggingOut event) {
        ClientMobLevels.clear();
    }
}
