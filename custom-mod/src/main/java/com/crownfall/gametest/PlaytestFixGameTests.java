package com.crownfall.gametest;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.BossHealth;
import com.crownfall.entity.npc.SerAldricEntity;
import com.crownfall.entity.paladin.FallenPaladinEntity;
import com.crownfall.registry.ModEntities;
import com.crownfall.world.ThreatAggro;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

/** GameTests for the 0.5.0-alpha.2 playtest fixes: boss health, threat aggro, Aldric's next step, maps. */
@GameTestHolder(Crownfall.MOD_ID)
@PrefixGameTestTemplate(false)
public final class PlaytestFixGameTests {
    private static final String PLATFORM = "gametest_platform";

    private PlaytestFixGameTests() {}

    @GameTest(template = PLATFORM)
    public static void bossStartsFightAtFullHealthDespiteOutsideModifiers(GameTestHelper h) {
        FallenPaladinEntity boss = h.spawn(ModEntities.FALLEN_PALADIN.get(), new BlockPos(2, 1, 2));
        double base = boss.getAttribute(Attributes.MAX_HEALTH).getBaseValue();
        // What Auto Leveling did in the playtest: a big max-health bonus added after spawn, no heal.
        boss.getAttribute(Attributes.MAX_HEALTH).addPermanentModifier(new AttributeModifier(UUID.randomUUID(), "test level bonus", 1.1, AttributeModifier.Operation.MULTIPLY_BASE));
        boss.setHealth(boss.getMaxHealth() * 0.15f); // what the playtest saw
        BossHealth.freshStart(boss);
        h.assertTrue(Math.abs(boss.getMaxHealth() - base) < 0.01, "outside max-health modifiers are removed");
        h.assertTrue(boss.getHealth() == boss.getMaxHealth(), "the boss starts the fight at full health");
        h.succeed();
    }

    private static Player survivalPlayer(GameTestHelper h) {
        return new Player(h.getLevel(), h.absolutePos(new BlockPos(1, 1, 1)), 0, new GameProfile(UUID.randomUUID(), "threat-test")) {
            @Override public boolean isSpectator() { return false; }
            @Override public boolean isCreative() { return false; }
        };
    }

    @GameTest(template = PLATFORM)
    public static void mobsTurnToThePlayerWithMoreThreat(GameTestHelper h) {
        Zombie zombie = h.spawn(EntityType.ZOMBIE, new BlockPos(2, 1, 2));
        Player tank = survivalPlayer(h);
        Player striker = survivalPlayer(h);
        tank.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(1, 1, 1)));
        striker.moveTo(h.absoluteVec(new net.minecraft.world.phys.Vec3(3, 1, 3)));
        zombie.setTarget(tank);
        ThreatAggro.addThreat(zombie, tank, 4);
        ThreatAggro.addThreat(zombie, striker, 4.5);
        h.assertTrue(zombie.getTarget() == tank, "a small lead doesn't steal aggro");
        ThreatAggro.addThreat(zombie, striker, 6);
        h.assertTrue(zombie.getTarget() == striker, "a clear threat lead turns the mob");
        ThreatAggro.addThreat(zombie, tank, 30);
        h.assertTrue(zombie.getTarget() == striker, "no switching back within the cooldown");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void aldricHasANextStepForEveryGateAndMapsExist(GameTestHelper h) throws Exception {
        String lang;
        try (InputStream in = PlaytestFixGameTests.class.getResourceAsStream("/assets/crownfall/lang/en_us.json")) {
            lang = new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
        h.assertTrue(lang.contains("\"dialogue.crownfall.ser_aldric.next\""), "next-step frame line");
        for (int i = 0; i <= SerAldricEntity.NEXT_STEPS; i++) {
            h.assertTrue(lang.contains("\"dialogue.crownfall.ser_aldric.next." + i + "\""), "missing next-step line " + i);
        }
        for (String s : new String[]{"bandit_fort", "goblin_warrens", "ruined_cathedral", "knight_keep", "mire_witch_hut", "witch_lair"}) {
            LootTable t = h.getLevel().getServer().getLootData().getLootTable(ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "maps/" + s));
            h.assertTrue(t != LootTable.EMPTY, "map loot table maps/" + s);
        }
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void structureBarrelsAndChestsGetLoot(GameTestHelper h) {
        var proc = new com.crownfall.world.FillChestsProcessor(ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "chests/bandit_fort"));
        var settings = new net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings();
        for (var block : new net.minecraft.world.level.block.Block[]{net.minecraft.world.level.block.Blocks.CHEST,
                net.minecraft.world.level.block.Blocks.TRAPPED_CHEST, net.minecraft.world.level.block.Blocks.BARREL}) {
            var info = new net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate.StructureBlockInfo(BlockPos.ZERO, block.defaultBlockState(), null);
            var out = proc.processBlock(h.getLevel(), BlockPos.ZERO, BlockPos.ZERO, info, info, settings);
            h.assertTrue(out != null && out.nbt() != null && out.nbt().getString("LootTable").equals("crownfall:chests/bandit_fort"), block + " gets the loot table");
        }
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void pickupOffOnlyTopsUpExistingStacks(GameTestHelper h) {
        var inv = new net.minecraft.world.entity.player.Inventory(null);
        inv.items.set(0, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.EMERALD, 43));
        var ground = new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.EMERALD, 30);
        h.assertTrue(com.crownfall.world.PickupControl.roomInExistingStacks(inv, ground) == 21, "room up to 64");
        h.assertTrue(com.crownfall.world.PickupControl.topUp(inv, ground) == 21, "tops up 21");
        h.assertTrue(inv.items.get(0).getCount() == 64 && inv.items.get(1).isEmpty(), "never starts a new stack");
        h.assertTrue(com.crownfall.world.PickupControl.roomInExistingStacks(inv, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.DIRT)) == 0, "items you don't carry are left");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void deathRestorePutsItemsBackInTheirSlots(GameTestHelper h) {
        var p = h.makeMockPlayer();
        var inv = p.getInventory();
        inv.items.set(3, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.IRON_SWORD));
        inv.items.set(10, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.APPLE, 20));
        inv.armor.set(3, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.IRON_HELMET));
        inv.offhand.set(0, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.SHIELD));
        var snap = com.crownfall.world.DeathSlotRestore.snapshot(p);
        inv.clearContent();
        // What the vessel does: Inventory.add into first free slots, split stacks.
        inv.items.set(0, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.APPLE, 10));
        inv.items.set(1, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.SHIELD));
        inv.items.set(2, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.IRON_HELMET));
        inv.items.set(4, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.IRON_SWORD));
        inv.items.set(5, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.APPLE, 10));
        inv.items.set(6, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.DIRT, 5));
        int placed = com.crownfall.world.DeathSlotRestore.restore(p, snap, false);
        h.assertTrue(placed == 4, "4 slots restored, got " + placed);
        h.assertTrue(inv.items.get(3).is(net.minecraft.world.item.Items.IRON_SWORD), "sword back in hotbar 4");
        h.assertTrue(inv.items.get(10).is(net.minecraft.world.item.Items.APPLE) && inv.items.get(10).getCount() == 20, "apples merged back");
        h.assertTrue(inv.armor.get(3).is(net.minecraft.world.item.Items.IRON_HELMET), "helmet worn");
        h.assertTrue(inv.offhand.get(0).is(net.minecraft.world.item.Items.SHIELD), "shield in offhand");
        h.assertTrue(inv.countItem(net.minecraft.world.item.Items.DIRT) == 5, "unmatched items kept");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void adventurerPacksOpenIntoLoot(GameTestHelper h) {
        for (var pack : java.util.List.of(com.crownfall.registry.EndgameItems.REWARD_CRATE_COMMON, com.crownfall.registry.EndgameItems.REWARD_CRATE_RARE,
                com.crownfall.registry.EndgameItems.REWARD_CRATE_EPIC, com.crownfall.registry.EndgameItems.REWARD_CRATE_LEGENDARY)) {
            var bag = (com.crownfall.item.LootBagItem) pack.get();
            h.assertTrue(h.getLevel().getServer().getLootData().getLootTable(bag.table()) != net.minecraft.world.level.storage.loot.LootTable.EMPTY, bag.table() + " exists");
            h.assertTrue(bag.roll(h.getLevel(), net.minecraft.world.phys.Vec3.atCenterOf(h.absolutePos(net.minecraft.core.BlockPos.ZERO)), null).size() >= 3, bag.table() + " gives at least 3 stacks");
        }
        h.succeed();
    }

    /** marko 2026-12-08: level 1 for the first 5 days everywhere in the overworld, then a slow ramp. */
    @GameTest(template = "gametest_platform")
    public static void earlyScalingGraceAndRamp(GameTestHelper h) {
        h.assertTrue(com.crownfall.world.EarlyScaling.baseLevel(0, 10000) == 1, "day 1, 10k blocks out: level 1");
        h.assertTrue(com.crownfall.world.EarlyScaling.baseLevel(4, 10000) == 1, "day 5, 10k blocks out: level 1");
        int d5 = com.crownfall.world.EarlyScaling.baseLevel(5, 10000);
        h.assertTrue(d5 >= 2 && d5 <= 4, "day 6, 10k blocks: only a few levels, was " + d5);
        int d10 = com.crownfall.world.EarlyScaling.baseLevel(10, 10000);
        h.assertTrue(d10 > d5 && d10 < 16, "day 11, 10k blocks: ramping, was " + d10);
        h.assertTrue(com.crownfall.world.EarlyScaling.baseLevel(30, 10000) == 26, "fully ramped 10k blocks hits the overworld cap");
        h.assertTrue(com.crownfall.world.EarlyScaling.baseLevel(10, 200) <= 3, "near spawn stays low");
        h.succeed();
    }

    /** marko 2026-12-08: an item meant for a Curios slot that doesn't exist yet stays in the bag, never vanishes. */
    @GameTest(template = PLATFORM)
    public static void deathRestoreKeepsItemsForMissingCurioSlots(GameTestHelper h) {
        var p = h.makeMockPlayer();
        var inv = p.getInventory();
        var snap = com.crownfall.world.DeathSlotRestore.snapshot(p);
        var amulet = new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.EMERALD);
        var entry = amulet.save(new net.minecraft.nbt.CompoundTag());
        entry.putInt("Slot", 7);
        var list = new net.minecraft.nbt.ListTag();
        list.add(entry);
        snap.getCompound("curios").put("charm", list);
        var sword = new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.IRON_SWORD);
        var se = sword.save(new net.minecraft.nbt.CompoundTag());
        se.putInt("Slot", 0);
        snap.getList("main", 10).add(se);
        inv.items.set(5, amulet.copy());
        inv.items.set(6, sword.copy());
        com.crownfall.world.DeathSlotRestore.restore(p, snap, false);
        h.assertTrue(inv.countItem(net.minecraft.world.item.Items.EMERALD) == 1, "amulet kept in the bag");
        h.assertTrue(inv.items.get(0).is(net.minecraft.world.item.Items.IRON_SWORD), "sword back in hotbar 1");
        h.succeed();
    }

    /** Items the snapshot had that are nowhere now are given back; Curse of Vanishing items are not. */
    @GameTest(template = PLATFORM)
    public static void deathRestoreGivesBackMissingItems(GameTestHelper h) {
        var p = h.makeMockPlayer();
        var inv = p.getInventory();
        inv.items.set(0, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.DIAMOND_SWORD));
        inv.items.set(1, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.BREAD, 12));
        var cursed = new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.GOLDEN_HELMET);
        cursed.enchant(net.minecraft.world.item.enchantment.Enchantments.VANISHING_CURSE, 1);
        inv.armor.set(3, cursed);
        var snap = com.crownfall.world.DeathSlotRestore.snapshot(p);
        inv.clearContent();
        inv.items.set(4, new net.minecraft.world.item.ItemStack(net.minecraft.world.item.Items.BREAD, 5));
        int given = com.crownfall.world.DeathSlotRestore.recoverMissing(p, snap);
        h.assertTrue(given == 8, "sword + 7 bread given back, got " + given);
        h.assertTrue(inv.countItem(net.minecraft.world.item.Items.BREAD) == 12, "bread topped up to 12");
        h.assertTrue(inv.countItem(net.minecraft.world.item.Items.DIAMOND_SWORD) == 1, "sword back");
        h.assertTrue(inv.countItem(net.minecraft.world.item.Items.GOLDEN_HELMET) == 0, "vanishing item stays gone");
        h.succeed();
    }
}
