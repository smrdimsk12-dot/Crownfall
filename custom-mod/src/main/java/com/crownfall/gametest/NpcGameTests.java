package com.crownfall.gametest;

import com.crownfall.Crownfall;
import com.crownfall.entity.goat.CliffGoatEntity;
import com.crownfall.entity.npc.CaedmonEntity;
import com.crownfall.entity.npc.ElowenEntity;
import com.crownfall.entity.npc.NpcEntity;
import com.crownfall.entity.npc.PilgrimMerchantEntity;
import com.crownfall.entity.npc.SerAldricEntity;
import com.crownfall.registry.EndgameItems;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.NpcItems;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.trading.MerchantOffer;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.List;

/** GameTests for the story characters, the pilgrim merchant and the cliff goat. */
@GameTestHolder(Crownfall.MOD_ID)
@PrefixGameTestTemplate(false)
public final class NpcGameTests {
    private static final String PLATFORM = "gametest_platform";

    private NpcGameTests() {}

    @GameTest(template = PLATFORM)
    public static void storyCharactersCannotBeHurtAndSpeakEveryLine(GameTestHelper h) throws Exception {
        String lang;
        try (InputStream in = NpcGameTests.class.getResourceAsStream("/assets/crownfall/lang/en_us.json")) {
            lang = new String(in.readAllBytes(), StandardCharsets.UTF_8);
        }
        List<NpcEntity> npcs = List.of(h.spawn(ModEntities.SER_ALDRIC.get(), new BlockPos(2, 1, 2)),
                h.spawn(ModEntities.ELOWEN.get(), new BlockPos(4, 1, 2)), h.spawn(ModEntities.CAEDMON.get(), new BlockPos(6, 1, 2)));
        for (NpcEntity npc : npcs) {
            float hp = npc.getHealth();
            h.assertTrue(!npc.hurt(npc.damageSources().generic(), 50) && npc.getHealth() == hp, npc.npcId() + " cannot be hurt");
            h.assertTrue(npc.isInvulnerable() && !npc.removeWhenFarAway(1000), npc.npcId() + " is invulnerable and never despawns");
            for (int i = 0; i < npc.lineCount(); i++) {
                h.assertTrue(lang.contains("\"" + npc.lineKey(i) + "\""), "missing dialogue line " + npc.lineKey(i));
            }
        }
        h.assertTrue(npcs.get(0).lineCount() == SerAldricEntity.LINES && npcs.get(2).lineCount() == CaedmonEntity.LINES, "line counts");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void elowenFormsOutOfLightThenStandsAndCanHug(GameTestHelper h) {
        ElowenEntity elowen = h.spawn(ModEntities.ELOWEN.get(), new BlockPos(4, 1, 4));
        h.assertTrue("appear".equals(elowen.getScene()), "she starts by forming out of light");
        h.runAfterDelay(70, () -> {
            h.assertTrue(elowen.getScene().isEmpty(), "after 3 s she stands (idle)");
            elowen.setScene("hug", 0);
            h.assertTrue("hug".equals(elowen.getScene()), "the ending scene holds the hug");
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM)
    public static void merchantSellsAtlasForEmeraldsAndPilgrimSellsNothing(GameTestHelper h) {
        PilgrimMerchantEntity merchant = h.spawn(ModEntities.PILGRIM_MERCHANT.get(), new BlockPos(2, 1, 2));
        merchant.setPilgrim(false);
        var offers = merchant.getOffers();
        h.assertTrue(offers.size() >= 5, "the merchant has a shelf of wares");
        boolean atlas = false;
        for (MerchantOffer o : offers) {
            h.assertTrue(o.getBaseCostA().is(Items.EMERALD), "every price is in emeralds");
            if (o.getResult().is(EndgameItems.DUNGEON_ATLAS.get())) atlas = true;
        }
        h.assertTrue(atlas, "the dungeon atlas is always on sale");
        PilgrimMerchantEntity pilgrim = h.spawn(ModEntities.PILGRIM_MERCHANT.get(), new BlockPos(4, 1, 2));
        pilgrim.setPilgrim(true);
        h.assertTrue(pilgrim.getOffers().isEmpty(), "the pilgrim trades nothing");
        h.assertTrue("traveller_pilgrim".equals(pilgrim.textureName()) && "traveller_merchant".equals(merchant.textureName()), "two textures");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void cliffGoatShearsBreedsAndDropsLoot(GameTestHelper h) {
        CliffGoatEntity goat = h.spawn(ModEntities.CLIFF_GOAT.get(), new BlockPos(4, 1, 4));
        BlockPos pos = goat.blockPosition();
        h.assertTrue(goat.isShearable(new ItemStack(Items.SHEARS), h.getLevel(), pos), "a woolly goat can be sheared");
        List<ItemStack> fleece = goat.onSheared(null, new ItemStack(Items.SHEARS), h.getLevel(), pos, 0);
        h.assertTrue(!fleece.isEmpty() && fleece.get(0).is(NpcItems.CLIFF_GOAT_FLEECE.get()), "shearing gives cliff goat fleece");
        h.assertTrue(goat.isSheared() && !goat.isShearable(new ItemStack(Items.SHEARS), h.getLevel(), pos), "a sheared goat can't be sheared again");
        h.assertTrue(goat.isFood(new ItemStack(Items.WHEAT)), "goats eat wheat");
        CliffGoatEntity kid = (CliffGoatEntity) goat.getBreedOffspring(h.getLevel(), goat);
        h.assertTrue(kid != null, "breeding makes a goat");
        h.assertTrue(h.getLevel().getServer().getLootData().getLootTable(ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/cliff_goat")) != LootTable.EMPTY,
                "cliff goat loot table exists");
        goat.setBrown(true);
        h.assertTrue("cliff_goat_brown".equals(goat.textureName()), "brown variant texture");
        h.succeed();
    }
}
