package com.crownfall.world;

import com.mojang.datafixers.util.Either;
import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.StructureManager;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Rotation;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.structure.BoundingBox;
import net.minecraft.world.level.levelgen.structure.pools.SinglePoolElement;
import net.minecraft.world.level.levelgen.structure.pools.StructurePoolElementType;
import net.minecraft.world.level.levelgen.structure.pools.StructureTemplatePool;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplateManager;

import java.util.List;

/**
 * A single pool element that, after placing its template, hands the template's Data-mode structure blocks
 * (spawn:*, arena:*, reward_chest, ...) to {@link MarkerHandler}.  Vanilla drops those blocks silently.
 */
public final class MarkerPoolElement extends SinglePoolElement {
    public static final Codec<MarkerPoolElement> CODEC = RecordCodecBuilder.create(i -> i.group(
            templateCodec(), processorsCodec(), projectionCodec()).apply(i, MarkerPoolElement::new));

    public MarkerPoolElement(Either<ResourceLocation, StructureTemplate> template, Holder<StructureProcessorList> processors,
                             StructureTemplatePool.Projection projection) {
        super(template, processors, projection);
    }

    @Override
    public boolean place(StructureTemplateManager manager, WorldGenLevel level, StructureManager structures, ChunkGenerator generator,
                         BlockPos pos, BlockPos pos2, Rotation rotation, BoundingBox box, RandomSource random, boolean keepJigsaws) {
        if (!super.place(manager, level, structures, generator, pos, pos2, rotation, box, random, keepJigsaws)) return false;
        List<StructureTemplate.StructureBlockInfo> markers = getDataMarkers(manager, pos, rotation, false);
        com.crownfall.Crownfall.LOGGER.info("DBG piece {} markers {} box {}", template, markers.size(), box);
        for (var mm : markers) com.crownfall.Crownfall.LOGGER.info("DBG   {} {}", mm.pos(), mm.nbt());
        if (!markers.isEmpty()) {
            ResourceLocation id = template.left().orElse(null);
            MarkerHandler.handlePiece(level, id, getBoundingBox(manager, pos, rotation), markers, box);
        }
        return true;
    }

    @Override
    public StructurePoolElementType<?> getType() { return WorldgenRegistries.MARKER_ELEMENT.get(); }

    @Override
    public String toString() { return "Marker[" + template + "]"; }
}
