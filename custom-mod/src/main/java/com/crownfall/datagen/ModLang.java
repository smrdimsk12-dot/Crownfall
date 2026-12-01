package com.crownfall.datagen;

import com.crownfall.Crownfall;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.ModItems;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.LanguageProvider;

public class ModLang extends LanguageProvider {
    public ModLang(PackOutput out) {
        super(out, Crownfall.MOD_ID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.crownfall", "Crownfall");

        add(ModItems.SQUIRES_STEEL_HELMET.get(), "Squire's Steel Helmet");
        add(ModItems.SQUIRES_STEEL_CHESTPLATE.get(), "Squire's Steel Chestplate");
        add(ModItems.SQUIRES_STEEL_LEGGINGS.get(), "Squire's Steel Leggings");
        add(ModItems.SQUIRES_STEEL_BOOTS.get(), "Squire's Steel Boots");
        add(ModItems.SQUIRES_STEEL_LONGSWORD.get(), "Squire's Steel Longsword");
        add(ModItems.SQUIRES_STEEL_ARMING_SWORD.get(), "Squire's Steel Arming Sword");
        add(ModItems.SQUIRES_STEEL_MACE.get(), "Squire's Steel Mace");
        add(ModItems.SQUIRES_STEEL_SPEAR.get(), "Squire's Steel Spear");
        add(ModItems.SQUIRES_STEEL_DAGGER.get(), "Squire's Steel Dagger");
        add(ModItems.SQUIRES_STEEL_SHORTBOW.get(), "Squire's Steel Shortbow");
        add(ModItems.BANDIT_SPAWN_EGG.get(), "Bandit Spawn Egg");
        add(ModItems.BANDIT_LORD_SPAWN_EGG.get(), "Bandit Lord Spawn Egg");

        add(ModEntities.BANDIT.get(), "Bandit");
        add(ModEntities.BANDIT_LORD.get(), "The Bandit Lord");
        add("boss.crownfall.bandit_lord.subtitle", "Once a Knight of the Crown");
        // DRAFT: the Lord's last line is not final (docs/art/specs/bandit-lord.md §7, design-bible.md rule 2).
        add("boss.crownfall.bandit_lord.last_words", "\"Tell the village... I'm sorry. I only wanted them fed.\"");

        add("hud.crownfall.level", "Lv %s");

        add("advancements.crownfall.root.title", "Crownfall");
        add("advancements.crownfall.root.description", "The crown is shattered. Someone has to pick up the pieces.");
        add("advancements.crownfall.bandit_lord.title", "The Road Is Open");
        add("advancements.crownfall.bandit_lord.description", "Defeat the Bandit Lord at the old toll fort");

        add("subtitles.crownfall.entity.bandit.swing", "Bandit swings");
        add("subtitles.crownfall.entity.bandit.bow_release", "Bandit looses an arrow");
        add("subtitles.crownfall.entity.bandit.whistle", "Bandit whistles");
        add("subtitles.crownfall.entity.bandit_lord.windup", "Bandit Lord winds up");
        add("subtitles.crownfall.entity.bandit_lord.swing", "Cleaver swings");
        add("subtitles.crownfall.entity.bandit_lord.impact", "Cleaver slams");
        add("subtitles.crownfall.entity.bandit_lord.shield_bash", "Buckler bashes");
        add("subtitles.crownfall.entity.bandit_lord.whistle", "Bandit Lord whistles");
        add("subtitles.crownfall.entity.bandit_lord.roar", "Bandit Lord roars");
        add("subtitles.crownfall.entity.bandit_lord.scrape", "Bandit Lord paws the ground");
        add("subtitles.crownfall.entity.bandit_lord.crash", "Bandit Lord crashes");
        add("subtitles.crownfall.entity.bandit_lord.cleaver_drop", "Cleaver falls");
    }
}
