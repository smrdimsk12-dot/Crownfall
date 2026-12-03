package com.crownfall.datagen;

import com.crownfall.registry.EmberforgeBlocks;
import com.crownfall.registry.SunkenBlocks;
import com.crownfall.registry.NecropolisBlocks;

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
        {
            var board = com.crownfall.registry.EndgameItems.BOUNTY_BOARD.get();
            ModelFile model = models().orientable("bounty_board", modLoc("block/bounty_board_side"), modLoc("block/bounty_board"), modLoc("block/bounty_board_top"));
            horizontalBlock(board, model);
            simpleBlockItem(board, model);
        }
        verdant();
        emberforge();
        sunken();
        necropolis();
        sky();
        throne();
        materials();
        portals();
    }

    private void necropolis() {
        cube(NecropolisBlocks.BONE_BRICK.get(), "bone_brick");
        stairsBlock(NecropolisBlocks.BONE_BRICK_STAIRS.get(), tex("bone_brick"));
        simpleBlockItem(NecropolisBlocks.BONE_BRICK_STAIRS.get(), models().getExistingFile(modLoc("block/bone_brick_stairs")));
        slabBlock(NecropolisBlocks.BONE_BRICK_SLAB.get(), modLoc("block/bone_brick"), tex("bone_brick"));
        simpleBlockItem(NecropolisBlocks.BONE_BRICK_SLAB.get(), models().getExistingFile(modLoc("block/bone_brick_slab")));
        wallBlock(NecropolisBlocks.BONE_BRICK_WALL.get(), tex("bone_brick"));
        itemModels().wallInventory("bone_brick_wall", tex("bone_brick"));
        cube(NecropolisBlocks.CRACKED_BONE_BRICK.get(), "cracked_bone_brick");
        cube(NecropolisBlocks.CHISELED_BONE_BRICK.get(), "chiseled_bone_brick");
        axisBlock(NecropolisBlocks.BONE_BRICK_PILLAR.get(), tex("bone_brick_pillar"), tex("bone_brick_pillar_top"));
        simpleBlockItem(NecropolisBlocks.BONE_BRICK_PILLAR.get(), models().getExistingFile(modLoc("block/bone_brick_pillar")));
        cube(NecropolisBlocks.POLISHED_BONE_BRICK.get(), "polished_bone_brick");
        cube(NecropolisBlocks.TOMB_SLATE.get(), "tomb_slate");
        cube(NecropolisBlocks.TOMB_SLATE_TILES.get(), "tomb_slate_tiles");
        stairsBlock(NecropolisBlocks.TOMB_SLATE_TILE_STAIRS.get(), tex("tomb_slate_tiles"));
        simpleBlockItem(NecropolisBlocks.TOMB_SLATE_TILE_STAIRS.get(), models().getExistingFile(modLoc("block/tomb_slate_tile_stairs")));
        slabBlock(NecropolisBlocks.TOMB_SLATE_TILE_SLAB.get(), modLoc("block/tomb_slate_tiles"), tex("tomb_slate_tiles"));
        simpleBlockItem(NecropolisBlocks.TOMB_SLATE_TILE_SLAB.get(), models().getExistingFile(modLoc("block/tomb_slate_tile_slab")));
        cube(NecropolisBlocks.POLISHED_TOMB_SLATE.get(), "polished_tomb_slate");
        cube(NecropolisBlocks.CHISELED_TOMB_SLATE.get(), "chiseled_tomb_slate");
        cube(NecropolisBlocks.GILDED_TOMB_SLATE.get(), "gilded_tomb_slate");
        cube(NecropolisBlocks.CRYPT_LIGHT.get(), "crypt_light");
        ModelFile standing = models().withExistingParent("crypt_lantern_block", mcLoc("block/template_lantern"))
                .texture("lantern", tex("crypt_lantern_block")).renderType("cutout");
        ModelFile hanging = models().withExistingParent("crypt_lantern_block_hanging", mcLoc("block/template_hanging_lantern"))
                .texture("lantern", tex("crypt_lantern_block")).renderType("cutout");
        getVariantBuilder(NecropolisBlocks.CRYPT_LANTERN.get()).forAllStatesExcept(s -> ConfiguredModel.builder()
                .modelFile(s.getValue(net.minecraft.world.level.block.LanternBlock.HANGING) ? hanging : standing).build(),
                net.minecraft.world.level.block.LanternBlock.WATERLOGGED);
        itemModels().withExistingParent("crypt_lantern_block", mcLoc("item/generated")).texture("layer0", tex("crypt_lantern_block"));
        ModelFile moss = models().carpet("grave_moss", tex("grave_moss"));
        simpleBlock(NecropolisBlocks.GRAVE_MOSS.get(), moss);
        simpleBlockItem(NecropolisBlocks.GRAVE_MOSS.get(), moss);
        cross(NecropolisBlocks.GRAVE_BLOOM.get(), "grave_bloom");
    }

    private void sunken() {
        cube(SunkenBlocks.DROWNED_MARBLE.get(), "drowned_marble");
        cube(SunkenBlocks.DROWNED_MARBLE_BRICKS.get(), "drowned_marble_bricks");
        stairsBlock(SunkenBlocks.DROWNED_MARBLE_BRICK_STAIRS.get(), tex("drowned_marble_bricks"));
        simpleBlockItem(SunkenBlocks.DROWNED_MARBLE_BRICK_STAIRS.get(), models().getExistingFile(modLoc("block/drowned_marble_brick_stairs")));
        slabBlock(SunkenBlocks.DROWNED_MARBLE_BRICK_SLAB.get(), modLoc("block/drowned_marble_bricks"), tex("drowned_marble_bricks"));
        simpleBlockItem(SunkenBlocks.DROWNED_MARBLE_BRICK_SLAB.get(), models().getExistingFile(modLoc("block/drowned_marble_brick_slab")));
        wallBlock(SunkenBlocks.DROWNED_MARBLE_BRICK_WALL.get(), tex("drowned_marble_bricks"));
        itemModels().wallInventory("drowned_marble_brick_wall", tex("drowned_marble_bricks"));
        cube(SunkenBlocks.BARNACLED_DROWNED_MARBLE_BRICKS.get(), "barnacled_drowned_marble_bricks");
        cube(SunkenBlocks.CHISELED_DROWNED_MARBLE.get(), "chiseled_drowned_marble");
        axisBlock(SunkenBlocks.DROWNED_MARBLE_PILLAR.get(), tex("drowned_marble_pillar"), tex("drowned_marble_pillar_top"));
        simpleBlockItem(SunkenBlocks.DROWNED_MARBLE_PILLAR.get(), models().getExistingFile(modLoc("block/drowned_marble_pillar")));
        cube(SunkenBlocks.DROWNED_MARBLE_TILES.get(), "drowned_marble_tiles");
        cube(SunkenBlocks.CORAL_STONE.get(), "coral_stone");
        cube(SunkenBlocks.CORAL_STONE_BRICKS.get(), "coral_stone_bricks");
        stairsBlock(SunkenBlocks.CORAL_STONE_BRICK_STAIRS.get(), tex("coral_stone_bricks"));
        simpleBlockItem(SunkenBlocks.CORAL_STONE_BRICK_STAIRS.get(), models().getExistingFile(modLoc("block/coral_stone_brick_stairs")));
        slabBlock(SunkenBlocks.CORAL_STONE_BRICK_SLAB.get(), modLoc("block/coral_stone_bricks"), tex("coral_stone_bricks"));
        simpleBlockItem(SunkenBlocks.CORAL_STONE_BRICK_SLAB.get(), models().getExistingFile(modLoc("block/coral_stone_brick_slab")));
        cube(SunkenBlocks.POLISHED_CORAL_STONE.get(), "polished_coral_stone");
        cube(SunkenBlocks.SEA_GLASS.get(), "sea_glass");
        paneBlockWithRenderType(SunkenBlocks.SEA_GLASS_PANE.get(), tex("sea_glass_pane"), tex("sea_glass_pane_top"), "cutout");
        itemModels().withExistingParent("sea_glass_pane", mcLoc("item/generated")).texture("layer0", tex("sea_glass_pane"));
        cross(SunkenBlocks.GLOWING_KELP.get(), "glowing_kelp");
        simpleBlock(SunkenBlocks.GLOWING_KELP_PLANT.get(), models().cross("glowing_kelp_plant", tex("glowing_kelp_plant")).renderType("cutout"));
        cross(SunkenBlocks.SEA_ANEMONE.get(), "sea_anemone");
        // Barnacle crust: one face model per side, like glow lichen.
        ModelFile crust = models().withExistingParent("barnacle_crust", mcLoc("block/glow_lichen"))
                .texture("glow_lichen", tex("barnacle_crust")).texture("particle", tex("barnacle_crust")).renderType("cutout");
        var multipart = getMultipartBuilder(SunkenBlocks.BARNACLE_CRUST.get());
        multipart.part().modelFile(crust).addModel().condition(net.minecraft.world.level.block.state.properties.BlockStateProperties.NORTH, true).end();
        multipart.part().modelFile(crust).rotationY(90).uvLock(true).addModel().condition(net.minecraft.world.level.block.state.properties.BlockStateProperties.EAST, true).end();
        multipart.part().modelFile(crust).rotationY(180).uvLock(true).addModel().condition(net.minecraft.world.level.block.state.properties.BlockStateProperties.SOUTH, true).end();
        multipart.part().modelFile(crust).rotationY(270).uvLock(true).addModel().condition(net.minecraft.world.level.block.state.properties.BlockStateProperties.WEST, true).end();
        multipart.part().modelFile(crust).rotationX(270).uvLock(true).addModel().condition(net.minecraft.world.level.block.state.properties.BlockStateProperties.UP, true).end();
        multipart.part().modelFile(crust).rotationX(90).uvLock(true).addModel().condition(net.minecraft.world.level.block.state.properties.BlockStateProperties.DOWN, true).end();
        itemModels().withExistingParent("barnacle_crust", mcLoc("item/generated")).texture("layer0", tex("barnacle_crust"));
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

    private void sky() {
        for (var b : java.util.List.of(com.crownfall.registry.SkyBlocks.SKY_MARBLE, com.crownfall.registry.SkyBlocks.SKY_MARBLE_BRICKS,
                com.crownfall.registry.SkyBlocks.CRACKED_SKY_MARBLE_BRICKS, com.crownfall.registry.SkyBlocks.CHISELED_SKY_MARBLE,
                com.crownfall.registry.SkyBlocks.SKY_MARBLE_TILES, com.crownfall.registry.SkyBlocks.GILDED_SKY_BRICKS, com.crownfall.registry.SkyBlocks.STORM_GLASS,
                com.crownfall.registry.SkyBlocks.CLOUDSTONE, com.crownfall.registry.SkyBlocks.CLOUDSTONE_BRICKS, com.crownfall.registry.SkyBlocks.SKYGLASS_ORE,
                com.crownfall.registry.SkyBlocks.SKYGLASS_BLOCK)) {
            cube(b.get(), b.getId().getPath());
        }
        axisBlock(com.crownfall.registry.SkyBlocks.SKY_MARBLE_PILLAR.get(), tex("sky_marble_pillar"), tex("sky_marble_pillar_top"));
        simpleBlockItem(com.crownfall.registry.SkyBlocks.SKY_MARBLE_PILLAR.get(), models().getExistingFile(modLoc("block/sky_marble_pillar")));
        ModelFile mossy = models().cubeBottomTop("mossy_cloudstone", tex("mossy_cloudstone"), tex("cloudstone"), tex("sky_moss"));
        simpleBlock(com.crownfall.registry.SkyBlocks.MOSSY_CLOUDSTONE.get(), mossy);
        simpleBlockItem(com.crownfall.registry.SkyBlocks.MOSSY_CLOUDSTONE.get(), mossy);
        paneBlockWithRenderType(com.crownfall.registry.SkyBlocks.STORM_GLASS_PANE.get(), tex("storm_glass_pane"), tex("storm_glass_pane_top"), "cutout");
        itemModels().withExistingParent("storm_glass_pane", mcLoc("item/generated")).texture("layer0", tex("storm_glass_pane"));
        ModelFile moss = models().carpet("sky_moss", tex("sky_moss"));
        simpleBlock(com.crownfall.registry.SkyBlocks.SKY_MOSS.get(), moss);
        simpleBlockItem(com.crownfall.registry.SkyBlocks.SKY_MOSS.get(), moss);
        cross(com.crownfall.registry.SkyBlocks.WINDFLOWER.get(), "windflower");
    }

    private void throne() {
        for (var b : java.util.List.of(com.crownfall.registry.ThroneBlocks.THRONE_STONE, com.crownfall.registry.ThroneBlocks.THRONE_STONE_BRICKS,
                com.crownfall.registry.ThroneBlocks.CRACKED_THRONE_STONE_BRICKS, com.crownfall.registry.ThroneBlocks.CHISELED_THRONE_STONE,
                com.crownfall.registry.ThroneBlocks.ECLIPSE_THRONE_STONE, com.crownfall.registry.ThroneBlocks.HOLLOW_OBSIDIAN,
                com.crownfall.registry.ThroneBlocks.POLISHED_HOLLOW_OBSIDIAN, com.crownfall.registry.ThroneBlocks.THRONE_GOLD_BLOCK,
                com.crownfall.registry.ThroneBlocks.THRONE_GOLD_TRIM)) {
            cube(b.get(), b.getId().getPath());
        }
        axisBlock(com.crownfall.registry.ThroneBlocks.THRONE_STONE_PILLAR.get(), tex("throne_stone_pillar"), tex("throne_stone_pillar_top"));
        simpleBlockItem(com.crownfall.registry.ThroneBlocks.THRONE_STONE_PILLAR.get(), models().getExistingFile(modLoc("block/throne_stone_pillar")));
        ModelFile brazier = models().cubeBottomTop("eclipse_brazier", tex("eclipse_brazier"), tex("eclipse_brazier"), tex("eclipse_brazier_top"));
        simpleBlock(com.crownfall.registry.ThroneBlocks.ECLIPSE_BRAZIER.get(), brazier);
        simpleBlockItem(com.crownfall.registry.ThroneBlocks.ECLIPSE_BRAZIER.get(), brazier);
        ModelFile standing = models().withExistingParent("eclipse_lantern", mcLoc("block/template_lantern"))
                .texture("lantern", tex("eclipse_lantern")).renderType("cutout");
        ModelFile hanging = models().withExistingParent("eclipse_lantern_hanging", mcLoc("block/template_hanging_lantern"))
                .texture("lantern", tex("eclipse_lantern")).renderType("cutout");
        getVariantBuilder(com.crownfall.registry.ThroneBlocks.ECLIPSE_LANTERN.get()).forAllStatesExcept(s -> ConfiguredModel.builder()
                .modelFile(s.getValue(net.minecraft.world.level.block.LanternBlock.HANGING) ? hanging : standing).build(),
                net.minecraft.world.level.block.LanternBlock.WATERLOGGED);
        itemModels().withExistingParent("eclipse_lantern", mcLoc("item/generated")).texture("layer0", tex("eclipse_lantern"));
        ModelFile petals = models().carpet("ashen_petals", tex("ashen_petals")).renderType("cutout");
        simpleBlock(com.crownfall.registry.ThroneBlocks.ASHEN_PETALS.get(), petals);
        simpleBlockItem(com.crownfall.registry.ThroneBlocks.ASHEN_PETALS.get(), petals);
        cross(com.crownfall.registry.ThroneBlocks.OATH_THORN.get(), "oath_thorn");
    }

    private void materials() {
        for (var b : com.crownfall.registry.MaterialBlocks.dropSelf()) cube(b.get(), b.getId().getPath());
        cube(com.crownfall.registry.MaterialBlocks.SEA_GLASS_ORE.get(), "sea_glass_ore");
        cube(com.crownfall.registry.MaterialBlocks.ABYSSAL_IRON_ORE.get(), "abyssal_iron_ore");
    }

    private void portals() {
        for (var t : com.crownfall.registry.PortalBlocks.all()) {
            String frame = name(t.frame.get());
            if (t == com.crownfall.registry.PortalBlocks.THRONE_GATE) {
                cube((net.minecraft.world.level.block.Block) t.frame.get(), "eclipse_throne_stone");
            } else {
                ModelFile m = models().cubeColumn(frame, tex(frame), tex(frame + "_top"));
                simpleBlock((net.minecraft.world.level.block.Block) t.frame.get(), m);
                simpleBlockItem((net.minecraft.world.level.block.Block) t.frame.get(), m);
            }
            net.minecraft.world.level.block.Block portal = (net.minecraft.world.level.block.Block) t.portal.get();
            String pn = name(portal);
            ModelFile ns = models().withExistingParent(pn + "_ns", mcLoc("block/nether_portal_ns"))
                    .texture("portal", tex(pn)).texture("particle", tex(pn)).renderType("translucent");
            ModelFile ew = models().withExistingParent(pn + "_ew", mcLoc("block/nether_portal_ew"))
                    .texture("portal", tex(pn)).texture("particle", tex(pn)).renderType("translucent");
            getVariantBuilder(portal).forAllStates(s -> ConfiguredModel.builder()
                    .modelFile(s.getValue(com.crownfall.portal.DimensionPortalBlock.AXIS) == net.minecraft.core.Direction.Axis.X ? ns : ew).build());
        }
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
