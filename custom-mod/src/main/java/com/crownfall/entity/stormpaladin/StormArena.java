package com.crownfall.entity.stormpaladin;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.nbt.Tag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.StructureBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.StructureMode;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The Storm Paladin's breaking floor (storm-paladin.md §1, storm-citadel.md §5 D). The arena is read from
 * the builders' markers, Data-mode structure blocks: {@code arena:center} (standing level on the centre
 * section), {@code arena:door}, {@code spawn:storm_paladin}, {@code reward_chest} and {@code platform:1} to
 * {@code platform:7} (one under the floor in the middle of each section; 1 is the centre). The seams between
 * the sections are cyan glazed terracotta in the floor. The placeholder arena places the same markers.
 *
 * <p>In phase 2 the seams are removed (the whole slab under them) and the six wedges move one block outward,
 * every other one one block up (the fair rule: at most 2 apart and 2 up or down, never both); while phase 2
 * lasts the wedges swap heights now and then. Everything is put back exactly as it was on a wipe and when
 * she dies (a snapshot of the floor taken when it breaks).
 */
public final class StormArena {
    public static final String CENTER = "arena:center";
    public static final String DOOR = "arena:door";
    public static final String SPAWN = "spawn:storm_paladin";
    public static final String REWARD_CHEST = "reward_chest";
    public static final String PLATFORM = "platform:";
    public static final Block SEAM = Blocks.CYAN_GLAZED_TERRACOTTA;
    /** Spec 72: the fight floor is 31 across. */
    public static final double FLOOR_RADIUS = 15.5;
    /** Deepest floor slab moved with a section. */
    public static final int MAX_DEPTH = 3;
    private static final int SET_FLAGS = Block.UPDATE_CLIENTS | Block.UPDATE_KNOWN_SHAPE;

    /** One floor section: its columns (top block positions at rest) and where it has moved. */
    public static final class Section {
        public final int id;
        public final BlockPos marker;
        final List<BlockPos> tops = new ArrayList<>();
        final List<Integer> depths = new ArrayList<>();
        final Set<Long> columns = new HashSet<>();
        int dx, dy, dz;

        Section(int id, BlockPos marker) {
            this.id = id;
            this.marker = marker;
        }

        public int size() { return tops.size(); }
        public int offsetY() { return dy; }
        public BlockPos offset() { return new BlockPos(dx, dy, dz); }

        void add(BlockPos top, int depth) {
            tops.add(top.immutable());
            depths.add(depth);
            columns.add(colKey(top.getX(), top.getZ()));
        }

        /** True if the column under (x, z) belongs to this section where it stands now. */
        public boolean covers(double x, double z) {
            return columns.contains(colKey(Mth_floor(x) - dx, Mth_floor(z) - dz));
        }

        /** The top of the floor here now, plus one: where a player stands. */
        public Vec3 standAt(int floorTop) {
            return new Vec3(marker.getX() + 0.5 + dx, floorTop + 1 + dy, marker.getZ() + 0.5 + dz);
        }

        /** A random spot on this section's top. */
        public BlockPos randomTop(net.minecraft.util.RandomSource random) {
            BlockPos t = tops.get(random.nextInt(tops.size()));
            return t.offset(dx, dy, dz);
        }
    }

    private static int Mth_floor(double d) { return (int) Math.floor(d); }
    private static long colKey(int x, int z) { return ((long) x << 32) ^ (z & 0xffffffffL); }

    public final BlockPos center;
    public final int floorTop;
    @Nullable public BlockPos door;
    @Nullable public BlockPos spawn;
    @Nullable public BlockPos rewardChest;
    private final List<Section> sections = new ArrayList<>();
    private final List<BlockPos> seams = new ArrayList<>();
    private final List<BlockPos> rods = new ArrayList<>();
    @Nullable private Map<Long, BlockState> snapshot;
    private boolean broken;

    private StormArena(BlockPos center, int floorTop) {
        this.center = center.immutable();
        this.floorTop = floorTop;
    }

    public List<Section> sections() { return sections; }
    public List<BlockPos> rods() { return rods; }
    public int seamCount() { return seams.size(); }
    public boolean isBroken() { return broken; }

    // ================================================================ reading the markers

    public record Marker(String name, BlockPos pos) {}

    /** Every Data-mode structure block within the box, with its metadata (the marker name). */
    public static List<Marker> findMarkers(Level level, BlockPos around, int radius, int down, int up) {
        List<Marker> out = new ArrayList<>();
        AABB box = new AABB(around).inflate(radius, 0, radius).expandTowards(0, up, 0).expandTowards(0, -down, 0);
        for (int cx = ((int) box.minX) >> 4; cx <= ((int) box.maxX) >> 4; cx++) {
            for (int cz = ((int) box.minZ) >> 4; cz <= ((int) box.maxZ) >> 4; cz++) {
                if (!level.hasChunk(cx, cz)) continue;
                for (BlockEntity be : level.getChunk(cx, cz).getBlockEntities().values()) {
                    if (be instanceof StructureBlockEntity sb && sb.getMode() == StructureMode.DATA && box.contains(Vec3.atCenterOf(sb.getBlockPos()))) {
                        out.add(new Marker(sb.getMetaData().trim(), sb.getBlockPos().immutable()));
                    }
                }
            }
        }
        return out;
    }

    /**
     * Reads the arena round a point (the boss's home): the markers within {@code radius}, the sections and
     * the seams. The markers are replaced (air at standing level, the floor's own block under the floor) so
     * nothing of them shows. Without platform markers the arena has no sections and its floor never breaks.
     */
    public static StormArena scan(ServerLevel level, BlockPos home, int radius) {
        List<Marker> markers = findMarkers(level, home, radius + 4, 8, 8);
        BlockPos center = null, door = null, spawn = null, chest = null;
        Map<Integer, BlockPos> platforms = new HashMap<>();
        for (Marker m : markers) {
            switch (m.name()) {
                case CENTER -> center = m.pos();
                case DOOR -> door = m.pos();
                case SPAWN -> spawn = m.pos();
                case REWARD_CHEST -> chest = m.pos();
                default -> {
                    if (m.name().startsWith(PLATFORM)) {
                        try {
                            platforms.put(Integer.parseInt(m.name().substring(PLATFORM.length()).trim()), m.pos());
                        } catch (NumberFormatException ignored) {
                            // not one of ours
                        }
                    }
                }
            }
        }
        if (center == null) center = home;
        int floorTop = center.getY() - 1;
        StormArena arena = new StormArena(center, floorTop);
        arena.door = door;
        arena.spawn = spawn;
        arena.rewardChest = chest;
        for (Marker m : markers) consumeMarker(level, m.pos());
        // No platform markers: an arena without a breaking floor (she still fights, the floor just stays whole).
        if (!platforms.isEmpty()) arena.buildSections(level, platforms);
        arena.findRods(level, radius + 3);
        return arena;
    }

    /** Replaces a marker block: air at standing level, the neighbouring floor block inside the floor. */
    private static void consumeMarker(ServerLevel level, BlockPos pos) {
        BlockState fill = Blocks.AIR.defaultBlockState();
        for (BlockPos n : new BlockPos[]{pos.north(), pos.south(), pos.east(), pos.west()}) {
            BlockState s = level.getBlockState(n);
            if (!s.isAir() && !s.is(Blocks.STRUCTURE_BLOCK) && !s.is(SEAM) && s.isCollisionShapeFullBlock(level, n)) {
                fill = s;
                break;
            }
        }
        if (level.getBlockState(pos.above()).isAir()) fill = Blocks.AIR.defaultBlockState(); // standing level: just clear it
        level.setBlock(pos, fill, Block.UPDATE_ALL);
    }

    private boolean inFloor(int x, int z) {
        double dx = x + 0.5 - (center.getX() + 0.5), dz = z + 0.5 - (center.getZ() + 0.5);
        return dx * dx + dz * dz <= FLOOR_RADIUS * FLOOR_RADIUS;
    }

    private int depthAt(Level level, int x, int z) {
        int d = 0;
        while (d < MAX_DEPTH) {
            BlockState s = level.getBlockState(new BlockPos(x, floorTop - d, z));
            if (s.isAir()) break;
            d++;
        }
        return d;
    }

    /** Flood fills each section from its platform marker across the floor, stopping at seams and the floor's edge. */
    private void buildSections(Level level, Map<Integer, BlockPos> platforms) {
        Set<Long> taken = new HashSet<>();
        List<Integer> ids = new ArrayList<>(platforms.keySet());
        ids.sort(Integer::compareTo);
        for (int id : ids) {
            BlockPos m = platforms.get(id);
            Section s = new Section(id, new BlockPos(m.getX(), floorTop, m.getZ()));
            ArrayDeque<long[]> queue = new ArrayDeque<>();
            queue.add(new long[]{m.getX(), m.getZ()});
            while (!queue.isEmpty()) {
                long[] c = queue.poll();
                int x = (int) c[0], z = (int) c[1];
                long key = colKey(x, z);
                if (taken.contains(key) || !inFloor(x, z)) continue;
                BlockPos top = new BlockPos(x, floorTop, z);
                BlockState st = level.getBlockState(top);
                if (st.isAir() || st.is(SEAM) || st.is(Blocks.STRUCTURE_BLOCK)) continue;
                taken.add(key);
                s.add(top, Math.max(1, depthAt(level, x, z)));
                queue.add(new long[]{x + 1, z});
                queue.add(new long[]{x - 1, z});
                queue.add(new long[]{x, z + 1});
                queue.add(new long[]{x, z - 1});
            }
            if (s.size() > 0) sections.add(s);
        }
        if (sections.isEmpty()) return;
        int r = (int) Math.ceil(FLOOR_RADIUS);
        for (int x = center.getX() - r; x <= center.getX() + r; x++) {
            for (int z = center.getZ() - r; z <= center.getZ() + r; z++) {
                BlockPos top = new BlockPos(x, floorTop, z);
                if (inFloor(x, z) && level.getBlockState(top).is(SEAM)) seams.add(top);
            }
        }
    }

    /** The lightning rods round the edge (lightning rods or end rods, the builders' stand-in): the top block of each. */
    private void findRods(Level level, int radius) {
        for (int x = center.getX() - radius; x <= center.getX() + radius; x++) {
            for (int z = center.getZ() - radius; z <= center.getZ() + radius; z++) {
                for (int y = floorTop + 12; y >= floorTop - 2; y--) {
                    BlockPos p = new BlockPos(x, y, z);
                    BlockState s = level.getBlockState(p);
                    if (s.is(Blocks.LIGHTNING_ROD) || s.is(Blocks.END_ROD)) {
                        if (!level.getBlockState(p.above()).is(s.getBlock())) rods.add(p);
                        break;
                    }
                }
            }
        }
    }

    /** The section under a position (where it stands now), or null (in a gap, off the floor). */
    @Nullable
    public Section sectionAt(Vec3 pos) {
        Section best = null;
        double bestDy = Double.MAX_VALUE;
        for (Section s : sections) {
            if (!s.covers(pos.x, pos.z)) continue;
            double dy = Math.abs(pos.y - (floorTop + 1 + s.dy));
            if (dy < bestDy && dy < 6) {
                bestDy = dy;
                best = s;
            }
        }
        return best;
    }

    // ================================================================ breaking and mending

    /** The box the floor can touch while it is broken: every section and seam, 2 blocks round, a little up and down. */
    private Iterable<BlockPos> floorBox() {
        int[] b = bounds();
        return BlockPos.betweenClosed(b[0] - 2, floorTop - MAX_DEPTH - 2, b[2] - 2, b[1] + 2, floorTop + 3, b[3] + 2);
    }

    /** minX, maxX, minZ, maxZ of every section and seam column. */
    private int[] bounds() {
        int minX = center.getX(), maxX = center.getX(), minZ = center.getZ(), maxZ = center.getZ();
        List<BlockPos> all = new ArrayList<>(seams);
        for (Section s : sections) all.addAll(s.tops);
        for (BlockPos p : all) {
            minX = Math.min(minX, p.getX());
            maxX = Math.max(maxX, p.getX());
            minZ = Math.min(minZ, p.getZ());
            maxZ = Math.max(maxZ, p.getZ());
        }
        return new int[]{minX, maxX, minZ, maxZ};
    }

    private void takeSnapshot(Level level) {
        snapshot = new HashMap<>();
        for (BlockPos p : floorBox()) {
            BlockState s = level.getBlockState(p);
            if (!s.isAir()) snapshot.put(p.asLong(), s);
        }
    }

    /** Breaks the floor: seams out, wedges apart and up. Returns how many sections moved. Public for GameTests. */
    public int breakFloor(ServerLevel level) {
        if (broken) return 0;
        takeSnapshot(level);
        broken = true;
        for (BlockPos top : seams) {
            for (int d = 0; d < MAX_DEPTH; d++) {
                BlockPos p = top.below(d);
                if (level.getBlockState(p).isAir()) break;
                level.setBlock(p, Blocks.AIR.defaultBlockState(), SET_FLAGS);
            }
            level.sendParticles(net.minecraft.core.particles.ParticleTypes.CLOUD, top.getX() + 0.5, top.getY() + 0.6, top.getZ() + 0.5, 1, 0.2, 0.1, 0.2, 0.01);
        }
        List<Section> wedges = wedges();
        int moved = 0;
        for (int i = 0; i < wedges.size(); i++) {
            Section s = wedges.get(i);
            double ax = s.marker.getX() - center.getX(), az = s.marker.getZ() - center.getZ();
            double len = Math.sqrt(ax * ax + az * az);
            int ox = len < 1 ? 0 : (int) Math.round(ax / len);
            int oz = len < 1 ? 0 : (int) Math.round(az / len);
            shift(level, s, ox, i % 2 == 0 ? 1 : 0, oz);
            moved++;
        }
        return moved;
    }

    /** The six wedges (every section but the centre one), in order round the circle. */
    private List<Section> wedges() {
        List<Section> out = new ArrayList<>();
        for (Section s : sections) {
            if (s.marker.getX() == center.getX() && s.marker.getZ() == center.getZ()) continue;
            if (s.id == 1 && sections.size() > 1) continue;
            out.add(s);
        }
        out.sort(Comparator.comparingDouble(s -> Math.atan2(s.marker.getZ() - center.getZ(), s.marker.getX() - center.getX())));
        return out;
    }

    /** The wedges swap heights: the raised ones sink one block, the others rise one. Public for GameTests. */
    public void driftWedges(ServerLevel level) {
        if (!broken) return;
        for (Section s : wedges()) shift(level, s, 0, s.dy > 0 ? -1 : 1, 0);
    }

    /** The wedges that will rise at the next drift (for the telegraph). */
    public List<Section> risingNext() {
        List<Section> out = new ArrayList<>();
        if (broken) for (Section s : wedges()) if (s.dy <= 0) out.add(s);
        return out;
    }

    /** Moves one section's blocks, carrying whoever stands on it. */
    private void shift(ServerLevel level, Section s, int ddx, int ddy, int ddz) {
        if (ddx == 0 && ddy == 0 && ddz == 0) return;
        List<LivingEntity> riders = new ArrayList<>();
        AABB area = new AABB(center).inflate(FLOOR_RADIUS + 3, 8, FLOOR_RADIUS + 3);
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, area, Entity::isAlive)) {
            if (sectionAt(e.position()) == s && e.getY() >= floorTop + s.dy + 0.5) riders.add(e);
        }
        List<BlockPos> from = new ArrayList<>();
        List<BlockState> states = new ArrayList<>();
        for (int i = 0; i < s.tops.size(); i++) {
            BlockPos top = s.tops.get(i).offset(s.dx, s.dy, s.dz);
            for (int d = 0; d < s.depths.get(i); d++) {
                BlockPos p = top.below(d);
                from.add(p);
                states.add(level.getBlockState(p));
            }
        }
        for (BlockPos p : from) level.setBlock(p, Blocks.AIR.defaultBlockState(), SET_FLAGS);
        for (int i = 0; i < from.size(); i++) {
            if (!states.get(i).isAir()) level.setBlock(from.get(i).offset(ddx, ddy, ddz), states.get(i), SET_FLAGS);
        }
        s.dx += ddx;
        s.dy += ddy;
        s.dz += ddz;
        for (LivingEntity e : riders) e.teleportTo(e.getX() + ddx, e.getY() + ddy, e.getZ() + ddz);
    }

    /** Puts the floor back exactly as it was before it broke. Public for GameTests. */
    public void restore(ServerLevel level) {
        if (!broken) return;
        if (snapshot != null) {
            for (BlockPos p : floorBox()) {
                BlockState want = snapshot.getOrDefault(p.asLong(), Blocks.AIR.defaultBlockState());
                if (level.getBlockState(p) != want) level.setBlock(p, want, Block.UPDATE_ALL);
            }
        }
        for (Section s : sections) s.dx = s.dy = s.dz = 0;
        broken = false;
        snapshot = null;
        // Nobody ends up inside the mended floor.
        int[] b = bounds();
        AABB box = new AABB(b[0] - 2, floorTop - MAX_DEPTH - 2, b[2] - 2, b[1] + 3, floorTop + 4, b[3] + 3);
        for (LivingEntity e : level.getEntitiesOfClass(LivingEntity.class, box, Entity::isAlive)) {
            int tries = 0;
            while (!level.noCollision(e) && tries++ < 4) e.teleportTo(e.getX(), Math.floor(e.getY()) + 1, e.getZ());
        }
    }

    // ================================================================ saving

    public CompoundTag save() {
        CompoundTag tag = new CompoundTag();
        tag.put("Center", NbtUtils.writeBlockPos(center));
        tag.putInt("FloorTop", floorTop);
        if (door != null) tag.put("Door", NbtUtils.writeBlockPos(door));
        if (spawn != null) tag.put("Spawn", NbtUtils.writeBlockPos(spawn));
        if (rewardChest != null) tag.put("RewardChest", NbtUtils.writeBlockPos(rewardChest));
        ListTag secs = new ListTag();
        for (Section s : sections) {
            CompoundTag st = new CompoundTag();
            st.putInt("Id", s.id);
            st.put("Marker", NbtUtils.writeBlockPos(s.marker));
            st.putLongArray("Tops", s.tops.stream().mapToLong(BlockPos::asLong).toArray());
            st.putIntArray("Depths", s.depths.stream().mapToInt(Integer::intValue).toArray());
            st.putIntArray("Offset", new int[]{s.dx, s.dy, s.dz});
            secs.add(st);
        }
        tag.put("Sections", secs);
        tag.putLongArray("Seams", seams.stream().mapToLong(BlockPos::asLong).toArray());
        tag.putLongArray("Rods", rods.stream().mapToLong(BlockPos::asLong).toArray());
        tag.putBoolean("Broken", broken);
        if (snapshot != null) {
            Map<BlockState, Integer> palette = new HashMap<>();
            ListTag pal = new ListTag();
            long[] pos = new long[snapshot.size()];
            int[] idx = new int[snapshot.size()];
            int i = 0;
            for (Map.Entry<Long, BlockState> e : snapshot.entrySet()) {
                Integer id = palette.get(e.getValue());
                if (id == null) {
                    id = palette.size();
                    palette.put(e.getValue(), id);
                    pal.add(NbtUtils.writeBlockState(e.getValue()));
                }
                pos[i] = e.getKey();
                idx[i++] = id;
            }
            tag.put("SnapshotPalette", pal);
            tag.putLongArray("SnapshotPos", pos);
            tag.putIntArray("SnapshotState", idx);
        }
        return tag;
    }

    public static StormArena load(Level level, CompoundTag tag) {
        StormArena a = new StormArena(NbtUtils.readBlockPos(tag.getCompound("Center")), tag.getInt("FloorTop"));
        if (tag.contains("Door")) a.door = NbtUtils.readBlockPos(tag.getCompound("Door"));
        if (tag.contains("Spawn")) a.spawn = NbtUtils.readBlockPos(tag.getCompound("Spawn"));
        if (tag.contains("RewardChest")) a.rewardChest = NbtUtils.readBlockPos(tag.getCompound("RewardChest"));
        for (Tag t : tag.getList("Sections", Tag.TAG_COMPOUND)) {
            CompoundTag st = (CompoundTag) t;
            Section s = new Section(st.getInt("Id"), NbtUtils.readBlockPos(st.getCompound("Marker")));
            long[] tops = st.getLongArray("Tops");
            int[] depths = st.getIntArray("Depths");
            for (int i = 0; i < tops.length; i++) s.add(BlockPos.of(tops[i]), i < depths.length ? depths[i] : 1);
            int[] off = st.getIntArray("Offset");
            if (off.length == 3) {
                s.dx = off[0];
                s.dy = off[1];
                s.dz = off[2];
            }
            a.sections.add(s);
        }
        for (long l : tag.getLongArray("Seams")) a.seams.add(BlockPos.of(l));
        for (long l : tag.getLongArray("Rods")) a.rods.add(BlockPos.of(l));
        a.broken = tag.getBoolean("Broken");
        if (tag.contains("SnapshotPos")) {
            var lookup = level.holderLookup(Registries.BLOCK);
            List<BlockState> pal = new ArrayList<>();
            for (Tag t : tag.getList("SnapshotPalette", Tag.TAG_COMPOUND)) pal.add(NbtUtils.readBlockState(lookup, (CompoundTag) t));
            long[] pos = tag.getLongArray("SnapshotPos");
            int[] idx = tag.getIntArray("SnapshotState");
            a.snapshot = new HashMap<>();
            for (int i = 0; i < pos.length && i < idx.length; i++) {
                if (idx[i] >= 0 && idx[i] < pal.size()) a.snapshot.put(pos[i], pal.get(idx[i]));
            }
        }
        return a;
    }
}
