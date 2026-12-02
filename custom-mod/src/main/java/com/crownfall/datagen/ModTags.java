package com.crownfall.datagen;

import com.crownfall.Crownfall;
import com.crownfall.entity.lord.BanditLordEntity;
import com.crownfall.registry.ModEntities;
import com.crownfall.scaling.MobLevels;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.BiomeTagsProvider;
import net.minecraft.data.tags.EntityTypeTagsProvider;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;

import java.util.concurrent.CompletableFuture;

public final class ModTags {
    private ModTags() {}

    public static final TagKey<Biome> FOREST_DEER_SPAWN_BIOMES = TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "forest_deer_spawn_biomes"));
    public static final TagKey<Biome> GLOWMOTH_SPAWN_BIOMES = TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "glowmoth_spawn_biomes"));
    public static final TagKey<Biome> BANDIT_SPAWN_BIOMES = TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bandit_spawn_biomes"));

    public static class Entities extends EntityTypeTagsProvider {
        public Entities(PackOutput out, CompletableFuture<HolderLookup.Provider> lookup, ExistingFileHelper files) {
            super(out, lookup, Crownfall.MOD_ID, files);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            // Bosses keep fixed tier stats (scaling-mods-decision.md): never levelled by the engine.
            tag(MobLevels.SCALING_EXEMPT).add(ModEntities.BANDIT_LORD.get(), ModEntities.FALLEN_PALADIN.get(), EntityType.ENDER_DRAGON, EntityType.WITHER,
                    EntityType.WARDEN, EntityType.ELDER_GUARDIAN);
            tag(MobLevels.ELITES).add(ModEntities.BANDIT_CAPTAIN.get());
        }
    }

    public static class Blocks extends BlockTagsProvider {
        public Blocks(PackOutput out, CompletableFuture<HolderLookup.Provider> lookup, ExistingFileHelper files) {
            super(out, lookup, Crownfall.MOD_ID, files);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(com.crownfall.registry.ModBlocks.SUN_SHRINE.get(), com.crownfall.registry.ModBlocks.CANDELABRUM.get(),
                    com.crownfall.registry.ModBlocks.RELIQUARY.get(), com.crownfall.registry.ModBlocks.KNIGHT_EFFIGY.get(),
                    com.crownfall.registry.ModBlocks.GREAT_BELL_CRACKED.get());
            // What players pillar up with. Arena stone (stone bricks, andesite) is deliberately not here.
            tag(BanditLordEntity.PILLAR_BREAKABLE)
                    .addTag(BlockTags.DIRT).addTag(BlockTags.SAND).addTag(BlockTags.PLANKS).addTag(BlockTags.LOGS)
                    .addTag(BlockTags.WOOL).addTag(BlockTags.LEAVES)
                    .add(net.minecraft.world.level.block.Blocks.COBBLESTONE, net.minecraft.world.level.block.Blocks.COBBLED_DEEPSLATE,
                            net.minecraft.world.level.block.Blocks.NETHERRACK, net.minecraft.world.level.block.Blocks.GRAVEL,
                            net.minecraft.world.level.block.Blocks.SCAFFOLDING, net.minecraft.world.level.block.Blocks.STONE,
                            net.minecraft.world.level.block.Blocks.DEEPSLATE, net.minecraft.world.level.block.Blocks.TUFF,
                            net.minecraft.world.level.block.Blocks.DIORITE, net.minecraft.world.level.block.Blocks.GRANITE);
        }
    }

    /** Curios slots come from these item tags (t1-trinkets.md table). */
    public static class Items extends net.minecraft.data.tags.ItemTagsProvider {
        public Items(PackOutput out, CompletableFuture<HolderLookup.Provider> lookup,
                     CompletableFuture<TagsProvider.TagLookup<Block>> blocks, ExistingFileHelper files) {
            super(out, lookup, blocks, Crownfall.MOD_ID, files);
        }

        private static TagKey<net.minecraft.world.item.Item> curios(String slot) {
            return TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath("curios", slot));
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            tag(curios("ring")).add(com.crownfall.registry.ModItems.COPPER_BAND.get(), com.crownfall.registry.ModItems.BANDIT_SIGNET.get());
            tag(curios("necklace")).add(com.crownfall.registry.ModItems.PILGRIMS_PENDANT.get());
            tag(curios("belt")).add(com.crownfall.registry.ModItems.SQUIRES_BELT.get());
            tag(curios("charm")).add(com.crownfall.registry.ModItems.LUCKY_HORSESHOE.get(), com.crownfall.registry.ModItems.WAYWATCHER_LANTERN.get());
            tag(curios("ring")).add(com.crownfall.registry.ModItems.KNIGHTS_SIGNET.get(), com.crownfall.registry.ModItems.VIGIL_RING.get());
            tag(curios("necklace")).add(com.crownfall.registry.ModItems.SUN_MEDALLION.get());
            tag(curios("belt")).add(com.crownfall.registry.ModItems.KNIGHTS_SWORD_BELT.get());
            tag(curios("charm")).add(com.crownfall.registry.ModItems.PRAYER_BEADS.get());
            tag(curios("back")).add(com.crownfall.registry.ModItems.KNIGHTS_PENNON.get());
            tag(net.minecraftforge.common.Tags.Items.TOOLS_SHIELDS).add(com.crownfall.registry.ModItems.KNIGHTSTEEL_SHIELD.get());
            tag(net.minecraftforge.common.Tags.Items.TOOLS_CROSSBOWS).add(com.crownfall.registry.ModItems.KNIGHTSTEEL_CROSSBOW.get());
        }
    }

    public static class Biomes extends BiomeTagsProvider {
        public Biomes(PackOutput out, CompletableFuture<HolderLookup.Provider> lookup, ExistingFileHelper files) {
            super(out, lookup, Crownfall.MOD_ID, files);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            // bandit.md: plains, meadows and forest edges along roads.
            tag(BANDIT_SPAWN_BIOMES).add(net.minecraft.world.level.biome.Biomes.PLAINS,
                    net.minecraft.world.level.biome.Biomes.SUNFLOWER_PLAINS, net.minecraft.world.level.biome.Biomes.MEADOW,
                    net.minecraft.world.level.biome.Biomes.FOREST, net.minecraft.world.level.biome.Biomes.BIRCH_FOREST,
                    net.minecraft.world.level.biome.Biomes.SAVANNA)
                    .addOptionalTag(ResourceLocation.fromNamespaceAndPath("forge", "is_plains"));
            // forest-deer.md: forests, meadows and forest edges.
            tag(FOREST_DEER_SPAWN_BIOMES).add(net.minecraft.world.level.biome.Biomes.FOREST, net.minecraft.world.level.biome.Biomes.BIRCH_FOREST,
                    net.minecraft.world.level.biome.Biomes.OLD_GROWTH_BIRCH_FOREST, net.minecraft.world.level.biome.Biomes.FLOWER_FOREST,
                    net.minecraft.world.level.biome.Biomes.MEADOW, net.minecraft.world.level.biome.Biomes.DARK_FOREST,
                    net.minecraft.world.level.biome.Biomes.TAIGA);
            // glowmoth.md: warm meadow nights.
            tag(GLOWMOTH_SPAWN_BIOMES).add(net.minecraft.world.level.biome.Biomes.MEADOW, net.minecraft.world.level.biome.Biomes.FLOWER_FOREST,
                    net.minecraft.world.level.biome.Biomes.PLAINS, net.minecraft.world.level.biome.Biomes.SUNFLOWER_PLAINS,
                    net.minecraft.world.level.biome.Biomes.FOREST, net.minecraft.world.level.biome.Biomes.BIRCH_FOREST);
        }
    }
}
