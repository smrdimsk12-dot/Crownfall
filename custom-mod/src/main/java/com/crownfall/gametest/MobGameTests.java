package com.crownfall.gametest;

import com.crownfall.Crownfall;
import com.crownfall.entity.bandit.BanditEntity;
import com.crownfall.entity.captain.BanditCaptainEntity;
import com.crownfall.entity.deer.ForestDeerEntity;
import com.crownfall.entity.glowmoth.GlowmothEntity;
import com.crownfall.entity.goblin.GoblinEntity;
import com.crownfall.entity.goblin.SlingStone;
import com.crownfall.entity.templar.CursedTemplarEntity;
import com.crownfall.registry.ModEntities;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

/** GameTests for the batch 1 mobs: goblins, the Bandit Captain, Cursed Templars, deer and glowmoths. */
@GameTestHolder(Crownfall.MOD_ID)
@PrefixGameTestTemplate(false)
public final class MobGameTests {
    private static final String PLATFORM = "gametest_platform";

    private MobGameTests() {}

    /** Base max health, before the level engine scales it. */
    private static double base(net.minecraft.world.entity.LivingEntity e) {
        return e.getAttribute(net.minecraft.world.entity.ai.attributes.Attributes.MAX_HEALTH).getBaseValue();
    }

    private static GoblinEntity goblin(GameTestHelper h, GoblinEntity.Variant v, int x, int z) {
        GoblinEntity g = h.spawn(ModEntities.GOBLIN.get(), new BlockPos(x, 1, z));
        g.setVariant(v);
        return g;
    }

    @GameTest(template = PLATFORM)
    public static void goblinVariantsHaveTheirHealth(GameTestHelper h) {
        h.assertTrue(base(goblin(h, GoblinEntity.Variant.CUTTER, 3, 3)) == 12, "cutter 12 HP");
        h.assertTrue(base(goblin(h, GoblinEntity.Variant.SLINGER, 5, 3)) == 10, "slinger 10 HP");
        h.assertTrue(base(goblin(h, GoblinEntity.Variant.DRUMMER, 7, 3)) == 14, "drummer 14 HP");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void goblinDrumsSpeedUpNearbyGoblinsOnly(GameTestHelper h) {
        GoblinEntity drummer = goblin(h, GoblinEntity.Variant.DRUMMER, 2, 2);
        GoblinEntity near = goblin(h, GoblinEntity.Variant.CUTTER, 6, 2);
        GoblinEntity far = goblin(h, GoblinEntity.Variant.CUTTER, 2, 2 + 14);
        drummer.drum();
        h.assertTrue(near.hasEffect(MobEffects.MOVEMENT_SPEED) && near.hasEffect(MobEffects.DAMAGE_BOOST), "a goblin 4 blocks away is drummed up");
        h.assertFalse(far.hasEffect(MobEffects.MOVEMENT_SPEED), "a goblin 14 blocks away is not");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void killingTheDrummerMakesGoblinsPanic(GameTestHelper h) {
        GoblinEntity drummer = goblin(h, GoblinEntity.Variant.DRUMMER, 4, 4);
        GoblinEntity a = goblin(h, GoblinEntity.Variant.CUTTER, 6, 4);
        GoblinEntity b = goblin(h, GoblinEntity.Variant.SLINGER, 4, 8);
        drummer.hurt(drummer.damageSources().generic(), 100);
        h.assertTrue(a.isPanicking() && b.isPanicking(), "the others panic when the drummer dies");
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 200)
    public static void slingerThrowsStones(GameTestHelper h) {
        GoblinEntity slinger = goblin(h, GoblinEntity.Variant.SLINGER, 3, 3);
        Pig pig = h.spawn(EntityType.PIG, new BlockPos(3, 1, 12));
        pig.setNoAi(true);
        float hp = pig.getHealth();
        slinger.setTarget(pig);
        h.succeedWhen(() -> h.assertTrue(pig.getHealth() < hp
                || !h.getLevel().getEntitiesOfClass(SlingStone.class, slinger.getBoundingBox().inflate(20)).isEmpty(), "a stone should fly"));
    }

    @GameTest(template = PLATFORM)
    public static void captainHornRalliesBandits(GameTestHelper h) {
        BanditCaptainEntity captain = h.spawn(ModEntities.BANDIT_CAPTAIN.get(), new BlockPos(4, 1, 4));
        BanditEntity bandit = h.spawn(ModEntities.BANDIT.get(), new BlockPos(8, 1, 4));
        Pig pig = h.spawn(EntityType.PIG, new BlockPos(6, 1, 6));
        captain.rally();
        h.assertTrue(bandit.hasEffect(MobEffects.DAMAGE_BOOST) && bandit.hasEffect(MobEffects.MOVEMENT_SPEED), "bandits get Strength and Speed");
        h.assertFalse(pig.hasEffect(MobEffects.DAMAGE_BOOST), "a pig is not a bandit");
        captain.setWarlord(true);
        h.assertTrue(base(captain) == 70, "a Warlord has 70 HP");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void captainKickKnocksAShieldAside(GameTestHelper h) {
        BanditCaptainEntity captain = h.spawn(ModEntities.BANDIT_CAPTAIN.get(), new BlockPos(6, 1, 6));
        captain.setYRot(0);
        Player player = shield(h, captain, 1.4);
        captain.startAttack(BanditCaptainEntity.KICK);
        for (int i = 0; i < BanditCaptainEntity.KICK.hitTicks()[0]; i++) captain.tickAttack(player);
        h.assertTrue(player.getCooldowns().isOnCooldown(Items.SHIELD), "the kick puts the shield on cooldown");
        h.succeed();
    }

    // ------------------------------------------------------------------ Cursed Templar

    private static CursedTemplarEntity templar(GameTestHelper h, CursedTemplarEntity.Variant v) {
        CursedTemplarEntity t = h.spawn(ModEntities.CURSED_TEMPLAR.get(), new BlockPos(6, 1, 6));
        t.setVariant(v);
        t.setYRot(0); // facing south (+Z)
        t.yBodyRot = 0;
        t.yHeadRot = 0;
        return t;
    }

    /** A mock player in front of the mob (south), facing it, with a shield just raised. */
    private static Player shield(GameTestHelper h, net.minecraft.world.entity.Mob mob, double distance) {
        Player p = h.makeMockPlayer();
        p.moveTo(mob.getX(), mob.getY(), mob.getZ() + distance, 180, 0);
        p.yRotO = 180;
        p.yHeadRot = 180;
        p.setItemInHand(InteractionHand.OFF_HAND, new ItemStack(Items.SHIELD));
        p.startUsingItem(InteractionHand.OFF_HAND);
        return p;
    }

    @GameTest(template = PLATFORM, timeoutTicks = 40)
    public static void templarParryStaggersIt(GameTestHelper h) {
        CursedTemplarEntity t = templar(h, CursedTemplarEntity.Variant.SHIELDBEARER);
        Player p = shield(h, t, 1.5);
        float hp = p.getHealth();
        t.startAttack(CursedTemplarEntity.CUT);
        for (int i = 0; i < CursedTemplarEntity.CUT.hitTicks()[0]; i++) t.tickAttack(p);
        h.assertTrue(p.getHealth() == hp, "a parried cut does no damage");
        h.assertTrue(t.isStaggered(), "a parry staggers the templar");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void templarShieldBlocksTheFrontNotTheBack(GameTestHelper h) {
        CursedTemplarEntity t = templar(h, CursedTemplarEntity.Variant.SHIELDBEARER);
        Player front = h.makeMockPlayer();
        front.moveTo(t.getX(), t.getY(), t.getZ() + 2, 180, 0);
        float hp = t.getHealth();
        h.assertFalse(t.hurt(t.damageSources().playerAttack(front), 5), "a hit from the front is blocked");
        h.assertTrue(t.getHealth() == hp && t.isBlocking(), "no damage, shield up");
        Player back = h.makeMockPlayer();
        back.moveTo(t.getX(), t.getY(), t.getZ() - 2, 0, 0);
        t.invulnerableTime = 0;
        h.assertTrue(t.hurt(t.damageSources().playerAttack(back), 5) && t.getHealth() < hp, "a hit from behind lands");
        CursedTemplarEntity halberdier = templar(h, CursedTemplarEntity.Variant.HALBERDIER);
        float hp2 = halberdier.getHealth();
        h.assertTrue(halberdier.hurt(halberdier.damageSources().playerAttack(front), 5) && halberdier.getHealth() < hp2, "halberdiers have no shield");
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 80)
    public static void dormantTemplarRisesWhenHit(GameTestHelper h) {
        CursedTemplarEntity t = templar(h, CursedTemplarEntity.Variant.HALBERDIER);
        t.makeDormant();
        h.assertFalse(t.hurt(t.damageSources().generic(), 5), "the first blow on a dormant pile does nothing");
        h.assertTrue(t.getState() == CursedTemplarEntity.State.RISING, "but it starts to rise");
        h.assertTrue(t.isInvulnerableTo(t.damageSources().generic()), "it can't be hurt while rising");
        h.succeedWhen(() -> h.assertTrue(t.getState() == CursedTemplarEntity.State.ACTIVE, "it should be up after 2 s"));
    }

    @GameTest(template = PLATFORM)
    public static void hittingTheCollapsedPileFinishesIt(GameTestHelper h) {
        CursedTemplarEntity t = templar(h, CursedTemplarEntity.Variant.SHIELDBEARER);
        t.testCollapse();
        h.assertTrue(t.isAlive() && t.getState() == CursedTemplarEntity.State.COLLAPSED, "collapsed, not dead");
        t.hurt(t.damageSources().generic(), 1);
        h.assertTrue(t.isDeadOrDying(), "one hit on the pile finishes it");
        h.succeed();
    }

    // ------------------------------------------------------------------ deer, moths, data

    @GameTest(template = PLATFORM)
    public static void deerBreedIntoFawns(GameTestHelper h) {
        ForestDeerEntity stag = h.spawn(ModEntities.FOREST_DEER.get(), new BlockPos(4, 1, 4));
        stag.setStag(true);
        h.assertTrue(stag.isFood(new ItemStack(Items.WHEAT)), "deer eat wheat");
        h.assertTrue("forest_deer_stag".equals(stag.textureName()), "stag texture");
        ForestDeerEntity fawn = (ForestDeerEntity) stag.getBreedOffspring(h.getLevel(), stag);
        h.assertTrue(fawn != null, "breeding makes a deer");
        fawn.setBaby(true);
        h.assertTrue("forest_deer_fawn".equals(fawn.textureName()), "babies are fawns");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void glowmothsFly(GameTestHelper h) {
        GlowmothEntity moth = h.spawn(ModEntities.GLOWMOTH.get(), new BlockPos(4, 3, 4));
        h.assertTrue(moth.isNoGravity() && !moth.isResting(), "a fresh moth is flying");
        h.assertTrue("glowmoth_meadow_glow".equals(moth.textureName() + "_glow"), "meadow glow texture");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void newMobLootTablesExist(GameTestHelper h) {
        var loot = h.getLevel().getServer().getLootData();
        for (String id : new String[]{"goblin/cutter", "goblin/slinger", "goblin/drummer", "bandit_captain", "bandit_captain_warlord",
                "cursed_templar", "forest_deer", "glowmoth"}) {
            h.assertTrue(loot.getLootTable(ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/" + id)) != LootTable.EMPTY,
                    "missing loot table entities/" + id);
        }
        h.succeed();
    }
}
