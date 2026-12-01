package com.crownfall.datagen;

import com.crownfall.Crownfall;
import com.crownfall.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;

public class ModItemModels extends ItemModelProvider {
    public ModItemModels(PackOutput out, ExistingFileHelper files) {
        super(out, Crownfall.MOD_ID, files);
    }

    @Override
    protected void registerModels() {
        ModItems.squiresSteelArmor().forEach(i -> basicItem(i.getId()));
        for (RegistryObject<?> w : ModItems.squiresSteelWeapons()) {
            if (w == ModItems.SQUIRES_STEEL_SHORTBOW) continue;
            String name = w.getId().getPath();
            // TODO when the designer's 3D held models land: longsword and spear use <name>_held in hand.
            withExistingParent(name, mcLoc("item/handheld")).texture("layer0", modLoc("item/" + name));
        }
        shortbow();
        withExistingParent(ModItems.BANDIT_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
        withExistingParent(ModItems.BANDIT_LORD_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
    }

    private void shortbow() {
        String name = ModItems.SQUIRES_STEEL_SHORTBOW.getId().getPath();
        ItemModelBuilder bow = withExistingParent(name, mcLoc("item/bow")).texture("layer0", modLoc("item/" + name));
        float[] pulls = {0f, 0.65f, 0.9f};
        for (int i = 0; i < 3; i++) {
            String frame = name + "_pulling_" + i;
            ModelFile model = withExistingParent(frame, mcLoc("item/bow")).texture("layer0", modLoc("item/" + frame));
            ItemModelBuilder.OverrideBuilder o = bow.override().predicate(ResourceLocation.withDefaultNamespace("pulling"), 1f);
            if (pulls[i] > 0) o.predicate(ResourceLocation.withDefaultNamespace("pull"), pulls[i]);
            o.model(model).end();
        }
    }
}
