package com.crownfall.gametest;

import com.crownfall.Crownfall;
import com.crownfall.entity.automaton.DwarvenAutomatonEntity;
import com.crownfall.entity.dwarf.DeepforgeDwarfEntity;
import com.crownfall.entity.forgefather.ForgefatherAction;
import com.crownfall.entity.forgefather.ForgefatherEntity;
import com.crownfall.entity.salamander.EmberSalamanderEntity;
import com.crownfall.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

/** GameTests for batch 3 (T4, the Emberforge): its creatures and the Forgefather. */
@GameTestHolder(Crownfall.MOD_ID)
@PrefixGameTestTemplate(false)
public final class EmberforgeGameTests {
    private static final String PLATFORM = "gametest_platform";

    private EmberforgeGameTests() {}

    private static double base(LivingEntity e) {
        return e.getAttribute(Attributes.MAX_HEALTH).getBaseValue();
    }

    @GameTest(template = PLATFORM)
    public static void t4CreaturesHaveTheirHealth(GameTestHelper h) {
        h.assertTrue(base(h.spawn(ModEntities.DEEPFORGE_DWARF.get(), new BlockPos(2, 1, 2))) == 30, "dwarf 30 HP");
        h.assertTrue(base(h.spawn(ModEntities.DWARVEN_AUTOMATON.get(), new BlockPos(5, 1, 2))) == 50, "automaton 50 HP");
        h.assertTrue(base(h.spawn(ModEntities.EMBER_SALAMANDER.get(), new BlockPos(9, 1, 2))) == 30, "salamander 30 HP");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void dormantAutomatonWakesWhenHit(GameTestHelper h) {
        DwarvenAutomatonEntity a = h.spawn(ModEntities.DWARVEN_AUTOMATON.get(), new BlockPos(6, 1, 6));
        a.setDormant(true);
        Pig pig = h.spawn(EntityType.PIG, new BlockPos(6, 1, 9));
        a.hurt(h.getLevel().damageSources().mobAttack(pig), 2);
        h.assertFalse(a.isDormant(), "a hit wakes it");
        h.assertTrue(a.isWaking(), "and it plays its wake-up");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void wardenShieldBlocksFrontNotBack(GameTestHelper h) {
        DwarvenAutomatonEntity a = h.spawn(ModEntities.DWARVEN_AUTOMATON.get(), new BlockPos(8, 1, 8));
        a.setVariant(DwarvenAutomatonEntity.Variant.WARDEN);
        a.setDormant(false);
        a.setYRot(0);
        a.yBodyRot = 0; // facing south (+Z)
        Pig front = h.spawn(EntityType.PIG, new BlockPos(8, 1, 11));
        Pig behind = h.spawn(EntityType.PIG, new BlockPos(8, 1, 5));
        h.assertTrue(a.shieldCovers(h.getLevel().damageSources().mobAttack(front)), "the shield covers its front");
        h.assertFalse(a.shieldCovers(h.getLevel().damageSources().mobAttack(behind)), "but not its back");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void salamanderShrugsOffFire(GameTestHelper h) {
        EmberSalamanderEntity s = h.spawn(ModEntities.EMBER_SALAMANDER.get(), new BlockPos(6, 1, 6));
        h.assertFalse(s.hurt(h.getLevel().damageSources().lava(), 4), "lava doesn't hurt it");
        h.assertFalse(s.hurt(h.getLevel().damageSources().onFire(), 4), "nor does fire");
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 40)
    public static void dwarvesHideFromMonsters(GameTestHelper h) {
        DeepforgeDwarfEntity d = h.spawn(ModEntities.DEEPFORGE_DWARF.get(), new BlockPos(4, 1, 4));
        h.spawn(EntityType.ZOMBIE, new BlockPos(8, 1, 4));
        h.runAfterDelay(15, () -> {
            h.assertTrue(d.isHiding(), "a dwarf hides with a monster near");
            h.succeed();
        });
    }

    // ------------------------------------------------------------------ the Forgefather

    private static ForgefatherEntity forgefather(GameTestHelper h) {
        ForgefatherEntity f = h.spawn(ModEntities.FORGEFATHER.get(), new BlockPos(12, 1, 8));
        f.setHome(h.absolutePos(new BlockPos(12, 1, 8)));
        f.setWipeTicksOverride(2000);
        f.forceEngage();
        f.setYRot(0);
        f.yBodyRot = 0;
        return f;
    }

    @GameTest(template = PLATFORM)
    public static void forgefatherHasHisHealth(GameTestHelper h) {
        ForgefatherEntity f = forgefather(h);
        h.assertTrue(base(f) == 2000, "Forgefather 2000 HP solo: " + base(f));
        h.assertFalse(f.hurt(h.getLevel().damageSources().lava(), 20), "the forge doesn't burn him");
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 120)
    public static void forgefatherOverheatsAtHalfHealth(GameTestHelper h) {
        ForgefatherEntity f = forgefather(h);
        f.setHealth(f.getMaxHealth() * 0.5f + 5);
        f.hurt(h.getLevel().damageSources().generic(), 20);
        h.assertTrue(f.getAction() == ForgefatherAction.PHASE_TRANSITION, "he overheats at 50 %");
        float hp = f.getHealth();
        h.assertFalse(f.hurt(h.getLevel().damageSources().generic(), 20), "he can't be hurt while he does");
        h.assertTrue(f.getHealth() == hp, "health unchanged during the transition");
        h.runAfterDelay(ForgefatherAction.PHASE_TRANSITION.length + 5, () -> {
            h.assertTrue(f.isOverheated() && "forgefather_overheat_glow".equals(f.glowTexture()), "phase 2: overheated glow");
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM, timeoutTicks = 80)
    public static void hammerSlamSendsLavaAlongTheFloor(GameTestHelper h) {
        ForgefatherEntity f = forgefather(h);
        Pig onLine = h.spawn(EntityType.PIG, new BlockPos(12, 1, 17));
        f.testStartAction(ForgefatherAction.HAMMER_SLAM);
        h.runAfterDelay(ForgefatherAction.HAMMER_SLAM.hitTicks[0] + 2, () ->
                h.assertTrue(!f.emberLines().isEmpty(), "the slam lays lava lines"));
        h.runAfterDelay(ForgefatherAction.HAMMER_SLAM.hitTicks[0] + 25, () -> {
            h.assertTrue(onLine.getLastDamageSource() != null && onLine.getLastDamageSource().is(DamageTypes.HOT_FLOOR),
                    "a pig standing on the line burns: " + onLine.getLastDamageSource());
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM, timeoutTicks = 80)
    public static void bellowsVentOpensHisBack(GameTestHelper h) {
        ForgefatherEntity f = forgefather(h);
        Pig pig = h.spawn(EntityType.PIG, new BlockPos(12, 1, 14));
        pig.setNoAi(true);
        f.setTarget(pig);
        f.testStartAction(ForgefatherAction.BELLOWS_VENT);
        h.runAfterDelay(32, () -> {
            h.assertTrue(f.backIsOpenTo(pig.position()), "his back is open toward the player he blasted");
            h.assertFalse(f.backIsOpenTo(f.position().add(f.position().subtract(pig.position()))), "but not from the other side");
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM)
    public static void t4LootTablesExist(GameTestHelper h) {
        var loot = h.getLevel().getServer().getLootData();
        for (String id : new String[]{"entities/dwarven_automaton", "entities/ember_salamander", "bosses/forgefather"}) {
            h.assertTrue(loot.getLootTable(ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, id)) != LootTable.EMPTY, "missing loot table " + id);
        }
        h.succeed();
    }
}
