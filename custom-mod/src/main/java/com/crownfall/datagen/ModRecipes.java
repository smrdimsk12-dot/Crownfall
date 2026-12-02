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
}
