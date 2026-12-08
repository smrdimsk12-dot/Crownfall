package com.crownfall.datagen;

import net.minecraft.world.item.Item;

import com.crownfall.registry.EmberforgeBlocks;

import com.crownfall.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import java.util.function.Consumer;

/**
 * Squire's Steel: iron plates over padded linen (white wool) and leather straps (squires-steel-armor.md §2).
 * Phase 4 gates these behind the Squire's Spurs / Game Stages; for now they only need the materials.
 */
public class ModRecipes extends RecipeProvider {
    public ModRecipes(PackOutput out) {
        super(out);
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> out) {
        // Echoes (0.6): a Remembrance Candle = a candle, 4 emeralds and an amethyst shard
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, com.crownfall.registry.ModItems.REMEMBRANCE_CANDLE.get())
                .requires(Items.WHITE_CANDLE).requires(Items.AMETHYST_SHARD)
                .requires(Items.EMERALD).requires(Items.EMERALD).requires(Items.EMERALD).requires(Items.EMERALD)
                .unlockedBy("has_emerald", has(Items.EMERALD)).save(out);
        armor(out, ModItems.SQUIRES_STEEL_HELMET.get(), "III", "W W");
        armor(out, ModItems.SQUIRES_STEEL_CHESTPLATE.get(), "L L", "IWI", "IWI");
        armor(out, ModItems.SQUIRES_STEEL_LEGGINGS.get(), "LIL", "W W", "I I");
        armor(out, ModItems.SQUIRES_STEEL_BOOTS.get(), "L L", "I I");

        weapon(out, ModItems.SQUIRES_STEEL_LONGSWORD.get(), "I ", "I ", "IL");
        weapon(out, ModItems.SQUIRES_STEEL_ARMING_SWORD.get(), "I", "I", "L");
        weapon(out, ModItems.SQUIRES_STEEL_MACE.get(), " II", " II", "L  ");
        weapon(out, ModItems.SQUIRES_STEEL_SPEAR.get(), "  I", " L ", "S  ");
        weapon(out, ModItems.SQUIRES_STEEL_DAGGER.get(), "I", "L");
        ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, ModItems.SQUIRES_STEEL_SHORTBOW.get())
                .pattern(" ST").pattern("I T").pattern(" ST")
                .define('S', Items.STICK).define('T', Items.STRING).define('I', Items.IRON_INGOT)
                .unlockedBy("has_iron", has(Items.IRON_INGOT)).save(out);

        EndgameData.recipes(out);
        verdant(out);
        emberforge(out);
        sunken(out);
        necropolis(out);
        dimensions(out);
        wildwood(out, ModItems.WILDWOOD_HELMET.get(), ModItems.KNIGHTSTEEL_HELMET.get(), 2, 2);
        wildwood(out, ModItems.WILDWOOD_CHESTPLATE.get(), ModItems.KNIGHTSTEEL_CHESTPLATE.get(), 3, 3);
        wildwood(out, ModItems.WILDWOOD_LEGGINGS.get(), ModItems.KNIGHTSTEEL_LEGGINGS.get(), 3, 2);
        wildwood(out, ModItems.WILDWOOD_BOOTS.get(), ModItems.KNIGHTSTEEL_BOOTS.get(), 2, 1);
        wildwood(out, ModItems.WILDWOOD_LONGSWORD.get(), ModItems.KNIGHTSTEEL_LONGSWORD.get(), 2, 2);
        wildwood(out, ModItems.WILDWOOD_LEAFBLADE.get(), ModItems.KNIGHTSTEEL_ARMING_SWORD.get(), 2, 1);
        wildwood(out, ModItems.WILDWOOD_WAR_AXE.get(), ModItems.KNIGHTSTEEL_MACE.get(), 2, 2);
        wildwood(out, ModItems.WILDWOOD_GLAIVE.get(), ModItems.KNIGHTSTEEL_SPEAR.get(), 2, 2);
        wildwood(out, ModItems.WILDWOOD_FANG.get(), ModItems.KNIGHTSTEEL_RONDEL.get(), 1, 1);
        wildwood(out, ModItems.WILDWOOD_LONGBOW.get(), ModItems.SQUIRES_STEEL_SHORTBOW.get(), 2, 2);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.TWILIGHT_BAND.get())
                .pattern(" E ").pattern("A A").pattern(" A ").define('E', Items.EMERALD).define('A', com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_LOG.get())
                .unlockedBy("has_ancientwood", has(com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_LOG.get())).save(out);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.RANGERS_QUIVER_BELT.get())
                .pattern("LAL").pattern("LEL").define('L', Items.LEATHER).define('A', com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_PLANKS.get())
                .define('E', Items.EMERALD).unlockedBy("has_ancientwood", has(com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_PLANKS.get())).save(out);
        knightsteel(out, ModItems.KNIGHTSTEEL_HELMET.get(), ModItems.SQUIRES_STEEL_HELMET.get(), 2, 2);
        knightsteel(out, ModItems.KNIGHTSTEEL_CHESTPLATE.get(), ModItems.SQUIRES_STEEL_CHESTPLATE.get(), 3, 3);
        knightsteel(out, ModItems.KNIGHTSTEEL_LEGGINGS.get(), ModItems.SQUIRES_STEEL_LEGGINGS.get(), 3, 2);
        knightsteel(out, ModItems.KNIGHTSTEEL_BOOTS.get(), ModItems.SQUIRES_STEEL_BOOTS.get(), 2, 1);
        knightsteel(out, ModItems.KNIGHTSTEEL_LONGSWORD.get(), ModItems.SQUIRES_STEEL_LONGSWORD.get(), 2, 2);
        knightsteel(out, ModItems.KNIGHTSTEEL_ARMING_SWORD.get(), ModItems.SQUIRES_STEEL_ARMING_SWORD.get(), 2, 1);
        knightsteel(out, ModItems.KNIGHTSTEEL_MACE.get(), ModItems.SQUIRES_STEEL_MACE.get(), 2, 2);
        knightsteel(out, ModItems.KNIGHTSTEEL_SPEAR.get(), ModItems.SQUIRES_STEEL_SPEAR.get(), 2, 1);
        knightsteel(out, ModItems.KNIGHTSTEEL_RONDEL.get(), ModItems.SQUIRES_STEEL_DAGGER.get(), 1, 1);
        knightsteel(out, ModItems.KNIGHTSTEEL_CROSSBOW.get(), Items.CROSSBOW, 1, 3);
        knightsteel(out, ModItems.KNIGHTSTEEL_SHIELD.get(), Items.SHIELD, 1, 3);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.KNIGHTS_SIGNET.get())
                .pattern(" D ").pattern("N N").pattern(" N ").define('D', Items.DIAMOND).define('N', Items.IRON_INGOT)
                .unlockedBy("has_diamond", has(Items.DIAMOND)).save(out);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.KNIGHTS_SWORD_BELT.get())
                .pattern("LBL").pattern("LIL").define('L', Items.LEATHER).define('B', Items.BLUE_DYE).define('I', Items.DIAMOND)
                .unlockedBy("has_diamond", has(Items.DIAMOND)).save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.COPPER_BAND.get())
                .pattern(" C ").pattern("C C").pattern(" C ").define('C', Items.COPPER_INGOT)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(out);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.SQUIRES_BELT.get())
                .pattern("LLL").pattern("LI ").define('L', Items.LEATHER).define('I', Items.IRON_INGOT)
                .unlockedBy("has_leather", has(Items.LEATHER)).save(out);
    }

    /**
     * Knightsteel: the Squire's Steel piece re-forged with diamond and iron, blue cloth for the surcoat
     * (knightsteel-armor.md). Phase 4 gates it behind the Squire's Spurs.
     */
    private static void knightsteel(Consumer<FinishedRecipe> out, ItemLike result, ItemLike from, int diamonds, int iron) {
        ShapelessRecipeBuilder b = ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, result).requires(from).requires(Items.BLUE_DYE);
        for (int i = 0; i < diamonds; i++) b.requires(Items.DIAMOND);
        for (int i = 0; i < iron; i++) b.requires(Items.IRON_INGOT);
        b.unlockedBy("has_diamond", has(Items.DIAMOND)).save(out);
    }

    /** Wildwood: the Knightsteel piece re-made in living ancientwood, paid for in emeralds (the elves' price). */
    private static void wildwood(Consumer<FinishedRecipe> out, ItemLike result, ItemLike from, int logs, int emeralds) {
        ShapelessRecipeBuilder b = ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, result).requires(from);
        for (int i = 0; i < logs; i++) b.requires(com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_LOG.get());
        for (int i = 0; i < emeralds; i++) b.requires(Items.EMERALD);
        b.unlockedBy("has_ancientwood", has(com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_LOG.get())).save(out);
    }

    private static void armor(Consumer<FinishedRecipe> out, ItemLike result, String... pattern) {
        ShapedRecipeBuilder b = ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result);
        for (String row : pattern) b.pattern(row);
        b.define('I', Items.IRON_INGOT);
        if (String.join("", pattern).contains("W")) b.define('W', Items.WHITE_WOOL);
        if (String.join("", pattern).contains("L")) b.define('L', Items.LEATHER);
        b.unlockedBy("has_iron", has(Items.IRON_INGOT)).save(out);
    }

    private static void weapon(Consumer<FinishedRecipe> out, ItemLike result, String... pattern) {
        ShapedRecipeBuilder b = ShapedRecipeBuilder.shaped(RecipeCategory.COMBAT, result);
        for (String row : pattern) b.pattern(row);
        b.define('I', Items.IRON_INGOT).define('L', Items.LEATHER);
        if (String.join("", pattern).contains("S")) b.define('S', Items.STICK);
        b.unlockedBy("has_iron", has(Items.IRON_INGOT)).save(out);
    }

    /** Ancientwood works like any wood; elven marble is cut and polished like stone. */
    private void verdant(Consumer<FinishedRecipe> out) {
        planksFromLogs(out, com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_PLANKS.get(), ModTags.LOGS_ANCIENTWOOD_ITEM, 4);
        woodFromLogs(out, com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_WOOD.get(), com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_LOG.get());
        woodFromLogs(out, com.crownfall.registry.VerdantBlocks.STRIPPED_ANCIENTWOOD_WOOD.get(), com.crownfall.registry.VerdantBlocks.STRIPPED_ANCIENTWOOD_LOG.get());
        ItemLike planks = com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_PLANKS.get();
        stairs(out, com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_STAIRS.get(), planks);
        slab(out, RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_SLAB.get(), planks);
        fenceBuilder(com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_FENCE.get(), net.minecraft.world.item.crafting.Ingredient.of(planks))
                .unlockedBy("has_planks", has(planks)).save(out);
        fenceGateBuilder(com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_FENCE_GATE.get(), net.minecraft.world.item.crafting.Ingredient.of(planks))
                .unlockedBy("has_planks", has(planks)).save(out);
        doorBuilder(com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_DOOR.get(), net.minecraft.world.item.crafting.Ingredient.of(planks))
                .unlockedBy("has_planks", has(planks)).save(out);
        trapdoorBuilder(com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_TRAPDOOR.get(), net.minecraft.world.item.crafting.Ingredient.of(planks))
                .unlockedBy("has_planks", has(planks)).save(out);

        ItemLike marble = com.crownfall.registry.VerdantBlocks.ELVEN_MARBLE.get();
        ItemLike polished = com.crownfall.registry.VerdantBlocks.POLISHED_ELVEN_MARBLE.get();
        ItemLike bricks = com.crownfall.registry.VerdantBlocks.ELVEN_MARBLE_BRICKS.get();
        polished(out, RecipeCategory.BUILDING_BLOCKS, polished, marble);
        polished(out, RecipeCategory.BUILDING_BLOCKS, bricks, polished);
        stairs(out, com.crownfall.registry.VerdantBlocks.POLISHED_ELVEN_MARBLE_STAIRS.get(), polished);
        slab(out, RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.VerdantBlocks.POLISHED_ELVEN_MARBLE_SLAB.get(), polished);
        stairs(out, com.crownfall.registry.VerdantBlocks.ELVEN_MARBLE_BRICK_STAIRS.get(), bricks);
        slab(out, RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.VerdantBlocks.ELVEN_MARBLE_BRICK_SLAB.get(), bricks);
        wall(out, RecipeCategory.DECORATIONS, com.crownfall.registry.VerdantBlocks.ELVEN_MARBLE_BRICK_WALL.get(), bricks);
        chiseled(out, RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.VerdantBlocks.CHISELED_ELVEN_MARBLE.get(),
                com.crownfall.registry.VerdantBlocks.ELVEN_MARBLE_BRICK_SLAB.get());
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.VerdantBlocks.ELVEN_MARBLE_PILLAR.get(), 2)
                .pattern("M").pattern("M").define('M', polished).unlockedBy("has_marble", has(polished)).save(out);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.VerdantBlocks.MOSSY_ELVEN_MARBLE_BRICKS.get())
                .requires(bricks).requires(com.crownfall.registry.VerdantBlocks.GLOWCAP_MOSS.get()).unlockedBy("has_bricks", has(bricks)).save(out);
        net.minecraft.data.recipes.SimpleCookingRecipeBuilder.smelting(net.minecraft.world.item.crafting.Ingredient.of(bricks), RecipeCategory.BUILDING_BLOCKS,
                com.crownfall.registry.VerdantBlocks.CRACKED_ELVEN_MARBLE_BRICKS.get(), 0.1f, 200).unlockedBy("has_bricks", has(bricks)).save(out);
        carpet(out, com.crownfall.registry.VerdantBlocks.GLOWCAP_MOSS_CARPET.get(), com.crownfall.registry.VerdantBlocks.GLOWCAP_MOSS.get());
        oneToOneConversionRecipe(out, Items.CYAN_DYE, com.crownfall.registry.VerdantBlocks.STARBLOOM.get(), "cyan_dye");
    }

    /**
     * The Emberforge: raw ember ore only gives up its metal in a blast furnace; Emberforged gear is the
     * Wildwood or Knightsteel piece re-forged with Emberforged ingots (Phase 4 gates it behind the Shard of Wood).
     */
    private void dimensions(Consumer<FinishedRecipe> out) {
        storage(out, com.crownfall.registry.MaterialBlocks.SQUIRES_STEEL_INGOT_BLOCK.get(), com.crownfall.registry.MaterialItems.SQUIRES_STEEL_INGOT.get());
        storage(out, com.crownfall.registry.MaterialBlocks.KNIGHTSTEEL_INGOT_BLOCK.get(), com.crownfall.registry.MaterialItems.KNIGHTSTEEL_INGOT.get());
        storage(out, com.crownfall.registry.MaterialBlocks.TWILIGHT_SILVER_INGOT_BLOCK.get(), com.crownfall.registry.MaterialItems.TWILIGHT_SILVER_INGOT.get());
        storage(out, com.crownfall.registry.MaterialBlocks.EMBERFORGED_INGOT_BLOCK.get(), ModItems.EMBERFORGED_INGOT.get());
        storage(out, com.crownfall.registry.MaterialBlocks.SUNFORGED_INGOT_BLOCK.get(), ModItems.SUNFORGED_INGOT.get());
        storage(out, com.crownfall.registry.MaterialBlocks.ABYSSAL_INGOT_BLOCK.get(), ModItems.ABYSSAL_INGOT.get());
        storage(out, com.crownfall.registry.MaterialBlocks.CROWNSTEEL_INGOT_BLOCK.get(), com.crownfall.registry.MaterialItems.CROWNSTEEL_INGOT.get());
        storage(out, com.crownfall.registry.MaterialBlocks.ETERNIUM_INGOT_BLOCK.get(), com.crownfall.registry.MaterialItems.ETERNIUM_INGOT.get());
        storage(out, com.crownfall.registry.MaterialBlocks.RAW_EMBER_ORE_BLOCK.get(), ModItems.RAW_EMBER_ORE.get());
        storage(out, com.crownfall.registry.MaterialBlocks.RAW_ABYSSAL_IRON_BLOCK.get(), com.crownfall.registry.MaterialItems.RAW_ABYSSAL_IRON.get());
        storage(out, com.crownfall.registry.SkyBlocks.SKYGLASS_BLOCK.get(), ModItems.SKYGLASS_SHARD.get());
        // Abyssal iron: ore or raw lumps smelt straight into the T6 bar (the echo-shard recipe stays as the ore-less route).
        net.minecraft.data.recipes.SimpleCookingRecipeBuilder.blasting(net.minecraft.world.item.crafting.Ingredient.of(com.crownfall.registry.MaterialItems.RAW_ABYSSAL_IRON.get()),
                RecipeCategory.MISC, ModItems.ABYSSAL_INGOT.get(), 1.0f, 200).unlockedBy("has_raw_abyssal_iron", has(com.crownfall.registry.MaterialItems.RAW_ABYSSAL_IRON.get()))
                .save(out, "abyssal_ingot_from_blasting_raw_abyssal_iron");
        net.minecraft.data.recipes.SimpleCookingRecipeBuilder.blasting(net.minecraft.world.item.crafting.Ingredient.of(com.crownfall.registry.MaterialBlocks.ABYSSAL_IRON_ORE.get()),
                RecipeCategory.MISC, ModItems.ABYSSAL_INGOT.get(), 1.0f, 200).unlockedBy("has_abyssal_iron_ore", has(com.crownfall.registry.MaterialBlocks.ABYSSAL_IRON_ORE.get()))
                .save(out, "abyssal_ingot_from_blasting_abyssal_iron_ore");
        // Portal frames: eight blocks of the realm's stone round a token of it.
        frame(out, com.crownfall.registry.PortalBlocks.VERDANT.frame.get(), com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_LOG.get(), com.crownfall.registry.VerdantBlocks.GLOWCAP_MOSS.get());
        frame(out, com.crownfall.registry.PortalBlocks.EMBERFORGE.frame.get(), EmberforgeBlocks.BASALT_BRICKS.get(), EmberforgeBlocks.BRONZE_BLOCK.get());
        frame(out, com.crownfall.registry.PortalBlocks.SUNKEN.frame.get(), com.crownfall.registry.SunkenBlocks.CORAL_STONE_BRICKS.get(), com.crownfall.registry.SunkenBlocks.SEA_GLASS.get());
        frame(out, com.crownfall.registry.PortalBlocks.NECROPOLIS.frame.get(), com.crownfall.registry.NecropolisBlocks.BONE_BRICK.get(), com.crownfall.registry.NecropolisBlocks.TOMB_SLATE.get());
        frame(out, com.crownfall.registry.PortalBlocks.SHATTERED_SKY.frame.get(), com.crownfall.registry.SkyBlocks.SKY_MARBLE_BRICKS.get(), com.crownfall.registry.SkyBlocks.GILDED_SKY_BRICKS.get());
        frame(out, com.crownfall.registry.PortalBlocks.THRONE_GATE.frame.get(), com.crownfall.registry.ThroneBlocks.THRONE_STONE_BRICKS.get(), com.crownfall.registry.ThroneBlocks.THRONE_GOLD_BLOCK.get());
    }

    private static void frame(Consumer<FinishedRecipe> out, ItemLike result, ItemLike ring, ItemLike centre) {
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, result, 2).pattern("RRR").pattern("RCR").pattern("RRR")
                .define('R', ring).define('C', centre).unlockedBy("has_ring", has(ring)).save(out);
    }

    private static void storage(Consumer<FinishedRecipe> out, ItemLike block, ItemLike item) {
        String name = net.minecraftforge.registries.ForgeRegistries.ITEMS.getKey(block.asItem()).getPath();
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, block).pattern("III").pattern("III").pattern("III").define('I', item)
                .unlockedBy("has_item", has(item)).save(out);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, item, 9).requires(block).unlockedBy("has_block", has(block)).save(out, name + "_to_items");
    }

    private void emberforge(Consumer<FinishedRecipe> out) {
        Item ingot = ModItems.EMBERFORGED_INGOT.get();
        net.minecraft.data.recipes.SimpleCookingRecipeBuilder.blasting(net.minecraft.world.item.crafting.Ingredient.of(ModItems.RAW_EMBER_ORE.get()),
                RecipeCategory.MISC, ingot, 1.0f, 200).unlockedBy("has_raw_ember_ore", has(ModItems.RAW_EMBER_ORE.get())).save(out, "emberforged_ingot_from_blasting_raw_ember_ore");
        net.minecraft.data.recipes.SimpleCookingRecipeBuilder.blasting(net.minecraft.world.item.crafting.Ingredient.of(EmberforgeBlocks.EMBER_ORE.get()),
                RecipeCategory.MISC, ingot, 1.0f, 200).unlockedBy("has_ember_ore", has(EmberforgeBlocks.EMBER_ORE.get())).save(out, "emberforged_ingot_from_blasting_ember_ore");
        emberforged(out, ModItems.EMBERFORGED_HELMET.get(), ModItems.WILDWOOD_HELMET.get(), 3);
        emberforged(out, ModItems.EMBERFORGED_CHESTPLATE.get(), ModItems.WILDWOOD_CHESTPLATE.get(), 5);
        emberforged(out, ModItems.EMBERFORGED_LEGGINGS.get(), ModItems.WILDWOOD_LEGGINGS.get(), 4);
        emberforged(out, ModItems.EMBERFORGED_BOOTS.get(), ModItems.WILDWOOD_BOOTS.get(), 2);
        emberforged(out, ModItems.EMBERFORGED_LONGSWORD.get(), ModItems.WILDWOOD_LONGSWORD.get(), 2);
        emberforged(out, ModItems.EMBERFORGED_WARHAMMER.get(), ModItems.WILDWOOD_WAR_AXE.get(), 3);
        emberforged(out, ModItems.EMBERFORGED_GREATAXE.get(), ModItems.WILDWOOD_GLAIVE.get(), 3);
        emberforged(out, ModItems.EMBERFORGED_MACE.get(), ModItems.KNIGHTSTEEL_MACE.get(), 2);
        emberforged(out, ModItems.EMBERFORGED_CROSSBOW.get(), ModItems.KNIGHTSTEEL_CROSSBOW.get(), 2);
        emberforged(out, ModItems.EMBERFORGED_SHIELD.get(), ModItems.KNIGHTSTEEL_SHIELD.get(), 3);

        Item bronze = EmberforgeBlocks.BRONZE_BLOCK.get().asItem();
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, bronze).pattern("CCC").pattern("CGC").pattern("CCC")
                .define('C', Items.COPPER_INGOT).define('G', Items.GOLD_INGOT).unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(out);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EmberforgeBlocks.TARNISHED_BRONZE_BLOCK.get()).requires(bronze).requires(Items.CLAY_BALL)
                .unlockedBy("has_bronze", has(bronze)).save(out);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EmberforgeBlocks.BRONZE_GRILLE.get(), 4).requires(bronze).requires(Items.IRON_BARS)
                .unlockedBy("has_bronze", has(bronze)).save(out);
        doorBuilder(EmberforgeBlocks.BRONZE_DOOR.get(), net.minecraft.world.item.crafting.Ingredient.of(bronze)).unlockedBy("has_bronze", has(bronze)).save(out);

        Item bricks = EmberforgeBlocks.BASALT_BRICKS.get().asItem();
        polished(out, RecipeCategory.BUILDING_BLOCKS, bricks, Items.POLISHED_BASALT);
        stairs(out, EmberforgeBlocks.BASALT_BRICK_STAIRS.get(), bricks);
        slab(out, RecipeCategory.BUILDING_BLOCKS, EmberforgeBlocks.BASALT_BRICK_SLAB.get(), bricks);
        wall(out, RecipeCategory.DECORATIONS, EmberforgeBlocks.BASALT_BRICK_WALL.get(), bricks);
        chiseled(out, RecipeCategory.BUILDING_BLOCKS, EmberforgeBlocks.CHISELED_BASALT.get(), EmberforgeBlocks.BASALT_BRICK_SLAB.get());
        polished(out, RecipeCategory.BUILDING_BLOCKS, EmberforgeBlocks.BASALT_TILES.get(), bricks);
        polished(out, RecipeCategory.BUILDING_BLOCKS, EmberforgeBlocks.POLISHED_BASALT_FLOOR.get(), EmberforgeBlocks.BASALT_TILES.get());
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, EmberforgeBlocks.BASALT_PILLAR.get(), 2).pattern("B").pattern("B")
                .define('B', bricks).unlockedBy("has_bricks", has(bricks)).save(out);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, EmberforgeBlocks.BRONZE_TRIM.get(), 2).requires(bricks).requires(bronze)
                .unlockedBy("has_bronze", has(bronze)).save(out);
        net.minecraft.data.recipes.SimpleCookingRecipeBuilder.smelting(net.minecraft.world.item.crafting.Ingredient.of(bricks), RecipeCategory.BUILDING_BLOCKS,
                EmberforgeBlocks.CRACKED_BASALT_BRICKS.get(), 0.1f, 200).unlockedBy("has_bricks", has(bricks)).save(out);

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.CLAN_RING.get()).pattern(" C ").pattern("C C").pattern(" E ")
                .define('C', Items.COPPER_INGOT).define('E', ModItems.RAW_EMBER_ORE.get()).unlockedBy("has_raw_ember_ore", has(ModItems.RAW_EMBER_ORE.get())).save(out);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.SMITHS_APRON_BELT.get()).pattern("LLL").pattern("LIL").pattern(" L ")
                .define('L', Items.LEATHER).define('I', ingot).unlockedBy("has_ingot", has(ingot)).save(out);
    }

    /**
     * T6: Abyssal ingots are iron, a Sunforged ingot and an echo shard from the Deep Dark (stand-in until the
     * Necropolis has its own ore). Abyssal gear re-forges the T5 (or T4) piece. Necropolis blocks have stand-in
     * recipes from vanilla deep materials until the Necropolis exists.
     */
    private void necropolis(Consumer<FinishedRecipe> out) {
        Item ingot = ModItems.ABYSSAL_INGOT.get();
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ingot).requires(Items.IRON_INGOT, 4).requires(ModItems.SUNFORGED_INGOT.get()).requires(Items.ECHO_SHARD)
                .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD)).save(out);
        upgrade(out, ModItems.ABYSSAL_HELMET.get(), ModItems.SUNFORGED_HELMET.get(), ingot, 3);
        upgrade(out, ModItems.ABYSSAL_CHESTPLATE.get(), ModItems.SUNFORGED_CHESTPLATE.get(), ingot, 5);
        upgrade(out, ModItems.ABYSSAL_LEGGINGS.get(), ModItems.SUNFORGED_LEGGINGS.get(), ingot, 4);
        upgrade(out, ModItems.ABYSSAL_BOOTS.get(), ModItems.SUNFORGED_BOOTS.get(), ingot, 2);
        upgrade(out, ModItems.ABYSSAL_GREATSWORD.get(), ModItems.SUNFORGED_LONGSWORD.get(), ingot, 3);
        upgrade(out, ModItems.ABYSSAL_POLEAXE.get(), ModItems.SUNFORGED_SPEAR.get(), ingot, 3);
        upgrade(out, ModItems.ABYSSAL_WARAXE.get(), ModItems.EMBERFORGED_GREATAXE.get(), ingot, 2);
        upgrade(out, ModItems.ABYSSAL_DAGGER.get(), ModItems.SUNFORGED_SABRE.get(), ingot, 1);
        upgrade(out, ModItems.ABYSSAL_CROSSBOW.get(), ModItems.EMBERFORGED_CROSSBOW.get(), ingot, 2);
        upgrade(out, ModItems.ABYSSAL_SHIELD.get(), ModItems.SUNFORGED_SHIELD.get(), ingot, 3);
        Item crypt = com.crownfall.registry.NecropolisBlocks.CRYPT_LIGHT.get().asItem();
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.ABYSSAL_SIGNET.get()).pattern(" C ").pattern("I I").pattern(" I ")
                .define('C', crypt).define('I', ingot).unlockedBy("has_abyssal_ingot", has(ingot)).save(out);

        var N = new Object() {
            Item bone = com.crownfall.registry.NecropolisBlocks.BONE_BRICK.get().asItem();
            Item slate = com.crownfall.registry.NecropolisBlocks.TOMB_SLATE.get().asItem();
            Item tiles = com.crownfall.registry.NecropolisBlocks.TOMB_SLATE_TILES.get().asItem();
        };
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, N.bone, 4).requires(Items.CALCITE, 2).requires(Items.SMOOTH_SANDSTONE, 2)
                .unlockedBy("has_calcite", has(Items.CALCITE)).save(out);
        stairs(out, com.crownfall.registry.NecropolisBlocks.BONE_BRICK_STAIRS.get(), N.bone);
        slab(out, RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.NecropolisBlocks.BONE_BRICK_SLAB.get(), N.bone);
        wall(out, RecipeCategory.DECORATIONS, com.crownfall.registry.NecropolisBlocks.BONE_BRICK_WALL.get(), N.bone);
        chiseled(out, RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.NecropolisBlocks.CHISELED_BONE_BRICK.get(),
                com.crownfall.registry.NecropolisBlocks.BONE_BRICK_SLAB.get());
        polished(out, RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.NecropolisBlocks.POLISHED_BONE_BRICK.get(), N.bone);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.NecropolisBlocks.BONE_BRICK_PILLAR.get(), 2).pattern("B").pattern("B")
                .define('B', N.bone).unlockedBy("has_bone_brick", has(N.bone)).save(out);
        net.minecraft.data.recipes.SimpleCookingRecipeBuilder.smelting(net.minecraft.world.item.crafting.Ingredient.of(N.bone), RecipeCategory.BUILDING_BLOCKS,
                com.crownfall.registry.NecropolisBlocks.CRACKED_BONE_BRICK.get(), 0.1f, 200).unlockedBy("has_bone_brick", has(N.bone)).save(out);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, N.slate, 4).requires(Items.COBBLED_DEEPSLATE, 3).requires(Items.LAPIS_LAZULI)
                .unlockedBy("has_cobbled_deepslate", has(Items.COBBLED_DEEPSLATE)).save(out);
        polished(out, RecipeCategory.BUILDING_BLOCKS, N.tiles, N.slate);
        stairs(out, com.crownfall.registry.NecropolisBlocks.TOMB_SLATE_TILE_STAIRS.get(), N.tiles);
        slab(out, RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.NecropolisBlocks.TOMB_SLATE_TILE_SLAB.get(), N.tiles);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.NecropolisBlocks.POLISHED_TOMB_SLATE.get(), 4).pattern("SS").pattern("SS")
                .define('S', N.tiles).unlockedBy("has_tomb_slate_tiles", has(N.tiles)).save(out);
        chiseled(out, RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.NecropolisBlocks.CHISELED_TOMB_SLATE.get(),
                com.crownfall.registry.NecropolisBlocks.TOMB_SLATE_TILE_SLAB.get());
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.NecropolisBlocks.GILDED_TOMB_SLATE.get())
                .requires(com.crownfall.registry.NecropolisBlocks.POLISHED_TOMB_SLATE.get()).requires(Items.GOLD_NUGGET, 2)
                .unlockedBy("has_tomb_slate", has(N.slate)).save(out);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, crypt, 2).pattern("SPS").pattern("PEP").pattern("SPS")
                .define('S', N.slate).define('P', Items.PRISMARINE_CRYSTALS).define('E', Items.ECHO_SHARD)
                .unlockedBy("has_echo_shard", has(Items.ECHO_SHARD)).save(out);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, com.crownfall.registry.NecropolisBlocks.CRYPT_LANTERN.get()).pattern("NNN").pattern("NCN").pattern("NNN")
                .define('N', Items.IRON_NUGGET).define('C', crypt).unlockedBy("has_crypt_light", has(crypt)).save(out);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, com.crownfall.registry.NecropolisBlocks.GRAVE_MOSS.get(), 3)
                .requires(Items.MOSS_CARPET, 3).requires(Items.GLOW_INK_SAC).unlockedBy("has_moss", has(Items.MOSS_CARPET)).save(out);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.CRYPT_LANTERN_CHARM.get())
                .requires(com.crownfall.registry.NecropolisBlocks.CRYPT_LANTERN.get()).requires(Items.CHAIN).requires(ingot)
                .unlockedBy("has_crypt_lantern", has(com.crownfall.registry.NecropolisBlocks.CRYPT_LANTERN.get())).save(out);
    }

    /**
     * T5: Sunforged ingots are gold, an Emberforged ingot and a skyglass shard; skyglass comes from sea-glass
     * until the sky realm's ore exists. Sunforged gear re-forges the T4 (or T2) piece. Sunken blocks have
     * stand-in recipes from vanilla sea materials until the Sunken Kingdom exists.
     */
    private void sunken(Consumer<FinishedRecipe> out) {
        Item ingot = ModItems.SUNFORGED_INGOT.get();
        Item sky = ModItems.SKYGLASS_SHARD.get();
        Item seaGlass = com.crownfall.registry.SunkenBlocks.SEA_GLASS.get().asItem();
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, sky, 2).requires(seaGlass).requires(Items.AMETHYST_SHARD).requires(Items.GLOWSTONE_DUST)
                .unlockedBy("has_sea_glass", has(seaGlass)).save(out);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ingot).requires(Items.GOLD_INGOT, 4).requires(ModItems.EMBERFORGED_INGOT.get()).requires(sky)
                .unlockedBy("has_skyglass", has(sky)).save(out);
        upgrade(out, ModItems.SUNFORGED_HELMET.get(), ModItems.EMBERFORGED_HELMET.get(), ingot, 3);
        upgrade(out, ModItems.SUNFORGED_CHESTPLATE.get(), ModItems.EMBERFORGED_CHESTPLATE.get(), ingot, 5);
        upgrade(out, ModItems.SUNFORGED_LEGGINGS.get(), ModItems.EMBERFORGED_LEGGINGS.get(), ingot, 4);
        upgrade(out, ModItems.SUNFORGED_BOOTS.get(), ModItems.EMBERFORGED_BOOTS.get(), ingot, 2);
        upgrade(out, ModItems.SUNFORGED_LONGSWORD.get(), ModItems.EMBERFORGED_LONGSWORD.get(), ingot, 2);
        upgrade(out, ModItems.SUNFORGED_SPEAR.get(), ModItems.KNIGHTSTEEL_SPEAR.get(), ingot, 3);
        upgrade(out, ModItems.SUNFORGED_MACE.get(), ModItems.EMBERFORGED_MACE.get(), ingot, 2);
        upgrade(out, ModItems.SUNFORGED_SABRE.get(), ModItems.KNIGHTSTEEL_ARMING_SWORD.get(), ingot, 3);
        upgrade(out, ModItems.SUNFORGED_BOW.get(), ModItems.WILDWOOD_LONGBOW.get(), ingot, 2);
        upgrade(out, ModItems.SUNFORGED_SHIELD.get(), ModItems.EMBERFORGED_SHIELD.get(), ingot, 3);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.DAWNSTONE_RING.get()).pattern(" S ").pattern("G G").pattern(" G ")
                .define('S', sky).define('G', ingot).unlockedBy("has_sunforged_ingot", has(ingot)).save(out);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, ModItems.ROPE_KNOT_BELT.get()).requires(Items.LEAD).requires(Items.STRING, 2).requires(seaGlass)
                .unlockedBy("has_sea_glass", has(seaGlass)).save(out);

        var S = new Object() {
            Item marble = com.crownfall.registry.SunkenBlocks.DROWNED_MARBLE.get().asItem();
            Item bricks = com.crownfall.registry.SunkenBlocks.DROWNED_MARBLE_BRICKS.get().asItem();
            Item coral = com.crownfall.registry.SunkenBlocks.CORAL_STONE_BRICKS.get().asItem();
        };
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, S.marble, 4).requires(Items.CALCITE, 4).requires(Items.PRISMARINE_SHARD)
                .unlockedBy("has_prismarine_shard", has(Items.PRISMARINE_SHARD)).save(out);
        polished(out, RecipeCategory.BUILDING_BLOCKS, S.bricks, S.marble);
        stairs(out, com.crownfall.registry.SunkenBlocks.DROWNED_MARBLE_BRICK_STAIRS.get(), S.bricks);
        slab(out, RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.SunkenBlocks.DROWNED_MARBLE_BRICK_SLAB.get(), S.bricks);
        wall(out, RecipeCategory.DECORATIONS, com.crownfall.registry.SunkenBlocks.DROWNED_MARBLE_BRICK_WALL.get(), S.bricks);
        chiseled(out, RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.SunkenBlocks.CHISELED_DROWNED_MARBLE.get(),
                com.crownfall.registry.SunkenBlocks.DROWNED_MARBLE_BRICK_SLAB.get());
        polished(out, RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.SunkenBlocks.DROWNED_MARBLE_TILES.get(), S.bricks);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.SunkenBlocks.DROWNED_MARBLE_PILLAR.get(), 2).pattern("B").pattern("B")
                .define('B', S.marble).unlockedBy("has_drowned_marble", has(S.marble)).save(out);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.SunkenBlocks.BARNACLED_DROWNED_MARBLE_BRICKS.get())
                .requires(S.bricks).requires(Items.BONE_MEAL).unlockedBy("has_bricks", has(S.bricks)).save(out);
        Item coralStone = com.crownfall.registry.SunkenBlocks.CORAL_STONE.get().asItem();
        polished(out, RecipeCategory.BUILDING_BLOCKS, S.coral, coralStone);
        ShapedRecipeBuilder.shaped(RecipeCategory.BUILDING_BLOCKS, coralStone, 4).pattern("CC").pattern("CC")
                .define('C', net.minecraft.world.item.crafting.Ingredient.of(Items.DEAD_BRAIN_CORAL_BLOCK, Items.DEAD_BUBBLE_CORAL_BLOCK,
                        Items.DEAD_FIRE_CORAL_BLOCK, Items.DEAD_HORN_CORAL_BLOCK, Items.DEAD_TUBE_CORAL_BLOCK))
                .unlockedBy("has_dead_coral", has(Items.DEAD_BRAIN_CORAL_BLOCK)).save(out);
        stairs(out, com.crownfall.registry.SunkenBlocks.CORAL_STONE_BRICK_STAIRS.get(), S.coral);
        slab(out, RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.SunkenBlocks.CORAL_STONE_BRICK_SLAB.get(), S.coral);
        polished(out, RecipeCategory.BUILDING_BLOCKS, com.crownfall.registry.SunkenBlocks.POLISHED_CORAL_STONE.get(), S.coral);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.BUILDING_BLOCKS, seaGlass, 4).requires(Items.GLASS, 4).requires(Items.PRISMARINE_CRYSTALS)
                .unlockedBy("has_prismarine_crystals", has(Items.PRISMARINE_CRYSTALS)).save(out);
        ShapedRecipeBuilder.shaped(RecipeCategory.DECORATIONS, com.crownfall.registry.SunkenBlocks.SEA_GLASS_PANE.get(), 16).pattern("GGG").pattern("GGG")
                .define('G', seaGlass).unlockedBy("has_sea_glass", has(seaGlass)).save(out);
        ShapelessRecipeBuilder.shapeless(RecipeCategory.DECORATIONS, com.crownfall.registry.SunkenBlocks.GLOWING_KELP.get()).requires(Items.KELP).requires(Items.GLOW_INK_SAC)
                .unlockedBy("has_glow_ink_sac", has(Items.GLOW_INK_SAC)).save(out);
    }

    /** A shapeless re-forge: the lower-tier piece plus N ingots. */
    private static void upgrade(Consumer<FinishedRecipe> out, ItemLike result, ItemLike from, ItemLike ingot, int ingots) {
        ShapelessRecipeBuilder b = ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, result).requires(from);
        for (int i = 0; i < ingots; i++) b.requires(ingot);
        b.unlockedBy("has_" + net.minecraftforge.registries.ForgeRegistries.ITEMS.getKey(ingot.asItem()).getPath(), has(ingot)).save(out);
    }

    private static void emberforged(Consumer<FinishedRecipe> out, ItemLike result, ItemLike from, int ingots) {
        ShapelessRecipeBuilder b = ShapelessRecipeBuilder.shapeless(RecipeCategory.COMBAT, result).requires(from);
        for (int i = 0; i < ingots; i++) b.requires(ModItems.EMBERFORGED_INGOT.get());
        b.unlockedBy("has_emberforged_ingot", has(ModItems.EMBERFORGED_INGOT.get())).save(out);
    }

    private static void stairs(Consumer<FinishedRecipe> out, ItemLike result, ItemLike from) {
        stairBuilder(result, net.minecraft.world.item.crafting.Ingredient.of(from)).unlockedBy("has_" + net.minecraftforge.registries.ForgeRegistries.ITEMS.getKey(from.asItem()).getPath(), has(from)).save(out);
    }
}
