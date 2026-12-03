package com.crownfall.datagen;

import com.crownfall.Crownfall;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.ModItems;
import net.minecraft.advancements.Advancement;
import net.minecraft.advancements.FrameType;
import net.minecraft.advancements.critereon.EntityPredicate;
import net.minecraft.advancements.critereon.KilledTrigger;
import net.minecraft.advancements.critereon.PlayerTrigger;
import net.minecraft.core.HolderLookup;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.ForgeAdvancementProvider;

import java.util.function.Consumer;

/** First-kill advancement per boss (spec §6.4). FTB Quests hooks onto these in Phase 6. */
public class ModAdvancements implements ForgeAdvancementProvider.AdvancementGenerator {
    @Override
    public void generate(HolderLookup.Provider registries, Consumer<Advancement> saver, ExistingFileHelper files) {
        Advancement root = Advancement.Builder.advancement()
                .display(ModItems.SQUIRES_STEEL_HELMET.get(), Component.translatable("advancements.crownfall.root.title"),
                        Component.translatable("advancements.crownfall.root.description"),
                        ResourceLocation.withDefaultNamespace("textures/block/stone_bricks.png"), FrameType.TASK, false, false, false)
                .addCriterion("tick", PlayerTrigger.TriggerInstance.tick())
                .save(saver, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "root"), files);
        Advancement.Builder.advancement().parent(root)
                .display(ModItems.SQUIRES_STEEL_LONGSWORD.get(), Component.translatable("advancements.crownfall.bandit_lord.title"),
                        Component.translatable("advancements.crownfall.bandit_lord.description"), null, FrameType.CHALLENGE, true, true, false)
                .addCriterion("killed_bandit_lord", KilledTrigger.TriggerInstance.playerKilledEntity(
                        EntityPredicate.Builder.entity().of(ModEntities.BANDIT_LORD.get())))
                .save(saver, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bandit_lord"), files);
        Advancement.Builder.advancement().parent(root)
                .display(ModItems.KNIGHTS_SEAL.get(), Component.translatable("advancements.crownfall.fallen_paladin.title"),
                        Component.translatable("advancements.crownfall.fallen_paladin.description"), null, FrameType.CHALLENGE, true, true, false)
                .addCriterion("killed_fallen_paladin", KilledTrigger.TriggerInstance.playerKilledEntity(
                        EntityPredicate.Builder.entity().of(ModEntities.FALLEN_PALADIN.get())))
                .save(saver, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "fallen_paladin"), files);
        Advancement.Builder.advancement().parent(root)
                .display(ModItems.SHARD_OF_WOOD.get(), Component.translatable("advancements.crownfall.thornmother.title"),
                        Component.translatable("advancements.crownfall.thornmother.description"), null, FrameType.CHALLENGE, true, true, false)
                .addCriterion("killed_thornmother", KilledTrigger.TriggerInstance.playerKilledEntity(
                        EntityPredicate.Builder.entity().of(ModEntities.THORNMOTHER.get())))
                .save(saver, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "thornmother"), files);
        Advancement.Builder.advancement().parent(root)
                .display(ModItems.SHARD_OF_FIRE.get(), Component.translatable("advancements.crownfall.forgefather.title"),
                        Component.translatable("advancements.crownfall.forgefather.description"), null, FrameType.CHALLENGE, true, true, false)
                .addCriterion("killed_forgefather", KilledTrigger.TriggerInstance.playerKilledEntity(
                        EntityPredicate.Builder.entity().of(ModEntities.FORGEFATHER.get())))
                .save(saver, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "forgefather"), files);
        Advancement.Builder.advancement().parent(root)
                .display(ModItems.SHARD_OF_WATER.get(), Component.translatable("advancements.crownfall.drowned_king.title"),
                        Component.translatable("advancements.crownfall.drowned_king.description"), null, FrameType.CHALLENGE, true, true, false)
                .addCriterion("killed_drowned_king", KilledTrigger.TriggerInstance.playerKilledEntity(
                        EntityPredicate.Builder.entity().of(ModEntities.DROWNED_KING.get())))
                .save(saver, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "drowned_king"), files);
        Advancement.Builder.advancement().parent(root)
                .display(ModItems.SHARD_OF_STONE.get(), Component.translatable("advancements.crownfall.hollow_king.title"),
                        Component.translatable("advancements.crownfall.hollow_king.description"), null, FrameType.CHALLENGE, true, true, false)
                .addCriterion("killed_hollow_king", KilledTrigger.TriggerInstance.playerKilledEntity(
                        EntityPredicate.Builder.entity().of(ModEntities.HOLLOW_KING.get())))
                .save(saver, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "hollow_king"), files);
        Advancement.Builder.advancement().parent(root)
                .display(ModItems.SHARD_OF_SKY.get(), Component.translatable("advancements.crownfall.storm_paladin.title"),
                        Component.translatable("advancements.crownfall.storm_paladin.description"), null, FrameType.CHALLENGE, true, true, false)
                .addCriterion("killed_storm_paladin", KilledTrigger.TriggerInstance.playerKilledEntity(
                        EntityPredicate.Builder.entity().of(ModEntities.STORM_PALADIN.get())))
                .save(saver, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "storm_paladin"), files);
        Advancement.Builder.advancement().parent(root)
                .display(ModItems.HEART_OF_THE_END.get(), Component.translatable("advancements.crownfall.void_sovereign.title"),
                        Component.translatable("advancements.crownfall.void_sovereign.description"), null, FrameType.CHALLENGE, true, true, false)
                .addCriterion("killed_void_sovereign", KilledTrigger.TriggerInstance.playerKilledEntity(
                        EntityPredicate.Builder.entity().of(ModEntities.VOID_SOVEREIGN.get())))
                .save(saver, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "void_sovereign"), files);
        OptionalBossData.advancements(root, saver, files);
        // The ending: granted by the Emperor's death scene to everyone who fought ("ending"), or a kill.
        Advancement.Builder.advancement().parent(root)
                .display(ModItems.CROWN_OF_DAWN.get(), Component.translatable("advancements.crownfall.story.hollow_emperor.title"),
                        Component.translatable("advancements.crownfall.story.hollow_emperor.description"), null, FrameType.CHALLENGE, true, true, false)
                .addCriterion("ending", new net.minecraft.advancements.critereon.ImpossibleTrigger.TriggerInstance())
                .addCriterion("killed_hollow_emperor", KilledTrigger.TriggerInstance.playerKilledEntity(
                        EntityPredicate.Builder.entity().of(ModEntities.HOLLOW_EMPEROR.get())))
                .requirements(net.minecraft.advancements.RequirementsStrategy.OR)
                .save(saver, com.crownfall.entity.emperor.HollowEmperorEntity.STORY_ADVANCEMENT, files);
        // Awarded by Ser Aldric's first conversation (code), for FTB Quests to hook onto.
        Advancement.Builder.advancement().parent(root)
                .display(ModItems.SQUIRES_STEEL_LONGSWORD.get(), Component.translatable("advancements.crownfall.npc.met_aldric.title"),
                        Component.translatable("advancements.crownfall.npc.met_aldric.description"), null, FrameType.TASK, true, false, false)
                .addCriterion("met", new net.minecraft.advancements.critereon.ImpossibleTrigger.TriggerInstance())
                .save(saver, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "npc/met_aldric"), files);
    }
}
