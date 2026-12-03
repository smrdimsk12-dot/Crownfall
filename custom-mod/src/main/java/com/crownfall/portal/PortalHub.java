package com.crownfall.portal;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.HashMap;
import java.util.Map;

/**
 * The arrival hall in a dimension: an 11x11 platform of the realm's stone with the return portal on the north side and four
 * light posts. Where it stands is saved per dimension so it is built once; if its portal is gone it is rebuilt.
 * Frame (4 wide, 5 tall, interior 2x3) is in the plane z = origin.z; arrival is 3 blocks south of it.
 */
public final class PortalHub {
    private static final int R = 5;

    private PortalHub() {}

    static final class HubData extends SavedData {
        final Map<String, BlockPos> hubs = new HashMap<>();

        static HubData load(CompoundTag tag) {
            HubData d = new HubData();
            for (String key : tag.getAllKeys()) d.hubs.put(key, BlockPos.of(tag.getLong(key)));
            return d;
        }

        @Override
        public CompoundTag save(CompoundTag tag) {
            hubs.forEach((k, v) -> tag.putLong(k, v.asLong()));
            return tag;
        }
    }

    /** Returns the floor-centre of the hub for this portal in that level, building it first if needed. */
    public static BlockPos ensure(ServerLevel level, PortalType type) {
        HubData data = level.getDataStorage().computeIfAbsent(HubData::load, HubData::new, "crownfall_portal_hubs");
        BlockPos origin = data.hubs.get(type.name);
        if (origin == null) {
            origin = locate(level, type);
            data.hubs.put(type.name, origin);
            data.setDirty();
        }
        if (!level.getBlockState(origin.offset(0, 3, 0)).is(type.portal.get())) build(level, type, origin);
        return origin;
    }

    private static BlockPos locate(ServerLevel level, PortalType type) {
        int min = level.getMinBuildHeight() + 6, max = level.getMaxBuildHeight() - 14;
        int y;
        switch (type.hubMode) {
            case FIXED_SHELL, FIXED_OPEN -> y = type.fixedY;
            case OCEAN_SHELL -> y = level.getHeight(Heightmap.Types.OCEAN_FLOOR_WG, 0, 0) - 1;
            default -> y = Math.max(level.getHeight(Heightmap.Types.WORLD_SURFACE_WG, 0, 0) - 1, level.getSeaLevel() + 1);
        }
        return new BlockPos(0, Math.max(min, Math.min(max, y)), 0);
    }

    private static void set(Level level, BlockPos pos, BlockState state) {
        level.setBlock(pos, state, Block.UPDATE_CLIENTS);
    }

    static void build(ServerLevel level, PortalType type, BlockPos o) {
        BlockState floor = type.floor.get().defaultBlockState();
        BlockState air = Blocks.AIR.defaultBlockState();
        boolean shell = type.hubMode == PortalType.HubMode.OCEAN_SHELL || type.hubMode == PortalType.HubMode.FIXED_SHELL;
        int ext = shell ? R + 1 : R;
        for (int dx = -ext; dx <= ext; dx++) {
            for (int dz = -ext; dz <= ext; dz++) {
                boolean edge = shell && (Math.abs(dx) == ext || Math.abs(dz) == ext);
                set(level, o.offset(dx, 0, dz), floor);
                for (int dy = 1; dy <= 7; dy++) set(level, o.offset(dx, dy, dz), edge || shell && dy == 7 ? floor : air);
            }
        }
        // light posts in the corners
        for (int sx : new int[] {-4, 4}) {
            for (int sz : new int[] {-4, 4}) {
                set(level, o.offset(sx, 1, sz), floor);
                set(level, o.offset(sx, 2, sz), type.light.get().defaultBlockState());
            }
        }
        // the frame: x -2..1, y +1..+5, in the plane z = 0
        BlockState frame = type.frame.get().defaultBlockState();
        for (int fx = -2; fx <= 1; fx++) {
            for (int fy = 1; fy <= 5; fy++) {
                boolean border = fx == -2 || fx == 1 || fy == 1 || fy == 5;
                set(level, o.offset(fx, fy, 0), border ? frame : air);
            }
        }
        PortalShape.Opening opening = PortalShape.find(level, o.offset(-2, 1, 0), type.frame.get());
        if (opening != null) PortalShape.light(level, opening, type.portal.get());
    }
}
