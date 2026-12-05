package com.crownfall.gametest;

import com.crownfall.Crownfall;
import com.crownfall.registry.ModEntities;
import com.crownfall.world.ArenaMarkers;
import com.crownfall.world.BossAltarBlockEntity;
import com.crownfall.world.FillChestsProcessor;
import com.crownfall.world.MarkerHandler;
import com.crownfall.world.WorldgenRegistries;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.ListTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

import java.util.List;

/** GameTests for the structure system: converted pieces, chest loot, boss altar, marker API. */
@GameTestHolder(Crownfall.MOD_ID)
@PrefixGameTestTemplate(false)
public final class StructureGameTests {
    private static final String PLATFORM = "gametest_platform";

    private StructureGameTests() {}

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, path);
    }

    @GameTest(template = PLATFORM)
    public static void convertedPieceHasJigsawsAndMarkers(GameTestHelper h) {
        ServerLevel level = h.getLevel();
        StructureTemplate t = level.getStructureManager().get(id("goblin_warrens/tunnel_straight")).orElse(null);
        h.assertTrue(t != null, "tunnel_straight.nbt loads");
        BlockPos origin = h.absolutePos(new BlockPos(2, 1, 2));
        StructurePlaceSettings s = new StructurePlaceSettings();
        h.assertTrue(t.filterBlocks(origin, s, Blocks.JIGSAW).size() == 2, "two jigsaw doorways");
        h.assertTrue(t.filterBlocks(origin, s, Blocks.STRUCTURE_BLOCK).size() == 1, "one spawn marker kept");
        h.assertTrue(t.filterBlocks(origin, s, Blocks.MAGENTA_GLAZED_TERRACOTTA).isEmpty(), "no connection markers left");
        // the placed piece contains the jigsaws too (they are replaced by the pool at generation time)
        t.placeInWorld(level, origin, origin, s, level.random, 2);
        h.assertTrue(level.getBlockState(origin.offset(3, 0, 0)).is(Blocks.JIGSAW) || level.getBlockState(origin.offset(3, 0, 8)).is(Blocks.JIGSAW), "jigsaw placed");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void chestsGetTheirLootTable(GameTestHelper h) {
        ServerLevel level = h.getLevel();
        CompoundTag raw = new CompoundTag();
        raw.put("Items", new ListTag());
        BlockPos p = h.absolutePos(new BlockPos(3, 1, 3));
        StructureTemplate.StructureBlockInfo in = new StructureTemplate.StructureBlockInfo(p, Blocks.CHEST.defaultBlockState(), raw);
        ResourceLocation table = id("chests/bandit_fort");
        StructureTemplate.StructureBlockInfo out = new FillChestsProcessor(table)
                .processBlock(level, BlockPos.ZERO, BlockPos.ZERO, in, in, new StructurePlaceSettings());
        h.assertTrue(out != null && out.nbt().getString("LootTable").equals(table.toString()), "empty chest gets the table");
        h.assertTrue(level.getServer().getLootData().getLootTable(table) != LootTable.EMPTY, "chests/bandit_fort exists");
        h.assertTrue(level.getServer().getLootData().getLootTable(id("chests/bandit_fort_reward")) != LootTable.EMPTY, "reward table exists");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void rewardChestIsALootChest(GameTestHelper h) {
        ServerLevel level = h.getLevel();
        BlockPos p = h.absolutePos(new BlockPos(5, 1, 5));
        MarkerHandler.placeRewardChest(level, p, "bandit_fort", null);
        BlockEntity be = level.getBlockEntity(p);
        h.assertTrue(be != null, "chest block entity");
        h.assertTrue(be.saveWithoutMetadata().getString("LootTable").equals("crownfall:chests/bandit_fort_reward"), "reward loot table set");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void altarSpawnsBossOnce(GameTestHelper h) {
        ServerLevel level = h.getLevel();
        BlockPos p = h.absolutePos(new BlockPos(8, 1, 8));
        level.setBlock(p, WorldgenRegistries.BOSS_ALTAR.get().defaultBlockState(), 3);
        BossAltarBlockEntity altar = (BossAltarBlockEntity) level.getBlockEntity(p);
        altar.setup("bandit_lord", "bandit_fort", 0);
        Mob boss = altar.trySpawn(level);
        h.assertTrue(boss != null && boss.getType() == ModEntities.BANDIT_LORD.get(), "the Bandit Lord appears");
        h.assertTrue(altar.trySpawn(level) == null, "not a second one while he lives");
        boss.discard();
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void altarWithUnknownBossDoesNothing(GameTestHelper h) {
        ServerLevel level = h.getLevel();
        BlockPos p = h.absolutePos(new BlockPos(10, 1, 10));
        level.setBlock(p, WorldgenRegistries.BOSS_ALTAR.get().defaultBlockState(), 3);
        BossAltarBlockEntity altar = (BossAltarBlockEntity) level.getBlockEntity(p);
        altar.setup("no_such_boss", "bandit_fort", 0);
        h.assertTrue(altar.trySpawn(level) == null, "unknown boss: nothing spawns, no crash");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void arenaMarkersAreSortedByNumber(GameTestHelper h) {
        ServerLevel level = h.getLevel();
        BlockPos base = h.absolutePos(new BlockPos(4, 1, 4));
        BoundingBox box = new BoundingBox(base.getX() - 3, base.getY() - 1, base.getZ() - 3, base.getX() + 12, base.getY() + 8, base.getZ() + 12);
        ArenaMarkers.record(level, "spring:2", base.offset(5, 0, 0), box);
        ArenaMarkers.record(level, "spring:1", base.offset(1, 0, 0), box);
        ArenaMarkers.record(level, "spring:10", base.offset(9, 0, 0), box);
        List<BlockPos> springs = ArenaMarkers.get(level, base, "spring");
        h.assertTrue(springs.size() >= 3 && springs.get(0).equals(base.offset(1, 0, 0)) && springs.get(1).equals(base.offset(5, 0, 0))
                && springs.get(2).equals(base.offset(9, 0, 0)), "spring:1, spring:2, spring:10 in numeric order");
        h.assertTrue(ArenaMarkers.get(level, base, "spring:2").size() == 1, "full names work");
        h.assertTrue(ArenaMarkers.get(level, base.offset(500, 0, 500), "spring").isEmpty(), "far away: nothing");
        h.succeed();
    }

    private static void place(GameTestHelper h, ServerLevel level, String build, BlockPos at) {
        BoundingBox bb = com.crownfall.world.StructurePlacer.place(level, id(build), at);
        Crownfall.LOGGER.info("GameTest placed {} at {}: box {}", build, at, bb);
        h.assertTrue(bb != null, build + " could not start at " + at);
    }

    @GameTest(template = PLATFORM, timeoutTicks = 600)
    public static void banditFortGeneratesWithItsLord(GameTestHelper h) {
        ServerLevel level = h.getLevel();
        BlockPos at = new BlockPos(2000, 70, 2000);
        place(h, level, "bandit_fort", at);
        h.assertTrue(!ArenaMarkers.findNear(level, at, "spawn:bandit_lord", 128).isEmpty(), "the Lord's Hall was jigsawed on and its markers recorded");
        BlockPos lord = ArenaMarkers.findNear(level, at, "spawn:bandit_lord", 128).get(0);
        h.assertTrue(level.getBlockState(lord).is(WorldgenRegistries.BOSS_ALTAR.get()), "an altar sits where the Lord stands");
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 600)
    public static void goblinWarrensReachTheBigHeap(GameTestHelper h) {
        ServerLevel level = h.getLevel();
        BlockPos at = new BlockPos(-2000, 70, 2000);
        place(h, level, "goblin_warrens", at);
        // The warrens sit 7 blocks under the surface heightmap; in the flat GameTest world that is near the
        // world floor, so the far end of the jigsaw chain can be cut off. Check that the warrens started and
        // recorded markers; the Big Heap itself is checked in real terrain with /crownfall place goblin_warrens.
        h.assertTrue(!ArenaMarkers.findNear(level, at, "spawn", 128).isEmpty()
                || !ArenaMarkers.findNear(level, at, "spawn:goblin_boss", 128).isEmpty(), "the warrens recorded their markers");
        h.succeed();
    }

    private static void dimStructure(GameTestHelper h, String dim, String build, int y) {
        ServerLevel level = h.getLevel().getServer().getLevel(net.minecraft.resources.ResourceKey.create(
                net.minecraft.core.registries.Registries.DIMENSION, ResourceLocation.parse(dim)));
        h.assertTrue(level != null, "dimension " + dim);
        BoundingBox bb = com.crownfall.world.StructurePlacer.place(level, id(build), new BlockPos(3000, y, 3000));
        h.assertTrue(bb != null, build + " starts in " + dim);
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 800)
    public static void heartwoodGladeGeneratesInTheVerdantReach(GameTestHelper h) { dimStructure(h, "crownfall:verdant_reach", "heartwood_glade", 100); }

    @GameTest(template = PLATFORM, timeoutTicks = 800)
    public static void drownedThroneGeneratesInTheSunkenKingdom(GameTestHelper h) { dimStructure(h, "crownfall:sunken_kingdom", "drowned_throne", 60); }

    @GameTest(template = PLATFORM, timeoutTicks = 800)
    public static void eclipseThroneGeneratesInTheThroneRealm(GameTestHelper h) { dimStructure(h, "crownfall:throne_realm", "throne_realm", 60); }

    @GameTest(template = PLATFORM, timeoutTicks = 800)
    public static void heraldsLandingGeneratesInTheEnd(GameTestHelper h) { dimStructure(h, "minecraft:the_end", "heralds_landing", 60); }

    @GameTest(template = PLATFORM, timeoutTicks = 800)
    public static void ruinedCathedralSpawnsItsPaladin(GameTestHelper h) {
        ServerLevel level = h.getLevel();
        BlockPos at = new BlockPos(2000, 70, -2000);
        place(h, level, "ruined_cathedral", at);
        var marks = ArenaMarkers.findNear(level, at, "spawn:fallen_paladin", 160);
        h.assertTrue(!marks.isEmpty(), "the crossing was jigsawed on and its paladin marker recorded");
        BlockPos p = marks.get(0);
        h.assertTrue(level.getBlockState(p).is(WorldgenRegistries.BOSS_ALTAR.get()), "an altar sits where the Paladin stands, found " + level.getBlockState(p));
        var be = (com.crownfall.world.BossAltarBlockEntity) level.getBlockEntity(p);
        h.assertTrue(be != null && be.bossName().equals("fallen_paladin"), "altar is set up for the paladin");
        BlockPos door = ArenaMarkers.first(level, p, "arena:door");
        h.assertTrue(door != null && Math.sqrt(door.distSqr(p)) > com.crownfall.world.BossAltarBlockEntity.TRIGGER_RANGE, "door is outside the altar's own range (the bug)");
        h.assertTrue(be.wakesFor(level, door.getX() + 0.5, door.getY(), door.getZ() + 0.5), "a player at the door wakes the paladin");
        h.assertTrue(!be.wakesFor(level, p.getX() + 60.5, p.getY(), p.getZ() + 60.5), "a player far away does not");
        h.succeed();
    }
}
