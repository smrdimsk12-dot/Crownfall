package com.crownfall.registry;

import com.crownfall.block.sunken.GlowingKelpBlock;
import com.crownfall.block.sunken.GlowingKelpPlantBlock;
import com.crownfall.block.sunken.SeaAnemoneBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.GlowLichenBlock;
import net.minecraft.world.level.block.IronBarsBlock;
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
import static com.crownfall.registry.ModBlocks.blockNoItem;

/** The Sunken Kingdom's blocks and plants (sunken-blocks.md): drowned marble, coral stone, sea-glass, kelp, anemones, barnacles. */
public final class SunkenBlocks {
    private SunkenBlocks() {}

    /** Forces class loading from ModBlocks so these register with the rest. */
    static void init() {}

    // ---- Drowned marble ----
    public static final RegistryObject<Block> DROWNED_MARBLE = block("drowned_marble", () -> new Block(marble()));
    public static final RegistryObject<Block> DROWNED_MARBLE_BRICKS = block("drowned_marble_bricks", () -> new Block(marble()));
    public static final RegistryObject<StairBlock> DROWNED_MARBLE_BRICK_STAIRS = block("drowned_marble_brick_stairs",
            () -> new StairBlock(() -> DROWNED_MARBLE_BRICKS.get().defaultBlockState(), marble()));
    public static final RegistryObject<SlabBlock> DROWNED_MARBLE_BRICK_SLAB = block("drowned_marble_brick_slab", () -> new SlabBlock(marble()));
    public static final RegistryObject<WallBlock> DROWNED_MARBLE_BRICK_WALL = block("drowned_marble_brick_wall", () -> new WallBlock(marble()));
    public static final RegistryObject<Block> BARNACLED_DROWNED_MARBLE_BRICKS = block("barnacled_drowned_marble_bricks", () -> new Block(marble()));
    public static final RegistryObject<Block> CHISELED_DROWNED_MARBLE = block("chiseled_drowned_marble", () -> new Block(marble()));
    public static final RegistryObject<RotatedPillarBlock> DROWNED_MARBLE_PILLAR = block("drowned_marble_pillar", () -> new RotatedPillarBlock(marble()));
    public static final RegistryObject<Block> DROWNED_MARBLE_TILES = block("drowned_marble_tiles", () -> new Block(marble()));

    // ---- Coral stone ----
    public static final RegistryObject<Block> CORAL_STONE = block("coral_stone", () -> new Block(coral()));
    public static final RegistryObject<Block> CORAL_STONE_BRICKS = block("coral_stone_bricks", () -> new Block(coral()));
    public static final RegistryObject<StairBlock> CORAL_STONE_BRICK_STAIRS = block("coral_stone_brick_stairs",
            () -> new StairBlock(() -> CORAL_STONE_BRICKS.get().defaultBlockState(), coral()));
    public static final RegistryObject<SlabBlock> CORAL_STONE_BRICK_SLAB = block("coral_stone_brick_slab", () -> new SlabBlock(coral()));
    public static final RegistryObject<Block> POLISHED_CORAL_STONE = block("polished_coral_stone", () -> new Block(coral()));

    // ---- Sea-glass ----
    /** Frosted, not see-through, and it gives off a little light. */
    public static final RegistryObject<Block> SEA_GLASS = block("sea_glass",
            () -> new Block(Properties.copy(Blocks.GLASS).mapColor(MapColor.COLOR_CYAN).lightLevel(s -> 6)));
    public static final RegistryObject<IronBarsBlock> SEA_GLASS_PANE = block("sea_glass_pane",
            () -> new IronBarsBlock(Properties.copy(Blocks.GLASS_PANE).mapColor(MapColor.COLOR_CYAN)));

    // ---- Plants and crust ----
    public static final RegistryObject<GlowingKelpBlock> GLOWING_KELP = block("glowing_kelp",
            () -> new GlowingKelpBlock(Properties.copy(Blocks.KELP).mapColor(MapColor.COLOR_CYAN).lightLevel(s -> 8)));
    public static final RegistryObject<GlowingKelpPlantBlock> GLOWING_KELP_PLANT = blockNoItem("glowing_kelp_plant",
            () -> new GlowingKelpPlantBlock(Properties.copy(Blocks.KELP_PLANT).mapColor(MapColor.COLOR_CYAN).lightLevel(s -> 8)));
    public static final RegistryObject<SeaAnemoneBlock> SEA_ANEMONE = block("sea_anemone",
            () -> new SeaAnemoneBlock(Properties.copy(Blocks.TUBE_CORAL).mapColor(MapColor.COLOR_PINK).noCollission().instabreak()));
    public static final RegistryObject<GlowLichenBlock> BARNACLE_CRUST = block("barnacle_crust",
            () -> new GlowLichenBlock(Properties.copy(Blocks.GLOW_LICHEN).lightLevel(s -> 0).mapColor(MapColor.TERRACOTTA_WHITE).sound(SoundType.CORAL_BLOCK)));

    private static Properties marble() {
        return Properties.copy(Blocks.CALCITE).mapColor(MapColor.COLOR_LIGHT_BLUE).strength(1.5f, 6.0f).requiresCorrectToolForDrops();
    }

    private static Properties coral() {
        return Properties.copy(Blocks.DEAD_BRAIN_CORAL_BLOCK).mapColor(MapColor.COLOR_ORANGE).strength(1.5f, 6.0f).requiresCorrectToolForDrops()
                .sound(SoundType.CORAL_BLOCK);
    }

    /** Every Sunken block that drops itself. */
    public static List<RegistryObject<? extends Block>> dropSelf() {
        return List.of(DROWNED_MARBLE, DROWNED_MARBLE_BRICKS, DROWNED_MARBLE_BRICK_STAIRS, DROWNED_MARBLE_BRICK_WALL,
                BARNACLED_DROWNED_MARBLE_BRICKS, CHISELED_DROWNED_MARBLE, DROWNED_MARBLE_PILLAR, DROWNED_MARBLE_TILES,
                CORAL_STONE, CORAL_STONE_BRICKS, CORAL_STONE_BRICK_STAIRS, POLISHED_CORAL_STONE, SEA_ANEMONE);
    }

    /** Every Sunken block a pickaxe mines. */
    public static List<RegistryObject<? extends Block>> pickaxe() {
        return List.of(DROWNED_MARBLE, DROWNED_MARBLE_BRICKS, DROWNED_MARBLE_BRICK_STAIRS, DROWNED_MARBLE_BRICK_SLAB, DROWNED_MARBLE_BRICK_WALL,
                BARNACLED_DROWNED_MARBLE_BRICKS, CHISELED_DROWNED_MARBLE, DROWNED_MARBLE_PILLAR, DROWNED_MARBLE_TILES,
                CORAL_STONE, CORAL_STONE_BRICKS, CORAL_STONE_BRICK_STAIRS, CORAL_STONE_BRICK_SLAB, POLISHED_CORAL_STONE);
    }
}
