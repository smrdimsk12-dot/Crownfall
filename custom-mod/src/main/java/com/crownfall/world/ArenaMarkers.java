package com.crownfall.world;

import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.saveddata.SavedData;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;

/**
 * Named positions the builders placed as Data-mode structure blocks (spawn:*, arena:*, spring:N, perch:N,
 * platform:N, host_gate:N, mound:N, light:brazier, trial:*, ...), recorded when a piece is placed (rotation
 * already applied) and queried by the boss classes:
 * <pre>
 *   List&lt;BlockPos&gt; springs = ArenaMarkers.get(level, boss.blockPosition(), "spring");   // spring:1, spring:2 ...
 *   List&lt;BlockPos&gt; centre  = ArenaMarkers.get(level, boss.blockPosition(), "arena:center");
 * </pre>
 * Which markers belong to the arena: those of the piece whose box contains {@code near}; else the piece of the
 * nearest marker within 128 blocks.  Sorted by numeric suffix.  Empty list if none.
 */
public final class ArenaMarkers extends SavedData {
    private static final String NAME = "crownfall_arena_markers";
    private static final Object LOCK = new Object();
    public static final int SEARCH_RADIUS = 128;

    private record Entry(String name, BlockPos pos, BoundingBox box) {}

    private final List<Entry> entries = new ArrayList<>();

    private static ArenaMarkers storage(ServerLevel level) {
        return level.getDataStorage().computeIfAbsent(ArenaMarkers::load, ArenaMarkers::new, NAME);
    }

    /** Records a marker (called while a piece generates; may run on a worldgen thread). */
    public static void record(ServerLevel level, String name, BlockPos pos, BoundingBox pieceBox) {
        synchronized (LOCK) {
            ArenaMarkers s = storage(level);
            for (Entry e : s.entries) if (e.pos.equals(pos) && e.name.equals(name)) return;
            s.entries.add(new Entry(name, pos.immutable(), pieceBox));
            s.setDirty();
        }
    }

    /**
     * World positions of the markers called {@code name} in the arena nearest {@code near}.
     * {@code name} is either a full name ("spring:2", "arena:center") or a prefix ("spring" returns spring:1..N).
     */
    public static List<BlockPos> get(ServerLevel level, BlockPos near, String name) {
        List<Entry> hits = new ArrayList<>();
        synchronized (LOCK) {
            ArenaMarkers s = storage(level);
            BoundingBox group = null;
            double best = Double.MAX_VALUE;
            for (Entry e : s.entries) {
                if (e.box.isInside(near)) { group = e.box; best = -1; break; }
                double d = e.pos.distSqr(near);
                if (d < best && d <= (double) SEARCH_RADIUS * SEARCH_RADIUS) { best = d; group = e.box; }
            }
            if (group == null) return List.of();
            String want = name.toLowerCase(Locale.ROOT);
            for (Entry e : s.entries) {
                if (!e.box.equals(group)) continue;
                if (e.name.equals(want) || e.name.startsWith(want + ":")) hits.add(e);
            }
        }
        hits.sort(Comparator.comparingInt((Entry e) -> suffix(e.name)).thenComparing(e -> e.name));
        List<BlockPos> out = new ArrayList<>(hits.size());
        for (Entry e : hits) out.add(e.pos);
        return out;
    }

    /** Every marker called {@code name} within {@code radius} blocks of {@code near}, whatever piece it is in (nearest first). */
    public static List<BlockPos> findNear(ServerLevel level, BlockPos near, String name, int radius) {
        List<BlockPos> out = new ArrayList<>();
        String want = name.toLowerCase(Locale.ROOT);
        synchronized (LOCK) {
            for (Entry e : storage(level).entries) {
                if ((e.name.equals(want) || e.name.startsWith(want + ":")) && e.pos.distSqr(near) <= (double) radius * radius) out.add(e.pos);
            }
        }
        out.sort(Comparator.comparingDouble(p -> p.distSqr(near)));
        return out;
    }

    /** First marker with that name, or null. */
    public static BlockPos first(ServerLevel level, BlockPos near, String name) {
        List<BlockPos> l = get(level, near, name);
        return l.isEmpty() ? null : l.get(0);
    }

    private static int suffix(String name) {
        int i = name.lastIndexOf(':');
        if (i < 0) return 0;
        try { return Integer.parseInt(name.substring(i + 1)); } catch (NumberFormatException e) { return 0; }
    }

    public static ArenaMarkers load(CompoundTag tag) {
        ArenaMarkers s = new ArenaMarkers();
        for (Tag t : tag.getList("markers", Tag.TAG_COMPOUND)) {
            CompoundTag c = (CompoundTag) t;
            int[] b = c.getIntArray("box");
            if (b.length != 6) continue;
            s.entries.add(new Entry(c.getString("n"), BlockPos.of(c.getLong("p")), new BoundingBox(b[0], b[1], b[2], b[3], b[4], b[5])));
        }
        return s;
    }

    @Override
    public CompoundTag save(CompoundTag tag) {
        ListTag list = new ListTag();
        synchronized (LOCK) {
            for (Entry e : entries) {
                CompoundTag c = new CompoundTag();
                c.putString("n", e.name);
                c.putLong("p", e.pos.asLong());
                c.putIntArray("box", new int[]{e.box.minX(), e.box.minY(), e.box.minZ(), e.box.maxX(), e.box.maxY(), e.box.maxZ()});
                list.add(c);
            }
        }
        tag.put("markers", list);
        return tag;
    }
}
