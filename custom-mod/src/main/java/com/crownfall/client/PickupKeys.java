package com.crownfall.client;

import com.crownfall.Crownfall;
import com.crownfall.network.CrownfallNetwork;
import com.crownfall.network.PickupModePacket;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.ClientPlayerNetworkEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import org.lwjgl.glfw.GLFW;

/** Keys: toggle auto-pickup (default N) and hold to pick up items by hand (default Left Alt). See world/PickupControl. */
public final class PickupKeys {
    public static final String CATEGORY = "key.categories.crownfall";
    public static final KeyMapping TOGGLE = new KeyMapping("key.crownfall.pickup_toggle", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_N, CATEGORY);
    public static final KeyMapping MANUAL = new KeyMapping("key.crownfall.pickup_manual", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_LEFT_ALT, CATEGORY);

    private static boolean auto = true;
    private static boolean lastManual;

    private PickupKeys() {}

    @Mod.EventBusSubscriber(modid = Crownfall.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
    public static final class ModBus {
        @SubscribeEvent
        public static void register(RegisterKeyMappingsEvent event) {
            event.register(TOGGLE);
            event.register(MANUAL);
        }
    }

    @Mod.EventBusSubscriber(modid = Crownfall.MOD_ID, bus = Mod.EventBusSubscriber.Bus.FORGE, value = Dist.CLIENT)
    public static final class ForgeBus {
        @SubscribeEvent
        public static void tick(TickEvent.ClientTickEvent event) {
            if (event.phase != TickEvent.Phase.END || Minecraft.getInstance().player == null) return;
            boolean changed = false;
            while (TOGGLE.consumeClick()) { auto = !auto; changed = true; }
            boolean manual = MANUAL.isDown();
            if (manual != lastManual) { lastManual = manual; changed = true; }
            if (changed) send();
        }

        @SubscribeEvent
        public static void login(ClientPlayerNetworkEvent.LoggingIn event) {
            lastManual = false;
            if (!auto) send(); // keep the player's choice across worlds in this session
        }
    }

    private static void send() {
        if (Minecraft.getInstance().getConnection() != null) CrownfallNetwork.CHANNEL.sendToServer(new PickupModePacket(auto, lastManual));
    }
}
