package com.crownfall.registry;

import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

import static com.crownfall.registry.ModBlocks.block;

/** The Shattered Sky's blocks (shattered-sky-blocks.md): sky marble, gilded trim, storm glass, cloudstone, sky moss, skyglass. */
public final class SkyBlocks {
    private SkyBlocks() {}

    /** Forces class loading from ModBlocks so these register with the rest. */
    static void init() {}

    // ---- Sky marble ----
    public static final RegistryObject<Block> SKY_MARBLE = block("sky_marble", () -> new Block(marble()));
    public static final RegistryObject<Block> SKY_MARBLE_BRICKS = block("sky_marble_bricks", () -> new Block(marble()));
    public static final RegistryObject<Block> CRACKED_SKY_MARBLE_BRICKS = block("cracked_sky_marble_bricks", () -> new Block(marble()));
    public static final RegistryObject<Block> CHISELED_SKY_MARBLE = block("chiseled_sky_marble", () -> new Block(marble()));
    public static final RegistryObject<RotatedPillarBlock> SKY_MARBLE_PILLAR = block("sky_marble_pillar", () -> new RotatedPillarBlock(marble()));
    public static final RegistryObject<Block> SKY_MARBLE_TILES = block("sky_marble_tiles", () -> new Block(marble()));
    public static final RegistryObject<Block> GILDED_SKY_BRICKS = block("gilded_sky_bricks",
            () -> new Block(marble().mapColor(MapColor.GOLD)));

    // ---- Storm glass: not see-through (full block), gives off a little light; the pane is clear ----
    public static final RegistryObject<Block> STORM_GLASS = block("storm_glass",
            () -> new Block(Properties.copy(Blocks.GLASS).mapColor(MapColor.COLOR_LIGHT_BLUE).lightLevel(s -> 7)));
    public static final RegistryObject<IronBarsBlock> STORM_GLASS_PANE = block("storm_glass_pane",
            () -> new IronBarsBlock(Properties.copy(Blocks.GLASS_PANE).mapColor(MapColor.COLOR_LIGHT_BLUE).lightLevel(s -> 4)));

    // ---- Cloudstone: the islands' own rock ----
    public static final RegistryObject<Block> CLOUDSTONE = block("cloudstone", () -> new Block(cloud()));
    public static final RegistryObject<Block> CLOUDSTONE_BRICKS = block("cloudstone_bricks", () -> new Block(cloud()));
    /** The top of an island: moss on top, moss spilling over the sides. */
    public static final RegistryObject<Block> MOSSY_CLOUDSTONE = block("mossy_cloudstone",
            () -> new Block(cloud().mapColor(MapColor.COLOR_LIGHT_GREEN).sound(SoundType.MOSS)));

    // ---- Plants ----
    public static final RegistryObject<CarpetBlock> SKY_MOSS = block("sky_moss",
            () -> new CarpetBlock(Properties.copy(Blocks.MOSS_CARPET).mapColor(MapColor.COLOR_LIGHT_GREEN)));
    public static final RegistryObject<FlowerBlock> WINDFLOWER = block("windflower",
            () -> new FlowerBlock(() -> net.minecraft.world.effect.MobEffects.SLOW_FALLING, 6,
                    Properties.copy(Blocks.LILY_OF_THE_VALLEY).mapColor(MapColor.SNOW)));

    // ---- Skyglass (T5 crystal): ore and storage block ----
    public static final RegistryObject<DropExperienceBlock> SKYGLASS_ORE = block("skyglass_ore",
            () -> new DropExperienceBlock(cloud().strength(4.5f, 6.0f).lightLevel(s -> 5).mapColor(MapColor.COLOR_CYAN), UniformInt.of(3, 7)));
    public static final RegistryObject<Block> SKYGLASS_BLOCK = block("skyglass_block",
            () -> new Block(Properties.copy(Blocks.AMETHYST_BLOCK).mapColor(MapColor.COLOR_CYAN).strength(3.0f, 6.0f).requiresCorrectToolForDrops().lightLevel(s -> 6)));

    private static Properties marble() {
        return Properties.copy(Blocks.CALCITE).mapColor(MapColor.QUARTZ).strength(1.8f, 7.0f).requiresCorrectToolForDrops();
    }

    private static Properties cloud() {
        return Properties.copy(Blocks.TUFF).mapColor(MapColor.COLOR_LIGHT_GRAY).strength(1.2f, 4.0f).requiresCorrectToolForDrops();
    }

    /** Every Sky block that drops itself (glass, ore, plants are handled apart). */
    public static List<RegistryObject<? extends Block>> dropSelf() {
        return List.of(SKY_MARBLE, SKY_MARBLE_BRICKS, CRACKED_SKY_MARBLE_BRICKS, CHISELED_SKY_MARBLE, SKY_MARBLE_PILLAR, SKY_MARBLE_TILES,
                GILDED_SKY_BRICKS, CLOUDSTONE, CLOUDSTONE_BRICKS, MOSSY_CLOUDSTONE, SKY_MOSS, WINDFLOWER, SKYGLASS_BLOCK);
    }

    /** Every Sky block a pickaxe mines. */
    public static List<RegistryObject<? extends Block>> pickaxe() {
        return List.of(SKY_MARBLE, SKY_MARBLE_BRICKS, CRACKED_SKY_MARBLE_BRICKS, CHISELED_SKY_MARBLE, SKY_MARBLE_PILLAR, SKY_MARBLE_TILES,
                GILDED_SKY_BRICKS, CLOUDSTONE, CLOUDSTONE_BRICKS, MOSSY_CLOUDSTONE, SKYGLASS_ORE, SKYGLASS_BLOCK);
    }
}
