package com.crownfall.datagen;

import com.crownfall.registry.ModItems;

import com.crownfall.registry.EmberforgeBlocks;

import com.crownfall.block.EffigyBlock;
import com.crownfall.registry.ModBlocks;
import com.crownfall.registry.VerdantBlocks;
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
        dropSelf(com.crownfall.registry.EndgameItems.BOUNTY_BOARD.get());
        dropSelf(ModBlocks.CANDELABRUM.get());
        dropSelf(ModBlocks.RELIQUARY.get());
        dropSelf(ModBlocks.GREAT_BELL_CRACKED.get());
        add(ModBlocks.KNIGHT_EFFIGY.get(), b -> createSinglePropConditionTable(b, EffigyBlock.PART, BedPart.HEAD));
        dropWhenSilkTouch(ModBlocks.SUNGLASS.get());
        dropWhenSilkTouch(ModBlocks.SUNGLASS_PANE.get());
        verdant();
        dimensions();
        EmberforgeBlocks.dropSelf().forEach(b -> dropSelf(b.get()));
        add(EmberforgeBlocks.BASALT_BRICK_SLAB.get(), this::createSlabItemTable);
        add(EmberforgeBlocks.BRONZE_DOOR.get(), this::createDoorTable);
        add(EmberforgeBlocks.EMBER_ORE.get(), b -> createOreDrop(b, ModItems.RAW_EMBER_ORE.get()));
        com.crownfall.registry.SunkenBlocks.dropSelf().forEach(b -> dropSelf(b.get()));
        com.crownfall.registry.NecropolisBlocks.dropSelf().forEach(b -> dropSelf(b.get()));
        add(com.crownfall.registry.NecropolisBlocks.BONE_BRICK_SLAB.get(), this::createSlabItemTable);
        add(com.crownfall.registry.NecropolisBlocks.TOMB_SLATE_TILE_SLAB.get(), this::createSlabItemTable);
        add(com.crownfall.registry.SunkenBlocks.DROWNED_MARBLE_BRICK_SLAB.get(), this::createSlabItemTable);
        add(com.crownfall.registry.SunkenBlocks.CORAL_STONE_BRICK_SLAB.get(), this::createSlabItemTable);
        dropWhenSilkTouch(com.crownfall.registry.SunkenBlocks.SEA_GLASS.get());
        dropWhenSilkTouch(com.crownfall.registry.SunkenBlocks.SEA_GLASS_PANE.get());
        dropSelf(com.crownfall.registry.SunkenBlocks.GLOWING_KELP.get());
        dropOther(com.crownfall.registry.SunkenBlocks.GLOWING_KELP_PLANT.get(), com.crownfall.registry.SunkenBlocks.GLOWING_KELP.get());
        add(com.crownfall.registry.SunkenBlocks.BARNACLE_CRUST.get(), b -> createMultifaceBlockDrops(b, HAS_SHEARS));
    }

    /** Shattered Sky, Throne Realm, tier ores and storage blocks, portals. */
    private void dimensions() {
        com.crownfall.registry.SkyBlocks.dropSelf().forEach(b -> dropSelf(b.get()));
        dropWhenSilkTouch(com.crownfall.registry.SkyBlocks.STORM_GLASS.get());
        dropWhenSilkTouch(com.crownfall.registry.SkyBlocks.STORM_GLASS_PANE.get());
        add(com.crownfall.registry.SkyBlocks.SKYGLASS_ORE.get(), b -> multiOre(b, ModItems.SKYGLASS_SHARD.get(), 1.0f, 3.0f));
        com.crownfall.registry.ThroneBlocks.dropSelf().forEach(b -> dropSelf(b.get()));
        com.crownfall.registry.MaterialBlocks.dropSelf().forEach(b -> dropSelf(b.get()));
        add(com.crownfall.registry.MaterialBlocks.SEA_GLASS_ORE.get(), b -> multiOre(b, com.crownfall.registry.SunkenBlocks.SEA_GLASS.get().asItem(), 1.0f, 3.0f));
        add(com.crownfall.registry.MaterialBlocks.ABYSSAL_IRON_ORE.get(), b -> createOreDrop(b, com.crownfall.registry.MaterialItems.RAW_ABYSSAL_IRON.get()));
        for (var t : com.crownfall.registry.PortalBlocks.all()) {
            dropSelf(t.frame.get());
        }
    }

    private net.minecraft.world.level.storage.loot.LootTable.Builder multiOre(Block b, net.minecraft.world.item.Item item, float min, float max) {
        return createSilkTouchDispatchTable(b, applyExplosionDecay(b, net.minecraft.world.level.storage.loot.entries.LootItem.lootTableItem(item)
                .apply(net.minecraft.world.level.storage.loot.functions.SetItemCountFunction.setCount(
                        net.minecraft.world.level.storage.loot.providers.number.UniformGenerator.between(min, max)))
                .apply(net.minecraft.world.level.storage.loot.functions.ApplyBonusCount.addOreBonusCount(net.minecraft.world.item.enchantment.Enchantments.BLOCK_FORTUNE))));
    }

    private void verdant() {
        for (var b : java.util.List.of(VerdantBlocks.ANCIENTWOOD_LOG, VerdantBlocks.STRIPPED_ANCIENTWOOD_LOG, VerdantBlocks.ANCIENTWOOD_WOOD, VerdantBlocks.STRIPPED_ANCIENTWOOD_WOOD,
                VerdantBlocks.ANCIENTWOOD_PLANKS, VerdantBlocks.ANCIENTWOOD_STAIRS, VerdantBlocks.ANCIENTWOOD_FENCE, VerdantBlocks.ANCIENTWOOD_FENCE_GATE, VerdantBlocks.ANCIENTWOOD_TRAPDOOR,
                VerdantBlocks.ANCIENTWOOD_SAPLING, VerdantBlocks.ELVEN_MARBLE, VerdantBlocks.POLISHED_ELVEN_MARBLE, VerdantBlocks.POLISHED_ELVEN_MARBLE_STAIRS, VerdantBlocks.ELVEN_MARBLE_BRICKS,
                VerdantBlocks.ELVEN_MARBLE_BRICK_STAIRS, VerdantBlocks.ELVEN_MARBLE_BRICK_WALL, VerdantBlocks.CRACKED_ELVEN_MARBLE_BRICKS, VerdantBlocks.MOSSY_ELVEN_MARBLE_BRICKS,
                VerdantBlocks.CHISELED_ELVEN_MARBLE, VerdantBlocks.ELVEN_MARBLE_PILLAR, VerdantBlocks.GLOWCAP_MOSS, VerdantBlocks.GLOWCAP_MOSS_CARPET, VerdantBlocks.GLOWCAP_MUSHROOM, VerdantBlocks.STARBLOOM,
                VerdantBlocks.GLOWCAP_STEM)) {
            dropSelf(b.get());
        }
        for (var b : java.util.List.of(VerdantBlocks.ANCIENTWOOD_SLAB, VerdantBlocks.POLISHED_ELVEN_MARBLE_SLAB, VerdantBlocks.ELVEN_MARBLE_BRICK_SLAB)) {
            add(b.get(), this::createSlabItemTable);
        }
        add(VerdantBlocks.ANCIENTWOOD_DOOR.get(), this::createDoorTable);
        add(VerdantBlocks.ANCIENTWOOD_LEAVES.get(), b -> createLeavesDrops(b, VerdantBlocks.ANCIENTWOOD_SAPLING.get(), 0.04f, 0.05f, 0.0625f, 0.083f, 0.1f));
        dropPottedContents(VerdantBlocks.POTTED_ANCIENTWOOD_SAPLING.get());
        dropPottedContents(VerdantBlocks.POTTED_GLOWCAP_MUSHROOM.get());
        dropPottedContents(VerdantBlocks.POTTED_STARBLOOM.get());
        add(VerdantBlocks.GLOWCAP_CAP_BLOCK.get(), b -> createMushroomBlockDrop(b, VerdantBlocks.GLOWCAP_MUSHROOM.get()));
        add(VerdantBlocks.WILLOW_VINES.get(), createShearsOnlyDrop(VerdantBlocks.WILLOW_VINES.get()));
        add(VerdantBlocks.WILLOW_VINES_PLANT.get(), createShearsOnlyDrop(VerdantBlocks.WILLOW_VINES.get()));
        add(VerdantBlocks.SILVERFERN.get(), b -> createSinglePropConditionTable(b, net.minecraft.world.level.block.DoublePlantBlock.HALF,
                net.minecraft.world.level.block.state.properties.DoubleBlockHalf.LOWER));
    }

    @Override
    protected Iterable<Block> getKnownBlocks() {
        return ModBlocks.all().stream().map(r -> (Block) r.get()).toList();
    }
}
