package com.crownfall.gametest;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import com.crownfall.entity.colossus.GildedColossusAction;
import com.crownfall.entity.colossus.GildedColossusEntity;
import com.crownfall.entity.warlord.SiegeWarlordEntity;
import com.crownfall.entity.witchqueen.WitchQueenAction;
import com.crownfall.entity.witchqueen.WitchQueenEntity;
import com.crownfall.registry.EndgameItems;
import com.crownfall.registry.ModEntities;
import com.crownfall.world.KingdomSiege;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

import java.util.List;

/** GameTests for the optional bosses: the Witch-Queen of the Mire, the Gilded Colossus and the Siege Warlord. */
@GameTestHolder(Crownfall.MOD_ID)
@PrefixGameTestTemplate(false)
public final class OptionalBossGameTests {
    private static final String PLATFORM = "gametest_platform";

    private OptionalBossGameTests() {}

    private static double base(LivingEntity e) {
        return e.getAttribute(Attributes.MAX_HEALTH).getBaseValue();
    }

    private static List<ItemStack> roll(GameTestHelper h, LivingEntity boss, ResourceLocation id) {
        LootTable table = h.getLevel().getServer().getLootData().getLootTable(id);
        LootParams params = new LootParams.Builder(h.getLevel())
                .withParameter(LootContextParams.THIS_ENTITY, boss)
                .withParameter(LootContextParams.ORIGIN, boss.position())
                .withParameter(LootContextParams.DAMAGE_SOURCE, boss.damageSources().generic())
                .create(LootContextParamSets.ENTITY);
        return table.getRandomItems(params);
    }

    private static boolean has(List<ItemStack> items, Item item) {
        return items.stream().anyMatch(s -> s.is(item));
    }

    @GameTest(template = PLATFORM)
    public static void optionalBossHealthAndLooks(GameTestHelper h) {
        WitchQueenEntity queen = h.spawn(ModEntities.WITCH_QUEEN.get(), new BlockPos(4, 1, 4));
        GildedColossusEntity colossus = h.spawn(ModEntities.GILDED_COLOSSUS.get(), new BlockPos(14, 1, 4));
        SiegeWarlordEntity warlord = h.spawn(ModEntities.SIEGE_WARLORD.get(), new BlockPos(4, 1, 14));
        h.assertTrue(base(queen) == 1700 && base(colossus) == 2800 && base(warlord) == 450,
                "1700 / 2800 / 450 HP solo: " + base(queen) + " / " + base(colossus) + " / " + base(warlord));
        h.assertTrue(!queen.showsMudHand(), "no mud hand in phase 1");
        warlord.setTier(7);
        warlord.forceEngage();
        h.assertTrue(base(warlord) == 3700 && warlord.isHollow() && warlord.shows("hollow_crest")
                        && "siege_warlord_hollow".equals(warlord.textureName()),
                "a tier 7 Warlord is Hollow-bought with 3700 HP: " + base(warlord));
        colossus.setAscended(true);
        colossus.forceEngage();
        h.assertTrue(base(colossus) == 2800 * CrownfallConfig.COMMON.colossusAscendedHealthMultiplier.get()
                && colossus.textureName().endsWith("_ascended"), "the Ascended Colossus: " + base(colossus));
        queen.discard();
        colossus.discard();
        warlord.discard();
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void witchQueenHexesSpringsAndPhase(GameTestHelper h) {
        WitchQueenEntity queen = h.spawn(ModEntities.WITCH_QUEEN.get(), new BlockPos(6, 1, 6));
        queen.setNoAi(true);
        Player p = h.makeMockPlayer();
        int limit = CrownfallConfig.COMMON.witchQueenHexLimit.get();
        for (int i = 0; i < limit; i++) queen.hex(p);
        h.assertTrue(WitchQueenEntity.hexes(p) == limit, "hexes stack: " + WitchQueenEntity.hexes(p));
        queen.hex(p);
        h.assertTrue(WitchQueenEntity.hexes(p) == 0, "one over the limit and the bog claims you, the count starts again");
        queen.hex(p);
        queen.hex(p);
        h.assertTrue(WitchQueenEntity.cleanse(p) && WitchQueenEntity.hexes(p) == 0
                        && p.getActiveEffects().stream().noneMatch(e -> e.getEffect().getCategory() == MobEffectCategory.HARMFUL),
                "a clean spring washes every hex off");
        BlockPos spring = h.absolutePos(new BlockPos(12, 1, 12));
        queen.setArenaPoints(queen.blockPosition(), List.of(spring), List.of(), List.of(), List.of());
        p.setPos(spring.getX() + 0.5, spring.getY(), spring.getZ() + 0.5);
        h.assertTrue(queen.inSpring(p), "standing in the spring counts");
        queen.setNoAi(false);
        queen.forceEngage();
        queen.hurt(queen.damageSources().generic(), 99999);
        h.assertTrue(queen.isAlive() && Math.abs(queen.getHealth() - queen.getMaxHealth() * 0.5f) < 1, "a huge hit stops at 50 %: " + queen.getHealth());
        h.assertTrue(queen.action() == WitchQueenAction.BOG_WAKES && !queen.hurt(queen.damageSources().generic(), 10), "the bog wakes, and she can't be hurt while it does");
        h.assertTrue(has(roll(h, queen, WitchQueenEntity.PERSONAL_LOOT), EndgameItems.AGNES_THIMBLE.get()), "everyone gets Agnes' thimble");
        queen.discard();
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void colossusWeakPointsBareTheHeart(GameTestHelper h) {
        GildedColossusEntity c = h.spawn(ModEntities.GILDED_COLOSSUS.get(), new BlockPos(10, 1, 10));
        c.forceEngage();
        float before = c.getHealth();
        c.hurt(c.damageSources().generic(), 100);
        float lost = before - c.getHealth();
        h.assertTrue(lost > 0 && lost <= 10.5f, "marble and gold let a tenth through: " + lost);
        h.assertTrue(c.openWeakPoints().size() == 3, "three weak points in phase 1");
        c.hitWeakPoint(GildedColossusEntity.WeakPoint.KNEE, 100000);
        h.assertTrue(c.isCracked(GildedColossusEntity.WeakPoint.KNEE) && !c.shows("weak_knee")
                && c.action() == GildedColossusAction.CRACK_STAGGER, "the knee cracks and it staggers");
        c.hitWeakPoint(GildedColossusEntity.WeakPoint.SHOULDER, 100000);
        c.hitWeakPoint(GildedColossusEntity.WeakPoint.BACK, 100000);
        h.assertTrue(c.action() == GildedColossusAction.HEART_BARED && c.getHealth() <= c.getMaxHealth() * 0.5f + 1,
                "all three cracked: it bares the heart at half health: " + c.action() + " " + c.getHealth());
        h.assertTrue(has(roll(h, c, GildedColossusEntity.PERSONAL_LOOT), EndgameItems.COLOSSUS_HEARTSTONE.get()), "everyone gets the Heartstone");
        h.runAfterDelay(GildedColossusAction.HEART_BARED.length + 3, () -> {
            h.assertTrue(c.getPhase() == 2 && c.openWeakPoints().equals(List.of(GildedColossusEntity.WeakPoint.HEART)) && !c.shows("chest_plate"),
                    "phase 2: only the heart is open, the plate is gone");
            c.discard();
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM)
    public static void warlordTroopsShieldAndWallBreaks(GameTestHelper h) {
        SiegeWarlordEntity w = h.spawn(ModEntities.SIEGE_WARLORD.get(), new BlockPos(10, 1, 10));
        w.setNoAi(true);
        w.setYRot(0);
        w.yBodyRot = 0; // facing south (+z)
        w.forceEngage();
        Mob raider = KingdomSiege.spawnRaider(h.getLevel(), w.blockPosition().offset(-6, 0, -6), 4, false, null);
        h.assertTrue(raider != null && raider.getPersistentData().getBoolean(KingdomSiege.RAIDER_TAG), "a siege raider spawns, tagged");
        w.troops().add(raider.getUUID());
        float before = w.getHealth();
        w.hurt(w.damageSources().generic(), 40);
        float shielded = before - w.getHealth();
        raider.discard();
        w.invulnerableTime = 0;
        before = w.getHealth();
        w.hurt(w.damageSources().generic(), 40);
        float open = before - w.getHealth();
        h.assertTrue(shielded > 0 && shielded < open * 0.5f, "his troops cover him: " + shielded + " vs " + open);
        h.setBlock(new BlockPos(10, 1, 12), Blocks.COBBLESTONE);
        h.setBlock(new BlockPos(10, 2, 13), Blocks.OAK_PLANKS);
        h.setBlock(new BlockPos(11, 1, 13), Blocks.OBSIDIAN);
        int broken = w.breakWall();
        h.assertTrue(broken >= 2, "the wall breaker knocks soft blocks down: " + broken);
        h.assertBlockPresent(Blocks.AIR, new BlockPos(10, 1, 12));
        h.assertBlockPresent(Blocks.OBSIDIAN, new BlockPos(11, 1, 13));
        h.assertTrue(has(roll(h, w, SiegeWarlordEntity.PERSONAL_LOOT), EndgameItems.REWARD_CRATE_COMMON.get())
                && has(roll(h, w, SiegeWarlordEntity.HOLLOW_LOOT), EndgameItems.REWARD_CRATE_EPIC.get()), "the war chest, Free Company or Hollow-bought");
        w.discard();
        h.succeed();
    }
}
