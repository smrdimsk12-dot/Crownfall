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

/**
 * Gives every empty chest, trapped chest and barrel of a piece a loot table (Lootr turns loot-table containers into
 * per-player ones). Barrels were skipped before 0.5.0-alpha.2, so they stayed empty and never glowed (playtest).
 */
public final class FillChestsProcessor extends StructureProcessor {
    public static final Codec<FillChestsProcessor> CODEC = RecordCodecBuilder.create(i -> i.group(
            ResourceLocation.CODEC.fieldOf("loot_table").forGetter(p -> p.lootTable)).apply(i, FillChestsProcessor::new));

    private final ResourceLocation lootTable;

    public FillChestsProcessor(ResourceLocation lootTable) { this.lootTable = lootTable; }

    @Nullable
    @Override
    public StructureBlockInfo processBlock(LevelReader level, BlockPos offset, BlockPos pos, StructureBlockInfo raw,
                                           StructureBlockInfo info, StructurePlaceSettings settings) {
        if (!(info.state().getBlock() instanceof net.minecraft.world.level.block.ChestBlock) && !info.state().is(Blocks.BARREL)) return info;
        CompoundTag tag = info.nbt() == null ? new CompoundTag() : info.nbt().copy();
        if (tag.contains("LootTable") || !tag.getList("Items", Tag.TAG_COMPOUND).isEmpty()) return info;
        tag.putString("LootTable", lootTable.toString());
        tag.putLong("LootTableSeed", settings.getRandom(info.pos()).nextLong());
        return new StructureBlockInfo(info.pos(), info.state(), tag);
    }

    @Override
    protected StructureProcessorType<?> getType() { return WorldgenRegistries.FILL_CHESTS.get(); }

    /**
     * Place settings for a builders' template placed by a command (arenas, /crownfall place): fills its containers
     * from {@code crownfall:chests/<build>}, where build is the template path's first folder, when that table exists.
     */
    public static net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings settingsFor(
            net.minecraft.server.level.ServerLevel level, ResourceLocation template) {
        var settings = new net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings();
        String build = template.getPath().split("/")[0];
        ResourceLocation table = ResourceLocation.fromNamespaceAndPath(template.getNamespace(), "chests/" + build);
        if (level.getServer().getLootData().getLootTable(table) != net.minecraft.world.level.storage.loot.LootTable.EMPTY) {
            settings.addProcessor(new FillChestsProcessor(table));
        }
        return settings;
    }
}
