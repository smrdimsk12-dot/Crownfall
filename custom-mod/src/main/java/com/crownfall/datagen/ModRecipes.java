package com.crownfall.datagen;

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

        verdant(out);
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

    private static void stairs(Consumer<FinishedRecipe> out, ItemLike result, ItemLike from) {
        stairBuilder(result, net.minecraft.world.item.crafting.Ingredient.of(from)).unlockedBy("has_" + net.minecraftforge.registries.ForgeRegistries.ITEMS.getKey(from.asItem()).getPath(), has(from)).save(out);
    }
}
