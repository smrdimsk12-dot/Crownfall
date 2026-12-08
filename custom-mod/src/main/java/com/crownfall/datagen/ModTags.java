package com.crownfall.datagen;

import com.crownfall.registry.EmberforgeBlocks;

import com.crownfall.Crownfall;
import com.crownfall.entity.lord.BanditLordEntity;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.VerdantBlocks;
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
    public static final TagKey<Biome> CLIFF_GOAT_SPAWN_BIOMES = TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "cliff_goat_spawn_biomes"));
    public static final TagKey<Biome> GLOWMOTH_SPAWN_BIOMES = TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "glowmoth_spawn_biomes"));
    public static final TagKey<Biome> VERDANT_MOB_SPAWN_BIOMES = TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "verdant_mob_spawn_biomes"));
    public static final TagKey<Biome> OLD_GROWTH_SPAWN_BIOMES = TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "old_growth_spawn_biomes"));
    public static final TagKey<Biome> SWAMP_SPAWN_BIOMES = TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "swamp_spawn_biomes"));
    public static final TagKey<Biome> RIVER_SPAWN_BIOMES = TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "river_spawn_biomes"));
    /**
     * Where the Shattered Sky's creatures spawn. Empty here on purpose: the Shattered Sky dimension fills it with
     * its biomes. Until then harpies and elementals use SHATTERED_SKY_STANDIN_BIOMES (mountain peaks) through
     * their own biome modifiers; whales have no stand-in.
     */
    public static final TagKey<Biome> SHATTERED_SKY_MOB_SPAWN_BIOMES = TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "shattered_sky_mob_spawn_biomes"));
    /** T6 stand-ins until the Shattered Sky exists: the Overworld's mountain peaks. Delete with the *_standin_spawns modifiers. */
    public static final TagKey<Biome> SHATTERED_SKY_STANDIN_BIOMES = TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "shattered_sky_standin_biomes"));
    /** Where the Hollow Host spawns: the Throne Realm's biomes (#crownfall:is_throne_realm, made by the dimension). */
    public static final TagKey<Biome> THRONE_REALM_MOB_SPAWN_BIOMES = TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "throne_realm_mob_spawn_biomes"));
    public static final TagKey<Biome> BANDIT_SPAWN_BIOMES = TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bandit_spawn_biomes"));

    public static final TagKey<Biome> EMBERFORGE_MOB_SPAWN_BIOMES = biomeTag("emberforge_mob_spawn_biomes");
    public static final TagKey<Biome> SUNKEN_MOB_SPAWN_BIOMES = biomeTag("sunken_mob_spawn_biomes");
    public static final TagKey<Biome> NECROPOLIS_MOB_SPAWN_BIOMES = biomeTag("necropolis_mob_spawn_biomes");
    /** Another helper's sky mobs read this. */

    private static TagKey<Biome> biomeTag(String name) {
        return TagKey.create(Registries.BIOME, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, name));
    }

    private static ResourceLocation rl(String name) {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, name);
    }

    public static class Entities extends EntityTypeTagsProvider {
        public Entities(PackOutput out, CompletableFuture<HolderLookup.Provider> lookup, ExistingFileHelper files) {
            super(out, lookup, Crownfall.MOD_ID, files);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            // Bosses keep fixed tier stats (scaling-mods-decision.md): never levelled by the engine.
            tag(MobLevels.SCALING_EXEMPT).add(ModEntities.BANDIT_LORD.get(), ModEntities.FALLEN_PALADIN.get(), ModEntities.THORNMOTHER.get(), ModEntities.FORGEFATHER.get(), ModEntities.DROWNED_KING.get(), ModEntities.HOLLOW_KING.get(), ModEntities.STORM_PALADIN.get(), ModEntities.VOID_SOVEREIGN.get(), ModEntities.HOLLOW_EMPEROR.get(), ModEntities.WITCH_QUEEN.get(), ModEntities.GILDED_COLOSSUS.get(), ModEntities.SIEGE_WARLORD.get(), ModEntities.GOBLIN_KING.get(), ModEntities.BELL_WARDEN.get(), ModEntities.ASH_APPRENTICE.get(), ModEntities.GRAVEWARDEN.get(), EntityType.ENDER_DRAGON, EntityType.WITHER,
                    EntityType.WARDEN, EntityType.ELDER_GUARDIAN);
            tag(MobLevels.ELITES).add(ModEntities.BANDIT_CAPTAIN.get(), ModEntities.GREY_STAG.get(), ModEntities.HOLLOW_SOLDIER.get());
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
            tag(BlockTags.MINEABLE_WITH_AXE).add(com.crownfall.registry.EndgameItems.BOUNTY_BOARD.get());
            verdant();
            EmberforgeBlocks.pickaxe().forEach(b -> tag(BlockTags.MINEABLE_WITH_PICKAXE).add(b.get()));
            tag(BlockTags.NEEDS_DIAMOND_TOOL).add(EmberforgeBlocks.EMBER_ORE.get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(EmberforgeBlocks.BRONZE_BLOCK.get(), EmberforgeBlocks.TARNISHED_BRONZE_BLOCK.get());
            tag(net.minecraftforge.common.Tags.Blocks.ORES).add(EmberforgeBlocks.EMBER_ORE.get());
            tag(BlockTags.STAIRS).add(EmberforgeBlocks.BASALT_BRICK_STAIRS.get());
            tag(BlockTags.SLABS).add(EmberforgeBlocks.BASALT_BRICK_SLAB.get());
            tag(BlockTags.WALLS).add(EmberforgeBlocks.BASALT_BRICK_WALL.get());
            tag(BlockTags.DOORS).add(EmberforgeBlocks.BRONZE_DOOR.get());
            com.crownfall.registry.SunkenBlocks.pickaxe().forEach(b -> tag(BlockTags.MINEABLE_WITH_PICKAXE).add(b.get()));
            com.crownfall.registry.NecropolisBlocks.pickaxe().forEach(b -> tag(BlockTags.MINEABLE_WITH_PICKAXE).add(b.get()));
            tag(BlockTags.STAIRS).add(com.crownfall.registry.NecropolisBlocks.BONE_BRICK_STAIRS.get(), com.crownfall.registry.NecropolisBlocks.TOMB_SLATE_TILE_STAIRS.get());
            tag(BlockTags.SLABS).add(com.crownfall.registry.NecropolisBlocks.BONE_BRICK_SLAB.get(), com.crownfall.registry.NecropolisBlocks.TOMB_SLATE_TILE_SLAB.get());
            tag(BlockTags.WALLS).add(com.crownfall.registry.NecropolisBlocks.BONE_BRICK_WALL.get());
            tag(BlockTags.SMALL_FLOWERS).add(com.crownfall.registry.NecropolisBlocks.GRAVE_BLOOM.get());
            tag(BlockTags.STAIRS).add(com.crownfall.registry.SunkenBlocks.DROWNED_MARBLE_BRICK_STAIRS.get(), com.crownfall.registry.SunkenBlocks.CORAL_STONE_BRICK_STAIRS.get());
            tag(BlockTags.SLABS).add(com.crownfall.registry.SunkenBlocks.DROWNED_MARBLE_BRICK_SLAB.get(), com.crownfall.registry.SunkenBlocks.CORAL_STONE_BRICK_SLAB.get());
            tag(BlockTags.WALLS).add(com.crownfall.registry.SunkenBlocks.DROWNED_MARBLE_BRICK_WALL.get());
            tag(net.minecraftforge.common.Tags.Blocks.GLASS_PANES).add(com.crownfall.registry.SunkenBlocks.SEA_GLASS_PANE.get());
            tag(BlockTags.MINEABLE_WITH_AXE).add(com.crownfall.registry.SunkenBlocks.BARNACLE_CRUST.get());
            com.crownfall.registry.SkyBlocks.pickaxe().forEach(b -> tag(BlockTags.MINEABLE_WITH_PICKAXE).add(b.get()));
            com.crownfall.registry.ThroneBlocks.pickaxe().forEach(b -> tag(BlockTags.MINEABLE_WITH_PICKAXE).add(b.get()));
            com.crownfall.registry.MaterialBlocks.pickaxe().forEach(b -> tag(BlockTags.MINEABLE_WITH_PICKAXE).add(b.get()));
            com.crownfall.registry.PortalBlocks.all().forEach(t -> tag(BlockTags.MINEABLE_WITH_PICKAXE).add(t.frame.get()));
            com.crownfall.registry.PortalBlocks.all().forEach(t -> tag(BlockTags.NEEDS_IRON_TOOL).add(t.frame.get()));
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(com.crownfall.registry.ThroneBlocks.ECLIPSE_LANTERN.get());
            tag(BlockTags.NEEDS_DIAMOND_TOOL).add(com.crownfall.registry.MaterialBlocks.SEA_GLASS_ORE.get(), com.crownfall.registry.MaterialBlocks.ABYSSAL_IRON_ORE.get(),
                    com.crownfall.registry.SkyBlocks.SKYGLASS_ORE.get());
            tag(BlockTags.NEEDS_IRON_TOOL).add(com.crownfall.registry.MaterialBlocks.RAW_EMBER_ORE_BLOCK.get(), com.crownfall.registry.MaterialBlocks.RAW_ABYSSAL_IRON_BLOCK.get(),
                    com.crownfall.registry.SkyBlocks.SKYGLASS_BLOCK.get());
            tag(net.minecraftforge.common.Tags.Blocks.ORES).add(com.crownfall.registry.MaterialBlocks.SEA_GLASS_ORE.get(), com.crownfall.registry.MaterialBlocks.ABYSSAL_IRON_ORE.get(),
                    com.crownfall.registry.SkyBlocks.SKYGLASS_ORE.get());
            // Flowers here grow on our own stone, so it counts as soil for them.
            tag(BlockTags.DIRT).add(com.crownfall.registry.SkyBlocks.MOSSY_CLOUDSTONE.get(), com.crownfall.registry.ThroneBlocks.THRONE_STONE.get(),
                    com.crownfall.registry.NecropolisBlocks.TOMB_SLATE_TILES.get(), com.crownfall.registry.NecropolisBlocks.POLISHED_TOMB_SLATE.get());
            tag(BlockTags.SMALL_FLOWERS).add(com.crownfall.registry.SkyBlocks.WINDFLOWER.get(), com.crownfall.registry.ThroneBlocks.OATH_THORN.get());
            tag(net.minecraftforge.common.Tags.Blocks.GLASS_PANES).add(com.crownfall.registry.SkyBlocks.STORM_GLASS_PANE.get());
            tag(BlockTags.MINEABLE_WITH_HOE).add(com.crownfall.registry.SkyBlocks.SKY_MOSS.get(), com.crownfall.registry.ThroneBlocks.ASHEN_PETALS.get());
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
    
        private void verdant() {
            tag(LOGS_ANCIENTWOOD).add(VerdantBlocks.ANCIENTWOOD_LOG.get(), VerdantBlocks.ANCIENTWOOD_WOOD.get(), VerdantBlocks.STRIPPED_ANCIENTWOOD_LOG.get(), VerdantBlocks.STRIPPED_ANCIENTWOOD_WOOD.get());
            tag(BlockTags.LOGS_THAT_BURN).addTag(LOGS_ANCIENTWOOD);
            tag(BlockTags.PLANKS).add(VerdantBlocks.ANCIENTWOOD_PLANKS.get());
            tag(BlockTags.WOODEN_STAIRS).add(VerdantBlocks.ANCIENTWOOD_STAIRS.get());
            tag(BlockTags.WOODEN_SLABS).add(VerdantBlocks.ANCIENTWOOD_SLAB.get());
            tag(BlockTags.WOODEN_FENCES).add(VerdantBlocks.ANCIENTWOOD_FENCE.get());
            tag(BlockTags.FENCE_GATES).add(VerdantBlocks.ANCIENTWOOD_FENCE_GATE.get());
            tag(BlockTags.WOODEN_DOORS).add(VerdantBlocks.ANCIENTWOOD_DOOR.get());
            tag(BlockTags.WOODEN_TRAPDOORS).add(VerdantBlocks.ANCIENTWOOD_TRAPDOOR.get());
            tag(BlockTags.LEAVES).add(VerdantBlocks.ANCIENTWOOD_LEAVES.get());
            tag(BlockTags.SAPLINGS).add(VerdantBlocks.ANCIENTWOOD_SAPLING.get());
            tag(BlockTags.SMALL_FLOWERS).add(VerdantBlocks.STARBLOOM.get());
            tag(BlockTags.FLOWER_POTS).add(VerdantBlocks.POTTED_ANCIENTWOOD_SAPLING.get(), VerdantBlocks.POTTED_GLOWCAP_MUSHROOM.get(), VerdantBlocks.POTTED_STARBLOOM.get());
            tag(BlockTags.STAIRS).add(VerdantBlocks.POLISHED_ELVEN_MARBLE_STAIRS.get(), VerdantBlocks.ELVEN_MARBLE_BRICK_STAIRS.get());
            tag(BlockTags.SLABS).add(VerdantBlocks.POLISHED_ELVEN_MARBLE_SLAB.get(), VerdantBlocks.ELVEN_MARBLE_BRICK_SLAB.get());
            tag(BlockTags.WALLS).add(VerdantBlocks.ELVEN_MARBLE_BRICK_WALL.get());
            tag(BlockTags.CLIMBABLE).add(VerdantBlocks.WILLOW_VINES.get(), VerdantBlocks.WILLOW_VINES_PLANT.get());
            tag(BlockTags.MINEABLE_WITH_AXE).add(VerdantBlocks.GLOWCAP_CAP_BLOCK.get(), VerdantBlocks.GLOWCAP_STEM.get());
            tag(BlockTags.MINEABLE_WITH_HOE).add(VerdantBlocks.ANCIENTWOOD_LEAVES.get(), VerdantBlocks.GLOWCAP_MOSS.get(), VerdantBlocks.GLOWCAP_MOSS_CARPET.get());
            tag(BlockTags.MINEABLE_WITH_PICKAXE).add(VerdantBlocks.ELVEN_MARBLE.get(), VerdantBlocks.POLISHED_ELVEN_MARBLE.get(), VerdantBlocks.POLISHED_ELVEN_MARBLE_STAIRS.get(),
                    VerdantBlocks.POLISHED_ELVEN_MARBLE_SLAB.get(), VerdantBlocks.ELVEN_MARBLE_BRICKS.get(), VerdantBlocks.ELVEN_MARBLE_BRICK_STAIRS.get(), VerdantBlocks.ELVEN_MARBLE_BRICK_SLAB.get(),
                    VerdantBlocks.ELVEN_MARBLE_BRICK_WALL.get(), VerdantBlocks.CRACKED_ELVEN_MARBLE_BRICKS.get(), VerdantBlocks.MOSSY_ELVEN_MARBLE_BRICKS.get(),
                    VerdantBlocks.CHISELED_ELVEN_MARBLE.get(), VerdantBlocks.ELVEN_MARBLE_PILLAR.get());
            tag(BlockTags.DIRT).add(VerdantBlocks.GLOWCAP_MOSS.get());
        }
    }

    /** Item tags that mirror block tags, so recipes and fuel treat our wood like vanilla wood. */
    static void copyVerdant(java.util.function.BiConsumer<TagKey<Block>, TagKey<net.minecraft.world.item.Item>> copy) {
        copy.accept(LOGS_ANCIENTWOOD, LOGS_ANCIENTWOOD_ITEM);
        copy.accept(BlockTags.LOGS_THAT_BURN, net.minecraft.tags.ItemTags.LOGS_THAT_BURN);
        copy.accept(BlockTags.PLANKS, net.minecraft.tags.ItemTags.PLANKS);
        copy.accept(BlockTags.WOODEN_STAIRS, net.minecraft.tags.ItemTags.WOODEN_STAIRS);
        copy.accept(BlockTags.WOODEN_SLABS, net.minecraft.tags.ItemTags.WOODEN_SLABS);
        copy.accept(BlockTags.WOODEN_FENCES, net.minecraft.tags.ItemTags.WOODEN_FENCES);
        copy.accept(BlockTags.WOODEN_DOORS, net.minecraft.tags.ItemTags.WOODEN_DOORS);
        copy.accept(BlockTags.WOODEN_TRAPDOORS, net.minecraft.tags.ItemTags.WOODEN_TRAPDOORS);
        copy.accept(BlockTags.LEAVES, net.minecraft.tags.ItemTags.LEAVES);
        copy.accept(BlockTags.SAPLINGS, net.minecraft.tags.ItemTags.SAPLINGS);
        copy.accept(BlockTags.SMALL_FLOWERS, net.minecraft.tags.ItemTags.SMALL_FLOWERS);
        copy.accept(BlockTags.STAIRS, net.minecraft.tags.ItemTags.STAIRS);
        copy.accept(BlockTags.SLABS, net.minecraft.tags.ItemTags.SLABS);
        copy.accept(BlockTags.WALLS, net.minecraft.tags.ItemTags.WALLS);
    }

    public static final TagKey<net.minecraft.world.item.Item> LOGS_ANCIENTWOOD_ITEM = TagKey.create(Registries.ITEM, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "ancientwood_logs"));
    public static final TagKey<Block> LOGS_ANCIENTWOOD = TagKey.create(Registries.BLOCK, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "ancientwood_logs"));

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
            copyVerdant(this::copy);
            EndgameData.tags(this::tag);
            tag(curios("ring")).add(com.crownfall.registry.ModItems.COPPER_BAND.get(), com.crownfall.registry.ModItems.BANDIT_SIGNET.get());
            tag(curios("necklace")).add(com.crownfall.registry.ModItems.PILGRIMS_PENDANT.get());
            tag(curios("belt")).add(com.crownfall.registry.ModItems.SQUIRES_BELT.get());
            tag(curios("charm")).add(com.crownfall.registry.ModItems.LUCKY_HORSESHOE.get(), com.crownfall.registry.ModItems.WAYWATCHER_LANTERN.get());
            tag(curios("ring")).add(com.crownfall.registry.ModItems.KNIGHTS_SIGNET.get(), com.crownfall.registry.ModItems.VIGIL_RING.get());
            tag(curios("necklace")).add(com.crownfall.registry.ModItems.SUN_MEDALLION.get());
            tag(curios("belt")).add(com.crownfall.registry.ModItems.KNIGHTS_SWORD_BELT.get());
            tag(curios("charm")).add(com.crownfall.registry.ModItems.PRAYER_BEADS.get());
            tag(curios("back")).add(com.crownfall.registry.ModItems.KNIGHTS_PENNON.get());
            tag(curios("ring")).add(com.crownfall.registry.ModItems.LEAFSONG_RING.get(), com.crownfall.registry.ModItems.TWILIGHT_BAND.get());
            tag(curios("necklace")).add(com.crownfall.registry.ModItems.STARBLOOM_PENDANT.get());
            tag(curios("belt")).add(com.crownfall.registry.ModItems.RANGERS_QUIVER_BELT.get());
            tag(curios("charm")).add(com.crownfall.registry.ModItems.GLOWCAP_LANTERN_CHARM.get(), com.crownfall.registry.ModItems.HEARTWOOD_SEED.get());
            tag(net.minecraftforge.common.Tags.Items.TOOLS_BOWS).add(com.crownfall.registry.ModItems.WILDWOOD_LONGBOW.get());
            tag(net.minecraft.tags.ItemTags.AXES).add(com.crownfall.registry.ModItems.WILDWOOD_WAR_AXE.get());
            tag(net.minecraft.tags.ItemTags.SWORDS).add(com.crownfall.registry.ModItems.WILDWOOD_LONGSWORD.get(), com.crownfall.registry.ModItems.WILDWOOD_LEAFBLADE.get(),
                    com.crownfall.registry.ModItems.WILDWOOD_GLAIVE.get(), com.crownfall.registry.ModItems.WILDWOOD_FANG.get(),
                    com.crownfall.registry.ModItems.THORNMOTHERS_EMBRACE.get());
            tag(net.minecraftforge.common.Tags.Items.TOOLS_SHIELDS).add(com.crownfall.registry.ModItems.KNIGHTSTEEL_SHIELD.get(), com.crownfall.registry.ModItems.EMBERFORGED_SHIELD.get());
            tag(net.minecraftforge.common.Tags.Items.TOOLS_CROSSBOWS).add(com.crownfall.registry.ModItems.KNIGHTSTEEL_CROSSBOW.get(), com.crownfall.registry.ModItems.EMBERFORGED_CROSSBOW.get());
            tag(curios("ring")).add(com.crownfall.registry.ModItems.CLAN_RING.get(), com.crownfall.registry.ModItems.FORGEHEART_SIGNET.get());
            tag(curios("ring")).add(com.crownfall.registry.ModItems.DAWNSTONE_RING.get(), com.crownfall.registry.ModItems.HALCYON_SIGNET.get());
            tag(curios("necklace")).add(com.crownfall.registry.ModItems.PALADINS_VOW.get(), com.crownfall.registry.ModItems.PEARL_OF_BREATH.get());
            tag(curios("charm")).add(com.crownfall.registry.ModItems.SUNLIT_CENSER.get(), com.crownfall.registry.ModItems.SKYGLASS_FEATHER.get(), com.crownfall.registry.ModItems.ADMIRALS_COMPASS.get());
            tag(curios("belt")).add(com.crownfall.registry.ModItems.ROPE_KNOT_BELT.get());
            tag(curios("ring")).add(com.crownfall.registry.ModItems.ABYSSAL_SIGNET.get());
            tag(curios("necklace")).add(com.crownfall.registry.ModItems.KINGS_GRAVE_COIN.get());
            tag(curios("charm")).add(com.crownfall.registry.ModItems.HOUND_TAG.get(), com.crownfall.registry.ModItems.CRYPT_LANTERN_CHARM.get());
            tag(curios("charm")).add(com.crownfall.registry.ModItems.HARPY_BELL.get());
            tag(curios("ring")).add(com.crownfall.registry.ModItems.STORM_GLASS_RING.get());
            tag(curios("necklace")).add(com.crownfall.registry.ModItems.WHALE_SONG_SHELL.get());
            tag(curios("belt")).add(com.crownfall.registry.ModItems.WINDRUNNER_SASH.get());
            tag(net.minecraftforge.common.Tags.Items.TOOLS_SHIELDS).add(com.crownfall.registry.ModItems.ABYSSAL_SHIELD.get());
            tag(net.minecraftforge.common.Tags.Items.TOOLS_CROSSBOWS).add(com.crownfall.registry.ModItems.ABYSSAL_CROSSBOW.get());
            tag(net.minecraft.tags.ItemTags.AXES).add(com.crownfall.registry.ModItems.ABYSSAL_WARAXE.get());
            tag(net.minecraft.tags.ItemTags.SWORDS).add(com.crownfall.registry.ModItems.ABYSSAL_GREATSWORD.get(), com.crownfall.registry.ModItems.ABYSSAL_POLEAXE.get(), com.crownfall.registry.ModItems.ABYSSAL_DAGGER.get());
            tag(net.minecraftforge.common.Tags.Items.INGOTS).add(com.crownfall.registry.ModItems.ABYSSAL_INGOT.get());
            tag(net.minecraft.tags.ItemTags.TRIMMABLE_ARMOR).add(com.crownfall.registry.ModItems.ABYSSAL_HELMET.get(), com.crownfall.registry.ModItems.ABYSSAL_CHESTPLATE.get(), com.crownfall.registry.ModItems.ABYSSAL_LEGGINGS.get(), com.crownfall.registry.ModItems.ABYSSAL_BOOTS.get());
            tag(net.minecraftforge.common.Tags.Items.TOOLS_BOWS).add(com.crownfall.registry.ModItems.SUNFORGED_BOW.get());
            tag(net.minecraftforge.common.Tags.Items.TOOLS_SHIELDS).add(com.crownfall.registry.ModItems.SUNFORGED_SHIELD.get());
            tag(net.minecraft.tags.ItemTags.SWORDS).add(com.crownfall.registry.ModItems.SUNFORGED_LONGSWORD.get(), com.crownfall.registry.ModItems.SUNFORGED_SPEAR.get(), com.crownfall.registry.ModItems.SUNFORGED_MACE.get(), com.crownfall.registry.ModItems.SUNFORGED_SABRE.get(),
                    com.crownfall.registry.ModItems.TIDEBREAKER.get(), com.crownfall.registry.ModItems.LIGHTBRINGER.get(), com.crownfall.registry.ModItems.WHISPER.get());
            tag(net.minecraftforge.common.Tags.Items.INGOTS).add(com.crownfall.registry.ModItems.SUNFORGED_INGOT.get());
            tag(net.minecraftforge.common.Tags.Items.GEMS).add(com.crownfall.registry.ModItems.SKYGLASS_SHARD.get());
            tag(net.minecraft.tags.ItemTags.TRIMMABLE_ARMOR).add(com.crownfall.registry.ModItems.SUNFORGED_HELMET.get(), com.crownfall.registry.ModItems.SUNFORGED_CHESTPLATE.get(), com.crownfall.registry.ModItems.SUNFORGED_LEGGINGS.get(), com.crownfall.registry.ModItems.SUNFORGED_BOOTS.get());
            tag(curios("necklace")).add(com.crownfall.registry.ModItems.EMBER_AMULET.get());
            tag(curios("belt")).add(com.crownfall.registry.ModItems.SMITHS_APRON_BELT.get());
            tag(curios("charm")).add(com.crownfall.registry.ModItems.COGWORK_CHARM.get(), com.crownfall.registry.ModItems.BEARD_CLASP.get());
            tag(net.minecraft.tags.ItemTags.AXES).add(com.crownfall.registry.ModItems.EMBERFORGED_GREATAXE.get());
            tag(net.minecraft.tags.ItemTags.SWORDS).add(com.crownfall.registry.ModItems.EMBERFORGED_LONGSWORD.get(), com.crownfall.registry.ModItems.EMBERFORGED_WARHAMMER.get(),
                    com.crownfall.registry.ModItems.EMBERFORGED_MACE.get(), com.crownfall.registry.ModItems.FORGEFATHERS_HAMMER.get());
            tag(net.minecraftforge.common.Tags.Items.ORES).add(com.crownfall.registry.EmberforgeBlocks.EMBER_ORE.get().asItem());
            tag(net.minecraftforge.common.Tags.Items.RAW_MATERIALS).add(com.crownfall.registry.ModItems.RAW_EMBER_ORE.get());
            tag(net.minecraftforge.common.Tags.Items.INGOTS).add(com.crownfall.registry.ModItems.EMBERFORGED_INGOT.get());
            tag(net.minecraftforge.common.Tags.Items.ORES).add(com.crownfall.registry.MaterialBlocks.SEA_GLASS_ORE.get().asItem(),
                    com.crownfall.registry.MaterialBlocks.ABYSSAL_IRON_ORE.get().asItem(), com.crownfall.registry.SkyBlocks.SKYGLASS_ORE.get().asItem());
            tag(net.minecraftforge.common.Tags.Items.RAW_MATERIALS).add(com.crownfall.registry.MaterialItems.RAW_ABYSSAL_IRON.get());
            tag(net.minecraftforge.common.Tags.Items.INGOTS).add(com.crownfall.registry.MaterialItems.SQUIRES_STEEL_INGOT.get(), com.crownfall.registry.MaterialItems.KNIGHTSTEEL_INGOT.get(),
                    com.crownfall.registry.MaterialItems.TWILIGHT_SILVER_INGOT.get(), com.crownfall.registry.MaterialItems.CROWNSTEEL_INGOT.get(), com.crownfall.registry.MaterialItems.ETERNIUM_INGOT.get());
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
            // cliff-goat.md: stony and jagged peaks, meadows near the snow line, the Emberforge's cool upper slopes.
            tag(CLIFF_GOAT_SPAWN_BIOMES).add(net.minecraft.world.level.biome.Biomes.STONY_PEAKS, net.minecraft.world.level.biome.Biomes.JAGGED_PEAKS,
                    net.minecraft.world.level.biome.Biomes.FROZEN_PEAKS, net.minecraft.world.level.biome.Biomes.SNOWY_SLOPES,
                    net.minecraft.world.level.biome.Biomes.GROVE, net.minecraft.world.level.biome.Biomes.MEADOW,
                    net.minecraft.world.level.biome.Biomes.WINDSWEPT_HILLS, net.minecraft.world.level.biome.Biomes.WINDSWEPT_GRAVELLY_HILLS)
                    .addOptional(rl("ashen_slopes"));
            // glowmoth.md: warm meadow nights.
            tag(GLOWMOTH_SPAWN_BIOMES).add(net.minecraft.world.level.biome.Biomes.MEADOW, net.minecraft.world.level.biome.Biomes.FLOWER_FOREST,
                    net.minecraft.world.level.biome.Biomes.PLAINS, net.minecraft.world.level.biome.Biomes.SUNFLOWER_PLAINS,
                    net.minecraft.world.level.biome.Biomes.FOREST, net.minecraft.world.level.biome.Biomes.BIRCH_FOREST);
            // T3 stand-ins until the Verdant Reach dimension exists (KI-M13): the Overworld's old, dark forests.
            tag(VERDANT_MOB_SPAWN_BIOMES).add(net.minecraft.world.level.biome.Biomes.DARK_FOREST, net.minecraft.world.level.biome.Biomes.OLD_GROWTH_BIRCH_FOREST, net.minecraft.world.level.biome.Biomes.OLD_GROWTH_PINE_TAIGA,
                    net.minecraft.world.level.biome.Biomes.OLD_GROWTH_SPRUCE_TAIGA);
            tag(OLD_GROWTH_SPAWN_BIOMES).add(net.minecraft.world.level.biome.Biomes.OLD_GROWTH_BIRCH_FOREST, net.minecraft.world.level.biome.Biomes.OLD_GROWTH_PINE_TAIGA, net.minecraft.world.level.biome.Biomes.OLD_GROWTH_SPRUCE_TAIGA,
                    net.minecraft.world.level.biome.Biomes.DARK_FOREST, net.minecraft.world.level.biome.Biomes.FOREST, net.minecraft.world.level.biome.Biomes.FLOWER_FOREST);
            tag(SWAMP_SPAWN_BIOMES).add(net.minecraft.world.level.biome.Biomes.SWAMP, net.minecraft.world.level.biome.Biomes.MANGROVE_SWAMP).addOptionalTag(ResourceLocation.fromNamespaceAndPath("forge", "is_swamp"));
            tag(SHATTERED_SKY_MOB_SPAWN_BIOMES); // filled by the Shattered Sky dimension (see the field's comment)
            tag(THRONE_REALM_MOB_SPAWN_BIOMES).addOptionalTag(ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "is_throne_realm"));
            tag(SHATTERED_SKY_STANDIN_BIOMES).add(net.minecraft.world.level.biome.Biomes.JAGGED_PEAKS, net.minecraft.world.level.biome.Biomes.FROZEN_PEAKS,
                    net.minecraft.world.level.biome.Biomes.STONY_PEAKS);
            tag(RIVER_SPAWN_BIOMES).add(net.minecraft.world.level.biome.Biomes.RIVER).addOptionalTag(ResourceLocation.fromNamespaceAndPath("minecraft", "is_river"));
            // The six dimensions' biomes (the is_<dimension> tags are plain data files). Optional entries: the biome JSON is datapack data.
            for (String b : new String[] {"ancient_grove", "glowcap_glade", "starbloom_meadow", "willow_mere"}) {
                tag(VERDANT_MOB_SPAWN_BIOMES).addOptional(rl(b));
                tag(OLD_GROWTH_SPAWN_BIOMES).addOptional(rl(b));
            }
            for (String b : new String[] {"ancient_grove", "starbloom_meadow"}) tag(FOREST_DEER_SPAWN_BIOMES).addOptional(rl(b));
            for (String b : new String[] {"glowcap_glade", "starbloom_meadow"}) tag(GLOWMOTH_SPAWN_BIOMES).addOptional(rl(b));
            for (String b : new String[] {"basalt_highlands", "lava_basin", "ashen_slopes", "forge_flats"}) tag(EMBERFORGE_MOB_SPAWN_BIOMES).addOptional(rl(b));
            for (String b : new String[] {"coral_shallows", "drowned_gardens", "kelp_forest", "marble_shoals"}) tag(SUNKEN_MOB_SPAWN_BIOMES).addOptional(rl(b));
            for (String b : new String[] {"crypt_halls", "ossuary_caverns", "lantern_depths", "weeping_vaults"}) tag(NECROPOLIS_MOB_SPAWN_BIOMES).addOptional(rl(b));
            for (String b : new String[] {"windswept_isles", "stormbreak_reach", "marble_gardens", "skyglass_crags"}) tag(SHATTERED_SKY_MOB_SPAWN_BIOMES).addOptional(rl(b));
        }
    }
}
