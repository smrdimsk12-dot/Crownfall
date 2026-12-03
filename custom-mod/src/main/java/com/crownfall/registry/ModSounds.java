package com.crownfall.registry;

import com.crownfall.Crownfall;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/**
 * Sound events named in the art specs (animation keyframes use these ids).
 * Until the team records sounds, sounds.json points each one at a vanilla sound (see datagen).
 */
public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS = DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, Crownfall.MOD_ID);

    public static final RegistryObject<SoundEvent> BANDIT_SWING = reg("entity.bandit.swing");
    public static final RegistryObject<SoundEvent> BANDIT_BOW_RELEASE = reg("entity.bandit.bow_release");
    public static final RegistryObject<SoundEvent> BANDIT_WHISTLE = reg("entity.bandit.whistle");

    public static final RegistryObject<SoundEvent> LORD_WINDUP = reg("entity.bandit_lord.windup");
    public static final RegistryObject<SoundEvent> LORD_SWING = reg("entity.bandit_lord.swing");
    public static final RegistryObject<SoundEvent> LORD_IMPACT = reg("entity.bandit_lord.impact");
    public static final RegistryObject<SoundEvent> LORD_SHIELD_BASH = reg("entity.bandit_lord.shield_bash");
    public static final RegistryObject<SoundEvent> LORD_WHISTLE = reg("entity.bandit_lord.whistle");
    public static final RegistryObject<SoundEvent> LORD_ROAR = reg("entity.bandit_lord.roar");
    public static final RegistryObject<SoundEvent> LORD_SCRAPE = reg("entity.bandit_lord.scrape");
    public static final RegistryObject<SoundEvent> LORD_CRASH = reg("entity.bandit_lord.crash");
    public static final RegistryObject<SoundEvent> LORD_CLEAVER_DROP = reg("entity.bandit_lord.cleaver_drop");

    public static final RegistryObject<SoundEvent> PALADIN_WINDUP = reg("entity.fallen_paladin.windup");
    public static final RegistryObject<SoundEvent> PALADIN_SWING = reg("entity.fallen_paladin.swing");
    public static final RegistryObject<SoundEvent> PALADIN_GLINT = reg("entity.fallen_paladin.glint");
    public static final RegistryObject<SoundEvent> PALADIN_THRUST = reg("entity.fallen_paladin.thrust");
    public static final RegistryObject<SoundEvent> PALADIN_SHIELD_UP = reg("entity.fallen_paladin.shield_up");
    public static final RegistryObject<SoundEvent> PALADIN_SHIELD_BASH = reg("entity.fallen_paladin.shield_bash");
    public static final RegistryObject<SoundEvent> PALADIN_STAGGER = reg("entity.fallen_paladin.stagger");
    public static final RegistryObject<SoundEvent> PALADIN_CHANT = reg("entity.fallen_paladin.chant");
    public static final RegistryObject<SoundEvent> PALADIN_LEAP = reg("entity.fallen_paladin.leap");
    public static final RegistryObject<SoundEvent> PALADIN_SLAM = reg("entity.fallen_paladin.slam");
    public static final RegistryObject<SoundEvent> PALADIN_ARMOR_STEP = reg("entity.fallen_paladin.armor_step");
    public static final RegistryObject<SoundEvent> PALADIN_CURSE_FLARE = reg("entity.fallen_paladin.curse_flare");
    public static final RegistryObject<SoundEvent> PALADIN_VISOR = reg("entity.fallen_paladin.visor");

    public static final RegistryObject<SoundEvent> GOBLIN_DRUM = reg("entity.goblin.drum");
    public static final RegistryObject<SoundEvent> GOBLIN_GIGGLE = reg("entity.goblin.giggle");
    public static final RegistryObject<SoundEvent> GOBLIN_SCREECH = reg("entity.goblin.screech");
    public static final RegistryObject<SoundEvent> GOBLIN_SLING_RELEASE = reg("entity.goblin.sling_release");
    public static final RegistryObject<SoundEvent> GOBLIN_SLING_WHIRL = reg("entity.goblin.sling_whirl");
    public static final RegistryObject<SoundEvent> GOBLIN_STAB = reg("entity.goblin.stab");

    public static final RegistryObject<SoundEvent> CAPTAIN_DEATH = reg("entity.bandit_captain.death");
    public static final RegistryObject<SoundEvent> CAPTAIN_HORN = reg("entity.bandit_captain.horn");
    public static final RegistryObject<SoundEvent> CAPTAIN_HURT = reg("entity.bandit_captain.hurt");
    public static final RegistryObject<SoundEvent> CAPTAIN_KICK = reg("entity.bandit_captain.kick");
    public static final RegistryObject<SoundEvent> CAPTAIN_LAUGH = reg("entity.bandit_captain.laugh");
    public static final RegistryObject<SoundEvent> CAPTAIN_SWING = reg("entity.bandit_captain.swing");

    public static final RegistryObject<SoundEvent> TEMPLAR_CLANK = reg("entity.cursed_templar.clank");
    public static final RegistryObject<SoundEvent> TEMPLAR_COLLAPSE = reg("entity.cursed_templar.collapse");
    public static final RegistryObject<SoundEvent> TEMPLAR_GLINT = reg("entity.cursed_templar.glint");
    public static final RegistryObject<SoundEvent> TEMPLAR_RISE = reg("entity.cursed_templar.rise");
    public static final RegistryObject<SoundEvent> TEMPLAR_SWING = reg("entity.cursed_templar.swing");
    public static final RegistryObject<SoundEvent> TEMPLAR_WHISPER = reg("entity.cursed_templar.whisper");

    public static final RegistryObject<SoundEvent> THORNLING_RUSTLE = reg("entity.thornling.rustle");
    public static final RegistryObject<SoundEvent> THORNLING_SNAP = reg("entity.thornling.snap");
    public static final RegistryObject<SoundEvent> THORNLING_EMERGE = reg("entity.thornling.emerge");
    public static final RegistryObject<SoundEvent> THORNLING_BURROW = reg("entity.thornling.burrow");
    public static final RegistryObject<SoundEvent> THORNLING_SPIT = reg("entity.thornling.spit");
    public static final RegistryObject<SoundEvent> THORNLING_SQUEAK = reg("entity.thornling.squeak");
    public static final RegistryObject<SoundEvent> ELF_BOW_DRAW = reg("entity.wild_elf.bow_draw");
    public static final RegistryObject<SoundEvent> ELF_BOW_RELEASE = reg("entity.wild_elf.bow_release");
    public static final RegistryObject<SoundEvent> ELF_SLASH = reg("entity.wild_elf.slash");
    public static final RegistryObject<SoundEvent> ELF_DEATH = reg("entity.wild_elf.death");
    public static final RegistryObject<SoundEvent> ELF_LEAP = reg("entity.wild_elf.leap");
    public static final RegistryObject<SoundEvent> ELF_HURT = reg("entity.wild_elf.hurt");
    public static final RegistryObject<SoundEvent> TREANT_CREAK = reg("entity.treant.creak");
    public static final RegistryObject<SoundEvent> TREANT_STEP = reg("entity.treant.step");
    public static final RegistryObject<SoundEvent> TREANT_GROAN = reg("entity.treant.groan");
    public static final RegistryObject<SoundEvent> TREANT_SLAM = reg("entity.treant.slam");
    public static final RegistryObject<SoundEvent> TREANT_SWISH = reg("entity.treant.swish");
    public static final RegistryObject<SoundEvent> TREANT_CRACK = reg("entity.treant.crack");
    public static final RegistryObject<SoundEvent> TREANT_FALL = reg("entity.treant.fall");
    public static final RegistryObject<SoundEvent> TROLL_GRUNT = reg("entity.bog_troll.grunt");
    public static final RegistryObject<SoundEvent> TROLL_STEP = reg("entity.bog_troll.step");
    public static final RegistryObject<SoundEvent> TROLL_SMASH = reg("entity.bog_troll.smash");
    public static final RegistryObject<SoundEvent> TROLL_THROW = reg("entity.bog_troll.throw");
    public static final RegistryObject<SoundEvent> TROLL_DEATH = reg("entity.bog_troll.death");
    public static final RegistryObject<SoundEvent> TROLL_SNORE = reg("entity.bog_troll.snore");
    public static final RegistryObject<SoundEvent> TROLL_ROAR = reg("entity.bog_troll.roar");
    public static final RegistryObject<SoundEvent> TROLL_HURT = reg("entity.bog_troll.hurt");
    public static final RegistryObject<SoundEvent> HAG_MUTTER = reg("entity.mire_hag.mutter");
    public static final RegistryObject<SoundEvent> HAG_THROW = reg("entity.mire_hag.throw");
    public static final RegistryObject<SoundEvent> HAG_SINK = reg("entity.mire_hag.sink");
    public static final RegistryObject<SoundEvent> HAG_EMERGE = reg("entity.mire_hag.emerge");
    public static final RegistryObject<SoundEvent> HAG_DEATH = reg("entity.mire_hag.death");
    public static final RegistryObject<SoundEvent> HAG_CHANT = reg("entity.mire_hag.chant");
    public static final RegistryObject<SoundEvent> HAG_HURT = reg("entity.mire_hag.hurt");
    public static final RegistryObject<SoundEvent> HAG_CACKLE = reg("entity.mire_hag.cackle");
    public static final RegistryObject<SoundEvent> STAG_SNORT = reg("entity.grey_stag.snort");
    public static final RegistryObject<SoundEvent> STAG_CHARGE = reg("entity.grey_stag.charge");
    public static final RegistryObject<SoundEvent> STAG_BELLOW = reg("entity.grey_stag.bellow");
    public static final RegistryObject<SoundEvent> STAG_STOMP = reg("entity.grey_stag.stomp");
    public static final RegistryObject<SoundEvent> STAG_FADE = reg("entity.grey_stag.fade");
    public static final RegistryObject<SoundEvent> STAG_CHIME = reg("entity.grey_stag.chime");
    public static final RegistryObject<SoundEvent> OTTER_CHIRP = reg("entity.river_otter.chirp");
    public static final RegistryObject<SoundEvent> OTTER_SQUEAK = reg("entity.river_otter.squeak");
    public static final RegistryObject<SoundEvent> THORNMOTHER_CREAK = reg("entity.thornmother.creak");
    public static final RegistryObject<SoundEvent> THORNMOTHER_LASH = reg("entity.thornmother.lash");
    public static final RegistryObject<SoundEvent> THORNMOTHER_RUMBLE = reg("entity.thornmother.rumble");
    public static final RegistryObject<SoundEvent> THORNMOTHER_SPIKES = reg("entity.thornmother.spikes");
    public static final RegistryObject<SoundEvent> THORNMOTHER_SIGH = reg("entity.thornmother.sigh");
    public static final RegistryObject<SoundEvent> THORNMOTHER_STARLINGS = reg("entity.thornmother.starlings");
    public static final RegistryObject<SoundEvent> THORNMOTHER_CALL = reg("entity.thornmother.call");
    public static final RegistryObject<SoundEvent> THORNMOTHER_BOW_DRAW = reg("entity.thornmother.bow_draw");
    public static final RegistryObject<SoundEvent> THORNMOTHER_THORN_SHOT = reg("entity.thornmother.thorn_shot");
    public static final RegistryObject<SoundEvent> THORNMOTHER_ROAR = reg("entity.thornmother.roar");
    public static final RegistryObject<SoundEvent> THORNMOTHER_UPROOT = reg("entity.thornmother.uproot");
    public static final RegistryObject<SoundEvent> THORNMOTHER_ROOT_STEP = reg("entity.thornmother.root_step");
    public static final RegistryObject<SoundEvent> THORNMOTHER_SEED_BURST = reg("entity.thornmother.seed_burst");
    public static final RegistryObject<SoundEvent> AUTOMATON_CLUNK = reg("entity.dwarven_automaton.clunk");
    public static final RegistryObject<SoundEvent> AUTOMATON_HISS = reg("entity.dwarven_automaton.hiss");
    public static final RegistryObject<SoundEvent> AUTOMATON_STEP = reg("entity.dwarven_automaton.step");
    public static final RegistryObject<SoundEvent> AUTOMATON_TICK = reg("entity.dwarven_automaton.tick");
    public static final RegistryObject<SoundEvent> AUTOMATON_WHIR = reg("entity.dwarven_automaton.whir");
    public static final RegistryObject<SoundEvent> SALAMANDER_GULP = reg("entity.ember_salamander.gulp");
    public static final RegistryObject<SoundEvent> SALAMANDER_HISS = reg("entity.ember_salamander.hiss");
    public static final RegistryObject<SoundEvent> SALAMANDER_SPIT = reg("entity.ember_salamander.spit");
    public static final RegistryObject<SoundEvent> DWARF_CLANG = reg("entity.deepforge_dwarf.clang");
    public static final RegistryObject<SoundEvent> DWARF_GREET = reg("entity.deepforge_dwarf.greet");
    public static final RegistryObject<SoundEvent> DWARF_LAUGH = reg("entity.deepforge_dwarf.laugh");
    public static final RegistryObject<SoundEvent> DWARF_WHISTLE = reg("entity.deepforge_dwarf.whistle");
    public static final RegistryObject<SoundEvent> FORGEFATHER_ANVIL = reg("entity.forgefather.anvil");
    public static final RegistryObject<SoundEvent> FORGEFATHER_BELLOWS = reg("entity.forgefather.bellows");
    public static final RegistryObject<SoundEvent> FORGEFATHER_CLANK = reg("entity.forgefather.clank");
    public static final RegistryObject<SoundEvent> FORGEFATHER_COOL = reg("entity.forgefather.cool");
    public static final RegistryObject<SoundEvent> FORGEFATHER_HISS = reg("entity.forgefather.hiss");
    public static final RegistryObject<SoundEvent> FORGEFATHER_LAST_WORDS = reg("entity.forgefather.last_words");
    public static final RegistryObject<SoundEvent> FORGEFATHER_ROAR = reg("entity.forgefather.roar");
    public static final RegistryObject<SoundEvent> FORGEFATHER_SLAM = reg("entity.forgefather.slam");
    public static final RegistryObject<SoundEvent> CORAL_KNIGHT_BUBBLES = reg("entity.coral_knight.bubbles");
    public static final RegistryObject<SoundEvent> CORAL_KNIGHT_CLANK = reg("entity.coral_knight.clank");
    public static final RegistryObject<SoundEvent> CORAL_KNIGHT_SALUTE = reg("entity.coral_knight.salute");
    public static final RegistryObject<SoundEvent> CORAL_KNIGHT_STEP = reg("entity.coral_knight.step");
    public static final RegistryObject<SoundEvent> TIDE_WRAITH_CHIME = reg("entity.tide_wraith.chime");
    public static final RegistryObject<SoundEvent> TIDE_WRAITH_GURGLE = reg("entity.tide_wraith.gurgle");
    public static final RegistryObject<SoundEvent> TIDE_WRAITH_MOAN = reg("entity.tide_wraith.moan");
    public static final RegistryObject<SoundEvent> TIDE_WRAITH_SPLASH = reg("entity.tide_wraith.splash");
    public static final RegistryObject<SoundEvent> LANTERN_FISH_BLUB = reg("entity.lantern_fish.blub");
    public static final RegistryObject<SoundEvent> LANTERN_FISH_FLOP = reg("entity.lantern_fish.flop");
    public static final RegistryObject<SoundEvent> DROWNED_KING_BELL = reg("entity.drowned_king.bell");
    public static final RegistryObject<SoundEvent> DROWNED_KING_BUBBLES = reg("entity.drowned_king.bubbles");
    public static final RegistryObject<SoundEvent> DROWNED_KING_GROAN = reg("entity.drowned_king.groan");
    public static final RegistryObject<SoundEvent> DROWNED_KING_LAST_WORDS = reg("entity.drowned_king.last_words");
    public static final RegistryObject<SoundEvent> DROWNED_KING_STEP = reg("entity.drowned_king.step");
    public static final RegistryObject<SoundEvent> DROWNED_KING_SWING = reg("entity.drowned_king.swing");
    public static final RegistryObject<SoundEvent> DROWNED_KING_WAVE = reg("entity.drowned_king.wave");
    public static final RegistryObject<SoundEvent> HOLLOW_CULTIST_CAST = reg("entity.hollow_cultist.cast");
    public static final RegistryObject<SoundEvent> HOLLOW_CULTIST_CHANT = reg("entity.hollow_cultist.chant");
    public static final RegistryObject<SoundEvent> HOLLOW_CULTIST_FADE = reg("entity.hollow_cultist.fade");
    public static final RegistryObject<SoundEvent> HOLLOW_CULTIST_WHISPER = reg("entity.hollow_cultist.whisper");
    public static final RegistryObject<SoundEvent> GRAVE_HOUND_BAY = reg("entity.grave_hound.bay");
    public static final RegistryObject<SoundEvent> GRAVE_HOUND_BITE = reg("entity.grave_hound.bite");
    public static final RegistryObject<SoundEvent> GRAVE_HOUND_GROWL = reg("entity.grave_hound.growl");
    public static final RegistryObject<SoundEvent> GRAVE_HOUND_WHINE = reg("entity.grave_hound.whine");
    public static final RegistryObject<SoundEvent> GRAVE_HOUND_WHOOSH = reg("entity.grave_hound.whoosh");
    public static final RegistryObject<SoundEvent> CRYPT_LANTERN_CREAK = reg("entity.crypt_lantern.creak");
    public static final RegistryObject<SoundEvent> CRYPT_LANTERN_FIZZLE = reg("entity.crypt_lantern.fizzle");
    public static final RegistryObject<SoundEvent> CRYPT_LANTERN_FLARE = reg("entity.crypt_lantern.flare");
    public static final RegistryObject<SoundEvent> CRYPT_LANTERN_ZAP = reg("entity.crypt_lantern.zap");
    public static final RegistryObject<SoundEvent> HOLLOW_KING_ARMOR = reg("entity.hollow_king.armor");
    public static final RegistryObject<SoundEvent> HOLLOW_KING_BASH = reg("entity.hollow_king.bash");
    public static final RegistryObject<SoundEvent> HOLLOW_KING_DOUSE = reg("entity.hollow_king.douse");
    public static final RegistryObject<SoundEvent> HOLLOW_KING_HUM = reg("entity.hollow_king.hum");
    public static final RegistryObject<SoundEvent> HOLLOW_KING_LAST_WORDS = reg("entity.hollow_king.last_words");
    public static final RegistryObject<SoundEvent> HOLLOW_KING_STEP = reg("entity.hollow_king.step");
    public static final RegistryObject<SoundEvent> HOLLOW_KING_STOMP = reg("entity.hollow_king.stomp");
    public static final RegistryObject<SoundEvent> HOLLOW_KING_SWING = reg("entity.hollow_king.swing");

    public static final RegistryObject<SoundEvent> SKY_HARPY_SCREECH = reg("entity.sky_harpy.screech");
    public static final RegistryObject<SoundEvent> SKY_HARPY_CACKLE = reg("entity.sky_harpy.cackle");
    public static final RegistryObject<SoundEvent> SKY_HARPY_FLAP = reg("entity.sky_harpy.flap");
    public static final RegistryObject<SoundEvent> SKY_HARPY_WHOOSH = reg("entity.sky_harpy.whoosh");
    public static final RegistryObject<SoundEvent> SKY_HARPY_JINGLE = reg("entity.sky_harpy.jingle");
    public static final RegistryObject<SoundEvent> SKY_WHALE_SONG = reg("entity.sky_whale.song");
    public static final RegistryObject<SoundEvent> SKY_WHALE_BREATH = reg("entity.sky_whale.breath");
    public static final RegistryObject<SoundEvent> SKY_WHALE_SWOOSH = reg("entity.sky_whale.swoosh");
    public static final RegistryObject<SoundEvent> STORM_ELEMENTAL_RUMBLE = reg("entity.storm_elemental.rumble");
    public static final RegistryObject<SoundEvent> STORM_ELEMENTAL_GUST = reg("entity.storm_elemental.gust");
    public static final RegistryObject<SoundEvent> STORM_ELEMENTAL_ZAP = reg("entity.storm_elemental.zap");
    public static final RegistryObject<SoundEvent> STORM_ELEMENTAL_THUD = reg("entity.storm_elemental.thud");
    public static final RegistryObject<SoundEvent> STORM_ELEMENTAL_RAIN = reg("entity.storm_elemental.rain");
    public static final RegistryObject<SoundEvent> STORM_PALADIN_STEP = reg("entity.storm_paladin.step");
    public static final RegistryObject<SoundEvent> STORM_PALADIN_SWING = reg("entity.storm_paladin.swing");
    public static final RegistryObject<SoundEvent> STORM_PALADIN_THUNDER = reg("entity.storm_paladin.thunder");
    public static final RegistryObject<SoundEvent> STORM_PALADIN_CRACK = reg("entity.storm_paladin.crack");
    public static final RegistryObject<SoundEvent> STORM_PALADIN_WIND = reg("entity.storm_paladin.wind");
    public static final RegistryObject<SoundEvent> STORM_PALADIN_LAUGH = reg("entity.storm_paladin.laugh");
    public static final RegistryObject<SoundEvent> STORM_PALADIN_LAST_WORDS = reg("entity.storm_paladin.last_words");

    // NPCs, the pilgrim merchant and the cliff goat (animation keyframes name these)
    public static final RegistryObject<SoundEvent> ELOWEN_LAUGH = reg("entity.elowen.laugh");
    public static final RegistryObject<SoundEvent> ELOWEN_CHIME = reg("entity.elowen.chime");
    public static final RegistryObject<SoundEvent> ALDRIC_HM = reg("entity.ser_aldric.hm");
    public static final RegistryObject<SoundEvent> ALDRIC_LAUGH = reg("entity.ser_aldric.laugh");
    public static final RegistryObject<SoundEvent> ALDRIC_SIGH = reg("entity.ser_aldric.sigh");
    public static final RegistryObject<SoundEvent> ALDRIC_SWING = reg("entity.ser_aldric.swing");
    public static final RegistryObject<SoundEvent> ALDRIC_GRUNT = reg("entity.ser_aldric.grunt");
    public static final RegistryObject<SoundEvent> TRAVELLER_GREET = reg("entity.traveller.greet");
    public static final RegistryObject<SoundEvent> TRAVELLER_HUM = reg("entity.traveller.hum");
    public static final RegistryObject<SoundEvent> TRAVELLER_JINGLE = reg("entity.traveller.jingle");
    public static final RegistryObject<SoundEvent> TRAVELLER_GASP = reg("entity.traveller.gasp");
    public static final RegistryObject<SoundEvent> CLIFF_GOAT_BLEAT = reg("entity.cliff_goat.bleat");
    public static final RegistryObject<SoundEvent> CLIFF_GOAT_LEAP = reg("entity.cliff_goat.leap");
    public static final RegistryObject<SoundEvent> CLIFF_GOAT_RAM = reg("entity.cliff_goat.ram");
    public static final RegistryObject<SoundEvent> CLIFF_GOAT_HOOF = reg("entity.cliff_goat.hoof");

    private static RegistryObject<SoundEvent> reg(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, name)));
    }

    private ModSounds() {}
}
