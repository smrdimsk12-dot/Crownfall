package com.crownfall.datagen;

import com.crownfall.block.EffigyBlock;
import com.crownfall.registry.ModBlocks;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraftforge.registries.RegistryObject;

import java.util.Set;

public class ModBlockLoot extends BlockLootSubProvider {
    public ModBlockLoot() {
        super(Set.of(), FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    protected void generate() {
        dropSelf(ModBlocks.SUN_SHRINE.get());
        dropSelf(ModBlocks.CANDELABRUM.get());
        dropSelf(ModBlocks.RELIQUARY.get());
        dropSelf(ModBlocks.GREAT_BELL_CRACKED.get());
        add(ModBlocks.KNIGHT_EFFIGY.get(), b -> createSinglePropConditionTable(b, EffigyBlock.PART, BedPart.HEAD));
        dropWhenSilkTouch(ModBlocks.SUNGLASS.get());
        dropWhenSilkTouch(ModBlocks.SUNGLASS_PANE.get());
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.all().stream().map(r -> (Block) r.get()).toList();
    }
}
