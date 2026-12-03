package com.crownfall.portal;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;

/**
 * Moves a player through a dimension portal. Going in builds (or finds) the arrival hall and remembers where they stood;
 * stepping into the hall's portal brings them back there (or to the Overworld's spawn if that was lost).
 */
public final class PortalTravel {
    private static final String RETURN = "crownfallReturn";

    private PortalTravel() {}

    public static void travel(ServerPlayer player, PortalType type, BlockPos portalPos) {
        ServerLevel from = player.serverLevel();
        var server = player.getServer();
        if (server == null) return;
        if (from.dimension().equals(type.dimension)) {
            back(player, from);
            return;
        }
        ServerLevel to = server.getLevel(type.dimension);
        if (to == null) {
            player.displayClientMessage(Component.translatable("message.crownfall.portal.missing"), true);
            return;
        }
        CompoundTag mark = new CompoundTag();
        mark.putString("dim", from.dimension().location().toString());
        mark.putDouble("x", player.getX());
        mark.putDouble("y", player.getY());
        mark.putDouble("z", player.getZ());
        mark.putFloat("yRot", player.getYRot());
        BlockPos arrival = PortalHub.ensure(to, type);
        double ax = arrival.getX(), ay = arrival.getY() + 1.0, az = arrival.getZ() + 3.5;
        Entity moved = player.changeDimension(to, new PortalTeleporter(ax, ay, az, 180.0f));
        if (moved instanceof ServerPlayer p) {
            p.getPersistentData().put(RETURN, mark);
            p.setPortalCooldown(100);
            p.connection.teleport(ax, ay, az, 180.0f, 0.0f);
        }
    }

    private static void back(ServerPlayer player, ServerLevel from) {
        var server = player.getServer();
        CompoundTag mark = player.getPersistentData().getCompound(RETURN);
        ServerLevel to = server.overworld();
        double x, y, z;
        float yRot = player.getYRot();
        if (mark.contains("dim")) {
            ServerLevel saved = server.getLevel(ResourceKey.create(Registries.DIMENSION, new ResourceLocation(mark.getString("dim"))));
            if (saved != null) to = saved;
            x = mark.getDouble("x");
            y = mark.getDouble("y");
            z = mark.getDouble("z");
            yRot = mark.getFloat("yRot");
        } else {
            BlockPos spawn = to.getSharedSpawnPos();
            x = spawn.getX() + 0.5;
            z = spawn.getZ() + 0.5;
            y = to.getHeight(Heightmap.Types.MOTION_BLOCKING, spawn.getX(), spawn.getZ());
        }
        Entity moved = player.changeDimension(to, new PortalTeleporter(x, y, z, yRot));
        if (moved instanceof ServerPlayer p) {
            p.setPortalCooldown(100);
            p.connection.teleport(x, y, z, yRot, 0.0f);
        }
    }

    /** Level key helper for tests and commands. */
    public static ResourceKey<Level> overworld() {
        return Level.OVERWORLD;
    }
}
