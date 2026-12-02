package com.crownfall.datagen;

import com.crownfall.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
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

        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.COPPER_BAND.get())
                .pattern(" C ").pattern("C C").pattern(" C ").define('C', Items.COPPER_INGOT)
                .unlockedBy("has_copper", has(Items.COPPER_INGOT)).save(out);
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, ModItems.SQUIRES_BELT.get())
                .pattern("LLL").pattern("LI ").define('L', Items.LEATHER).define('I', Items.IRON_INGOT)
                .unlockedBy("has_leather", has(Items.LEATHER)).save(out);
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
