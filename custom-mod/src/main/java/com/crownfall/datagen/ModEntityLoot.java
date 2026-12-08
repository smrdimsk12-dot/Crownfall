package com.crownfall.datagen;

import com.crownfall.Crownfall;
import com.crownfall.entity.bandit.BanditVariant;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.ModItems;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.LootingEnchantFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemKilledByPlayerCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceWithLootingCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.stream.Stream;

/** Bandit drops per variant (docs/balance/loot_tiers.csv, T1). Hungry outlaws: food, leather, a little iron, rare emeralds. */
public class ModEntityLoot extends EntityLootSubProvider {
    public ModEntityLoot() {
        super(FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    public void generate() {
        add(ModEntities.BANDIT.get(), LootTable.lootTable()); // unused: each variant has its own table below
        add(ModEntities.BANDIT_LORD.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/bandit_lord)
        add(ModEntities.FALLEN_PALADIN.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/fallen_paladin)
        add(ModEntities.FORGEFATHER.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/forgefather)
        add(ModEntities.THORNMOTHER.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/thornmother)
        add(ModEntities.GOBLIN.get(), LootTable.lootTable()); // unused: each variant has its own table below
        table("goblin/cutter", pool(Items.IRON_NUGGET, 0, 2), pool(Items.GOLD_NUGGET, 0, 1), emerald(0.03f));
        table("goblin/slinger", pool(Items.FLINT, 0, 2), pool(Items.GOLD_NUGGET, 0, 1), emerald(0.03f));
        table("goblin/drummer", pool(Items.LEATHER, 0, 1), pool(Items.GOLD_NUGGET, 1, 3), pool(Items.FEATHER, 1, 1), emerald(0.10f),
                chance(ModItems.GOBLIN_WAR_DRUM.get(), 0.05f));
        add(ModEntities.BANDIT_CAPTAIN.get(), LootTable.lootTable()); // unused: see the two tables below
        table("bandit_captain", pool(Items.EMERALD, 1, 3), pool(Items.IRON_NUGGET, 1, 4), pool(Items.LEATHER, 0, 2),
                chance(ModItems.BANDIT_SIGNET.get(), 0.10f), chance(Items.GOAT_HORN, 0.05f));
        table("bandit_captain_warlord", pool(Items.EMERALD, 3, 6), pool(Items.GOLD_INGOT, 1, 2), pool(Items.IRON_INGOT, 1, 2),
                chance(ModItems.BANDIT_SIGNET.get(), 0.25f), chance(Items.GOAT_HORN, 0.15f));
        add(ModEntities.CURSED_TEMPLAR.get(), ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/cursed_templar"),
                tableOf(pool(Items.IRON_NUGGET, 2, 5), chance(Items.IRON_INGOT, 0.30f), chance(ModItems.PRAYER_BEADS.get(), 0.05f),
                        chance(ModItems.VIGIL_RING.get(), 0.03f), chance(ModItems.CRACKED_BELL_CLAPPER.get(), 0.03f)));
        add(ModEntities.FOREST_DEER.get(), tableOf(pool(Items.LEATHER, 0, 2), meat(Items.MUTTON, 1, 2)));
        add(ModEntities.GLOWMOTH.get(), tableOf(pool(Items.GLOWSTONE_DUST, 0, 1)));
        verdant();
        emberforge();
        sunken();
        necropolis();
        shatteredSky();
        endgame();
        variant(BanditVariant.RAIDER, pool(Items.LEATHER, 0, 1), pool(Items.BREAD, 0, 1), pool(Items.IRON_NUGGET, 0, 2), emerald(0.08f), signet());
        variant(BanditVariant.ARCHER, pool(Items.ARROW, 0, 3), pool(Items.LEATHER, 0, 1), emerald(0.08f));
        variant(BanditVariant.ROGUE, pool(Items.IRON_NUGGET, 0, 2), pool(Items.BREAD, 0, 1), emerald(0.12f), signet());
        variant(BanditVariant.BRUTE, pool(Items.LEATHER, 0, 2), pool(Items.IRON_NUGGET, 1, 3), pool(Items.COOKED_BEEF, 0, 1), emerald(0.08f));
    }

    /** T3 creatures (docs/balance/loot_tiers.csv, T3): Verdant wood and plants, and the T3 trinkets at low chances. */
    private void verdant() {
        Item sapling = com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_SAPLING.get().asItem();
        Item log = com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_LOG.get().asItem();
        Item starbloom = com.crownfall.registry.VerdantBlocks.STARBLOOM.get().asItem();
        Item glowcap = com.crownfall.registry.VerdantBlocks.GLOWCAP_MUSHROOM.get().asItem();
        add(ModEntities.THORNLING.get(), mob("thornling"), tableOf(pool(Items.STICK, 1, 3), pool(Items.SWEET_BERRIES, 0, 2)));
        add(ModEntities.THORNLING.get(), mob("thornling_bloom"), tableOf(pool(Items.STICK, 1, 3), pool(starbloom, 0, 1),
                chance(ModItems.STARBLOOM_PENDANT.get(), 0.03f)));
        add(ModEntities.WILD_ELF.get(), LootTable.lootTable()); // unused: each variant has its own table below
        add(ModEntities.WILD_ELF.get(), mob("wild_elf_archer"), tableOf(pool(Items.ARROW, 1, 4), pool(Items.STRING, 0, 2), emerald(0.10f),
                chance(ModItems.RANGERS_QUIVER_BELT.get(), 0.03f), chance(ModItems.LEAFSONG_RING.get(), 0.03f)));
        add(ModEntities.WILD_ELF.get(), mob("wild_elf_dancer"), tableOf(pool(Items.LEATHER, 0, 2), pool(starbloom, 0, 1), emerald(0.10f),
                chance(ModItems.TWILIGHT_BAND.get(), 0.03f)));
        add(ModEntities.TREANT.get(), mob("treant"), tableOf(pool(log, 2, 5), pool(sapling, 0, 2), pool(Items.APPLE, 0, 2),
                chance(ModItems.HEARTWOOD_SEED.get(), 0.04f)));
        add(ModEntities.BOG_TROLL.get(), mob("bog_troll"), tableOf(pool(Items.ROTTEN_FLESH, 1, 3), pool(Items.BONE, 0, 2),
                pool(Items.SLIME_BALL, 0, 1), emerald(0.10f)));
        add(ModEntities.BOG_TROLL.get(), mob("bog_troll_armored"), tableOf(pool(Items.IRON_INGOT, 1, 3), pool(Items.ROTTEN_FLESH, 1, 3),
                pool(Items.EMERALD, 1, 3), chance(ModItems.VIGIL_RING.get(), 0.05f)));
        add(ModEntities.MIRE_HAG.get(), mob("mire_hag"), tableOf(pool(Items.GLASS_BOTTLE, 0, 2), pool(Items.SPIDER_EYE, 0, 1),
                pool(Items.REDSTONE, 0, 2), pool(glowcap, 0, 1), chance(ModItems.GLOWCAP_LANTERN_CHARM.get(), 0.04f)));
        add(ModEntities.GREY_STAG.get(), mob("grey_stag"), tableOf(pool(Items.BONE, 2, 4), pool(starbloom, 1, 3), pool(Items.EMERALD, 2, 5),
                chance(ModItems.TWILIGHT_BAND.get(), 0.10f), chance(ModItems.HEARTWOOD_SEED.get(), 0.05f)));
        add(ModEntities.RIVER_OTTER.get(), mob("river_otter"), tableOf(meat(Items.COD, 0, 1)));
        add(ModEntities.CLIFF_GOAT.get(), tableOf(meat(Items.MUTTON, 1, 2), pool(Items.LEATHER, 0, 1),
                chance(com.crownfall.registry.NpcItems.CLIFF_GOAT_FLEECE.get(), 0.25f)));
        add(ModEntities.PILGRIM_MERCHANT.get(), LootTable.lootTable()); // travellers carry nothing worth taking: their wares are for trade
    }

    /** T4 creatures (docs/balance/loot_tiers.csv, T4): ember ore, copper and iron, and the T4 trinkets at low chances. */
    private void emberforge() {
        Item rawEmber = ModItems.RAW_EMBER_ORE.get();
        add(ModEntities.DWARVEN_AUTOMATON.get(), mob("dwarven_automaton"), tableOf(pool(Items.COPPER_INGOT, 1, 3), pool(Items.IRON_NUGGET, 2, 6),
                pool(rawEmber, 0, 1), chance(ModItems.COGWORK_CHARM.get(), 0.04f), chance(ModItems.CLAN_RING.get(), 0.02f)));
        add(ModEntities.EMBER_SALAMANDER.get(), mob("ember_salamander"), tableOf(pool(Items.MAGMA_CREAM, 0, 2), pool(Items.BLAZE_POWDER, 0, 1),
                chance(ModItems.EMBER_AMULET.get(), 0.04f)));
    }

    /** T5 creatures (docs/balance/loot_tiers.csv, T5): prismarine and sea glass, the sea trinkets at low chances. */
    private void sunken() {
        add(ModEntities.DROWNED_KING.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/drowned_king)
        add(ModEntities.CORAL_KNIGHT.get(), mob("coral_knight"), tableOf(pool(Items.PRISMARINE_SHARD, 1, 3), pool(Items.IRON_NUGGET, 1, 4),
                pool(com.crownfall.registry.SunkenBlocks.SEA_GLASS.get().asItem(), 0, 1), chance(ModItems.HALCYON_SIGNET.get(), 0.04f)));
        add(ModEntities.TIDE_WRAITH.get(), mob("tide_wraith"), tableOf(pool(Items.PRISMARINE_CRYSTALS, 1, 2), pool(Items.GLOW_INK_SAC, 0, 1),
                chance(ModItems.PEARL_OF_BREATH.get(), 0.03f)));
        add(ModEntities.LANTERN_FISH.get(), mob("lantern_fish"), tableOf(pool(Items.PRISMARINE_CRYSTALS, 0, 1), pool(Items.COD, 1, 1),
                chance(ModItems.PEARL_OF_BREATH.get(), 0.02f)));
    }

    /** T6 creatures (docs/balance/loot_tiers.csv, T6): echo shards, deep materials, the Necropolis trinkets at low chances. */
    private void necropolis() {
        add(ModEntities.HOLLOW_KING.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/hollow_king)
        add(ModEntities.HOLLOW_CULTIST.get(), LootTable.lootTable()); // unused: each variant has its own table below
        add(ModEntities.HOLLOW_CULTIST.get(), mob("hollow_cultist/acolyte"), tableOf(pool(Items.GOLD_NUGGET, 1, 4), pool(Items.PAPER, 0, 2),
                pool(Items.GLOW_INK_SAC, 0, 1), chance(ModItems.KINGS_GRAVE_COIN.get(), 0.02f)));
        add(ModEntities.HOLLOW_CULTIST.get(), mob("hollow_cultist/priest"), tableOf(pool(Items.GOLD_INGOT, 1, 2), pool(Items.ECHO_SHARD, 0, 1),
                pool(Items.EMERALD, 1, 3), chance(ModItems.KINGS_GRAVE_COIN.get(), 0.06f), chance(ModItems.GRAVE_KEY.get(), 0.05f)));
        add(ModEntities.GRAVE_HOUND.get(), mob("grave_hound"), tableOf(pool(Items.IRON_NUGGET, 2, 6), pool(Items.BONE, 0, 2),
                pool(Items.ECHO_SHARD, 0, 1)));
        add(ModEntities.CRYPT_LANTERN.get(), mob("crypt_lantern"), tableOf(pool(Items.GLOWSTONE_DUST, 1, 3), pool(Items.SOUL_SAND, 0, 1),
                chance(ModItems.CRYPT_LANTERN_CHARM.get(), 0.03f)));
    }

    /** T6 Shattered Sky creatures: feathers, sky rock, skyglass, the sky trinkets at low chances. */
    /** T7-T8: the Hollow Host (no bones: empty armor), and the endgame bosses' unused vanilla tables. */
    private void endgame() {
        add(ModEntities.VOID_SOVEREIGN.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/void_sovereign)
        add(ModEntities.HOLLOW_EMPEROR.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/hollow_emperor)
        add(ModEntities.WITCH_QUEEN.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/witch_queen)
        add(ModEntities.GILDED_COLOSSUS.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/gilded_colossus)
        add(ModEntities.SIEGE_WARLORD.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/siege_warlord)
        add(ModEntities.GOBLIN_KING.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/goblin_king)
        add(ModEntities.BELL_WARDEN.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/bell_warden)
        add(ModEntities.ASH_APPRENTICE.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/ash_apprentice)
        add(ModEntities.GRAVEWARDEN.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/gravewarden)
        add(ModEntities.HOLLOW_SOLDIER.get(), tableOf(pool(Items.IRON_NUGGET, 2, 6), pool(Items.GOLD_NUGGET, 1, 4),
                pool(Items.AMETHYST_SHARD, 0, 2), chance(Items.EMERALD, 0.1f)));
    }

    private void shatteredSky() {
        add(ModEntities.STORM_PALADIN.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/storm_paladin)
        add(ModEntities.SKY_HARPY.get(), mob("sky_harpy"), tableOf(pool(Items.FEATHER, 1, 3), pool(Items.GOLD_NUGGET, 0, 2),
                chance(ModItems.HARPY_BELL.get(), 0.04f)));
        add(ModEntities.STORM_ELEMENTAL.get(), mob("storm_elemental"), tableOf(pool(Items.TUFF, 0, 2), pool(Items.GLOWSTONE_DUST, 0, 2),
                pool(Items.COPPER_INGOT, 0, 1), chance(ModItems.SKYGLASS_SHARD.get(), 0.15f), chance(ModItems.STORM_GLASS_RING.get(), 0.02f)));
        add(ModEntities.SKY_WHALE.get(), mob("sky_whale"), tableOf(pool(Items.MOSS_BLOCK, 1, 3), pool(Items.BONE_MEAL, 1, 3),
                chance(ModItems.SKYGLASS_SHARD.get(), 0.10f)));
    }

    private static ResourceLocation mob(String path) { return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/" + path); }

    private void variant(BanditVariant v, LootPool.Builder... pools) {
        LootTable.Builder t = LootTable.lootTable();
        for (LootPool.Builder p : pools) t.withPool(p);
        add(ModEntities.BANDIT.get(), ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/bandit/" + v.id()), t);
    }

    private void table(String path, LootPool.Builder... pools) {
        EntityType<?> type = path.startsWith("goblin") ? ModEntities.GOBLIN.get()
                : path.startsWith("bandit_captain") ? ModEntities.BANDIT_CAPTAIN.get() : null;
        add(type, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/" + path), tableOf(pools));
    }

    private static LootTable.Builder tableOf(LootPool.Builder... pools) {
        LootTable.Builder t = LootTable.lootTable();
        for (LootPool.Builder p : pools) t.withPool(p);
        return t;
    }

    /** Raw meat, cooked if the animal died burning. */
    private static LootPool.Builder meat(Item item, int min, int max) {
        return LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(item)
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(min, max)))
                .apply(net.minecraft.world.level.storage.loot.functions.SmeltItemFunction.smelted().when(
                        net.minecraft.world.level.storage.loot.predicates.LootItemEntityPropertyCondition.hasProperties(
                                net.minecraft.world.level.storage.loot.LootContext.EntityTarget.THIS,
                                net.minecraft.advancements.critereon.EntityPredicate.Builder.entity().flags(
                                        net.minecraft.advancements.critereon.EntityFlagsPredicate.Builder.flags().setOnFire(true).build()))))
                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0, 1))));
    }

    /** One item at a chance (+1 % per Looting level), only when a player made the kill. */
    private static LootPool.Builder chance(Item item, float chance) {
        return LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(item))
                .when(LootItemKilledByPlayerCondition.killedByPlayer())
                .when(LootItemRandomChanceWithLootingCondition.randomChanceAndLootingBoost(chance, 0.01f));
    }

    private static LootPool.Builder pool(Item item, int min, int max) {
        return LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(item)
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(min, max)))
                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0, 1))));
    }

    private static LootPool.Builder emerald(float chance) {
        return LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.EMERALD))
                .when(LootItemKilledByPlayerCondition.killedByPlayer())
                .when(LootItemRandomChanceWithLootingCondition.randomChanceAndLootingBoost(chance, 0.02f));
    }

    /** Bandit Signet: rare ring from raiders and rogues (2 %, +1 % per Looting level). */
    private static LootPool.Builder signet() {
        return LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.BANDIT_SIGNET.get()))
                .when(LootItemKilledByPlayerCondition.killedByPlayer())
                .when(LootItemRandomChanceWithLootingCondition.randomChanceAndLootingBoost(0.02f, 0.01f));
    }

    @Override
    protected Stream<EntityType<?>> getKnownEntityTypes() {
        return ModEntities.ENTITIES.getEntries().stream().map(e -> (EntityType<?>) e.get());
    }
}
