package com.crownfall.world;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorType;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate.StructureBlockInfo;

import javax.annotation.Nullable;

/** Gives every empty chest of a piece a loot table (Lootr turns loot-table chests into per-player chests). */
public final class FillChestsProcessor extends StructureProcessor {
    public static final Codec<FillChestsProcessor> CODEC = RecordCodecBuilder.create(i -> i.group(
            ResourceLocation.CODEC.fieldOf("loot_table").forGetter(p -> p.lootTable)).apply(i, FillChestsProcessor::new));

    private final ResourceLocation lootTable;

    public FillChestsProcessor(ResourceLocation lootTable) { this.lootTable = lootTable; }

    @Nullable
    @Override
    public StructureBlockInfo processBlock(LevelReader level, BlockPos offset, BlockPos pos, StructureBlockInfo raw,
                                           StructureBlockInfo info, StructurePlaceSettings settings) {
        if (!info.state().is(Blocks.CHEST)) return info;
        CompoundTag tag = info.nbt() == null ? new CompoundTag() : info.nbt().copy();
        if (tag.contains("LootTable") || !tag.getList("Items", Tag.TAG_COMPOUND).isEmpty()) return info;
        tag.putString("LootTable", lootTable.toString());
        tag.putLong("LootTableSeed", settings.getRandom(info.pos()).nextLong());
        return new StructureBlockInfo(info.pos(), info.state(), tag);
    }

    @Override
    protected StructureProcessorType<?> getType() { return WorldgenRegistries.FILL_CHESTS.get(); }
}
