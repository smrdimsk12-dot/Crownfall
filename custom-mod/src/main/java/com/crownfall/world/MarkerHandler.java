package com.crownfall.world;

import com.crownfall.Crownfall;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.RandomizableContainerBlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate.StructureBlockInfo;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.List;
import java.util.Locale;
import java.util.Set;

/**
 * Turns the builders' Data-mode markers into behaviour when a piece is placed.
 * <ul>
 *   <li>{@code spawn:<mob>[:count]}: persistent mob(s) at the marker; unknown mobs are only recorded.  Boss names
 *       ({@link #ALTAR_BOSSES}) place a {@code crownfall:boss_altar} instead, which spawns the boss on approach.</li>
 *   <li>{@code reward_chest}: Lootr (or vanilla) chest with {@code crownfall:chests/<build>_reward}; when the build
 *       has an altar boss it appears when that boss dies, otherwise immediately.</li>
 *   <li>everything else ({@code arena:*, spring:N, perch:N, platform:N, host_gate:N, ...}) is only recorded in
 *       {@link ArenaMarkers}, and the marker cell is cleared to air.</li>
 * </ul>
 */
public final class MarkerHandler {
    /** Marker names (after "spawn:") that become a boss altar. */
    public static final Set<String> ALTAR_BOSSES = Set.of("bandit_lord", "fallen_paladin", "thornmother", "forgefather",
            "drowned_king", "hollow_king", "storm_paladin", "witch_queen", "gilded_colossus", "void_sovereign",
            "hollow_emperor", "siege_warlord", "goblin_boss", "keep_champion");

    /** Markers that only mark a summon point: the boss spawns these itself (Witch Queen's hag spirits and trolls). */
    private static final Set<String> RECORD_ONLY = Set.of("hag_spirit", "bog_troll");

    private static final Set<String> VANILLA = Set.of("villager");

    private MarkerHandler() {}

    public static String buildOf(ResourceLocation template) {
        if (template == null) return "unknown";
        String p = template.getPath();
        int i = p.indexOf('/');
        return i < 0 ? p : p.substring(0, i);
    }

    public static void handlePiece(WorldGenLevel level, ResourceLocation template, BoundingBox pieceBox,
                                   List<StructureBlockInfo> markers, BoundingBox chunkBox) {
        ServerLevel server = level.getLevel();
        String build = buildOf(template);
        boolean hasAltar = false;
        BlockPos door = null, centre = null;
        for (StructureBlockInfo m : markers) {
            String meta = meta(m);
            if (meta.startsWith("spawn:") && ALTAR_BOSSES.contains(meta.substring(6).split(":")[0])) hasAltar = true;
            if (meta.equals("arena:door")) door = m.pos();
            if (meta.equals("arena:center")) centre = m.pos();
        }
        for (StructureBlockInfo m : markers) {
            BlockPos pos = m.pos();
            if (!chunkBox.isInside(pos)) continue;
            String meta = meta(m);
            if (meta.isEmpty()) continue;
            ArenaMarkers.record(server, meta, pos, pieceBox);
            if (!level.getBlockState(pos).isAir()) level.setBlock(pos, Blocks.AIR.defaultBlockState(), 2);
            if (meta.startsWith("spawn:")) {
                String[] parts = meta.substring(6).split(":");
                String mob = parts[0];
                int count = 1;
                if (parts.length > 1) {
                    try { count = Math.max(1, Math.min(16, Integer.parseInt(parts[1]))); } catch (NumberFormatException ignored) { }
                }
                if (ALTAR_BOSSES.contains(mob)) {
                    placeAltar(level, pos, mob, build, door == null ? centre : door);
                } else if (!RECORD_ONLY.contains(mob)) {
                    spawnMob(level, mob, pos, count);
                }
            } else if (meta.equals("reward_chest") && !hasAltar) {
                placeRewardChest(level, pos, build, centre);
            }
        }
    }

    private static String meta(StructureBlockInfo info) {
        CompoundTag nbt = info.nbt();
        return nbt == null ? "" : nbt.getString("metadata").trim().toLowerCase(Locale.ROOT);
    }

    private static void placeAltar(WorldGenLevel level, BlockPos pos, String boss, String build, BlockPos facePoint) {
        level.setBlock(pos, WorldgenRegistries.BOSS_ALTAR.get().defaultBlockState(), 2);
        BlockEntity be = level.getBlockEntity(pos);
        if (be instanceof BossAltarBlockEntity altar) {
            float yaw = 0;
            if (facePoint != null) yaw = (float) Math.toDegrees(Math.atan2(-(facePoint.getX() - pos.getX()), facePoint.getZ() - pos.getZ()));
            altar.setup(boss, build, yaw);
        } else {
            Crownfall.LOGGER.warn("Boss altar block entity missing at {} for {}", pos, boss);
        }
    }

    /** Resolves a marker mob name to an entity type id plus an optional "Variant" tag value; null id if unknown. */
    public static ResourceLocation[] resolveMob(String name) {
        if (name.equals("pilgrim") || name.equals("merchant")) name = "pilgrim_merchant";
        ResourceLocation direct = VANILLA.contains(name) ? new ResourceLocation("minecraft:" + name)
                : ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, name);
        if (ForgeRegistries.ENTITY_TYPES.containsKey(direct)) return new ResourceLocation[]{direct, null};
        for (int i = name.lastIndexOf('_'); i > 0; i = name.lastIndexOf('_', i - 1)) {
            ResourceLocation base = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, name.substring(0, i));
            if (ForgeRegistries.ENTITY_TYPES.containsKey(base)) {
                return new ResourceLocation[]{base, ResourceLocation.fromNamespaceAndPath("variant", name.substring(i + 1))};
            }
        }
        if (name.equals("trial_skeleton")) return new ResourceLocation[]{new ResourceLocation("minecraft:skeleton"), null};
        if (name.equals("trial_undead")) return new ResourceLocation[]{new ResourceLocation("minecraft:zombie"), null};
        return null;
    }

    public static Mob createMob(ServerLevel level, String name) {
        ResourceLocation[] r = resolveMob(name);
        if (r == null) return null;
        EntityType<?> type = ForgeRegistries.ENTITY_TYPES.getValue(r[0]);
        Entity e = type == null ? null : type.create(level);
        if (!(e instanceof Mob mob)) return null;
        if (r[1] != null) {
            CompoundTag tag = mob.saveWithoutId(new CompoundTag());
            tag.putString("Variant", r[1].getPath());
            mob.load(tag);
        }
        return mob;
    }

    private static void spawnMob(WorldGenLevel level, String name, BlockPos pos, int count) {
        for (int i = 0; i < count; i++) {
            Mob mob = createMob(level.getLevel(), name);
            if (mob == null) return; // unknown marker mob (reinforcement, echo, ...): position stays recorded
            mob.moveTo(pos.getX() + 0.5, pos.getY(), pos.getZ() + 0.5, level.getRandom().nextFloat() * 360f, 0);
            mob.finalizeSpawn(level, level.getCurrentDifficultyAt(pos), MobSpawnType.STRUCTURE, null, null);
            mob.setPersistenceRequired();
            level.addFreshEntityWithPassengers(mob);
        }
    }

    public static void placeRewardChest(net.minecraft.world.level.LevelAccessor level, BlockPos pos, String build, BlockPos facePoint) {
        ResourceLocation table = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "chests/" + build + "_reward");
        Direction facing = Direction.NORTH;
        if (facePoint != null) {
            facing = Direction.getNearest(facePoint.getX() - pos.getX(), 0, facePoint.getZ() - pos.getZ());
            if (facing.getAxis().isVertical()) facing = Direction.NORTH;
        }
        placeLootChest(level, pos, facing, table);
    }

    /** A Lootr chest when Lootr is installed, else a vanilla chest, with the loot table set. */
    public static void placeLootChest(net.minecraft.world.level.LevelAccessor level, BlockPos pos, Direction facing, ResourceLocation table) {
        Block block = Blocks.CHEST;
        ResourceLocation lootr = new ResourceLocation("lootr:lootr_chest");
        if (ForgeRegistries.BLOCKS.containsKey(lootr)) block = ForgeRegistries.BLOCKS.getValue(lootr);
        BlockState state = block.defaultBlockState();
        if (state.hasProperty(BlockStateProperties.HORIZONTAL_FACING)) state = state.setValue(BlockStateProperties.HORIZONTAL_FACING, facing);
        level.setBlock(pos, state, 2);
        RandomizableContainerBlockEntity.setLootTable(level, level.getRandom(), pos, table);
    }
}
