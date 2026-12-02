package com.crownfall.datagen;

import com.crownfall.Crownfall;
import com.crownfall.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.client.model.generators.ItemModelBuilder;
import net.minecraftforge.client.model.generators.ItemModelProvider;
import net.minecraftforge.client.model.generators.ModelFile;
import net.minecraftforge.client.model.generators.loaders.SeparateTransformsModelBuilder;
import net.minecraft.world.item.ItemDisplayContext;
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
            if (w == ModItems.SQUIRES_STEEL_LONGSWORD || w == ModItems.SQUIRES_STEEL_SPEAR) heldModel(name);
            else withExistingParent(name, mcLoc("item/handheld")).texture("layer0", modLoc("item/" + name));
        }
        ModItems.t1Trinkets().forEach(i -> basicItem(i.getId()));
        basicItem(ModItems.SQUIRES_SPURS.getId());
        basicItem(ModItems.KEEPSAKE_BANDIT_LORD.getId());
        basicItem(ModItems.KNIGHTS_SEAL.getId());
        basicItem(ModItems.KEEPSAKE_FALLEN_PALADIN.getId());
        shortbow();
        withExistingParent(ModItems.BANDIT_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
        withExistingParent(ModItems.BANDIT_LORD_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
        withExistingParent(ModItems.FALLEN_PALADIN_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
    }

    /** The designer's 3D model in hand (its length sells the reach), the flat icon in the inventory, on the ground and in frames. */
    private void heldModel(String name) {
        ModelFile held = new ModelFile.ExistingModelFile(modLoc("item/" + name + "_held"), existingFileHelper);
        getBuilder(name).customLoader(SeparateTransformsModelBuilder::begin)
                .base(nested().parent(held))
                .perspective(ItemDisplayContext.GUI, icon(name))
                .perspective(ItemDisplayContext.GROUND, icon(name))
                .perspective(ItemDisplayContext.FIXED, icon(name))
                .end();
    }

    private ItemModelBuilder icon(String name) {
        return nested().parent(new ModelFile.UncheckedModelFile(mcLoc("item/generated"))).texture("layer0", modLoc("item/" + name));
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
