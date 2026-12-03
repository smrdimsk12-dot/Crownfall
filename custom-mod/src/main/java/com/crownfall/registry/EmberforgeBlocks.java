package com.crownfall.registry;

import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

import static com.crownfall.registry.ModBlocks.block;

/** The Emberforge's building blocks (emberforge-blocks.md): dwarven basalt, bronze, ember ore and slag. */
public final class EmberforgeBlocks {
    private EmberforgeBlocks() {}

    /** Forces class loading from ModBlocks so these register with the rest. */
    static void init() {}

    // ---- Basalt ----
    public static final RegistryObject<Block> BASALT_BRICKS = block("basalt_bricks", () -> new Block(basalt()));
    public static final RegistryObject<StairBlock> BASALT_BRICK_STAIRS = block("basalt_brick_stairs",
            () -> new StairBlock(() -> BASALT_BRICKS.get().defaultBlockState(), basalt()));
    public static final RegistryObject<SlabBlock> BASALT_BRICK_SLAB = block("basalt_brick_slab", () -> new SlabBlock(basalt()));
    public static final RegistryObject<WallBlock> BASALT_BRICK_WALL = block("basalt_brick_wall", () -> new WallBlock(basalt()));
    public static final RegistryObject<Block> CRACKED_BASALT_BRICKS = block("cracked_basalt_bricks", () -> new Block(basalt()));
    public static final RegistryObject<Block> BASALT_TILES = block("basalt_tiles", () -> new Block(basalt()));
    public static final RegistryObject<Block> CHISELED_BASALT = block("chiseled_basalt", () -> new Block(basalt()));
    public static final RegistryObject<RotatedPillarBlock> BASALT_PILLAR = block("basalt_pillar", () -> new RotatedPillarBlock(basalt()));
    public static final RegistryObject<Block> POLISHED_BASALT_FLOOR = block("polished_basalt_floor", () -> new Block(basalt()));

    // ---- Dwarven bronze ----
    public static final RegistryObject<Block> BRONZE_BLOCK = block("bronze_block", () -> new Block(bronze()));
    public static final RegistryObject<Block> TARNISHED_BRONZE_BLOCK = block("tarnished_bronze_block", () -> new Block(bronze()));
    /** See-through bronze window (cutout render type). */
    public static final RegistryObject<Block> BRONZE_GRILLE = block("bronze_grille",
            () -> new Block(bronze().noOcclusion().isViewBlocking((s, l, p) -> false).isSuffocating((s, l, p) -> false)));
    public static final RegistryObject<Block> BRONZE_TRIM = block("bronze_trim", () -> new Block(bronze()));
    public static final RegistryObject<DoorBlock> BRONZE_DOOR = block("bronze_door",
            () -> new DoorBlock(bronze().noOcclusion().strength(5.0f), BlockSetType.IRON));

    // ---- Ore and slag ----
    /** T4 ore: a diamond pickaxe or better. Drops raw ember ore. */
    public static final RegistryObject<DropExperienceBlock> EMBER_ORE = block("ember_ore",
            () -> new DropExperienceBlock(Properties.copy(Blocks.BASALT).strength(4.5f, 6.0f).requiresCorrectToolForDrops()
                    .lightLevel(s -> 3).mapColor(MapColor.COLOR_ORANGE), UniformInt.of(3, 6)));
    public static final RegistryObject<Block> FORGE_SLAG = block("forge_slag",
            () -> new Block(Properties.copy(Blocks.BLACKSTONE).strength(1.5f, 6.0f).requiresCorrectToolForDrops().sound(SoundType.TUFF)));

    private static Properties basalt() {
        return Properties.copy(Blocks.POLISHED_BLACKSTONE_BRICKS).mapColor(MapColor.COLOR_BLACK);
    }

    private static Properties bronze() {
        return Properties.copy(Blocks.COPPER_BLOCK).mapColor(MapColor.COLOR_ORANGE).strength(4.0f, 6.0f).sound(SoundType.METAL);
    }

    /** Every Emberforge block that drops itself. */
    public static List<RegistryObject<? extends Block>> dropSelf() {
        return List.of(BASALT_BRICKS, BASALT_BRICK_STAIRS, BASALT_BRICK_WALL, CRACKED_BASALT_BRICKS, BASALT_TILES, CHISELED_BASALT,
                BASALT_PILLAR, POLISHED_BASALT_FLOOR, BRONZE_BLOCK, TARNISHED_BRONZE_BLOCK, BRONZE_GRILLE, BRONZE_TRIM, FORGE_SLAG);
    }

    /** Every Emberforge block a pickaxe mines. */
    public static List<RegistryObject<? extends Block>> pickaxe() {
        return List.of(BASALT_BRICKS, BASALT_BRICK_STAIRS, BASALT_BRICK_SLAB, BASALT_BRICK_WALL, CRACKED_BASALT_BRICKS, BASALT_TILES,
                CHISELED_BASALT, BASALT_PILLAR, POLISHED_BASALT_FLOOR, BRONZE_BLOCK, TARNISHED_BRONZE_BLOCK, BRONZE_GRILLE, BRONZE_TRIM,
                BRONZE_DOOR, EMBER_ORE, FORGE_SLAG);
    }
}
