package com.crownfall.gametest;

import com.crownfall.Crownfall;
import com.crownfall.entity.cryptlantern.CryptLanternEntity;
import com.crownfall.entity.cultist.HollowCultistEntity;
import com.crownfall.entity.hollowking.HollowKingAction;
import com.crownfall.entity.hollowking.HollowKingEntity;
import com.crownfall.entity.hound.GraveHoundEntity;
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
import net.minecraft.world.level.block.CampfireBlock;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

/** GameTests for batch 5 (T6, the Hollow Necropolis): its creatures and the Hollow King. */
@GameTestHolder(Crownfall.MOD_ID)
@PrefixGameTestTemplate(false)
public final class NecropolisGameTests {
    private static final String PLATFORM = "gametest_platform";

    private NecropolisGameTests() {}

    private static double base(LivingEntity e) {
        return e.getAttribute(Attributes.MAX_HEALTH).getBaseValue();
    }

    @GameTest(template = PLATFORM)
    public static void t6CreaturesHaveTheirHealth(GameTestHelper h) {
        h.assertTrue(base(h.spawn(ModEntities.HOLLOW_CULTIST.get(), new BlockPos(2, 2, 2))) == 40, "cultist 40 HP");
        h.assertTrue(base(h.spawn(ModEntities.GRAVE_HOUND.get(), new BlockPos(6, 2, 2))) == 40, "grave hound 40 HP");
        h.assertTrue(base(h.spawn(ModEntities.CRYPT_LANTERN.get(), new BlockPos(10, 3, 2))) == 20, "crypt lantern 20 HP");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void priestCallsLanterns(GameTestHelper h) {
        HollowCultistEntity priest = h.spawn(ModEntities.HOLLOW_CULTIST.get(), new BlockPos(8, 2, 8));
        priest.setVariant(HollowCultistEntity.Variant.PRIEST);
        // Lanterns from neighbouring tests (the batch lays tests side by side) would count against the cap.
        h.getLevel().getEntitiesOfClass(CryptLanternEntity.class, priest.getBoundingBox().inflate(17)).forEach(CryptLanternEntity::discard);
        h.assertTrue(priest.summonWisps(h.getLevel()) == 2, "a priest calls two lanterns");
        priest.summonWisps(h.getLevel());
        int lanterns = h.getLevel().getEntitiesOfClass(CryptLanternEntity.class, priest.getBoundingBox().inflate(16)).size();
        h.assertTrue(lanterns == HollowCultistEntity.MAX_WISPS, "but never more than three: " + lanterns);
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void graveHoundBaysForThePack(GameTestHelper h) {
        GraveHoundEntity caller = h.spawn(ModEntities.GRAVE_HOUND.get(), new BlockPos(4, 2, 4));
        GraveHoundEntity other = h.spawn(ModEntities.GRAVE_HOUND.get(), new BlockPos(14, 2, 14));
        other.setNoAi(true);
        Pig pig = h.spawn(EntityType.PIG, new BlockPos(8, 2, 8));
        h.assertTrue(caller.callPack(pig) >= 1, "another hound answers the bay"); // hounds from neighbouring tests may answer too
        h.assertTrue(other.getTarget() == pig, "and hunts the same target");
        h.succeed();
    }

    // ------------------------------------------------------------------ the Hollow King

    private static HollowKingEntity king(GameTestHelper h) {
        HollowKingEntity k = h.spawn(ModEntities.HOLLOW_KING.get(), new BlockPos(12, 2, 6));
        k.setHome(h.absolutePos(new BlockPos(12, 2, 6)));
        k.setWipeTicksOverride(2000);
        k.forceEngage();
        k.setYRot(0);
        k.yBodyRot = 0; // facing south (+Z)
        return k;
    }

    @GameTest(template = PLATFORM)
    public static void hollowKingHasHisHealth(GameTestHelper h) {
        HollowKingEntity k = king(h);
        h.assertTrue(base(k) == 3200, "Hollow King 3200 HP solo: " + base(k));
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void hollowKingGuardBlocksFrontNotBack(GameTestHelper h) {
        HollowKingEntity k = king(h);
        Pig front = h.spawn(EntityType.PIG, new BlockPos(12, 2, 12));
        Pig behind = h.spawn(EntityType.PIG, new BlockPos(12, 2, 1));
        k.testStartAction(HollowKingAction.GUARD);
        h.assertTrue(k.guardCovers(h.getLevel().damageSources().mobAttack(front)), "his shield covers his front");
        h.assertFalse(k.guardCovers(h.getLevel().damageSources().mobAttack(behind)), "but not his back");
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 140)
    public static void hollowKingDousesTheLightsAndStaggers(GameTestHelper h) {
        BlockPos fire = new BlockPos(16, 2, 10);
        h.setBlock(fire, Blocks.CAMPFIRE.defaultBlockState());
        HollowKingEntity k = king(h);
        k.setHealth(k.getMaxHealth() * 0.5f + 5);
        k.hurt(h.getLevel().damageSources().generic(), 20);
        h.assertTrue(k.getAction() == HollowKingAction.DOUSE_THE_LIGHTS, "he douses the lights at 50 %");
        h.assertFalse(k.hurt(h.getLevel().damageSources().generic(), 20), "he can't be hurt while he does");
        h.runAfterDelay(HollowKingAction.DOUSE_THE_LIGHTS.length + 5, () -> {
            h.assertTrue(k.isInTheDark(), "phase 2: the dark");
            h.assertFalse(h.getBlockState(fire).getValue(CampfireBlock.LIT), "the brazier went out");
            h.setBlock(fire, Blocks.CAMPFIRE.defaultBlockState()); // a player relights it
            h.assertTrue(k.checkRelit(), "he notices the light");
            h.assertTrue(k.isStaggered(), "and staggers");
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM)
    public static void stoneStompHitsCloseNotFar(GameTestHelper h) {
        HollowKingEntity k = king(h);
        Pig close = h.spawn(EntityType.PIG, new BlockPos(12, 2, 10));
        Pig far = h.spawn(EntityType.PIG, new BlockPos(12, 2, 18));
        close.setNoAi(true);
        far.setNoAi(true);
        float closeHp = close.getHealth(), farHp = far.getHealth();
        k.stoneStomp(h.getLevel());
        h.assertTrue(close.getHealth() < closeHp || !close.isAlive(), "the spikes hit a pig beside him");
        h.assertTrue(far.getHealth() == farHp, "but not one across the room");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void t6LootTablesExist(GameTestHelper h) {
        var loot = h.getLevel().getServer().getLootData();
        for (String id : new String[]{"entities/hollow_cultist/acolyte", "entities/hollow_cultist/priest", "entities/grave_hound",
                "entities/crypt_lantern", "bosses/hollow_king"}) {
            h.assertTrue(loot.getLootTable(ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, id)) != LootTable.EMPTY, "missing loot table " + id);
        }
        h.succeed();
    }
}
