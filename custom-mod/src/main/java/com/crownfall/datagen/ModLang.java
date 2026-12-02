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

        add(ModItems.KNIGHTSTEEL_HELMET.get(), "Knightsteel Helmet");
        add(ModItems.KNIGHTSTEEL_CHESTPLATE.get(), "Knightsteel Chestplate");
        add(ModItems.KNIGHTSTEEL_LEGGINGS.get(), "Knightsteel Leggings");
        add(ModItems.KNIGHTSTEEL_BOOTS.get(), "Knightsteel Boots");
        add(ModItems.KNIGHTSTEEL_LONGSWORD.get(), "Knightsteel Longsword");
        add(ModItems.KNIGHTSTEEL_ARMING_SWORD.get(), "Knightsteel Arming Sword");
        add(ModItems.KNIGHTSTEEL_MACE.get(), "Knightsteel Mace");
        add(ModItems.KNIGHTSTEEL_SPEAR.get(), "Knightsteel Spear");
        add(ModItems.KNIGHTSTEEL_RONDEL.get(), "Knightsteel Rondel");
        add(ModItems.KNIGHTSTEEL_CROSSBOW.get(), "Knightsteel Crossbow");
        add(ModItems.KNIGHTSTEEL_SHIELD.get(), "Knight's Kite Shield");
        add(ModItems.BANDIT_LORDS_CLEAVER.get(), "The Bandit Lord's Cleaver");
        add(ModItems.OATHKEEPER.get(), "Oathkeeper");

        add(ModItems.KNIGHTS_SIGNET.get(), "Knight's Signet");
        add("item.crownfall.knights_signet.desc", "The crown seal of the knights. Your armor holds a little better.");
        add(ModItems.VIGIL_RING.get(), "Vigil Ring");
        add("item.crownfall.vigil_ring.desc", "Worn by the knights who kept the night watch. A little more time to parry.");
        add(ModItems.SUN_MEDALLION.get(), "Sun Medallion");
        add("item.crownfall.sun_medallion.desc", "Warm to the touch. Blocking a blow mends you a little.");
        add(ModItems.KNIGHTS_SWORD_BELT.get(), "Knight's Sword Belt");
        add("item.crownfall.knights_sword_belt.desc", "Brass plaques on blue leather. Swords hit 5 % harder.");
        add(ModItems.PRAYER_BEADS.get(), "Prayer Beads");
        add("item.crownfall.prayer_beads.desc", "Worn smooth by a hundred vigils. Poisons and curses fade faster.");
        add(ModItems.KNIGHTS_PENNON.get(), "Knight's Pennon");
        add("item.crownfall.knights_pennon.desc", "A swallow-tailed pennon for your back. Your mount runs a little faster.");

        add(com.crownfall.registry.ModBlocks.SUN_SHRINE.get(), "Sun Shrine");
        add(com.crownfall.registry.ModBlocks.CANDELABRUM.get(), "Candelabrum");
        add(com.crownfall.registry.ModBlocks.RELIQUARY.get(), "Reliquary");
        add(com.crownfall.registry.ModBlocks.KNIGHT_EFFIGY.get(), "Knight's Effigy");
        add(com.crownfall.registry.ModBlocks.GREAT_BELL_CRACKED.get(), "Cracked Great Bell");
        add(com.crownfall.registry.ModBlocks.SUNGLASS.get(), "Sunglass");
        add(com.crownfall.registry.ModBlocks.SUNGLASS_PANE.get(), "Sunglass Pane");

        add(ModItems.COPPER_BAND.get(), "Copper Band");
        add("item.crownfall.copper_band.desc", "Dented, a little green inside. Everyone's first ring.");
        add(ModItems.BANDIT_SIGNET.get(), "Bandit Signet");
        add("item.crownfall.bandit_signet.desc", "Heavy, flashy and certainly stolen. A red X scratched on the band.");
        add(ModItems.PILGRIMS_PENDANT.get(), "Pilgrim's Pendant");
        add("item.crownfall.pilgrims_pendant.desc", "A brass sun on a knotted cord. Mends you slowly when the road is quiet.");
        add(ModItems.SQUIRES_BELT.get(), "Squire's Belt");
        add("item.crownfall.squires_belt.desc", "The last hole is stretched. Helps you keep your feet.");
        add(ModItems.LUCKY_HORSESHOE.get(), "Lucky Horseshoe");
        add("item.crownfall.lucky_horseshoe.desc", "Open end up, so the luck can't run out.");
        add(ModItems.WAYWATCHER_LANTERN.get(), "Waywatcher Lantern");
        add("item.crownfall.waywatcher_lantern.desc", "Use it to light the candle: you see in the dark for a while.");
        add(ModItems.SQUIRES_SPURS.get(), "Squire's Spurs");
        add("item.crownfall.squires_spurs.desc", "You've earned your spurs. Ser Aldric will keep his promise.");
        add(ModItems.KEEPSAKE_BANDIT_LORD.get(), "Wooden Toy Knight");
        add("item.crownfall.keepsake_bandit_lord.desc", "The Bandit Lord's Keepsake. The paint is worn off the crown.");
        add("item.crownfall.keepsake_bandit_lord.title", "The Bandit Lord's Keepsake");
        // Memory text: draft for marko's story team (design-bible.md rule 2).
        add("item.crownfall.keepsake_bandit_lord.memory.1", "He carved it the winter the Crown stopped sending grain, for a girl who had nothing else to play with.");
        add("item.crownfall.keepsake_bandit_lord.memory.2", "Her blue tabard was the colour of the knights who never came. He painted it anyway.");
        add("item.crownfall.keepsake_bandit_lord.memory.3", "She wore the paint off the crown, holding it to sleep. He kept it when the fever took her.");
        add("item.crownfall.keepsake_bandit_lord.memory.4", "Two letters are cut into the base, too small to read. He never told anyone her name.");
        add("item.crownfall.read_hint", "Use to remember");
        add(ModItems.BANDIT_LORD_SPAWN_EGG.get(), "Bandit Lord Spawn Egg");

        add(ModEntities.BANDIT.get(), "Bandit");
        add(ModEntities.BANDIT_LORD.get(), "The Bandit Lord");
        add("boss.crownfall.bandit_lord.subtitle", "Once a Knight of the Crown");
        // The Lord's last line, approved by marko 2026-12-01.
        add("boss.crownfall.bandit_lord.last_words", "\"Tell the village... I'm sorry. I only wanted them fed.\"");

        add(ModItems.KNIGHTS_SEAL.get(), "Knight's Seal");
        add("item.crownfall.knights_seal.desc", "Pressed into your hand by the last knight of the Sun. The way beyond the Twilight is open to you.");
        add(ModItems.KEEPSAKE_FALLEN_PALADIN.get(), "Worn Prayer Card");
        add("item.crownfall.keepsake_fallen_paladin.desc", "The Fallen Paladin's Keepsake. A pressed sunflower, soft with age.");
        add("item.crownfall.keepsake_fallen_paladin.title", "The Fallen Paladin's Keepsake");
        // Draft memory lines for the story team (fallen-paladin.md, t2-trinkets.md).
        add("item.crownfall.keepsake_fallen_paladin.memory.1", "The abbess gave it to him the day he took his vows, a boy of twelve with a borrowed sword.");
        add("item.crownfall.keepsake_fallen_paladin.memory.2", "He pressed the sunflower himself, from the cathedral garden, the summer the Crown was whole.");
        add("item.crownfall.keepsake_fallen_paladin.memory.3", "For fifty years it rode inside his left gauntlet. The corner is dark where his thumb held it.");
        add("item.crownfall.keepsake_fallen_paladin.memory.4", "When the curse came, he read it every dawn. The words are worn away. He knew them by heart.");
        add(ModItems.FALLEN_PALADIN_SPAWN_EGG.get(), "Fallen Paladin Spawn Egg");
        add(ModEntities.FALLEN_PALADIN.get(), "The Fallen Paladin");
        add("boss.crownfall.fallen_paladin.subtitle", "Last Knight of the Sun");
        add("boss.crownfall.fallen_paladin.hint", "Watch his blade. When it flashes, raise your shield.");
        // The Paladin's last lines, approved by marko 2026-12-02.
        add("boss.crownfall.fallen_paladin.last_words", "\"Twenty years I held it... and you set me free. Thank you.\"");
        add("boss.crownfall.fallen_paladin.knighting", "\"Rise, Knight of the Sun. The first Shard waits beyond the Twilight.\"");

        add("hud.crownfall.level", "Lv %s");

        add("advancements.crownfall.root.title", "Crownfall");
        add("advancements.crownfall.root.description", "The crown is shattered. Someone has to pick up the pieces.");
        add("advancements.crownfall.bandit_lord.title", "The Road Is Open");
        add("advancements.crownfall.bandit_lord.description", "Defeat the Bandit Lord at the old toll fort");
        add("advancements.crownfall.fallen_paladin.title", "Arise, Knight");
        add("advancements.crownfall.fallen_paladin.description", "Lift the curse on the Fallen Paladin in the ruined cathedral");

        add(ModEntities.GOBLIN.get(), "Goblin");
        add(ModEntities.SLING_STONE.get(), "Sling Stone");
        add(ModEntities.BANDIT_CAPTAIN.get(), "Bandit Captain");
        add(ModEntities.CURSED_TEMPLAR.get(), "Cursed Templar");
        add(ModEntities.FOREST_DEER.get(), "Forest Deer");
        add(ModEntities.GLOWMOTH.get(), "Glowmoth");
        add(ModItems.GOBLIN_SPAWN_EGG.get(), "Goblin Spawn Egg");
        add(ModItems.BANDIT_CAPTAIN_SPAWN_EGG.get(), "Bandit Captain Spawn Egg");
        add(ModItems.CURSED_TEMPLAR_SPAWN_EGG.get(), "Cursed Templar Spawn Egg");
        add(ModItems.FOREST_DEER_SPAWN_EGG.get(), "Forest Deer Spawn Egg");
        add(ModItems.GLOWMOTH_SPAWN_EGG.get(), "Glowmoth Spawn Egg");
        add("subtitles.crownfall.entity.goblin.drum", "Goblin drums");
        add("subtitles.crownfall.entity.goblin.giggle", "Goblin giggles");
        add("subtitles.crownfall.entity.goblin.screech", "Goblin screeches");
        add("subtitles.crownfall.entity.goblin.sling_release", "Sling stone flies");
        add("subtitles.crownfall.entity.goblin.sling_whirl", "Sling whirls");
        add("subtitles.crownfall.entity.goblin.stab", "Goblin stabs");
        add("subtitles.crownfall.entity.bandit_captain.death", "Bandit Captain dies");
        add("subtitles.crownfall.entity.bandit_captain.horn", "Warhorn sounds");
        add("subtitles.crownfall.entity.bandit_captain.hurt", "Bandit Captain hurts");
        add("subtitles.crownfall.entity.bandit_captain.kick", "Bandit Captain kicks");
        add("subtitles.crownfall.entity.bandit_captain.laugh", "Bandit Captain laughs");
        add("subtitles.crownfall.entity.bandit_captain.swing", "Falchion swings");
        add("subtitles.crownfall.entity.cursed_templar.clank", "Empty armor clanks");
        add("subtitles.crownfall.entity.cursed_templar.collapse", "Armor collapses");
        add("subtitles.crownfall.entity.cursed_templar.glint", "Blade glints");
        add("subtitles.crownfall.entity.cursed_templar.rise", "Armor pulls itself together");
        add("subtitles.crownfall.entity.cursed_templar.swing", "Templar swings");
        add("subtitles.crownfall.entity.cursed_templar.whisper", "Templar whispers");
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
        add("subtitles.crownfall.entity.fallen_paladin.windup", "Paladin winds up");
        add("subtitles.crownfall.entity.fallen_paladin.swing", "Longsword swings");
        add("subtitles.crownfall.entity.fallen_paladin.glint", "Blade glints");
        add("subtitles.crownfall.entity.fallen_paladin.thrust", "Paladin lunges");
        add("subtitles.crownfall.entity.fallen_paladin.shield_up", "Paladin raises his shield");
        add("subtitles.crownfall.entity.fallen_paladin.shield_bash", "Kite shield bashes");
        add("subtitles.crownfall.entity.fallen_paladin.stagger", "Paladin staggers");
        add("subtitles.crownfall.entity.fallen_paladin.chant", "Paladin chants");
        add("subtitles.crownfall.entity.fallen_paladin.leap", "Paladin leaps");
        add("subtitles.crownfall.entity.fallen_paladin.slam", "Paladin slams down");
        add("subtitles.crownfall.entity.fallen_paladin.armor_step", "Plate armor clanks");
        add("subtitles.crownfall.entity.fallen_paladin.curse_flare", "The curse flares");
        add("subtitles.crownfall.entity.fallen_paladin.visor", "Visor lifts");
    }
}
