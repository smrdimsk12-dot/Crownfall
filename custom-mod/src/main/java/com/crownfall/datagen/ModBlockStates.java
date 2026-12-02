package com.crownfall.datagen;

import com.crownfall.Crownfall;
import com.crownfall.block.EffigyBlock;
import com.crownfall.block.PropBlock;
import com.crownfall.block.SunShrineBlock;
import com.crownfall.registry.ModBlocks;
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
    }
}
