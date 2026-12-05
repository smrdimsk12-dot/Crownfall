package com.crownfall.gametest;

import com.crownfall.Crownfall;
import com.crownfall.entity.coralknight.CoralKnightEntity;
import com.crownfall.entity.drownedking.DrownedKingAction;
import com.crownfall.entity.drownedking.DrownedKingEntity;
import com.crownfall.entity.wraith.TideWraithEntity;
import com.crownfall.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

/** GameTests for batch 4 (T5, the Sunken Kingdom): its creatures and the Drowned King. */
@GameTestHolder(Crownfall.MOD_ID)
@PrefixGameTestTemplate(false)
public final class SunkenGameTests {
    private static final String PLATFORM = "gametest_platform";

    private SunkenGameTests() {}

    private static double base(LivingEntity e) {
        return e.getAttribute(Attributes.MAX_HEALTH).getBaseValue();
    }

    @GameTest(template = PLATFORM)
    public static void t5CreaturesHaveTheirHealth(GameTestHelper h) {
        h.assertTrue(base(h.spawn(ModEntities.CORAL_KNIGHT.get(), new BlockPos(2, 1, 2))) == 60, "coral knight 60 HP");
        h.assertTrue(base(h.spawn(ModEntities.TIDE_WRAITH.get(), new BlockPos(6, 1, 2))) == 36, "tide wraith 36 HP");
        h.assertTrue(base(h.spawn(ModEntities.LANTERN_FISH.get(), new BlockPos(10, 1, 2))) == 4, "lantern fish 4 HP");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void shellguardBlocksFrontNotBack(GameTestHelper h) {
        CoralKnightEntity k = h.spawn(ModEntities.CORAL_KNIGHT.get(), new BlockPos(8, 1, 8));
        k.setVariant(CoralKnightEntity.Variant.SHELLGUARD);
        k.setYRot(0);
        k.yBodyRot = 0; // facing south (+Z)
        Pig front = h.spawn(EntityType.PIG, new BlockPos(8, 1, 11));
        Pig behind = h.spawn(EntityType.PIG, new BlockPos(8, 1, 5));
        h.assertTrue(k.shieldCovers(h.getLevel().damageSources().mobAttack(front)), "the shell covers its front");
        h.assertFalse(k.shieldCovers(h.getLevel().damageSources().mobAttack(behind)), "but not its back");
        k.setVariant(CoralKnightEntity.Variant.PIKEMAN);
        h.assertFalse(k.shieldCovers(h.getLevel().damageSources().mobAttack(front)), "a pikeman has no shell");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void tideWraithCallsTheOthers(GameTestHelper h) {
        TideWraithEntity caller = h.spawn(ModEntities.TIDE_WRAITH.get(), new BlockPos(4, 2, 4));
        TideWraithEntity other = h.spawn(ModEntities.TIDE_WRAITH.get(), new BlockPos(14, 2, 14));
        other.setNoAi(true);
        Pig pig = h.spawn(EntityType.PIG, new BlockPos(8, 1, 8));
        h.assertTrue(caller.callOthers(pig) >= 1, "another wraith answers the lantern call"); // >= 1: wraiths of neighbouring tests may answer too
        h.assertTrue(other.getTarget() == pig, "and turns on the same target");
        h.succeed();
    }

    // ------------------------------------------------------------------ the Drowned King

    private static DrownedKingEntity king(GameTestHelper h) {
        DrownedKingEntity k = h.spawn(ModEntities.DROWNED_KING.get(), new BlockPos(12, 1, 6));
        k.setHome(h.absolutePos(new BlockPos(12, 2, 6))); // the platform floor is the y = 1 layer
        k.setWipeTicksOverride(2000);
        k.forceEngage();
        k.setYRot(0);
        k.yBodyRot = 0;
        return k;
    }

    @GameTest(template = PLATFORM)
    public static void drownedKingHasHisHealth(GameTestHelper h) {
        DrownedKingEntity k = king(h);
        h.assertTrue(base(k) == 2600, "Drowned King 2600 HP solo: " + base(k));
        h.assertFalse(k.hurt(h.getLevel().damageSources().drown(), 20), "he can't drown");
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 140)
    public static void drownedKingCallsTheTideAtHalfHealth(GameTestHelper h) {
        DrownedKingEntity k = king(h);
        k.setHealth(k.getMaxHealth() * 0.5f + 5);
        k.hurt(h.getLevel().damageSources().generic(), 20);
        h.assertTrue(k.getAction() == DrownedKingAction.CALL_THE_TIDE, "he calls the tide at 50 %");
        float hp = k.getHealth();
        h.assertFalse(k.hurt(h.getLevel().damageSources().generic(), 20), "he can't be hurt while he does");
        h.assertTrue(k.getHealth() == hp, "health unchanged while the tide comes in");
        h.runAfterDelay(DrownedKingAction.CALL_THE_TIDE.length + 5, () -> {
            h.assertTrue(k.isTide(), "phase 2: the tide");
            h.assertTrue(k.isFlooded(), "the arena flooded");
            k.drain();
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM)
    public static void floodAndDrainLeaveNoWater(GameTestHelper h) {
        DrownedKingEntity k = king(h);
        BlockPos deck = h.absolutePos(new BlockPos(12, 2, 12));
        int placed = k.flood(h.getLevel());
        h.assertTrue(placed > 0, "the tide fills the deck");
        h.assertTrue(h.getLevel().getBlockState(deck).is(Blocks.WATER), "water stands on the deck");
        k.drain();
        h.assertFalse(h.getLevel().getBlockState(deck).is(Blocks.WATER), "and goes out again");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void waveSlamHitsTheBandInFront(GameTestHelper h) {
        DrownedKingEntity k = king(h);
        Pig inFront = h.spawn(EntityType.PIG, new BlockPos(13, 1, 16));
        Pig behind = h.spawn(EntityType.PIG, new BlockPos(12, 1, 2));
        inFront.setNoAi(true);
        behind.setNoAi(true);
        float frontHp = inFront.getHealth(), backHp = behind.getHealth();
        k.waveSlam(h.getLevel());
        h.assertTrue(inFront.getHealth() < frontHp || !inFront.isAlive(), "the wave hits a pig in front of him");
        h.assertTrue(behind.getHealth() == backHp, "but not one behind him");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void t5LootTablesExist(GameTestHelper h) {
        var loot = h.getLevel().getServer().getLootData();
        for (String id : new String[]{"entities/coral_knight", "entities/tide_wraith", "entities/lantern_fish", "bosses/drowned_king"}) {
            h.assertTrue(loot.getLootTable(ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, id)) != LootTable.EMPTY, "missing loot table " + id);
        }
        h.succeed();
    }
}
