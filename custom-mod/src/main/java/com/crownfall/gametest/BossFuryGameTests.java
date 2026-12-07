package com.crownfall.gametest;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.BossFury;
import com.crownfall.entity.lord.BanditLordEntity;
import com.crownfall.entity.thornmother.ThornmotherEntity;
import com.crownfall.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

/** GameTests for Boss Fury (0.6): last stand, ground hazards, the shockwave ring and a clean reset. */
@GameTestHolder(Crownfall.MOD_ID)
@PrefixGameTestTemplate(false)
public final class BossFuryGameTests {
    private static final String PLATFORM = "gametest_platform";

    private BossFuryGameTests() {}

    private static BanditLordEntity lord(GameTestHelper h) {
        BanditLordEntity l = h.spawn(ModEntities.BANDIT_LORD.get(), new BlockPos(12, 1, 12));
        l.setHome(h.absolutePos(new BlockPos(12, 1, 12)));
        l.setWipeTicksOverride(2000);
        l.forceEngage();
        return l;
    }

    private static ThornmotherEntity mother(GameTestHelper h) {
        ThornmotherEntity m = h.spawn(ModEntities.THORNMOTHER.get(), new BlockPos(12, 1, 12));
        m.setHome(h.absolutePos(new BlockPos(12, 1, 12)));
        m.setWipeTicksOverride(2000);
        m.forceEngage();
        m.setYRot(0);
        m.yBodyRot = 0;
        m.setNoAi(true); // the hazard tests only need her Fury, not her attacks
        return m;
    }

    private static boolean hasModifier(BanditLordEntity l) {
        return l.getAttribute(Attributes.MOVEMENT_SPEED).getModifiers().stream().anyMatch(m -> m.getName().startsWith("Crownfall last stand"));
    }

    @GameTest(template = PLATFORM, timeoutTicks = 60, batch = "fury_last_stand")
    public static void lastStandStartsAtThirtyPercent(GameTestHelper h) {
        BanditLordEntity l = lord(h);
        h.runAfterDelay(5, () -> {
            h.assertFalse(BossFury.inLastStand(l), "no last stand at full health");
            l.setHealth(l.getMaxHealth() * 0.25f);
        });
        h.runAfterDelay(15, () -> {
            h.assertTrue(BossFury.inLastStand(l), "last stand at 25 %");
            h.assertTrue(hasModifier(l), "last stand speed bonus");
            h.assertTrue(BossFury.outgoing(l) > 1.2f, "and he hits harder");
            int bandits = h.getLevel().getEntities(ModEntities.BANDIT.get(), new AABB(l.blockPosition()).inflate(10), e -> e.getTags().contains("crownfall_fury_add")).size();
            h.assertTrue(bandits >= 1, "he whistles for help: " + bandits);
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM, timeoutTicks = 60, batch = "fury_reset")
    public static void resetClearsTheLastStand(GameTestHelper h) {
        BanditLordEntity l = lord(h);
        h.runAfterDelay(5, () -> l.setHealth(l.getMaxHealth() * 0.2f));
        h.runAfterDelay(15, () -> {
            h.assertTrue(BossFury.inLastStand(l), "last stand");
            BossFury.reset(h.getLevel(), l);
            h.assertFalse(BossFury.inLastStand(l), "reset");
            h.assertFalse(hasModifier(l), "modifiers gone");
            int bandits = h.getLevel().getEntities(ModEntities.BANDIT.get(), new AABB(l.blockPosition()).inflate(10), e -> e.isAlive() && e.getTags().contains("crownfall_fury_add")).size();
            h.assertTrue(bandits == 0, "helpers sent home: " + bandits);
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM, timeoutTicks = 60, batch = "fury_hazard")
    public static void groundHazardHitsInsideTheCircleOnly(GameTestHelper h) {
        ThornmotherEntity m = mother(h);
        Pig inside = h.spawn(EntityType.PIG, new BlockPos(3, 1, 2));
        Pig outside = h.spawn(EntityType.PIG, new BlockPos(9, 1, 2));
        inside.setNoAi(true);
        outside.setNoAi(true);
        h.runAfterDelay(2, () -> BossFury.forceHazard(m, BossFury.Pattern.TARGETED, inside.position(), 8));
        h.runAfterDelay(20, () -> {
            h.assertTrue(inside.getHealth() < inside.getMaxHealth(), "the pig in the circle is hit");
            h.assertTrue(outside.getHealth() == outside.getMaxHealth(), "the pig outside isn't");
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM, timeoutTicks = 60)
    public static void echoTakesLessAndHitsHarder(GameTestHelper h) {
        BanditLordEntity l = lord(h);
        BossFury.makeEcho(l, 2);
        h.runAfterDelay(5, () -> {
            float before = l.getHealth();
            l.hurt(h.getLevel().damageSources().generic(), 24);
            float taken = before - l.getHealth();
            h.assertTrue(taken > 9 && taken < 11, "rank 2 takes 1/2.4 of the damage: " + taken);
            h.assertTrue(BossFury.outgoing(l) >= 1.5f, "and deals 1.5x");
            h.assertTrue(BossFury.echoRank(l) == 2, "rank kept");
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM)
    public static void candleCallsAnEchoOnlyAtABeatenAltar(GameTestHelper h) {
        var level = h.getLevel();
        BlockPos p = h.absolutePos(new BlockPos(8, 1, 8));
        level.setBlock(p, com.crownfall.world.WorldgenRegistries.BOSS_ALTAR.get().defaultBlockState(), 3);
        var altar = (com.crownfall.world.BossAltarBlockEntity) level.getBlockEntity(p);
        altar.setup("bandit_lord", "bandit_fort", 0);
        var player = h.makeMockPlayer();
        altar.startEcho(level, player);
        h.assertFalse(altar.isEchoRunning(), "no Echo before the boss is beaten");
        var boss = altar.trySpawn(level);
        boss.discard();
        altar.onBossDied(level);
        h.assertTrue(altar.isSpent(), "beaten");
        altar.startEcho(level, player);
        h.assertTrue(altar.isEchoRunning() && altar.echoRank() == 1, "first Echo is rank 1");
        var echo = (net.minecraft.world.entity.Entity) level.getEntity(altar.currentBoss());
        h.assertTrue(echo != null && BossFury.echoRank(echo) == 1, "the boss is an Echo");
        echo.discard();
        altar.onBossDied(level);
        com.crownfall.world.BossAltarBlockEntity.setEchoRecord(player, "bandit_lord", 1);
        altar.startEcho(level, player);
        h.assertTrue(altar.echoRank() == 2, "after beating rank 1 the next is rank 2: " + altar.echoRank());
        level.getEntity(altar.currentBoss()).discard();
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 100, batch = "fury_ring")
    public static void shockwaveRingRollsOutward(GameTestHelper h) {
        ThornmotherEntity m = mother(h);
        Pig near = h.spawn(EntityType.PIG, new BlockPos(12, 1, 4));
        near.setNoAi(true);
        h.runAfterDelay(2, () -> BossFury.forceHazard(m, BossFury.Pattern.RING, m.position(), 4));
        h.runAfterDelay(50, () -> {
            h.assertTrue(near.getHealth() < near.getMaxHealth(), "a pig on the ground 8 blocks out is hit by the ring");
            h.assertTrue(BossFury.pendingHazards(m) == 0, "the ring is done");
            h.succeed();
        });
    }
}
