package com.crownfall.registry;

import com.crownfall.Crownfall;
import com.crownfall.block.EffigyBlock;
import com.crownfall.block.PropBlock;
import com.crownfall.block.SunShrineBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.IronBarsBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.StainedGlassBlock;
import net.minecraft.world.item.DyeColor;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/** Blocks, each with its block item. Models: the designer's (props) or generated (cubes, panes). */
public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Crownfall.MOD_ID);
    private static final List<RegistryObject<? extends Block>> ALL = new ArrayList<>();

    // ---- Cathedral props (cathedral-props.md) ----
    public static final RegistryObject<SunShrineBlock> SUN_SHRINE = block("sun_shrine",
            () -> new SunShrineBlock(stone().strength(3.0f, 9.0f)));
    public static final RegistryObject<PropBlock> CANDELABRUM = block("candelabrum",
            () -> new PropBlock(metal().lightLevel(s -> 12).noOcclusion(), 3, 0, 3, 13, 24, 13));
    public static final RegistryObject<PropBlock> RELIQUARY = block("reliquary",
            () -> new PropBlock(metal().strength(2.0f), 2, 0, 4, 14, 11, 12));
    public static final RegistryObject<EffigyBlock> KNIGHT_EFFIGY = block("knight_effigy",
            () -> new EffigyBlock(stone().strength(3.0f, 9.0f)));
    public static final RegistryObject<PropBlock> GREAT_BELL_CRACKED = block("great_bell_cracked",
            () -> new PropBlock(metal().strength(5.0f).sound(SoundType.ANVIL), 1, 0, 2, 15, 16, 14));
    public static final RegistryObject<StainedGlassBlock> SUNGLASS = block("sunglass",
            () -> new StainedGlassBlock(DyeColor.YELLOW, BlockBehaviour.Properties.copy(Blocks.YELLOW_STAINED_GLASS)));
    public static final RegistryObject<IronBarsBlock> SUNGLASS_PANE = block("sunglass_pane",
            () -> new IronBarsBlock(BlockBehaviour.Properties.copy(Blocks.YELLOW_STAINED_GLASS_PANE)));

    private static BlockBehaviour.Properties stone() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.QUARTZ).requiresCorrectToolForDrops().sound(SoundType.STONE).noOcclusion();
    }

    private static BlockBehaviour.Properties metal() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.METAL).requiresCorrectToolForDrops().strength(3.0f).sound(SoundType.METAL).noOcclusion();
    }

    static <T extends Block> RegistryObject<T> block(String name, Supplier<T> factory) {
        RegistryObject<T> block = BLOCKS.register(name, factory);
        ModItems.ITEMS.register(name, () -> new BlockItem(block.get(), new Item.Properties()));
        ALL.add(block);
        return block;
    }

    /** A block with no item of its own (vine middles, potted plants). It still gets a loot table. */
    static <T extends Block> RegistryObject<T> blockNoItem(String name, Supplier<T> factory) {
        RegistryObject<T> block = BLOCKS.register(name, factory);
        ALL.add(block);
        return block;
    }

    public static List<RegistryObject<? extends Block>> all() {
        return ALL;
    }

    static {
        VerdantBlocks.init();
        EmberforgeBlocks.init();
        SunkenBlocks.init();
        NecropolisBlocks.init();
        SkyBlocks.init();
        ThroneBlocks.init();
        MaterialBlocks.init();
        PortalBlocks.init();
        MaterialItems.init();
        EndgameItems.init();
    }

    private ModBlocks() {}
}
