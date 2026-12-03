package com.crownfall.world;

import com.crownfall.Crownfall;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElementType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** Registry objects of the structure system: pool element, chest processor, boss altar block + entity. */
public final class WorldgenRegistries {
    public static final DeferredRegister<StructurePoolElementType<?>> POOL_ELEMENTS =
            DeferredRegister.create(Registries.STRUCTURE_POOL_ELEMENT, Crownfall.MOD_ID);
    public static final DeferredRegister<StructureProcessorType<?>> PROCESSORS =
            DeferredRegister.create(Registries.STRUCTURE_PROCESSOR, Crownfall.MOD_ID);
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, Crownfall.MOD_ID);
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES =
            DeferredRegister.create(ForgeRegistries.BLOCK_ENTITY_TYPES, Crownfall.MOD_ID);

    public static final RegistryObject<StructurePoolElementType<MarkerPoolElement>> MARKER_ELEMENT =
            POOL_ELEMENTS.register("marker_pool_element", () -> () -> MarkerPoolElement.CODEC);
    public static final RegistryObject<StructureProcessorType<FillChestsProcessor>> FILL_CHESTS =
            PROCESSORS.register("fill_chests", () -> () -> FillChestsProcessor.CODEC);
    public static final RegistryObject<BossAltarBlock> BOSS_ALTAR = BLOCKS.register("boss_altar", BossAltarBlock::new);
    public static final RegistryObject<BlockEntityType<BossAltarBlockEntity>> BOSS_ALTAR_BE = BLOCK_ENTITIES.register("boss_altar",
            () -> BlockEntityType.Builder.of(BossAltarBlockEntity::new, BOSS_ALTAR.get()).build(null));

    private WorldgenRegistries() {}

    public static void register(IEventBus bus) {
        POOL_ELEMENTS.register(bus);
        PROCESSORS.register(bus);
        BLOCKS.register(bus);
        BLOCK_ENTITIES.register(bus);
    }
}
