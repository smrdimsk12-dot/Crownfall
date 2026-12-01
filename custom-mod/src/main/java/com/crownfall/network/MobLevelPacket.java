package com.crownfall.network;

import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.fml.DistExecutor;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public record MobLevelPacket(int entityId, int level) {
    public static void encode(MobLevelPacket p, FriendlyByteBuf buf) {
        buf.writeVarInt(p.entityId);
        buf.writeVarInt(p.level);
    }

    public static MobLevelPacket decode(FriendlyByteBuf buf) {
        return new MobLevelPacket(buf.readVarInt(), buf.readVarInt());
    }

    public static void handle(MobLevelPacket p, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> DistExecutor.unsafeRunWhenOn(Dist.CLIENT,
                () -> () -> com.crownfall.client.ClientMobLevels.set(p.entityId, p.level)));
        ctx.get().setPacketHandled(true);
    }
}
