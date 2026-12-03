package com.crownfall.portal;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Finds the opening a frame encloses: a flood fill in a vertical plane that must be bounded entirely by this portal's
 * frame blocks (any shape of frame works, 2x3 up to 21x21).
 */
public final class PortalShape {
    private static final int MAX_CELLS = 400;
    private static final int MAX_SIZE = 21;

    private PortalShape() {}

    public record Opening(List<BlockPos> cells, Direction.Axis axis) {}

    private static boolean isEmpty(BlockState s) {
        return s.isAir() || s.canBeReplaced() && s.getFluidState().isEmpty() && !s.liquid();
    }

    /** Looks around a frame block for a closed opening; null when there is none. */
    public static Opening find(Level level, BlockPos frameAt, Block frame) {
        for (BlockPos start : BlockPos.betweenClosed(frameAt.offset(-1, -1, -1), frameAt.offset(1, 1, 1))) {
            if (!isEmpty(level.getBlockState(start))) continue;
            start = start.immutable();
            for (Direction.Axis axis : new Direction.Axis[] {Direction.Axis.X, Direction.Axis.Z}) {
                List<BlockPos> cells = fill(level, start, axis, frame);
                if (cells != null) return new Opening(cells, axis);
            }
        }
        return null;
    }

    private static List<BlockPos> fill(Level level, BlockPos start, Direction.Axis axis, Block frame) {
        Direction side = axis == Direction.Axis.X ? Direction.EAST : Direction.SOUTH;
        Direction[] plane = {side, side.getOpposite(), Direction.UP, Direction.DOWN};
        Set<BlockPos> seen = new HashSet<>();
        ArrayDeque<BlockPos> queue = new ArrayDeque<>();
        List<BlockPos> cells = new ArrayList<>();
        queue.add(start);
        seen.add(start);
        int minY = start.getY(), maxY = start.getY(), minS = side.getAxis().choose(start.getX(), 0, start.getZ()), maxS = minS;
        while (!queue.isEmpty()) {
            BlockPos p = queue.poll();
            cells.add(p);
            if (cells.size() > MAX_CELLS) return null;
            int sc = side.getAxis().choose(p.getX(), 0, p.getZ());
            minY = Math.min(minY, p.getY());
            maxY = Math.max(maxY, p.getY());
            minS = Math.min(minS, sc);
            maxS = Math.max(maxS, sc);
            if (maxY - minY >= MAX_SIZE || maxS - minS >= MAX_SIZE) return null;
            for (Direction d : plane) {
                BlockPos n = p.relative(d);
                if (seen.contains(n)) continue;
                BlockState ns = level.getBlockState(n);
                if (ns.is(frame)) continue;
                if (!isEmpty(ns)) return null;
                seen.add(n);
                queue.add(n);
            }
        }
        if (maxY - minY + 1 < 3 || maxS - minS + 1 < 2) return null;
        return cells;
    }

    /** Fills the opening with the portal surface. */
    public static void light(Level level, Opening opening, Block portal) {
        BlockState state = portal.defaultBlockState().setValue(BlockStateProperties.HORIZONTAL_AXIS, opening.axis());
        for (BlockPos p : opening.cells()) level.setBlock(p, state, Block.UPDATE_CLIENTS);
    }
}
