package com.crownfall.registry;

import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

import static com.crownfall.registry.ModBlocks.block;

/** Ores and storage blocks of the tier materials (tier-materials.md). Skyglass ore and block live in {@link SkyBlocks}, ember ore in {@link EmberforgeBlocks}. */
public final class MaterialBlocks {
    private MaterialBlocks() {}

    /** Forces class loading from ModBlocks so these register with the rest. */
    static void init() {}

    // ---- Ores (T5 sea-glass in the Sunken Kingdom, T6 abyssal iron in the Necropolis) ----
    public static final RegistryObject<DropExperienceBlock> SEA_GLASS_ORE = block("sea_glass_ore",
            () -> new DropExperienceBlock(Properties.copy(Blocks.CALCITE).strength(4.0f, 6.0f).requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_LIGHT_BLUE).lightLevel(s -> 3), UniformInt.of(2, 5)));
    public static final RegistryObject<DropExperienceBlock> ABYSSAL_IRON_ORE = block("abyssal_iron_ore",
            () -> new DropExperienceBlock(Properties.copy(Blocks.DEEPSLATE_IRON_ORE).strength(5.0f, 6.0f).requiresCorrectToolForDrops()
                    .mapColor(MapColor.COLOR_GRAY).lightLevel(s -> 3), UniformInt.of(3, 7)));

    // ---- Raw ore blocks ----
    public static final RegistryObject<Block> RAW_EMBER_ORE_BLOCK = block("raw_ember_ore_block",
            () -> new Block(Properties.copy(Blocks.RAW_IRON_BLOCK).mapColor(MapColor.COLOR_ORANGE).strength(5.0f, 6.0f).requiresCorrectToolForDrops()));
    public static final RegistryObject<Block> RAW_ABYSSAL_IRON_BLOCK = block("raw_abyssal_iron_block",
            () -> new Block(Properties.copy(Blocks.RAW_IRON_BLOCK).mapColor(MapColor.COLOR_GRAY).strength(5.0f, 6.0f).requiresCorrectToolForDrops()));

    // ---- Storage blocks of the eight bars (texture names carry the "_ingot" like the spec's files) ----
    public static final RegistryObject<Block> SQUIRES_STEEL_INGOT_BLOCK = ingotBlock("squires_steel_ingot_block", MapColor.METAL, 5.0f);
    public static final RegistryObject<Block> KNIGHTSTEEL_INGOT_BLOCK = ingotBlock("knightsteel_ingot_block", MapColor.METAL, 5.0f);
    public static final RegistryObject<Block> TWILIGHT_SILVER_INGOT_BLOCK = ingotBlock("twilight_silver_ingot_block", MapColor.SNOW, 5.0f);
    public static final RegistryObject<Block> EMBERFORGED_INGOT_BLOCK = ingotBlock("emberforged_ingot_block", MapColor.COLOR_ORANGE, 6.0f);
    public static final RegistryObject<Block> SUNFORGED_INGOT_BLOCK = ingotBlock("sunforged_ingot_block", MapColor.GOLD, 6.0f);
    public static final RegistryObject<Block> ABYSSAL_INGOT_BLOCK = ingotBlock("abyssal_ingot_block", MapColor.COLOR_CYAN, 7.0f);
    public static final RegistryObject<Block> CROWNSTEEL_INGOT_BLOCK = ingotBlock("crownsteel_ingot_block", MapColor.COLOR_PURPLE, 8.0f);
    public static final RegistryObject<Block> ETERNIUM_INGOT_BLOCK = ingotBlock("eternium_ingot_block", MapColor.SNOW, 9.0f);

    private static RegistryObject<Block> ingotBlock(String name, MapColor color, float hardness) {
        return block(name, () -> new Block(Properties.copy(Blocks.IRON_BLOCK).mapColor(color).strength(hardness, 12.0f).requiresCorrectToolForDrops()
                .sound(SoundType.METAL)));
    }

    /** All blocks here that drop themselves. */
    public static List<RegistryObject<? extends Block>> dropSelf() {
        return List.of(RAW_EMBER_ORE_BLOCK, RAW_ABYSSAL_IRON_BLOCK, SQUIRES_STEEL_INGOT_BLOCK, KNIGHTSTEEL_INGOT_BLOCK, TWILIGHT_SILVER_INGOT_BLOCK,
                EMBERFORGED_INGOT_BLOCK, SUNFORGED_INGOT_BLOCK, ABYSSAL_INGOT_BLOCK, CROWNSTEEL_INGOT_BLOCK, ETERNIUM_INGOT_BLOCK);
    }

    /** All blocks here a pickaxe mines. */
    public static List<RegistryObject<? extends Block>> pickaxe() {
        return List.of(SEA_GLASS_ORE, ABYSSAL_IRON_ORE, RAW_EMBER_ORE_BLOCK, RAW_ABYSSAL_IRON_BLOCK, SQUIRES_STEEL_INGOT_BLOCK, KNIGHTSTEEL_INGOT_BLOCK,
                TWILIGHT_SILVER_INGOT_BLOCK, EMBERFORGED_INGOT_BLOCK, SUNFORGED_INGOT_BLOCK, ABYSSAL_INGOT_BLOCK, CROWNSTEEL_INGOT_BLOCK, ETERNIUM_INGOT_BLOCK);
    }
}
