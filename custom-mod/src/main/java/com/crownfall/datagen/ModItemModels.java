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
        // 0.6 lore boss items: vanilla stand-in icons until the designer's (docs/art/specs/lore-boss-items.md) land
        standIn(ModItems.GOBLIN_WAR_DRUM.getId().getPath(), "item/goat_horn");
        standIn(ModItems.CRACKED_BELL_CLAPPER.getId().getPath(), "item/chain");
        standIn(ModItems.BRANNOCS_TONGS.getId().getPath(), "item/shears");
        standIn(ModItems.GRAVE_KEY.getId().getPath(), "block/tripwire_hook");
        standIn(ModItems.KEEPSAKE_PAPER_CROWN.getId().getPath(), "item/paper");
        standIn(ModItems.KEEPSAKE_BELL_RIBBON.getId().getPath(), "item/string");
        standIn(ModItems.KEEPSAKE_FIRST_NAIL.getId().getPath(), "item/iron_nugget");
        standIn(ModItems.KEEPSAKE_GRAVEDIGGERS_LEDGER.getId().getPath(), "item/writable_book");
        // Echo items: vanilla stand-in icons until the designer's (docs/art/specs/echoes.md) land
        withExistingParent(ModItems.REMEMBRANCE_CANDLE.getId().getPath(), mcLoc("item/generated")).texture("layer0", mcLoc("item/white_candle"));
        withExistingParent(ModItems.ECHO_SHARD.getId().getPath(), mcLoc("item/generated")).texture("layer0", mcLoc("item/echo_shard"));
        basicItem(ModItems.KEEPSAKE_FALLEN_PALADIN.getId());
        shortbow();
        ModItems.knightsteelArmor().forEach(i -> basicItem(i.getId()));
        for (RegistryObject<?> w : ModItems.knightsteelWeapons()) {
            String name = w.getId().getPath();
            if (w == ModItems.KNIGHTSTEEL_LONGSWORD || w == ModItems.KNIGHTSTEEL_SPEAR) heldModel(name);
            else withExistingParent(name, mcLoc("item/handheld")).texture("layer0", modLoc("item/" + name));
        }
        crossbow(ModItems.KNIGHTSTEEL_CROSSBOW.getId().getPath());
        shield(ModItems.KNIGHTSTEEL_SHIELD.getId().getPath(), "block/blue_wool");
        heldModel(ModItems.BANDIT_LORDS_CLEAVER.getId().getPath());
        heldModel(ModItems.OATHKEEPER.getId().getPath());
        ModItems.t2Trinkets().forEach(i -> basicItem(i.getId()));
        ModItems.wildwoodArmor().forEach(i -> basicItem(i.getId()));
        for (RegistryObject<?> w : ModItems.wildwoodWeapons()) {
            String name = w.getId().getPath();
            if (w == ModItems.WILDWOOD_LONGSWORD || w == ModItems.WILDWOOD_GLAIVE) heldModel(name);
            else withExistingParent(name, mcLoc("item/handheld")).texture("layer0", modLoc("item/" + name));
        }
        bow(ModItems.WILDWOOD_LONGBOW.getId().getPath());
        heldModel(ModItems.THORNMOTHERS_EMBRACE.getId().getPath());
        basicItem(ModItems.SHARD_OF_WOOD.getId());
        basicItem(ModItems.KEEPSAKE_CARVED_BIRD.getId());
        ModItems.t3Trinkets().forEach(i -> basicItem(i.getId()));
        com.crownfall.registry.MaterialItems.flat().forEach(i -> basicItem(i.getId()));
        basicItem(ModItems.RAW_EMBER_ORE.getId());
        basicItem(ModItems.EMBERFORGED_INGOT.getId());
        ModItems.emberforgedArmor().forEach(i -> basicItem(i.getId()));
        for (RegistryObject<?> w : ModItems.emberforgedWeapons()) {
            String name = w.getId().getPath();
            if (w == ModItems.EMBERFORGED_WARHAMMER) heldModel(name);
            else withExistingParent(name, mcLoc("item/handheld")).texture("layer0", modLoc("item/" + name));
        }
        crossbow(ModItems.EMBERFORGED_CROSSBOW.getId().getPath());
        shield(ModItems.EMBERFORGED_SHIELD.getId().getPath(), "block/blackstone");
        heldModel(ModItems.FORGEFATHERS_HAMMER.getId().getPath());
        basicItem(ModItems.SHARD_OF_FIRE.getId());
        basicItem(ModItems.KEEPSAKE_UNFINISHED_RING.getId());
        ModItems.t4Trinkets().forEach(i -> basicItem(i.getId()));
        basicItem(ModItems.SUNFORGED_INGOT.getId());
        basicItem(ModItems.SKYGLASS_SHARD.getId());
        ModItems.sunforgedArmor().forEach(i -> basicItem(i.getId()));
        heldModel(ModItems.SUNFORGED_LONGSWORD.getId().getPath());
        heldModel(ModItems.SUNFORGED_SPEAR.getId().getPath());
        withExistingParent("sunforged_mace", mcLoc("item/handheld")).texture("layer0", modLoc("item/sunforged_mace"));
        withExistingParent("sunforged_sabre", mcLoc("item/handheld")).texture("layer0", modLoc("item/sunforged_sabre"));
        bow(ModItems.SUNFORGED_BOW.getId().getPath());
        shield(ModItems.SUNFORGED_SHIELD.getId().getPath(), "block/gold_block");
        heldModel(ModItems.TIDEBREAKER.getId().getPath());
        heldModel(ModItems.LIGHTBRINGER.getId().getPath());
        withExistingParent("whisper", mcLoc("item/handheld")).texture("layer0", modLoc("item/whisper"));
        basicItem(ModItems.SHARD_OF_WATER.getId());
        basicItem(ModItems.SHARD_OF_STONE.getId());
        basicItem(ModItems.KEEPSAKE_OLD_SPUR.getId());
        for (var egg : ModItems.t6SpawnEggs()) withExistingParent(egg.getId().getPath(), mcLoc("item/template_spawn_egg"));
        basicItem(ModItems.KEEPSAKE_SHIP_DRAWING.getId());
        ModItems.t5Trinkets().forEach(i -> basicItem(i.getId()));
        // Placeholder icon (copied from the vanilla netherite ingot) until the designer's spec-93 icon arrives.
        withExistingParent("abyssal_ingot", mcLoc("item/generated")).texture("layer0", mcLoc("item/netherite_ingot"));
        ModItems.abyssalArmor().forEach(i -> basicItem(i.getId()));
        heldModel(ModItems.ABYSSAL_GREATSWORD.getId().getPath());
        heldModel(ModItems.ABYSSAL_POLEAXE.getId().getPath());
        withExistingParent("abyssal_waraxe", mcLoc("item/handheld")).texture("layer0", modLoc("item/abyssal_waraxe"));
        withExistingParent("abyssal_dagger", mcLoc("item/handheld")).texture("layer0", modLoc("item/abyssal_dagger"));
        crossbow(ModItems.ABYSSAL_CROSSBOW.getId().getPath());
        shield(ModItems.ABYSSAL_SHIELD.getId().getPath(), "block/deepslate_tiles");
        ModItems.t6Trinkets().forEach(i -> basicItem(i.getId()));
        ModItems.skyTrinkets().forEach(i -> basicItem(i.getId()));
        basicItem(ModItems.SHARD_OF_SKY.getId());
        basicItem(ModItems.HEART_OF_THE_END.getId());
        basicItem(ModItems.CROWN_OF_DAWN.getId());
        for (var egg : ModItems.endgameSpawnEggs()) withExistingParent(egg.getId().getPath(), mcLoc("item/template_spawn_egg"));
        for (var egg : ModItems.optionalBossSpawnEggs()) withExistingParent(egg.getId().getPath(), mcLoc("item/template_spawn_egg"));
        basicItem(ModItems.KEEPSAKE_SQUIRES_RIBBON.getId());
        for (var egg : ModItems.skySpawnEggs()) withExistingParent(egg.getId().getPath(), mcLoc("item/template_spawn_egg"));
        EndgameData.models(this);
        withExistingParent(ModItems.BANDIT_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
        withExistingParent(ModItems.BANDIT_LORD_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
        withExistingParent(ModItems.FALLEN_PALADIN_SPAWN_EGG.getId().getPath(), mcLoc("item/template_spawn_egg"));
        for (var egg : java.util.List.of(ModItems.GOBLIN_SPAWN_EGG, ModItems.BANDIT_CAPTAIN_SPAWN_EGG, ModItems.CURSED_TEMPLAR_SPAWN_EGG,
                ModItems.FOREST_DEER_SPAWN_EGG, ModItems.GLOWMOTH_SPAWN_EGG)) {
            withExistingParent(egg.getId().getPath(), mcLoc("item/template_spawn_egg"));
        }
        for (var egg : com.crownfall.registry.NpcItems.spawnEggs()) withExistingParent(egg.getId().getPath(), mcLoc("item/template_spawn_egg"));
        // Placeholder icon until the fleece is painted: white wool.
        withExistingParent(com.crownfall.registry.NpcItems.CLIFF_GOAT_FLEECE.getId().getPath(), mcLoc("item/generated")).texture("layer0", mcLoc("block/white_wool"));
        for (var egg : ModItems.t4SpawnEggs()) {
            withExistingParent(egg.getId().getPath(), mcLoc("item/template_spawn_egg"));
        }
        for (var egg : ModItems.t5SpawnEggs()) {
            withExistingParent(egg.getId().getPath(), mcLoc("item/template_spawn_egg"));
        }
        // Placeholder until the bucket icon is painted: the vanilla tropical fish bucket.
        withExistingParent(ModItems.LANTERN_FISH_BUCKET.getId().getPath(), mcLoc("item/tropical_fish_bucket"));
        for (var egg : ModItems.t3SpawnEggs()) {
            withExistingParent(egg.getId().getPath(), mcLoc("item/template_spawn_egg"));
        }
    }

    /** The designer's 3D model in hand (its length sells the reach), the flat icon in the inventory, on the ground and in frames. */
    void heldModel(String name) {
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

    /** Vanilla crossbow display and the six frames (standby, pulling 0-2, arrow, firework). */
    void crossbow(String name) {
        ItemModelBuilder bow = withExistingParent(name, mcLoc("item/crossbow")).texture("layer0", modLoc("item/" + name + "_standby"));
        String[] frames = {"pulling_0", "pulling_1", "pulling_2", "arrow", "firework"};
        for (String f : frames) {
            String tex = name + "_" + f;
            // Eternium's art batch has no firework frame: the loaded-arrow frame stands in.
            if (f.equals("firework") && !existingFileHelper.exists(modLoc("item/" + tex), net.minecraft.server.packs.PackType.CLIENT_RESOURCES, ".png", "textures")) tex = name + "_arrow";
            ModelFile model = withExistingParent(name + "_" + f, mcLoc("item/crossbow")).texture("layer0", modLoc("item/" + tex));
            ItemModelBuilder.OverrideBuilder o = bow.override();
            switch (f) {
                case "pulling_0" -> o.predicate(mcLoc("pulling"), 1f);
                case "pulling_1" -> o.predicate(mcLoc("pulling"), 1f).predicate(mcLoc("pull"), 0.58f);
                case "pulling_2" -> o.predicate(mcLoc("pulling"), 1f).predicate(mcLoc("pull"), 1.0f);
                case "arrow" -> o.predicate(mcLoc("charged"), 1f);
                default -> o.predicate(mcLoc("charged"), 1f).predicate(mcLoc("firework"), 1f);
            }
            o.model(model).end();
        }
    }

    /** Vanilla shield display (drawn by CrownfallShieldRenderer) and the raised-shield pose. */
    void shield(String name, String particle) {
        ModelFile blocking = withExistingParent(name + "_blocking", mcLoc("item/shield_blocking")).texture("particle", mcLoc(particle));
        withExistingParent(name, mcLoc("item/shield")).texture("particle", mcLoc(particle))
                .override().predicate(mcLoc("blocking"), 1f).model(blocking).end();
    }

    private void shortbow() {
        bow(ModItems.SQUIRES_STEEL_SHORTBOW.getId().getPath());
    }

    void bow(String name) {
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

    /** An item drawn with a vanilla texture until its own icon lands; the real icon goes in textures/item/<name>.png. */
    private void standIn(String name, String vanillaTexture) {
        withExistingParent(name, mcLoc("item/generated")).texture("layer0", mcLoc(vanillaTexture));
    }
}
