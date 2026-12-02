package com.crownfall.datagen;

import com.crownfall.Crownfall;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.ForgeAdvancementProvider;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.List;
import java.util.Set;
import java.util.concurrent.CompletableFuture;

/** Run with ./gradlew runData; output goes to src/generated/resources and is committed. */
@Mod.EventBusSubscriber(modid = Crownfall.MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class DataGenerators {
    private DataGenerators() {}

    @SubscribeEvent
    public static void gather(GatherDataEvent event) {
        DataGenerator gen = event.getGenerator();
        PackOutput out = gen.getPackOutput();
        ExistingFileHelper files = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookup = event.getLookupProvider();

        gen.addProvider(event.includeClient(), new ModBlockStates(out, files));
        gen.addProvider(event.includeClient(), new ModItemModels(out, files));
        gen.addProvider(event.includeClient(), new ModLang(out));
        gen.addProvider(event.includeClient(), new ModSounds(out, files));

        gen.addProvider(event.includeServer(), new ModRecipes(out));
        gen.addProvider(event.includeServer(), new LootTableProvider(out, Set.of(), List.of(
                new LootTableProvider.SubProviderEntry(ModEntityLoot::new, LootContextParamSets.ENTITY),
                new LootTableProvider.SubProviderEntry(ModBossLoot::new, LootContextParamSets.ENTITY),
                new LootTableProvider.SubProviderEntry(ModBlockLoot::new, LootContextParamSets.BLOCK))));
        ModTags.Blocks blockTags = new ModTags.Blocks(out, lookup, files);
        gen.addProvider(event.includeServer(), blockTags);
        gen.addProvider(event.includeServer(), new ModTags.Items(out, lookup, blockTags.contentsGetter(), files));
        gen.addProvider(event.includeServer(), new ModTags.Entities(out, lookup, files));
        gen.addProvider(event.includeServer(), new ModTags.Biomes(out, lookup, files));
        gen.addProvider(event.includeServer(), new ForgeAdvancementProvider(out, lookup, files, List.of(new ModAdvancements())));
    }
}
