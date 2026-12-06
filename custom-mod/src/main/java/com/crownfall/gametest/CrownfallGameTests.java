package com.crownfall.gametest;

import com.crownfall.Crownfall;
import com.crownfall.command.CrownfallCommands;
import com.crownfall.entity.bandit.BanditEntity;
import com.crownfall.entity.bandit.BanditVariant;
import com.crownfall.entity.lord.BanditLordEntity;
import com.crownfall.entity.lord.LordAction;
import com.crownfall.entity.paladin.FallenPaladinEntity;
import com.crownfall.entity.paladin.PaladinAction;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.ModItems;
import com.crownfall.scaling.MobLevelEngine;
import com.crownfall.scaling.MobLevels;
import com.crownfall.scaling.ScalingFormula;
import com.crownfall.scaling.ScalingPreset;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

/**
 * Forge GameTests for the core logic (spec §6.1). Run headless with ./gradlew runGameTestServer.
 * They check rules and numbers on a real server; they do not replace a human boss playtest.
 */
@GameTestHolder(Crownfall.MOD_ID)
@PrefixGameTestTemplate(false)
public final class CrownfallGameTests {
    private static final String PLATFORM = "gametest_platform";

    private CrownfallGameTests() {}

    // ------------------------------------------------------------------ scaling formula (pure)

    @GameTest(template = PLATFORM)
    public static void formulaMatchesSanityTable(GameTestHelper h) {
        ScalingPreset p = ScalingPreset.CROWNFALL;
        // scaling-mods-decision.md §4: spawn day 1 ~1; 3000 blocks, day 20 = 1 + 6 + 2 = 9; Nether day 40 = 34 + 4 = 38
        h.assertTrue(ScalingFormula.level(p, 1, 0, true, 1, 0, false) == 1, "spawn, day 1 should be level 1");
        h.assertTrue(ScalingFormula.level(p, 1, 3000, true, 20, 0, false) == 9, "3000 blocks, day 20 should be level 9");
        h.assertTrue(ScalingFormula.level(p, 4, 3000, false, 40, 0, false) == 38, "Nether day 40 should be level 38 (no distance part)");
        h.assertTrue(ScalingFormula.level(p, 1, 100_000, true, 0, 0, false) == 1 + p.distanceCap, "distance part must be capped");
        h.assertTrue(ScalingFormula.level(p, 1, 0, true, 10_000, 0, false) == 1 + p.timeCap, "time part must be capped");
        h.assertTrue(ScalingFormula.level(p, 1, 0, true, 0, 0, true) == 1 + p.eliteBonus, "elite bonus must apply");
        h.assertTrue(ScalingFormula.level(p, 1, 0, true, 0, -5, false) == 1, "level never drops below 1");
        h.assertTrue(close(ScalingFormula.hpMultiplier(p, 9), 1.405), "HP multiplier at level 9 should be 1.405");
        h.assertTrue(close(ScalingFormula.damageMultiplier(p, 38), 2.064), "damage multiplier at level 38 should be 2.064");
        h.assertTrue(close(ScalingFormula.armorBonus(p, 10), 1.2), "armor bonus at level 10 should be 1.2");
        h.assertTrue(close(ScalingFormula.partyMultiplier(0.35, 1), 1.0), "party of 1 = x1");
        h.assertTrue(close(ScalingFormula.partyMultiplier(0.35, 4), 2.05), "party of 4 = x2.05");
        h.assertTrue(ScalingFormula.clampToBand(20, 4, 14) == 14 && ScalingFormula.clampToBand(1, 4, 14) == 4, "band clamp");
        h.succeed();
    }

    private static boolean close(double a, double b) {
        return Math.abs(a - b) < 1e-6;
    }

    // ------------------------------------------------------------------ scaling engine on real mobs

    @GameTest(template = PLATFORM)
    public static void engineLevelsAZombie(GameTestHelper h) {
        Zombie zombie = h.spawn(EntityType.ZOMBIE, new BlockPos(4, 1, 4));
        int level = MobLevelEngine.apply(zombie, h.getLevel());
        h.assertTrue(MobLevels.get(zombie) == level && level >= 1, "zombie should carry its level");
        double expected = 20.0 * ScalingFormula.hpMultiplier(ScalingPreset.CROWNFALL, level);
        h.assertTrue(Math.abs(zombie.getMaxHealth() - expected) < 0.01, "zombie max HP " + zombie.getMaxHealth() + " != " + expected);
        h.assertTrue(Math.abs(zombie.getHealth() - zombie.getMaxHealth()) < 0.01, "zombie starts at full health");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void banditLevelStaysInBand(GameTestHelper h) {
        for (int i = 0; i < 20; i++) {
            BanditEntity b = h.spawn(ModEntities.BANDIT.get(), new BlockPos(2 + i % 10, 1, 2 + i / 10));
            int level = MobLevelEngine.apply(b, h.getLevel());
            h.assertTrue(level >= 4 && level <= 14, "bandit level " + level + " outside band 4-14");
        }
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void bossesAreExemptFromScaling(GameTestHelper h) {
        BanditLordEntity lord = h.spawn(ModEntities.BANDIT_LORD.get(), new BlockPos(10, 1, 10));
        h.assertTrue(lord.getType().is(MobLevels.SCALING_EXEMPT), "bandit_lord must be in #crownfall:scaling_exempt");
        h.assertTrue(EntityType.WITHER.is(MobLevels.SCALING_EXEMPT), "wither must be in #crownfall:scaling_exempt");
        h.succeed();
    }

    // ------------------------------------------------------------------ bandits

    @GameTest(template = PLATFORM)
    public static void banditVariantsHaveTheirStats(GameTestHelper h) {
        float raiderWidth = 0;
        for (BanditVariant v : BanditVariant.values()) {
            BanditEntity b = h.spawn(ModEntities.BANDIT.get(), new BlockPos(3 + v.ordinal() * 4, 1, 3));
            b.setVariant(v);
            b.setHealth(b.getMaxHealth());
            h.assertTrue(b.getVariant() == v, "variant " + v);
            h.assertTrue(Math.abs(b.getAttributeValue(Attributes.ATTACK_DAMAGE) - v.damage) < 1e-6, v + " damage");
            if (v == BanditVariant.RAIDER) raiderWidth = b.getBbWidth();
            if (v == BanditVariant.BRUTE) {
                h.assertTrue(b.getMaxHealth() > 30, "brute should be tanky");
                h.assertTrue(b.getBbWidth() > raiderWidth * 1.15f, "brute hitbox should be 1.2x");
            }
        }
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 200)
    public static void raiderHitsAtTheAnimationHitTime(GameTestHelper h) {
        BanditEntity raider = h.spawn(ModEntities.BANDIT.get(), new BlockPos(5, 1, 5));
        raider.setVariant(BanditVariant.RAIDER);
        Pig pig = h.spawn(EntityType.PIG, new BlockPos(6, 1, 5));
        pig.setNoAi(true);
        float start = pig.getHealth();
        raider.setTarget(pig);
        h.succeedWhen(() -> h.assertTrue(pig.getHealth() < start, "the raider should have hit the pig"));
    }

    @GameTest(template = PLATFORM, timeoutTicks = 200)
    public static void archerShootsArrows(GameTestHelper h) {
        BanditEntity archer = h.spawn(ModEntities.BANDIT.get(), new BlockPos(3, 1, 3));
        archer.setVariant(BanditVariant.ARCHER);
        Pig pig = h.spawn(EntityType.PIG, new BlockPos(12, 1, 12));
        pig.setNoAi(true);
        float start = pig.getHealth();
        archer.setTarget(pig);
        h.succeedWhen(() -> h.assertTrue(pig.getHealth() < start, "the archer should have shot the pig"));
    }

    // ------------------------------------------------------------------ the Bandit Lord

    private static BanditLordEntity lord(GameTestHelper h) {
        BanditLordEntity lord = h.spawn(ModEntities.BANDIT_LORD.get(), new BlockPos(12, 1, 12));
        lord.setHome(h.absolutePos(new BlockPos(12, 1, 12)));
        lord.forceEngage();
        return lord;
    }

    @GameTest(template = PLATFORM)
    public static void lordStartsWithConfiguredHealth(GameTestHelper h) {
        BanditLordEntity lord = lord(h);
        h.assertTrue(Math.abs(lord.getMaxHealth() - 500f) < 0.01, "solo max HP should be 500, was " + lord.getMaxHealth());
        h.assertTrue(lord.getPhase() == 1, "starts in phase 1");
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 160)
    public static void lordChangesPhaseAtHalfHealth(GameTestHelper h) {
        BanditLordEntity lord = lord(h);
        lord.setHealth(lord.getMaxHealth() * 0.55f);
        lord.hurt(lord.damageSources().generic(), lord.getMaxHealth() * 0.1f);
        h.assertTrue(lord.getAction() == LordAction.PHASE_TRANSITION, "dropping below 50 % starts the phase transition");
        float during = lord.getHealth();
        lord.hurt(lord.damageSources().generic(), 50);
        h.assertTrue(lord.getHealth() == during, "he can't be hurt during the phase transition");
        h.succeedWhen(() -> h.assertTrue(lord.getPhase() == 2 && lord.getAction() != LordAction.PHASE_TRANSITION, "phase 2 after the transition"));
    }

    @GameTest(template = PLATFORM)
    public static void lordIgnoresFallAndWallDamage(GameTestHelper h) {
        BanditLordEntity lord = lord(h);
        float hp = lord.getHealth();
        lord.hurt(lord.damageSources().fall(), 100);
        lord.hurt(lord.damageSources().inWall(), 100);
        lord.hurt(lord.damageSources().drown(), 100);
        h.assertTrue(lord.getHealth() == hp, "fall, wall and drowning damage must be ignored");
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 100)
    public static void lordResetsAfterAWipe(GameTestHelper h) {
        BanditLordEntity lord = lord(h);
        lord.setWipeTicksOverride(20);
        lord.setHealth(100);
        h.succeedWhen(() -> {
            h.assertTrue(!lord.isEngaged(), "fight should have reset");
            h.assertTrue(lord.getHealth() == lord.getMaxHealth(), "health should be full after the reset");
        });
    }

    @GameTest(template = PLATFORM, timeoutTicks = 60)
    public static void lordLeashesBackToHisArena(GameTestHelper h) {
        BanditLordEntity lord = lord(h);
        BlockPos home = lord.getHome();
        lord.teleportTo(home.getX() + 36, home.getY() + 2, home.getZ()); // past the leash, but still in ticking chunks
        h.succeedWhen(() -> h.assertTrue(lord.blockPosition().distSqr(home) < 4, "the Lord should be back at home"));
    }

    @GameTest(template = PLATFORM)
    public static void lordCleaveHitsInFrontNotBehind(GameTestHelper h) {
        BanditLordEntity lord = lord(h);
        lord.setNoAi(true);
        lord.setYRot(0);
        lord.yBodyRot = 0; // facing south (+Z)
        Pig front = h.spawn(EntityType.PIG, new BlockPos(12, 1, 15));
        Pig behind = h.spawn(EntityType.PIG, new BlockPos(12, 1, 9));
        front.setNoAi(true);
        behind.setNoAi(true);
        h.runAfterDelay(5, () -> {
            lord.setYRot(0);
            lord.yBodyRot = 0;
            front.moveTo(lord.getX(), lord.getY(), lord.getZ() + 3);
            behind.moveTo(lord.getX(), lord.getY(), lord.getZ() - 3);
            front.setHealth(front.getMaxHealth());
            behind.setHealth(behind.getMaxHealth());
            float f = front.getHealth(), b = behind.getHealth();
            lord.testHitArc(4.2, 75, 5);
            String where = " (hp front " + front.getHealth() + "/" + f + " behind " + behind.getHealth() + "/" + b + ", lord " + lord.position() + " body " + lord.yBodyRot + ", front " + front.position() + ", behind " + behind.position() + ")";
            h.assertTrue(front.getHealth() < f, "the pig in front should be hit" + where);
            h.assertTrue(behind.getHealth() == b, "the pig behind should not be hit" + where);
            h.succeed();
        });
    }

    // ------------------------------------------------------------------ items and arena

    @GameTest(template = PLATFORM)
    public static void squiresSteelBeatsIronButNotDiamond(GameTestHelper h) {
        int total = 0;
        for (var a : ModItems.squiresSteelArmor()) total += ((ArmorItem) a.get()).getDefense();
        h.assertTrue(total == 16, "Squire's Steel armor total should be 16 (iron 15, diamond 20), was " + total);
        SwordItem arming = ModItems.SQUIRES_STEEL_ARMING_SWORD.get();
        h.assertTrue(Math.abs(arming.getDamage() - 5.5f) < 1e-4, "arming sword bonus damage 5.5 (6.5 shown)");
        h.assertTrue(((ArmorItem) ModItems.SQUIRES_STEEL_HELMET.get()).getEquipmentSlot() == EquipmentSlot.HEAD, "helmet slot");
        h.assertTrue(new ItemStack(ModItems.SQUIRES_STEEL_HELMET.get()).getMaxDamage() == 650, "helmet durability 650 (260 x 2.5)");
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 40)
    public static void placeholderArenaBuildsAndSpawnsTheLord(GameTestHelper h) {
        // Build the hall high above the test area so it doesn't overlap neighbouring tests.
        BlockPos origin = h.absolutePos(new BlockPos(0, 60, 0));
        BanditLordEntity lord = CrownfallCommands.buildArena(h.getLevel(), origin);
        h.assertTrue(lord != null, "placeholder hall template must load");
        h.assertTrue(h.getLevel().getBlockState(origin.offset(7, 5, 7)).is(Blocks.CHISELED_STONE_BRICKS)
                || !h.getLevel().getBlockState(origin.offset(7, 5, 7)).isAir(), "pillar should exist");
        h.assertTrue(lord.getHome().equals(origin.offset(CrownfallCommands.LORD_OFFSET)), "Lord's home is the hall's north end");
        lord.discard();
        h.succeed();
    }

    // ------------------------------------------------------------------ trinkets and story loot

    @GameTest(template = PLATFORM)
    public static void trinketsGiveTheirBonuses(GameTestHelper h) {
        java.util.UUID slot = java.util.UUID.randomUUID();
        var band = ((com.crownfall.item.TrinketItem) ModItems.COPPER_BAND.get())
                .getAttributeModifiers(null, slot, new ItemStack(ModItems.COPPER_BAND.get()));
        h.assertTrue(band.get(Attributes.ARMOR).stream().mapToDouble(m -> m.getAmount()).sum() == 1.0, "copper band: +1 armor");
        var signet = ((com.crownfall.item.TrinketItem) ModItems.BANDIT_SIGNET.get())
                .getAttributeModifiers(null, slot, new ItemStack(ModItems.BANDIT_SIGNET.get()));
        h.assertTrue(signet.get(Attributes.ARMOR).stream().mapToDouble(m -> m.getAmount()).sum() == -1.0, "signet: -1 armor");
        h.assertTrue(signet.get(Attributes.ATTACK_SPEED).stream().mapToDouble(m -> m.getAmount()).sum() == 0.05, "signet: +5 % attack speed");
        var belt = ((com.crownfall.item.TrinketItem) ModItems.SQUIRES_BELT.get())
                .getAttributeModifiers(null, slot, new ItemStack(ModItems.SQUIRES_BELT.get()));
        h.assertTrue(belt.get(Attributes.KNOCKBACK_RESISTANCE).stream().mapToDouble(m -> m.getAmount()).sum() == 0.1, "belt: +0.1 knockback resistance");
        h.assertTrue(new ItemStack(ModItems.COPPER_BAND.get()).is(net.minecraft.tags.TagKey.create(net.minecraft.core.registries.Registries.ITEM,
                net.minecraft.resources.ResourceLocation.fromNamespaceAndPath("curios", "ring"))), "copper band is a curios:ring");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void lordLootAlwaysHasSpursAndKeepsake(GameTestHelper h) {
        BanditLordEntity lord = h.spawn(ModEntities.BANDIT_LORD.get(), new BlockPos(10, 1, 10));
        var table = h.getLevel().getServer().getLootData().getLootTable(BanditLordEntity.PERSONAL_LOOT);
        for (int i = 0; i < 20; i++) {
            var params = new net.minecraft.world.level.storage.loot.LootParams.Builder(h.getLevel())
                    .withParameter(net.minecraft.world.level.storage.loot.parameters.LootContextParams.THIS_ENTITY, lord)
                    .withParameter(net.minecraft.world.level.storage.loot.parameters.LootContextParams.ORIGIN, lord.position())
                    .withParameter(net.minecraft.world.level.storage.loot.parameters.LootContextParams.DAMAGE_SOURCE, lord.damageSources().generic())
                    .create(net.minecraft.world.level.storage.loot.parameters.LootContextParamSets.ENTITY);
            var items = table.getRandomItems(params);
            h.assertTrue(items.stream().anyMatch(s -> s.is(ModItems.SQUIRES_SPURS.get())), "every roll gives the Squire's Spurs");
            h.assertTrue(items.stream().anyMatch(s -> s.is(ModItems.KEEPSAKE_BANDIT_LORD.get())), "every roll gives the Keepsake");
        }
        lord.discard();
        h.succeed();
    }

    // ------------------------------------------------------------------ the Fallen Paladin

    private static FallenPaladinEntity paladin(GameTestHelper h) {
        FallenPaladinEntity paladin = h.spawn(ModEntities.FALLEN_PALADIN.get(), new BlockPos(12, 1, 12));
        paladin.setHome(h.absolutePos(new BlockPos(12, 1, 12)));
        paladin.forceEngage();
        return paladin;
    }

    /** Faces the Paladin south (+Z), the same way every tick, so the geometry is fixed. */
    private static void faceSouth(FallenPaladinEntity paladin) {
        paladin.setYRot(0);
        paladin.yBodyRot = 0;
        paladin.yHeadRot = 0;
    }

    /** A mock player standing in front of him, facing him, holding a shield it has just raised. */
    private static net.minecraft.world.entity.player.Player shieldBearer(GameTestHelper h, FallenPaladinEntity paladin) {
        var player = h.makeMockPlayer();
        player.moveTo(paladin.getX(), paladin.getY(), paladin.getZ() + 2.5, 180, 0);
        player.yRotO = 180;
        player.yHeadRot = 180;
        player.setItemInHand(net.minecraft.world.InteractionHand.OFF_HAND, new ItemStack(net.minecraft.world.item.Items.SHIELD));
        player.startUsingItem(net.minecraft.world.InteractionHand.OFF_HAND);
        return player;
    }

    @GameTest(template = PLATFORM)
    public static void paladinStartsWithConfiguredHealth(GameTestHelper h) {
        FallenPaladinEntity paladin = paladin(h);
        h.assertTrue(Math.abs(paladin.getMaxHealth() - 900f) < 0.01, "solo max HP should be 900, was " + paladin.getMaxHealth());
        h.assertTrue(paladin.getPhase() == 1, "starts in phase 1");
        h.assertTrue(paladin.getType().is(MobLevels.SCALING_EXEMPT), "fallen_paladin must be in #crownfall:scaling_exempt");
        h.assertTrue(ModEntities.FALLEN_PALADIN.getId().toString().equals("crownfall:fallen_paladin"), "entity id used by the Phase 4 gates");
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 140)
    public static void paladinChangesPhaseAtHalfHealth(GameTestHelper h) {
        FallenPaladinEntity paladin = paladin(h);
        paladin.setHealth(paladin.getMaxHealth() * 0.55f);
        paladin.hurt(paladin.damageSources().magic(), paladin.getMaxHealth() * 0.1f);
        h.assertTrue(paladin.getAction() == PaladinAction.PHASE_TRANSITION, "dropping below 50 % starts the phase transition");
        float during = paladin.getHealth();
        paladin.hurt(paladin.damageSources().magic(), 50);
        h.assertTrue(paladin.getHealth() == during, "he can't be hurt during the phase transition");
        h.succeedWhen(() -> h.assertTrue(paladin.getPhase() == 2 && paladin.getAction() != PaladinAction.PHASE_TRANSITION, "phase 2 after the transition"));
    }

    @GameTest(template = PLATFORM, timeoutTicks = 40)
    public static void paladinParryTakesNoDamageAndStaggersHim(GameTestHelper h) {
        FallenPaladinEntity paladin = paladin(h);
        h.runAfterDelay(2, () -> {
            faceSouth(paladin);
            var player = shieldBearer(h, paladin);
            float hp = player.getHealth();
            var outcome = paladin.swordHit(player, 12, 0.5, false);
            h.assertTrue(outcome == FallenPaladinEntity.SwordOutcome.PARRIED, "a shield raised just in time parries, was " + outcome);
            h.assertTrue(player.getHealth() == hp, "a parry takes no damage");
            h.succeedWhen(() -> h.assertTrue(paladin.getAction() == PaladinAction.STAGGER, "a parry staggers him"));
        });
    }

    @GameTest(template = PLATFORM, timeoutTicks = 40)
    public static void paladinParryFailsFromBehindOrWithoutAShield(GameTestHelper h) {
        FallenPaladinEntity paladin = paladin(h);
        h.runAfterDelay(2, () -> {
            faceSouth(paladin);
            var turned = shieldBearer(h, paladin);
            turned.setYRot(0);
            turned.yRotO = 0;
            turned.yHeadRot = 0; // shield up, but facing away from him
            var outcome = paladin.swordHit(turned, 12, 0, false);
            h.assertTrue(outcome == FallenPaladinEntity.SwordOutcome.HIT, "a shield facing away doesn't parry, was " + outcome);
            h.assertTrue(turned.getHealth() < turned.getMaxHealth(), "the hit lands");
            Pig pig = h.spawn(EntityType.PIG, new BlockPos(12, 1, 14));
            pig.setNoAi(true);
            float hp = pig.getHealth();
            h.assertTrue(paladin.swordHit(pig, 5, 0, false) == FallenPaladinEntity.SwordOutcome.HIT && pig.getHealth() < hp, "no shield: hit");
            h.assertTrue(paladin.getAction() != PaladinAction.STAGGER, "no stagger without a parry");
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM, timeoutTicks = 40)
    public static void paladinGuardBlocksTheFrontButNotTheBack(GameTestHelper h) {
        FallenPaladinEntity paladin = paladin(h);
        Pig front = h.spawn(EntityType.PIG, new BlockPos(12, 1, 15));
        Pig behind = h.spawn(EntityType.PIG, new BlockPos(12, 1, 9));
        front.setNoAi(true);
        behind.setNoAi(true);
        h.runAfterDelay(2, () -> {
            faceSouth(paladin);
            front.moveTo(paladin.getX(), paladin.getY(), paladin.getZ() + 2.5);
            behind.moveTo(paladin.getX(), paladin.getY(), paladin.getZ() - 2.5);
            paladin.testStartAction(PaladinAction.GUARD);
            float hp = paladin.getHealth();
            paladin.hurt(paladin.damageSources().mobAttack(front), 20);
            h.assertTrue(paladin.getHealth() == hp, "his raised shield blocks a hit from the front");
            paladin.hurt(paladin.damageSources().mobAttack(behind), 20);
            h.assertTrue(paladin.getHealth() < hp, "a hit from behind gets past the shield");
            h.succeedWhen(() -> h.assertTrue(paladin.getAction() == PaladinAction.GUARD_BASH, "a hit on his shield earns a shield bash"));
        });
    }

    @GameTest(template = PLATFORM, timeoutTicks = 40)
    public static void paladinTakesExtraDamageWhileStaggered(GameTestHelper h) {
        FallenPaladinEntity paladin = paladin(h);
        h.runAfterDelay(2, () -> {
            paladin.testStartAction(PaladinAction.STAGGER);
            float hp = paladin.getHealth();
            paladin.hurt(paladin.damageSources().magic(), 10);
            h.assertTrue(Math.abs((hp - paladin.getHealth()) - 15f) < 0.01, "10 damage while staggered should deal 15, dealt " + (hp - paladin.getHealth()));
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM)
    public static void paladinLootAlwaysHasSealAndKeepsake(GameTestHelper h) {
        FallenPaladinEntity paladin = h.spawn(ModEntities.FALLEN_PALADIN.get(), new BlockPos(10, 1, 10));
        var table = h.getLevel().getServer().getLootData().getLootTable(FallenPaladinEntity.PERSONAL_LOOT);
        for (int i = 0; i < 20; i++) {
            var params = new net.minecraft.world.level.storage.loot.LootParams.Builder(h.getLevel())
                    .withParameter(net.minecraft.world.level.storage.loot.parameters.LootContextParams.THIS_ENTITY, paladin)
                    .withParameter(net.minecraft.world.level.storage.loot.parameters.LootContextParams.ORIGIN, paladin.position())
                    .withParameter(net.minecraft.world.level.storage.loot.parameters.LootContextParams.DAMAGE_SOURCE, paladin.damageSources().generic())
                    .create(net.minecraft.world.level.storage.loot.parameters.LootContextParamSets.ENTITY);
            var items = table.getRandomItems(params);
            h.assertTrue(items.stream().anyMatch(st -> st.is(ModItems.KNIGHTS_SEAL.get())), "every roll gives the Knight's Seal");
            h.assertTrue(items.stream().anyMatch(st -> st.is(ModItems.KEEPSAKE_FALLEN_PALADIN.get())), "every roll gives the Keepsake");
        }
        h.assertTrue(ModItems.KNIGHTS_SEAL.getId().toString().equals("crownfall:knights_seal"), "item id used by the Phase 4 gates");
        paladin.discard();
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 40)
    public static void placeholderCathedralBuildsAndSpawnsThePaladin(GameTestHelper h) {
        BlockPos origin = h.absolutePos(new BlockPos(0, 80, 0));
        FallenPaladinEntity paladin = CrownfallCommands.buildCathedral(h.getLevel(), origin);
        h.assertTrue(paladin != null, "placeholder crossing template must load");
        h.assertTrue(h.getLevel().getBlockState(origin.offset(17, 2, 2)).is(Blocks.CHISELED_QUARTZ_BLOCK), "the altar should exist");
        h.assertTrue(paladin.getHome().equals(origin.offset(CrownfallCommands.PALADIN_OFFSET)), "his home is before the altar");
        paladin.discard();
        h.succeed();
    }
}
