package com.crownfall.registry;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.LanternBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

import static com.crownfall.registry.ModBlocks.block;

/** The Hollow Necropolis's blocks (necropolis-blocks.md): bone-brick, tomb slate, crypt-light and grave moss. */
public final class NecropolisBlocks {
    private NecropolisBlocks() {}

    /** Forces class loading from ModBlocks so these register with the rest. */
    static void init() {}

    // ---- Bone-brick (ivory stone, no bones in it) ----
    public static final RegistryObject<Block> BONE_BRICK = block("bone_brick", () -> new Block(bone()));
    public static final RegistryObject<StairBlock> BONE_BRICK_STAIRS = block("bone_brick_stairs",
            () -> new StairBlock(() -> BONE_BRICK.get().defaultBlockState(), bone()));
    public static final RegistryObject<SlabBlock> BONE_BRICK_SLAB = block("bone_brick_slab", () -> new SlabBlock(bone()));
    public static final RegistryObject<WallBlock> BONE_BRICK_WALL = block("bone_brick_wall", () -> new WallBlock(bone()));
    public static final RegistryObject<Block> CRACKED_BONE_BRICK = block("cracked_bone_brick", () -> new Block(bone()));
    public static final RegistryObject<Block> CHISELED_BONE_BRICK = block("chiseled_bone_brick", () -> new Block(bone()));
    public static final RegistryObject<RotatedPillarBlock> BONE_BRICK_PILLAR = block("bone_brick_pillar", () -> new RotatedPillarBlock(bone()));
    public static final RegistryObject<Block> POLISHED_BONE_BRICK = block("polished_bone_brick", () -> new Block(bone()));

    // ---- Tomb slate ----
    public static final RegistryObject<Block> TOMB_SLATE = block("tomb_slate", () -> new Block(slate()));
    public static final RegistryObject<Block> TOMB_SLATE_TILES = block("tomb_slate_tiles", () -> new Block(slate()));
    public static final RegistryObject<StairBlock> TOMB_SLATE_TILE_STAIRS = block("tomb_slate_tile_stairs",
            () -> new StairBlock(() -> TOMB_SLATE_TILES.get().defaultBlockState(), slate()));
    public static final RegistryObject<SlabBlock> TOMB_SLATE_TILE_SLAB = block("tomb_slate_tile_slab", () -> new SlabBlock(slate()));
    public static final RegistryObject<Block> POLISHED_TOMB_SLATE = block("polished_tomb_slate", () -> new Block(slate()));
    public static final RegistryObject<Block> CHISELED_TOMB_SLATE = block("chiseled_tomb_slate", () -> new Block(slate()));
    public static final RegistryObject<Block> GILDED_TOMB_SLATE = block("gilded_tomb_slate", () -> new Block(slate()));

    // ---- Crypt-light: the dead's light ----
    public static final RegistryObject<Block> CRYPT_LIGHT = block("crypt_light",
            () -> new Block(Properties.copy(Blocks.SEA_LANTERN).mapColor(MapColor.COLOR_CYAN).lightLevel(s -> 15)));
    public static final RegistryObject<LanternBlock> CRYPT_LANTERN = block("crypt_lantern_block",
            () -> new LanternBlock(Properties.copy(Blocks.SOUL_LANTERN).mapColor(MapColor.COLOR_CYAN).lightLevel(s -> 12)));

    // ---- Grave moss: the only living thing down here ----
    public static final RegistryObject<CarpetBlock> GRAVE_MOSS = block("grave_moss",
            () -> new CarpetBlock(Properties.copy(Blocks.MOSS_CARPET).mapColor(MapColor.COLOR_LIGHT_BLUE).lightLevel(s -> 2)));
    public static final RegistryObject<FlowerBlock> GRAVE_BLOOM = block("grave_bloom",
            () -> new FlowerBlock(() -> net.minecraft.world.effect.MobEffects.NIGHT_VISION, 5,
                    Properties.copy(Blocks.LILY_OF_THE_VALLEY).mapColor(MapColor.COLOR_CYAN).lightLevel(s -> 5)));

    private static Properties bone() {
        return Properties.copy(Blocks.STONE_BRICKS).mapColor(MapColor.TERRACOTTA_WHITE).strength(2.0f, 6.0f).requiresCorrectToolForDrops()
                .sound(SoundType.BONE_BLOCK);
    }

    private static Properties slate() {
        return Properties.copy(Blocks.DEEPSLATE_TILES).mapColor(MapColor.COLOR_GRAY).strength(3.0f, 6.0f).requiresCorrectToolForDrops();
    }

    /** Every Necropolis block that drops itself (slabs are handled apart). */
    public static List<RegistryObject<? extends Block>> dropSelf() {
        return List.of(BONE_BRICK, BONE_BRICK_STAIRS, BONE_BRICK_WALL, CRACKED_BONE_BRICK, CHISELED_BONE_BRICK, BONE_BRICK_PILLAR, POLISHED_BONE_BRICK,
                TOMB_SLATE, TOMB_SLATE_TILES, TOMB_SLATE_TILE_STAIRS, POLISHED_TOMB_SLATE, CHISELED_TOMB_SLATE, GILDED_TOMB_SLATE,
                CRYPT_LIGHT, CRYPT_LANTERN, GRAVE_MOSS, GRAVE_BLOOM);
    }

    /** Every Necropolis block a pickaxe mines. */
    public static List<RegistryObject<? extends Block>> pickaxe() {
        return List.of(BONE_BRICK, BONE_BRICK_STAIRS, BONE_BRICK_SLAB, BONE_BRICK_WALL, CRACKED_BONE_BRICK, CHISELED_BONE_BRICK, BONE_BRICK_PILLAR,
                POLISHED_BONE_BRICK, TOMB_SLATE, TOMB_SLATE_TILES, TOMB_SLATE_TILE_STAIRS, TOMB_SLATE_TILE_SLAB, POLISHED_TOMB_SLATE,
                CHISELED_TOMB_SLATE, GILDED_TOMB_SLATE, CRYPT_LIGHT, CRYPT_LANTERN);
    }
}
