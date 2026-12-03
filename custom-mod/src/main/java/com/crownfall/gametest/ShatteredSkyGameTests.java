package com.crownfall.gametest;

import com.crownfall.Crownfall;
import com.crownfall.command.CrownfallCommands;
import com.crownfall.entity.harpy.SkyHarpyEntity;
import com.crownfall.entity.skywhale.SkyWhaleEntity;
import com.crownfall.entity.stormelemental.StormElementalEntity;
import com.crownfall.entity.stormpaladin.StormArena;
import com.crownfall.entity.stormpaladin.StormPaladinAction;
import com.crownfall.entity.stormpaladin.StormPaladinEntity;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

/** GameTests for batch 6 (T6, the Shattered Sky): its creatures, the sky trinkets and the Storm Paladin. */
@GameTestHolder(Crownfall.MOD_ID)
@PrefixGameTestTemplate(false)
public final class ShatteredSkyGameTests {
    private static final String PLATFORM = "gametest_platform";

    private ShatteredSkyGameTests() {}

    private static double base(LivingEntity e) {
        return e.getAttribute(Attributes.MAX_HEALTH).getBaseValue();
    }

    @GameTest(template = PLATFORM)
    public static void skyCreaturesHaveTheirHealth(GameTestHelper h) {
        h.assertTrue(base(h.spawn(ModEntities.SKY_HARPY.get(), new BlockPos(2, 2, 2))) == 36, "sky harpy 36 HP");
        h.assertTrue(base(h.spawn(ModEntities.STORM_ELEMENTAL.get(), new BlockPos(6, 2, 2))) == 45, "storm elemental 45 HP");
        SkyWhaleEntity whale = h.spawn(ModEntities.SKY_WHALE.get(), new BlockPos(14, 2, 14));
        h.assertTrue(base(whale) == 120, "sky whale 120 HP");
        whale.setCalf(true);
        h.assertTrue(Math.abs(whale.getBbWidth() - 2.5f) < 0.01f, "a calf is half size: " + whale.getBbWidth());
        StormPaladinEntity p = h.spawn(ModEntities.STORM_PALADIN.get(), new BlockPos(20, 2, 4));
        h.assertTrue(base(p) == 3000, "Storm Paladin 3000 HP solo: " + base(p));
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 60)
    public static void harpyStealsButNotKeyItemsAndDropsItOnDeath(GameTestHelper h) {
        SkyHarpyEntity harpy = h.spawn(ModEntities.SKY_HARPY.get(), new BlockPos(8, 2, 8));
        harpy.setNoAi(true);
        Player p = h.makeMockPlayer();
        p.getInventory().setItem(0, new ItemStack(ModItems.SHARD_OF_SKY.get()));
        p.getInventory().setItem(4, new ItemStack(Items.GOLD_INGOT, 3));
        h.assertTrue(harpy.steal(p), "the harpy snatches something");
        h.assertTrue(harpy.stolenItem().is(Items.GOLD_INGOT), "the gold, never the shard: " + harpy.stolenItem());
        h.assertTrue(p.getInventory().getItem(0).is(ModItems.SHARD_OF_SKY.get()), "the shard stays");
        h.assertTrue(p.getInventory().getItem(4).isEmpty(), "the gold is gone");
        h.assertTrue(harpy.isFleeing(), "and it flies off with it");
        harpy.kill();
        h.runAfterDelay(2, () -> {
            h.assertItemEntityPresent(Items.GOLD_INGOT, new BlockPos(8, 2, 8), 4);
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM)
    public static void elementalGustPushesAway(GameTestHelper h) {
        StormElementalEntity cloud = h.spawn(ModEntities.STORM_ELEMENTAL.get(), new BlockPos(8, 2, 8));
        cloud.setNoAi(true);
        Pig pig = h.spawn(EntityType.PIG, new BlockPos(12, 2, 8));
        pig.setNoAi(true);
        h.assertTrue(cloud.gust(h.getLevel(), pig), "the gust reaches 4 blocks");
        Vec3 away = pig.position().subtract(cloud.position()).multiply(1, 0, 1).normalize();
        h.assertTrue(pig.getDeltaMovement().dot(away) > 0.5, "and blows the pig away: " + pig.getDeltaMovement());
        h.succeed();
    }

    /**
     * A small floor with the builders' markers: two sections (platform:1 west, platform:2 east) split by a
     * seam of cyan glazed terracotta on x = 12. Floor top y = 3, slab 2 deep.
     */
    private static StormArena miniArena(GameTestHelper h) {
        for (int x = 7; x <= 17; x++) {
            for (int z = 7; z <= 17; z++) {
                h.setBlock(new BlockPos(x, 2, z), Blocks.CALCITE);
                h.setBlock(new BlockPos(x, 3, z), x == 12 ? StormArena.SEAM : Blocks.QUARTZ_BRICKS);
            }
        }
        CrownfallCommands.placeMarker(h.getLevel(), h.absolutePos(new BlockPos(9, 2, 12)), "platform:1");
        CrownfallCommands.placeMarker(h.getLevel(), h.absolutePos(new BlockPos(15, 2, 12)), "platform:2");
        CrownfallCommands.placeMarker(h.getLevel(), h.absolutePos(new BlockPos(9, 4, 12)), StormArena.CENTER);
        CrownfallCommands.placeMarker(h.getLevel(), h.absolutePos(new BlockPos(15, 4, 15)), StormArena.SPAWN);
        return StormArena.scan(h.getLevel(), h.absolutePos(new BlockPos(9, 4, 12)), 6);
    }

    @GameTest(template = PLATFORM)
    public static void stormArenaBreaksAndMends(GameTestHelper h) {
        StormArena arena = miniArena(h);
        h.assertTrue(arena != null, "the arena is read from its markers");
        h.assertTrue(arena.sections().size() == 2, "two sections: " + arena.sections().size());
        h.assertTrue(arena.seamCount() == 11, "eleven seam columns: " + arena.seamCount());
        h.assertTrue(arena.spawn != null && arena.spawn.equals(h.absolutePos(new BlockPos(15, 4, 15))), "spawn:storm_paladin found");
        h.assertBlockPresent(Blocks.CALCITE, new BlockPos(9, 2, 12)); // the platform marker became floor
        h.assertBlockPresent(Blocks.AIR, new BlockPos(15, 4, 15));    // the spawn marker is gone
        h.assertTrue(arena.breakFloor(h.getLevel()) == 1, "the east wedge moves");
        h.assertBlockPresent(Blocks.AIR, new BlockPos(12, 3, 10));    // seam gone
        h.assertBlockPresent(Blocks.AIR, new BlockPos(12, 2, 10));    // and the slab under it
        h.assertBlockPresent(Blocks.QUARTZ_BRICKS, new BlockPos(18, 4, 10)); // the wedge: one out (east), one up
        h.assertBlockPresent(Blocks.AIR, new BlockPos(13, 3, 10));
        h.assertTrue(arena.sectionAt(Vec3.atBottomCenterOf(h.absolutePos(new BlockPos(16, 5, 10)))) != null, "the moved wedge is still found");
        arena.driftWedges(h.getLevel());
        h.assertBlockPresent(Blocks.QUARTZ_BRICKS, new BlockPos(18, 3, 10)); // and it sinks again
        arena.restore(h.getLevel());
        h.assertBlockPresent(StormArena.SEAM, new BlockPos(12, 3, 10));
        h.assertBlockPresent(Blocks.QUARTZ_BRICKS, new BlockPos(13, 3, 10));
        h.assertBlockPresent(Blocks.AIR, new BlockPos(18, 3, 10));
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 140)
    public static void stormPaladinBreaksTheSkyAtHalf(GameTestHelper h) {
        StormPaladinEntity p = h.spawn(ModEntities.STORM_PALADIN.get(), new BlockPos(12, 1, 6));
        p.setHome(h.absolutePos(new BlockPos(12, 1, 6)));
        p.setWipeTicksOverride(2000);
        p.forceEngage();
        p.setHealth(p.getMaxHealth() * 0.5f + 5);
        p.hurt(h.getLevel().damageSources().generic(), 20);
        h.assertTrue(p.getAction() == StormPaladinAction.BREAK_THE_SKY, "she breaks the sky at 50 %");
        h.assertFalse(p.hurt(h.getLevel().damageSources().generic(), 20), "she can't be hurt while she does");
        h.runAfterDelay(StormPaladinAction.BREAK_THE_SKY.length + 5, () -> {
            h.assertTrue(p.isStorm(), "phase 2: the storm");
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM)
    public static void stormPaladinStrikeHitsWhereSheAims(GameTestHelper h) {
        StormPaladinEntity p = h.spawn(ModEntities.STORM_PALADIN.get(), new BlockPos(4, 1, 4));
        p.setNoAi(true);
        Pig under = h.spawn(EntityType.PIG, new BlockPos(16, 1, 16));
        Pig clear = h.spawn(EntityType.PIG, new BlockPos(16, 1, 6));
        under.setNoAi(true);
        clear.setNoAi(true);
        float underHp = under.getHealth(), clearHp = clear.getHealth();
        p.testAimStrike(Vec3.atBottomCenterOf(h.absolutePos(new BlockPos(16, 1, 16))));
        p.strike(h.getLevel());
        h.assertTrue(under.getHealth() < underHp || !under.isAlive(), "the lightning hits the pig it was aimed at");
        h.assertTrue(clear.getHealth() == clearHp, "but not one that moved away");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void stormPaladinLootHasShardAndRibbon(GameTestHelper h) {
        StormPaladinEntity p = h.spawn(ModEntities.STORM_PALADIN.get(), new BlockPos(10, 1, 10));
        var loot = h.getLevel().getServer().getLootData();
        LootTable table = loot.getLootTable(StormPaladinEntity.PERSONAL_LOOT);
        for (int i = 0; i < 10; i++) {
            var params = new net.minecraft.world.level.storage.loot.LootParams.Builder(h.getLevel())
                    .withParameter(net.minecraft.world.level.storage.loot.parameters.LootContextParams.THIS_ENTITY, p)
                    .withParameter(net.minecraft.world.level.storage.loot.parameters.LootContextParams.ORIGIN, p.position())
                    .withParameter(net.minecraft.world.level.storage.loot.parameters.LootContextParams.DAMAGE_SOURCE, p.damageSources().generic())
                    .create(net.minecraft.world.level.storage.loot.parameters.LootContextParamSets.ENTITY);
            var items = table.getRandomItems(params);
            h.assertTrue(items.stream().anyMatch(s -> s.is(ModItems.SHARD_OF_SKY.get())), "every roll gives the Shard of Sky");
            h.assertTrue(items.stream().anyMatch(s -> s.is(ModItems.KEEPSAKE_SQUIRES_RIBBON.get())), "every roll gives her ribbon");
        }
        for (String id : new String[]{"entities/sky_harpy", "entities/storm_elemental", "entities/sky_whale"}) {
            h.assertTrue(loot.getLootTable(ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, id)) != LootTable.EMPTY, "missing loot table " + id);
        }
        p.discard();
        h.succeed();
    }
}
