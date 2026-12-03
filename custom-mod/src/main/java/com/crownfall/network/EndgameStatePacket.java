package com.crownfall.network;

import com.crownfall.world.EndgameState;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

/** Server to client: the world's endgame flags (see EndgameState). */
public record EndgameStatePacket(boolean emperorDefeated) {
    public static void encode(EndgameStatePacket p, FriendlyByteBuf buf) {
        buf.writeBoolean(p.emperorDefeated);
    }

    public static EndgameStatePacket decode(FriendlyByteBuf buf) {
        return new EndgameStatePacket(buf.readBoolean());
    }

    public static void handle(EndgameStatePacket p, Supplier<NetworkEvent.Context> ctx) {
        ctx.get().enqueueWork(() -> EndgameState.setClient(p.emperorDefeated));
        ctx.get().setPacketHandled(true);
    }
}
