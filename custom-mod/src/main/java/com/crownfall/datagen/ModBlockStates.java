package com.crownfall.datagen;

import com.crownfall.registry.EmberforgeBlocks;

import com.crownfall.Crownfall;
import com.crownfall.block.EffigyBlock;
import com.crownfall.block.PropBlock;
import com.crownfall.block.SunShrineBlock;
import com.crownfall.registry.ModBlocks;
import com.crownfall.registry.VerdantBlocks;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.block.state.properties.BedPart;
import net.minecraftforge.client.model.generators.BlockStateProvider;
import net.minecraftforge.client.model.generators.ConfiguredModel;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;

/** Blockstates and the few generated block models (the props use the designer's models as they are). */
public class ModBlockStates extends BlockStateProvider {

    public ModBlockStates(PackOutput out, ExistingFileHelper files) {
        super(out, Crownfall.MOD_ID, files);
    }

    private ModelFile existing(String name) {
        return models().getExistingFile(modLoc("block/" + name));
    }

    @Override
    protected void registerStatesAndModels() {
        // Sun shrine: the clean model, and a copy with the cursed texture.
        ModelFile clean = existing("sun_shrine");
        ModelFile cursed = models().withExistingParent("sun_shrine_cursed", modLoc("block/sun_shrine"))
                .texture("0", modLoc("block/sun_shrine_cursed")).texture("particle", modLoc("block/sun_shrine_cursed"));
        horizontalBlock(ModBlocks.SUN_SHRINE.get(), s -> s.getValue(SunShrineBlock.CURSED) ? cursed : clean);
        simpleBlockItem(ModBlocks.SUN_SHRINE.get(), clean);

        for (var prop : java.util.List.of(ModBlocks.CANDELABRUM, ModBlocks.RELIQUARY, ModBlocks.GREAT_BELL_CRACKED)) {
            ModelFile model = existing(prop.getId().getPath());
            horizontalBlock(prop.get(), model);
            simpleBlockItem(prop.get(), model);
        }

        ModelFile head = existing("knight_effigy_head");
        ModelFile foot = existing("knight_effigy_foot");
        horizontalBlock(ModBlocks.KNIGHT_EFFIGY.get(), s -> s.getValue(EffigyBlock.PART) == BedPart.HEAD ? head : foot);
        simpleBlockItem(ModBlocks.KNIGHT_EFFIGY.get(), head);

        ModelFile glass = models().cubeAll("sunglass", modLoc("block/sunglass")).renderType("translucent");
        simpleBlock(ModBlocks.SUNGLASS.get(), glass);
        simpleBlockItem(ModBlocks.SUNGLASS.get(), glass);
        paneBlockWithRenderType(ModBlocks.SUNGLASS_PANE.get(), modLoc("block/sunglass"), modLoc("block/sunglass_pane_top"), "translucent");
        itemModels().withExistingParent("sunglass_pane", mcLoc("item/generated")).texture("layer0", modLoc("block/sunglass"));
        verdant();
        emberforge();
    }

    private void emberforge() {
        cube(EmberforgeBlocks.BASALT_BRICKS.get(), "basalt_bricks");
        stairsBlock(EmberforgeBlocks.BASALT_BRICK_STAIRS.get(), tex("basalt_bricks"));
        simpleBlockItem(EmberforgeBlocks.BASALT_BRICK_STAIRS.get(), models().getExistingFile(modLoc("block/basalt_brick_stairs")));
        slabBlock(EmberforgeBlocks.BASALT_BRICK_SLAB.get(), modLoc("block/basalt_bricks"), tex("basalt_bricks"));
        simpleBlockItem(EmberforgeBlocks.BASALT_BRICK_SLAB.get(), models().getExistingFile(modLoc("block/basalt_brick_slab")));
        wallBlock(EmberforgeBlocks.BASALT_BRICK_WALL.get(), tex("basalt_bricks"));
        itemModels().wallInventory("basalt_brick_wall", tex("basalt_bricks"));
        cube(EmberforgeBlocks.CRACKED_BASALT_BRICKS.get(), "cracked_basalt_bricks");
        cube(EmberforgeBlocks.BASALT_TILES.get(), "basalt_tiles");
        cube(EmberforgeBlocks.CHISELED_BASALT.get(), "chiseled_basalt");
        axisBlock(EmberforgeBlocks.BASALT_PILLAR.get(), tex("basalt_pillar"), tex("basalt_pillar_top"));
        simpleBlockItem(EmberforgeBlocks.BASALT_PILLAR.get(), models().getExistingFile(modLoc("block/basalt_pillar")));
        cube(EmberforgeBlocks.POLISHED_BASALT_FLOOR.get(), "polished_basalt_floor");
        cube(EmberforgeBlocks.BRONZE_BLOCK.get(), "bronze_block");
        cube(EmberforgeBlocks.TARNISHED_BRONZE_BLOCK.get(), "tarnished_bronze_block");
        ModelFile grille = models().cubeAll("bronze_grille", tex("bronze_grille")).renderType("cutout");
        simpleBlock(EmberforgeBlocks.BRONZE_GRILLE.get(), grille);
        simpleBlockItem(EmberforgeBlocks.BRONZE_GRILLE.get(), grille);
        cube(EmberforgeBlocks.BRONZE_TRIM.get(), "bronze_trim");
        doorBlockWithRenderType(EmberforgeBlocks.BRONZE_DOOR.get(), tex("bronze_door_bottom"), tex("bronze_door_top"), "cutout");
        itemModels().withExistingParent("bronze_door", mcLoc("item/generated")).texture("layer0", tex("bronze_door_top"));
        cube(EmberforgeBlocks.EMBER_ORE.get(), "ember_ore");
        cube(EmberforgeBlocks.FORGE_SLAG.get(), "forge_slag");
    }

    private net.minecraft.resources.ResourceLocation tex(String name) { return modLoc("block/" + name); }

    private void cube(net.minecraft.world.level.block.Block b, String texture) {
        ModelFile m = models().cubeAll(name(b), tex(texture));
        simpleBlock(b, m);
        simpleBlockItem(b, m);
    }

    private String name(net.minecraft.world.level.block.Block b) {
        return net.minecraftforge.registries.ForgeRegistries.BLOCKS.getKey(b).getPath();
    }

    /** A cross-shaped plant with a flat item icon of the same texture. */
    private void cross(net.minecraft.world.level.block.Block b, String texture) {
        simpleBlock(b, models().cross(name(b), tex(texture)).renderType("cutout"));
        itemModels().withExistingParent(name(b), mcLoc("item/generated")).texture("layer0", tex(texture));
    }

    private void potted(net.minecraft.world.level.block.Block b, String plantTexture) {
        simpleBlock(b, models().withExistingParent(name(b), mcLoc("block/flower_pot_cross")).texture("plant", tex(plantTexture)).renderType("cutout"));
    }

    private void verdant() {
        // Ancientwood
        logBlock(VerdantBlocks.ANCIENTWOOD_LOG.get());
        simpleBlockItem(VerdantBlocks.ANCIENTWOOD_LOG.get(), models().getExistingFile(modLoc("block/ancientwood_log")));
        logBlock(VerdantBlocks.STRIPPED_ANCIENTWOOD_LOG.get());
        simpleBlockItem(VerdantBlocks.STRIPPED_ANCIENTWOOD_LOG.get(), models().getExistingFile(modLoc("block/stripped_ancientwood_log")));
        axisBlock(VerdantBlocks.ANCIENTWOOD_WOOD.get(), tex("ancientwood_log"), tex("ancientwood_log"));
        simpleBlockItem(VerdantBlocks.ANCIENTWOOD_WOOD.get(), models().getExistingFile(modLoc("block/ancientwood_wood")));
        axisBlock(VerdantBlocks.STRIPPED_ANCIENTWOOD_WOOD.get(), tex("stripped_ancientwood_log"), tex("stripped_ancientwood_log"));
        simpleBlockItem(VerdantBlocks.STRIPPED_ANCIENTWOOD_WOOD.get(), models().getExistingFile(modLoc("block/stripped_ancientwood_wood")));
        cube(VerdantBlocks.ANCIENTWOOD_PLANKS.get(), "ancientwood_planks");
        stairsBlock(VerdantBlocks.ANCIENTWOOD_STAIRS.get(), tex("ancientwood_planks"));
        simpleBlockItem(VerdantBlocks.ANCIENTWOOD_STAIRS.get(), models().getExistingFile(modLoc("block/ancientwood_stairs")));
        slabBlock(VerdantBlocks.ANCIENTWOOD_SLAB.get(), tex("ancientwood_planks"), tex("ancientwood_planks"));
        simpleBlockItem(VerdantBlocks.ANCIENTWOOD_SLAB.get(), models().getExistingFile(modLoc("block/ancientwood_slab")));
        fenceBlock(VerdantBlocks.ANCIENTWOOD_FENCE.get(), tex("ancientwood_planks"));
        itemModels().fenceInventory("ancientwood_fence", tex("ancientwood_planks"));
        fenceGateBlock(VerdantBlocks.ANCIENTWOOD_FENCE_GATE.get(), tex("ancientwood_planks"));
        simpleBlockItem(VerdantBlocks.ANCIENTWOOD_FENCE_GATE.get(), models().getExistingFile(modLoc("block/ancientwood_fence_gate")));
        doorBlockWithRenderType(VerdantBlocks.ANCIENTWOOD_DOOR.get(), tex("ancientwood_door_bottom"), tex("ancientwood_door_top"), "cutout");
        itemModels().withExistingParent("ancientwood_door", mcLoc("item/generated")).texture("layer0", tex("ancientwood_door_top"));
        trapdoorBlockWithRenderType(VerdantBlocks.ANCIENTWOOD_TRAPDOOR.get(), tex("ancientwood_trapdoor"), true, "cutout");
        simpleBlockItem(VerdantBlocks.ANCIENTWOOD_TRAPDOOR.get(), models().getExistingFile(modLoc("block/ancientwood_trapdoor_bottom")));
        ModelFile leaves = models().withExistingParent("ancientwood_leaves", mcLoc("block/leaves")).texture("all", tex("ancientwood_leaves"))
                .renderType("cutout_mipped");
        simpleBlock(VerdantBlocks.ANCIENTWOOD_LEAVES.get(), leaves);
        simpleBlockItem(VerdantBlocks.ANCIENTWOOD_LEAVES.get(), leaves);
        cross(VerdantBlocks.ANCIENTWOOD_SAPLING.get(), "ancientwood_sapling");
        potted(VerdantBlocks.POTTED_ANCIENTWOOD_SAPLING.get(), "ancientwood_sapling");

        // Elven marble
        cube(VerdantBlocks.ELVEN_MARBLE.get(), "elven_marble");
        cube(VerdantBlocks.POLISHED_ELVEN_MARBLE.get(), "polished_elven_marble");
        stairsBlock(VerdantBlocks.POLISHED_ELVEN_MARBLE_STAIRS.get(), tex("polished_elven_marble"));
        simpleBlockItem(VerdantBlocks.POLISHED_ELVEN_MARBLE_STAIRS.get(), models().getExistingFile(modLoc("block/polished_elven_marble_stairs")));
        slabBlock(VerdantBlocks.POLISHED_ELVEN_MARBLE_SLAB.get(), tex("polished_elven_marble"), tex("polished_elven_marble"));
        simpleBlockItem(VerdantBlocks.POLISHED_ELVEN_MARBLE_SLAB.get(), models().getExistingFile(modLoc("block/polished_elven_marble_slab")));
        cube(VerdantBlocks.ELVEN_MARBLE_BRICKS.get(), "elven_marble_bricks");
        stairsBlock(VerdantBlocks.ELVEN_MARBLE_BRICK_STAIRS.get(), tex("elven_marble_bricks"));
        simpleBlockItem(VerdantBlocks.ELVEN_MARBLE_BRICK_STAIRS.get(), models().getExistingFile(modLoc("block/elven_marble_brick_stairs")));
        slabBlock(VerdantBlocks.ELVEN_MARBLE_BRICK_SLAB.get(), tex("elven_marble_bricks"), tex("elven_marble_bricks"));
        simpleBlockItem(VerdantBlocks.ELVEN_MARBLE_BRICK_SLAB.get(), models().getExistingFile(modLoc("block/elven_marble_brick_slab")));
        wallBlock(VerdantBlocks.ELVEN_MARBLE_BRICK_WALL.get(), tex("elven_marble_bricks"));
        itemModels().wallInventory("elven_marble_brick_wall", tex("elven_marble_bricks"));
        cube(VerdantBlocks.CRACKED_ELVEN_MARBLE_BRICKS.get(), "cracked_elven_marble_bricks");
        cube(VerdantBlocks.MOSSY_ELVEN_MARBLE_BRICKS.get(), "mossy_elven_marble_bricks");
        cube(VerdantBlocks.CHISELED_ELVEN_MARBLE.get(), "chiseled_elven_marble");
        axisBlock(VerdantBlocks.ELVEN_MARBLE_PILLAR.get(), tex("elven_marble_pillar"), tex("elven_marble_pillar_top"));
        simpleBlockItem(VerdantBlocks.ELVEN_MARBLE_PILLAR.get(), models().getExistingFile(modLoc("block/elven_marble_pillar")));

        // Glowcap
        cube(VerdantBlocks.GLOWCAP_MOSS.get(), "glowcap_moss");
        ModelFile carpet = models().carpet("glowcap_moss_carpet", tex("glowcap_moss"));
        simpleBlock(VerdantBlocks.GLOWCAP_MOSS_CARPET.get(), carpet);
        simpleBlockItem(VerdantBlocks.GLOWCAP_MOSS_CARPET.get(), carpet);
        cross(VerdantBlocks.GLOWCAP_MUSHROOM.get(), "glowcap_mushroom");
        potted(VerdantBlocks.POTTED_GLOWCAP_MUSHROOM.get(), "glowcap_mushroom");
        cube(VerdantBlocks.GLOWCAP_CAP_BLOCK.get(), "glowcap_cap_block");
        cube(VerdantBlocks.GLOWCAP_STEM.get(), "glowcap_stem");

        // Plants
        cross(VerdantBlocks.STARBLOOM.get(), "starbloom");
        potted(VerdantBlocks.POTTED_STARBLOOM.get(), "starbloom");
        cross(VerdantBlocks.WILLOW_VINES.get(), "willow_vines");
        simpleBlock(VerdantBlocks.WILLOW_VINES_PLANT.get(), models().cross("willow_vines_plant", tex("willow_vines_plant")).renderType("cutout"));
        ModelFile fernTop = models().cross("silverfern_top", tex("silverfern_top")).renderType("cutout");
        ModelFile fernBottom = models().cross("silverfern_bottom", tex("silverfern_bottom")).renderType("cutout");
        getVariantBuilder(VerdantBlocks.SILVERFERN.get()).forAllStates(s -> ConfiguredModel.builder()
                .modelFile(s.getValue(net.minecraft.world.level.block.DoublePlantBlock.HALF) == net.minecraft.world.level.block.state.properties.DoubleBlockHalf.UPPER
                        ? fernTop : fernBottom).build());
        itemModels().withExistingParent("silverfern", mcLoc("item/generated")).texture("layer0", tex("silverfern_top"));
    }
}
