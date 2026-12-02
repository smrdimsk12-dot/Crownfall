package com.crownfall.gametest;

import com.crownfall.Crownfall;
import com.crownfall.entity.stag.GreyStagEntity;
import com.crownfall.entity.thornling.ThornlingEntity;
import com.crownfall.entity.thornmother.ThornmotherAction;
import com.crownfall.entity.thornmother.ThornmotherEntity;
import com.crownfall.entity.treant.TreantEntity;
import com.crownfall.entity.troll.BogTrollEntity;
import com.crownfall.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

/** GameTests for batch 2 (T3, the Verdant Reach): its creatures and the Thornmother. */
@GameTestHolder(Crownfall.MOD_ID)
@PrefixGameTestTemplate(false)
public final class VerdantGameTests {
    private static final String PLATFORM = "gametest_platform";

    private VerdantGameTests() {}

    private static double base(LivingEntity e) {
        return e.getAttribute(Attributes.MAX_HEALTH).getBaseValue();
    }

    @GameTest(template = PLATFORM)
    public static void t3CreaturesHaveTheirHealth(GameTestHelper h) {
        h.assertTrue(base(h.spawn(ModEntities.THORNLING.get(), new BlockPos(2, 1, 2))) == 10, "thornling 10 HP");
        h.assertTrue(base(h.spawn(ModEntities.WILD_ELF.get(), new BlockPos(4, 1, 2))) == 30, "wild elf 30 HP");
        h.assertTrue(base(h.spawn(ModEntities.MIRE_HAG.get(), new BlockPos(6, 1, 2))) == 26, "mire hag 26 HP");
        h.assertTrue(base(h.spawn(ModEntities.GREY_STAG.get(), new BlockPos(10, 1, 4))) == 150, "Grey Stag 150 HP");
        h.assertTrue(base(h.spawn(ModEntities.RIVER_OTTER.get(), new BlockPos(14, 1, 2))) == 10, "otter 10 HP");
        TreantEntity treant = h.spawn(ModEntities.TREANT.get(), new BlockPos(4, 1, 10));
        treant.setAutumn(false);
        h.assertTrue(base(treant) == 120, "treant 120 HP");
        treant.setAutumn(true);
        h.assertTrue(base(treant) == 180, "autumn treant 180 HP");
        BogTrollEntity troll = h.spawn(ModEntities.BOG_TROLL.get(), new BlockPos(12, 1, 12));
        troll.setArmored(false);
        h.assertTrue(base(troll) == 80, "bog troll 80 HP");
        troll.setArmored(true);
        h.assertTrue(base(troll) == 120 && troll.getAttribute(Attributes.ARMOR).getBaseValue() == 10, "armored troll 120 HP, armor 10");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void buriedThornlingCannotBeHurt(GameTestHelper h) {
        ThornlingEntity t = h.spawn(ModEntities.THORNLING.get(), new BlockPos(4, 1, 4));
        t.setBuried(true);
        h.assertFalse(t.hurt(h.getLevel().damageSources().generic(), 5), "a buried thornling takes no damage");
        t.emerge();
        h.assertTrue(t.isInvulnerableTo(h.getLevel().damageSources().generic()), "nor while it climbs out");
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 100)
    public static void trollRegeneratesUntilBurned(GameTestHelper h) {
        BogTrollEntity troll = h.spawn(ModEntities.BOG_TROLL.get(), new BlockPos(6, 1, 6));
        troll.setArmored(false);
        troll.setHealth(40);
        h.runAfterDelay(30, () -> {
            h.assertTrue(troll.getHealth() > 40, "a resting troll heals");
            troll.hurt(h.getLevel().damageSources().inFire(), 1);
            h.assertTrue(troll.regenerationBlocked(), "fire stops the regeneration");
            float burned = troll.getHealth();
            h.runAfterDelay(30, () -> {
                h.assertTrue(troll.getHealth() <= burned, "no healing for 10 s after fire");
                h.succeed();
            });
        });
    }

    @GameTest(template = PLATFORM)
    public static void treantTakesDoubleFireDamage(GameTestHelper h) {
        TreantEntity treant = h.spawn(ModEntities.TREANT.get(), new BlockPos(6, 1, 6));
        treant.setAutumn(false);
        float before = treant.getHealth();
        treant.hurt(h.getLevel().damageSources().onFire(), 3);
        h.assertTrue(Math.abs(before - treant.getHealth() - 6) < 0.01, "fire does 2x: lost " + (before - treant.getHealth()));
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void greyStagIsBeatenNotKilled(GameTestHelper h) {
        GreyStagEntity stag = h.spawn(ModEntities.GREY_STAG.get(), new BlockPos(8, 1, 8));
        stag.hurt(h.getLevel().damageSources().generic(), 10000);
        h.assertTrue(stag.isAlive() && stag.isBeaten(), "it bows instead of dying");
        h.assertFalse(stag.hurt(h.getLevel().damageSources().generic(), 5), "a beaten stag can't be hurt");
        h.succeed();
    }

    // ------------------------------------------------------------------ the Thornmother

    private static ThornmotherEntity mother(GameTestHelper h) {
        ThornmotherEntity m = h.spawn(ModEntities.THORNMOTHER.get(), new BlockPos(12, 1, 12));
        m.setHome(h.absolutePos(new BlockPos(12, 1, 12)));
        m.setWipeTicksOverride(2000);
        m.forceEngage();
        m.setYRot(0);
        m.yBodyRot = 0;
        return m;
    }

    @GameTest(template = PLATFORM, timeoutTicks = 60)
    public static void thornmotherStaysRootedInPhaseOne(GameTestHelper h) {
        ThornmotherEntity m = mother(h);
        m.setDeltaMovement(1.5, 0, 0);
        h.runAfterDelay(20, () -> {
            h.assertTrue(m.isRooted(), "phase 1 is rooted");
            BlockPos home = m.getHome();
            double dx = m.getX() - (home.getX() + 0.5), dz = m.getZ() - (home.getZ() + 0.5);
            h.assertTrue(dx * dx + dz * dz < 0.01, "she hasn't moved: " + m.position() + " home " + home);
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM)
    public static void vineLashHitsInFrontNotBehind(GameTestHelper h) {
        ThornmotherEntity m = mother(h);
        Pig front = h.spawn(EntityType.PIG, new BlockPos(12, 1, 16));
        Pig behind = h.spawn(EntityType.PIG, new BlockPos(12, 1, 7));
        m.yBodyRot = 0; // facing south (+Z)
        m.hitArc(h.getLevel(), 6.5, 110, 4, 0);
        h.assertTrue(front.getHealth() < front.getMaxHealth(), "the pig in front is hit");
        h.assertTrue(behind.getHealth() == behind.getMaxHealth(), "the pig behind is not");
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 160)
    public static void thornmotherUprootsAtHalfHealth(GameTestHelper h) {
        ThornmotherEntity m = mother(h);
        m.setHealth(m.getMaxHealth() * 0.5f + 5);
        m.hurt(h.getLevel().damageSources().generic(), 20);
        h.assertTrue(m.getAction() == ThornmotherAction.PHASE_TRANSITION, "she tears free at 50 %");
        float hp = m.getHealth();
        h.assertFalse(m.hurt(h.getLevel().damageSources().generic(), 20), "she can't be hurt while she uproots");
        h.assertTrue(m.getHealth() == hp, "health unchanged during the transition");
        h.runAfterDelay(ThornmotherAction.PHASE_TRANSITION.length + 5, () -> {
            h.assertTrue(m.getPhase() == 2 && !m.isRooted(), "phase 2: uprooted");
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM, timeoutTicks = 80)
    public static void seedBurstHitsTheRingAroundHer(GameTestHelper h) {
        ThornmotherEntity m = mother(h);
        Pig near = h.spawn(EntityType.PIG, new BlockPos(15, 1, 12));
        Pig far = h.spawn(EntityType.PIG, new BlockPos(21, 1, 12));
        m.testStartAction(ThornmotherAction.SEED_BURST);
        h.runAfterDelay(ThornmotherAction.SEED_BURST.hitTicks[0] + 3, () -> {
            h.assertTrue(near.getLastHurtByMob() == m, "a pig 3 blocks away is hit");
            h.assertTrue(far.getLastHurtByMob() != m, "a pig 9 blocks away is not");
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM)
    public static void t3LootTablesExist(GameTestHelper h) {
        var loot = h.getLevel().getServer().getLootData();
        for (String id : new String[]{"entities/thornling", "entities/thornling_bloom", "entities/wild_elf_archer", "entities/wild_elf_dancer",
                "entities/treant", "entities/bog_troll", "entities/bog_troll_armored", "entities/mire_hag", "entities/grey_stag",
                "entities/river_otter", "bosses/thornmother"}) {
            h.assertTrue(loot.getLootTable(ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, id)) != LootTable.EMPTY, "missing loot table " + id);
        }
        h.succeed();
    }
}
