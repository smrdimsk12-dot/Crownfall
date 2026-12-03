package com.crownfall.world;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;

import java.util.List;

/**
 * The builders' arena markers (Data-mode structure blocks) round a placed arena, read once when the arena is
 * placed by worldgen.
 *
 * <p><b>Stub.</b> The worldgen helper owns the real implementation; this placeholder keeps the endgame bosses
 * compiling and always answers an empty list, so they fall back to positions relative to their spawn point (or
 * to the points the {@code /crownfall arena} command hands them). Callers pass either a full marker name
 * ({@code "arena:center"}) or a numbered prefix ({@code "host_gate"} for {@code host_gate:1} to {@code host_gate:6}).
 */
public final class ArenaMarkers {
    private ArenaMarkers() {}

    /** The markers called {@code name} near {@code near}, sorted by numeric suffix; empty if there are none. */
    public static List<BlockPos> get(ServerLevel level, BlockPos near, String name) {
        return List.of();
    }
}
