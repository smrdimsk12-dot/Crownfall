package com.crownfall.network;

import com.crownfall.Crownfall;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.network.NetworkDirection;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

import java.util.Optional;

/** Server-authoritative sync: the server computes levels, the client only displays them. */
public final class CrownfallNetwork {
    private static final String VERSION = "2";
    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "main"), () -> VERSION, VERSION::equals, VERSION::equals);

    private CrownfallNetwork() {}

    public static void register() {
        CHANNEL.registerMessage(0, MobLevelPacket.class, MobLevelPacket::encode, MobLevelPacket::decode,
                MobLevelPacket::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        CHANNEL.registerMessage(1, EndgameStatePacket.class, EndgameStatePacket::encode, EndgameStatePacket::decode,
                EndgameStatePacket::handle, Optional.of(NetworkDirection.PLAY_TO_CLIENT));
        CHANNEL.registerMessage(2, PickupModePacket.class, PickupModePacket::encode, PickupModePacket::decode,
                PickupModePacket::handle, Optional.of(NetworkDirection.PLAY_TO_SERVER));
    }

    public static void sendLevel(ServerPlayer player, Entity entity, int level) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), new MobLevelPacket(entity.getId(), level));
    }

    public static void broadcastLevel(Entity entity, int level) {
        CHANNEL.send(PacketDistributor.TRACKING_ENTITY.with(() -> entity), new MobLevelPacket(entity.getId(), level));
    }
}
