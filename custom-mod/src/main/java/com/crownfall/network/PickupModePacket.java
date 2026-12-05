package com.crownfall.network;

import com.crownfall.world.PickupControl;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Client to server: auto-pickup on/off and whether the "pick up" key is held. */
public record PickupModePacket(boolean autoPickup, boolean manualHeld) {
    public static void encode(PickupModePacket p, FriendlyByteBuf buf) {
        buf.writeBoolean(p.autoPickup);
        buf.writeBoolean(p.manualHeld);
    }

    public static PickupModePacket decode(FriendlyByteBuf buf) {
        return new PickupModePacket(buf.readBoolean(), buf.readBoolean());
    }

    public static void handle(PickupModePacket p, Supplier<NetworkEvent.Context> ctx) {
        var sender = ctx.get().getSender();
        ctx.get().enqueueWork(() -> { if (sender != null) PickupControl.set(sender, p.autoPickup, p.manualHeld); });
        ctx.get().setPacketHandled(true);
    }
}
