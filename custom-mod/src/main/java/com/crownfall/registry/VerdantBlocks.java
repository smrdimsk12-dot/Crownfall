package com.crownfall.registry;

import com.crownfall.block.verdant.AncientwoodTreeGrower;
import com.crownfall.block.verdant.GlowcapMushroomBlock;
import com.crownfall.block.verdant.StrippableLogBlock;
import com.crownfall.block.verdant.WillowVinesBlock;
import com.crownfall.block.verdant.WillowVinesPlantBlock;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CarpetBlock;
import net.minecraft.world.level.block.DoorBlock;
import net.minecraft.world.level.block.DoublePlantBlock;
import net.minecraft.world.level.block.FenceBlock;
import net.minecraft.world.level.block.FenceGateBlock;
import net.minecraft.world.level.block.FlowerBlock;
import net.minecraft.world.level.block.FlowerPotBlock;
import net.minecraft.world.level.block.HugeMushroomBlock;
import net.minecraft.world.level.block.LeavesBlock;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SaplingBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.TrapDoorBlock;
import net.minecraft.world.level.block.WallBlock;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraft.world.level.block.state.properties.BlockSetType;
import net.minecraft.world.level.block.state.properties.WoodType;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

import static com.crownfall.registry.ModBlocks.block;
import static com.crownfall.registry.ModBlocks.blockNoItem;

/** The Verdant Reach's building blocks and plants (verdant-blocks.md, verdant-flora.md). */
public final class VerdantBlocks {
    private VerdantBlocks() {}

    /** Forces class loading from ModBlocks so these register with the rest. */
    static void init() {}

    // ---- Ancientwood ----
    public static final RegistryObject<RotatedPillarBlock> STRIPPED_ANCIENTWOOD_LOG = block("stripped_ancientwood_log",
            () -> new RotatedPillarBlock(Properties.copy(Blocks.STRIPPED_DARK_OAK_LOG).mapColor(MapColor.WOOD)));
    public static final RegistryObject<RotatedPillarBlock> STRIPPED_ANCIENTWOOD_WOOD = block("stripped_ancientwood_wood",
            () -> new RotatedPillarBlock(Properties.copy(Blocks.STRIPPED_DARK_OAK_WOOD).mapColor(MapColor.WOOD)));
    public static final RegistryObject<StrippableLogBlock> ANCIENTWOOD_LOG = block("ancientwood_log",
            () -> new StrippableLogBlock(Properties.copy(Blocks.DARK_OAK_LOG), STRIPPED_ANCIENTWOOD_LOG));
    public static final RegistryObject<StrippableLogBlock> ANCIENTWOOD_WOOD = block("ancientwood_wood",
            () -> new StrippableLogBlock(Properties.copy(Blocks.DARK_OAK_WOOD), STRIPPED_ANCIENTWOOD_WOOD));
    public static final RegistryObject<Block> ANCIENTWOOD_PLANKS = block("ancientwood_planks",
            () -> new Block(Properties.copy(Blocks.DARK_OAK_PLANKS).mapColor(MapColor.WOOD)));
    public static final RegistryObject<StairBlock> ANCIENTWOOD_STAIRS = block("ancientwood_stairs",
            () -> new StairBlock(() -> ANCIENTWOOD_PLANKS.get().defaultBlockState(), Properties.copy(Blocks.DARK_OAK_STAIRS)));
    public static final RegistryObject<SlabBlock> ANCIENTWOOD_SLAB = block("ancientwood_slab",
            () -> new SlabBlock(Properties.copy(Blocks.DARK_OAK_SLAB)));
    public static final RegistryObject<FenceBlock> ANCIENTWOOD_FENCE = block("ancientwood_fence",
            () -> new FenceBlock(Properties.copy(Blocks.DARK_OAK_FENCE)));
    public static final RegistryObject<FenceGateBlock> ANCIENTWOOD_FENCE_GATE = block("ancientwood_fence_gate",
            () -> new FenceGateBlock(Properties.copy(Blocks.DARK_OAK_FENCE_GATE), WoodType.DARK_OAK));
    public static final RegistryObject<DoorBlock> ANCIENTWOOD_DOOR = block("ancientwood_door",
            () -> new DoorBlock(Properties.copy(Blocks.DARK_OAK_DOOR), BlockSetType.DARK_OAK));
    public static final RegistryObject<TrapDoorBlock> ANCIENTWOOD_TRAPDOOR = block("ancientwood_trapdoor",
            () -> new TrapDoorBlock(Properties.copy(Blocks.DARK_OAK_TRAPDOOR), BlockSetType.DARK_OAK));
    public static final RegistryObject<LeavesBlock> ANCIENTWOOD_LEAVES = block("ancientwood_leaves",
            () -> new LeavesBlock(Properties.copy(Blocks.DARK_OAK_LEAVES)));
    public static final RegistryObject<SaplingBlock> ANCIENTWOOD_SAPLING = block("ancientwood_sapling",
            () -> new SaplingBlock(new AncientwoodTreeGrower(), Properties.copy(Blocks.DARK_OAK_SAPLING)));
    public static final RegistryObject<FlowerPotBlock> POTTED_ANCIENTWOOD_SAPLING = blockNoItem("potted_ancientwood_sapling",
            () -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, ANCIENTWOOD_SAPLING, Properties.copy(Blocks.POTTED_DARK_OAK_SAPLING)));

    // ---- Elven marble ----
    public static final RegistryObject<Block> ELVEN_MARBLE = block("elven_marble", () -> new Block(marble()));
    public static final RegistryObject<Block> POLISHED_ELVEN_MARBLE = block("polished_elven_marble", () -> new Block(marble()));
    public static final RegistryObject<StairBlock> POLISHED_ELVEN_MARBLE_STAIRS = block("polished_elven_marble_stairs",
            () -> new StairBlock(() -> POLISHED_ELVEN_MARBLE.get().defaultBlockState(), marble()));
    public static final RegistryObject<SlabBlock> POLISHED_ELVEN_MARBLE_SLAB = block("polished_elven_marble_slab", () -> new SlabBlock(marble()));
    public static final RegistryObject<Block> ELVEN_MARBLE_BRICKS = block("elven_marble_bricks", () -> new Block(marble()));
    public static final RegistryObject<StairBlock> ELVEN_MARBLE_BRICK_STAIRS = block("elven_marble_brick_stairs",
            () -> new StairBlock(() -> ELVEN_MARBLE_BRICKS.get().defaultBlockState(), marble()));
    public static final RegistryObject<SlabBlock> ELVEN_MARBLE_BRICK_SLAB = block("elven_marble_brick_slab", () -> new SlabBlock(marble()));
    public static final RegistryObject<WallBlock> ELVEN_MARBLE_BRICK_WALL = block("elven_marble_brick_wall", () -> new WallBlock(marble()));
    public static final RegistryObject<Block> CRACKED_ELVEN_MARBLE_BRICKS = block("cracked_elven_marble_bricks", () -> new Block(marble()));
    public static final RegistryObject<Block> MOSSY_ELVEN_MARBLE_BRICKS = block("mossy_elven_marble_bricks", () -> new Block(marble()));
    public static final RegistryObject<Block> CHISELED_ELVEN_MARBLE = block("chiseled_elven_marble", () -> new Block(marble()));
    public static final RegistryObject<RotatedPillarBlock> ELVEN_MARBLE_PILLAR = block("elven_marble_pillar", () -> new RotatedPillarBlock(marble()));

    // ---- Glowcap ----
    public static final RegistryObject<Block> GLOWCAP_MOSS = block("glowcap_moss",
            () -> new Block(Properties.copy(Blocks.MOSS_BLOCK).mapColor(MapColor.COLOR_CYAN).lightLevel(s -> 5)));
    public static final RegistryObject<CarpetBlock> GLOWCAP_MOSS_CARPET = block("glowcap_moss_carpet",
            () -> new CarpetBlock(Properties.copy(Blocks.MOSS_CARPET).mapColor(MapColor.COLOR_CYAN).lightLevel(s -> 4)));
    public static final RegistryObject<GlowcapMushroomBlock> GLOWCAP_MUSHROOM = block("glowcap_mushroom",
            () -> new GlowcapMushroomBlock(Properties.copy(Blocks.BROWN_MUSHROOM).mapColor(MapColor.COLOR_CYAN).lightLevel(s -> 8)
                    .offsetType(net.minecraft.world.level.block.state.BlockBehaviour.OffsetType.XZ)));
    public static final RegistryObject<FlowerPotBlock> POTTED_GLOWCAP_MUSHROOM = blockNoItem("potted_glowcap_mushroom",
            () -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, GLOWCAP_MUSHROOM, Properties.copy(Blocks.POTTED_BROWN_MUSHROOM).lightLevel(s -> 8)));
    public static final RegistryObject<HugeMushroomBlock> GLOWCAP_CAP_BLOCK = block("glowcap_cap_block",
            () -> new HugeMushroomBlock(Properties.copy(Blocks.RED_MUSHROOM_BLOCK).mapColor(MapColor.COLOR_CYAN).lightLevel(s -> 10)));
    public static final RegistryObject<HugeMushroomBlock> GLOWCAP_STEM = block("glowcap_stem",
            () -> new HugeMushroomBlock(Properties.copy(Blocks.MUSHROOM_STEM)));

    // ---- Flowers and plants ----
    public static final RegistryObject<FlowerBlock> STARBLOOM = block("starbloom",
            () -> new FlowerBlock(() -> MobEffects.NIGHT_VISION, 5, Properties.copy(Blocks.ALLIUM).lightLevel(s -> 4)));
    public static final RegistryObject<FlowerPotBlock> POTTED_STARBLOOM = blockNoItem("potted_starbloom",
            () -> new FlowerPotBlock(() -> (FlowerPotBlock) Blocks.FLOWER_POT, STARBLOOM, Properties.copy(Blocks.POTTED_ALLIUM).lightLevel(s -> 4)));
    public static final RegistryObject<WillowVinesBlock> WILLOW_VINES = block("willow_vines",
            () -> new WillowVinesBlock(Properties.copy(Blocks.WEEPING_VINES).mapColor(MapColor.PLANT).sound(SoundType.CAVE_VINES)));
    public static final RegistryObject<WillowVinesPlantBlock> WILLOW_VINES_PLANT = blockNoItem("willow_vines_plant",
            () -> new WillowVinesPlantBlock(Properties.copy(Blocks.WEEPING_VINES_PLANT).mapColor(MapColor.PLANT).sound(SoundType.CAVE_VINES)));
    public static final RegistryObject<DoublePlantBlock> SILVERFERN = block("silverfern",
            () -> new DoublePlantBlock(Properties.copy(Blocks.LARGE_FERN)));

    private static Properties marble() {
        return Properties.of().mapColor(MapColor.TERRACOTTA_WHITE).requiresCorrectToolForDrops().strength(1.5f, 6.0f).sound(SoundType.CALCITE);
    }

    /** Blocks drawn as cut-out plants (crosses, leaves, doors). */
    public static List<RegistryObject<? extends Block>> plants() {
        return List.of(ANCIENTWOOD_SAPLING, POTTED_ANCIENTWOOD_SAPLING, GLOWCAP_MUSHROOM, POTTED_GLOWCAP_MUSHROOM, STARBLOOM, POTTED_STARBLOOM,
                WILLOW_VINES, WILLOW_VINES_PLANT, SILVERFERN);
    }

    /** Called from common setup: lets players pot the sapling, flower and mushroom. */
    public static void registerPots() {
        FlowerPotBlock pot = (FlowerPotBlock) Blocks.FLOWER_POT;
        pot.addPlant(ANCIENTWOOD_SAPLING.getId(), POTTED_ANCIENTWOOD_SAPLING);
        pot.addPlant(GLOWCAP_MUSHROOM.getId(), POTTED_GLOWCAP_MUSHROOM);
        pot.addPlant(STARBLOOM.getId(), POTTED_STARBLOOM);
    }
}
