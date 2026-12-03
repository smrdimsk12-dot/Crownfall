package com.crownfall.datagen;

import com.crownfall.Crownfall;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.common.data.SoundDefinition;
import net.minecraftforge.common.data.SoundDefinitionsProvider;
import net.minecraftforge.registries.RegistryObject;

import static com.crownfall.registry.ModSounds.*;

/**
 * sounds.json. Until the team records Crownfall's own sounds, every event borrows a vanilla sound.
 * To use a real recording later: put the .ogg in assets/crownfall/sounds/ and point the event at it here.
 */
public class ModSounds extends SoundDefinitionsProvider {
    public ModSounds(PackOutput out, ExistingFileHelper files) {
        super(out, Crownfall.MOD_ID, files);
    }

    @Override
    public void registerSounds() {
        borrow(BANDIT_SWING, "entity.player.attack.sweep");
        borrow(BANDIT_BOW_RELEASE, "entity.arrow.shoot");
        borrow(BANDIT_WHISTLE, "entity.villager.celebrate");
        borrow(LORD_WINDUP, "entity.ravager.attack");
        borrow(LORD_SWING, "entity.player.attack.sweep");
        borrow(LORD_IMPACT, "entity.generic.explode");
        borrow(LORD_SHIELD_BASH, "item.shield.block");
        borrow(LORD_WHISTLE, "event.raid.horn");
        borrow(LORD_ROAR, "entity.ravager.roar");
        borrow(LORD_SCRAPE, "block.gravel.step");
        borrow(LORD_CRASH, "entity.zombie.attack_wooden_door");
        borrow(LORD_CLEAVER_DROP, "block.anvil.land");
        borrow(PALADIN_WINDUP, "item.armor.equip_iron");
        borrow(PALADIN_SWING, "entity.player.attack.sweep");
        borrow(PALADIN_GLINT, "block.amethyst_block.chime");
        borrow(PALADIN_THRUST, "item.trident.throw");
        borrow(PALADIN_SHIELD_UP, "item.armor.equip_chain");
        borrow(PALADIN_SHIELD_BASH, "item.shield.block");
        borrow(PALADIN_STAGGER, "entity.iron_golem.damage");
        borrow(PALADIN_CHANT, "block.beacon.ambient");
        borrow(PALADIN_LEAP, "entity.player.attack.knockback");
        borrow(PALADIN_SLAM, "entity.generic.explode");
        borrow(PALADIN_ARMOR_STEP, "entity.iron_golem.step");
        borrow(PALADIN_CURSE_FLARE, "block.respawn_anchor.deplete");
        borrow(PALADIN_VISOR, "block.iron_trapdoor.open");
        borrow(GOBLIN_DRUM, "block.note_block.basedrum");
        borrow(GOBLIN_GIGGLE, "entity.piglin.ambient");
        borrow(GOBLIN_SCREECH, "entity.piglin.hurt");
        borrow(GOBLIN_SLING_RELEASE, "entity.snowball.throw");
        borrow(GOBLIN_SLING_WHIRL, "entity.player.attack.nodamage");
        borrow(GOBLIN_STAB, "entity.player.attack.weak");
        borrow(CAPTAIN_DEATH, "entity.pillager.death");
        borrow(CAPTAIN_HORN, "event.raid.horn");
        borrow(CAPTAIN_HURT, "entity.pillager.hurt");
        borrow(CAPTAIN_KICK, "entity.player.attack.knockback");
        borrow(CAPTAIN_LAUGH, "entity.pillager.celebrate");
        borrow(CAPTAIN_SWING, "entity.player.attack.sweep");
        borrow(TEMPLAR_CLANK, "entity.iron_golem.step");
        borrow(TEMPLAR_COLLAPSE, "entity.zombie.break_wooden_door");
        borrow(TEMPLAR_GLINT, "block.amethyst_block.chime");
        borrow(TEMPLAR_RISE, "item.armor.equip_chain");
        borrow(TEMPLAR_SWING, "entity.player.attack.sweep");
        borrow(THORNLING_RUSTLE, "block.azalea_leaves.step");
        borrow(THORNLING_SNAP, "entity.fox.bite");
        borrow(THORNLING_EMERGE, "block.rooted_dirt.break");
        borrow(THORNLING_BURROW, "block.rooted_dirt.place");
        borrow(THORNLING_SPIT, "entity.llama.spit");
        borrow(THORNLING_SQUEAK, "entity.bat.hurt");
        borrow(ELF_BOW_DRAW, "item.crossbow.loading_middle");
        borrow(ELF_BOW_RELEASE, "entity.arrow.shoot");
        borrow(ELF_SLASH, "entity.player.attack.sweep");
        borrow(ELF_DEATH, "entity.generic.death");
        borrow(ELF_LEAP, "entity.goat.long_jump");
        borrow(ELF_HURT, "entity.generic.hurt");
        borrow(TREANT_CREAK, "block.wood.step");
        borrow(TREANT_STEP, "entity.iron_golem.step");
        borrow(TREANT_GROAN, "entity.ravager.ambient");
        borrow(TREANT_SLAM, "entity.generic.explode");
        borrow(TREANT_SWISH, "entity.player.attack.sweep");
        borrow(TREANT_CRACK, "block.wood.break");
        borrow(TREANT_FALL, "entity.zombie.break_wooden_door");
        borrow(TROLL_GRUNT, "entity.ravager.ambient");
        borrow(TROLL_STEP, "entity.iron_golem.step");
        borrow(TROLL_SMASH, "entity.ravager.attack");
        borrow(TROLL_THROW, "entity.snowball.throw");
        borrow(TROLL_DEATH, "entity.generic.death");
        borrow(TROLL_SNORE, "entity.fox.sleep");
        borrow(TROLL_ROAR, "entity.ravager.roar");
        borrow(TROLL_HURT, "entity.generic.hurt");
        borrow(HAG_MUTTER, "entity.witch.ambient");
        borrow(HAG_THROW, "entity.snowball.throw");
        borrow(HAG_SINK, "block.mud.break");
        borrow(HAG_EMERGE, "block.rooted_dirt.break");
        borrow(HAG_DEATH, "entity.generic.death");
        borrow(HAG_CHANT, "entity.evoker.prepare_attack");
        borrow(HAG_HURT, "entity.generic.hurt");
        borrow(HAG_CACKLE, "entity.witch.celebrate");
        borrow(STAG_SNORT, "entity.horse.breathe");
        borrow(STAG_CHARGE, "entity.horse.gallop");
        borrow(STAG_BELLOW, "entity.goat.screaming.ambient");
        borrow(STAG_STOMP, "entity.ravager.step");
        borrow(STAG_FADE, "block.amethyst_block.resonate");
        borrow(STAG_CHIME, "block.amethyst_block.chime");
        borrow(OTTER_CHIRP, "entity.fox.ambient");
        borrow(OTTER_SQUEAK, "entity.bat.hurt");
        borrow(THORNMOTHER_CREAK, "block.wood.step");
        borrow(THORNMOTHER_LASH, "entity.player.attack.sweep");
        borrow(THORNMOTHER_RUMBLE, "entity.warden.dig");
        borrow(THORNMOTHER_SPIKES, "block.pointed_dripstone.break");
        borrow(THORNMOTHER_SIGH, "entity.allay.ambient_without_item");
        borrow(THORNMOTHER_STARLINGS, "entity.parrot.fly");
        borrow(THORNMOTHER_CALL, "entity.allay.item_given");
        borrow(THORNMOTHER_BOW_DRAW, "item.crossbow.loading_middle");
        borrow(THORNMOTHER_THORN_SHOT, "entity.llama.spit");
        borrow(THORNMOTHER_ROAR, "entity.ravager.roar");
        borrow(THORNMOTHER_UPROOT, "block.rooted_dirt.break");
        borrow(THORNMOTHER_ROOT_STEP, "block.root.place");
        borrow(THORNMOTHER_SEED_BURST, "block.azalea.break");
        borrow(AUTOMATON_CLUNK, "block.anvil.land");
        borrow(AUTOMATON_HISS, "block.fire.extinguish");
        borrow(AUTOMATON_STEP, "entity.iron_golem.step");
        borrow(AUTOMATON_TICK, "block.comparator.click");
        borrow(AUTOMATON_WHIR, "block.piston.extend");
        borrow(SALAMANDER_GULP, "entity.generic.drink");
        borrow(SALAMANDER_HISS, "entity.strider.hurt");
        borrow(SALAMANDER_SPIT, "entity.blaze.shoot");
        borrow(DWARF_CLANG, "block.anvil.use");
        borrow(DWARF_GREET, "entity.villager.ambient");
        borrow(DWARF_LAUGH, "entity.villager.yes");
        borrow(DWARF_WHISTLE, "block.note_block.flute");
        borrow(FORGEFATHER_ANVIL, "block.anvil.place");
        borrow(FORGEFATHER_BELLOWS, "entity.blaze.burn");
        borrow(FORGEFATHER_CLANK, "entity.iron_golem.step");
        borrow(FORGEFATHER_COOL, "block.lava.extinguish");
        borrow(FORGEFATHER_HISS, "block.fire.extinguish");
        borrow(FORGEFATHER_LAST_WORDS, "block.respawn_anchor.deplete");
        borrow(FORGEFATHER_ROAR, "entity.ravager.roar");
        borrow(FORGEFATHER_SLAM, "entity.generic.explode");
        borrow(CORAL_KNIGHT_BUBBLES, "entity.drowned.ambient_water");
        borrow(CORAL_KNIGHT_CLANK, "item.armor.equip_chain");
        borrow(CORAL_KNIGHT_SALUTE, "item.armor.equip_iron");
        borrow(CORAL_KNIGHT_STEP, "entity.drowned.step");
        borrow(TIDE_WRAITH_CHIME, "block.amethyst_block.chime");
        borrow(TIDE_WRAITH_GURGLE, "entity.drowned.ambient_water");
        borrow(TIDE_WRAITH_MOAN, "entity.drowned.ambient");
        borrow(TIDE_WRAITH_SPLASH, "entity.generic.splash");
        borrow(LANTERN_FISH_BLUB, "entity.tropical_fish.ambient");
        borrow(LANTERN_FISH_FLOP, "entity.tropical_fish.flop");
        borrow(DROWNED_KING_BELL, "block.bell.use");
        borrow(DROWNED_KING_BUBBLES, "block.bubble_column.upwards_ambient");
        borrow(DROWNED_KING_GROAN, "entity.elder_guardian.ambient");
        borrow(DROWNED_KING_LAST_WORDS, "ambient.underwater.exit");
        borrow(DROWNED_KING_STEP, "entity.drowned.step");
        borrow(DROWNED_KING_SWING, "entity.player.attack.sweep");
        borrow(DROWNED_KING_WAVE, "entity.elder_guardian.curse");
        borrow(HOLLOW_CULTIST_CAST, "entity.evoker.cast_spell");
        borrow(HOLLOW_CULTIST_CHANT, "entity.evoker.prepare_summon");
        borrow(HOLLOW_CULTIST_FADE, "entity.vex.death");
        borrow(HOLLOW_CULTIST_WHISPER, "entity.vex.ambient");
        borrow(GRAVE_HOUND_BAY, "entity.wolf.howl");
        borrow(GRAVE_HOUND_BITE, "entity.wolf.growl");
        borrow(GRAVE_HOUND_GROWL, "entity.wolf.growl");
        borrow(GRAVE_HOUND_WHINE, "entity.wolf.whine");
        borrow(GRAVE_HOUND_WHOOSH, "entity.phantom.flap");
        borrow(CRYPT_LANTERN_CREAK, "block.chain.step");
        borrow(CRYPT_LANTERN_FIZZLE, "block.fire.extinguish");
        borrow(CRYPT_LANTERN_FLARE, "entity.blaze.shoot");
        borrow(CRYPT_LANTERN_ZAP, "entity.shulker.shoot");
        borrow(HOLLOW_KING_ARMOR, "item.armor.equip_netherite");
        borrow(HOLLOW_KING_BASH, "item.shield.block");
        borrow(HOLLOW_KING_DOUSE, "block.candle.extinguish");
        borrow(HOLLOW_KING_HUM, "block.beacon.ambient");
        borrow(HOLLOW_KING_LAST_WORDS, "block.respawn_anchor.deplete");
        borrow(HOLLOW_KING_STEP, "entity.iron_golem.step");
        borrow(HOLLOW_KING_STOMP, "entity.ravager.stunned");
        borrow(HOLLOW_KING_SWING, "entity.player.attack.sweep");
        borrow(SKY_HARPY_SCREECH, "entity.phantom.ambient");
        borrow(SKY_HARPY_CACKLE, "entity.witch.celebrate");
        borrow(SKY_HARPY_FLAP, "entity.parrot.fly");
        borrow(SKY_HARPY_WHOOSH, "entity.phantom.swoop");
        borrow(SKY_HARPY_JINGLE, "block.note_block.bell");
        borrow(SKY_WHALE_SONG, "block.conduit.ambient");
        borrow(SKY_WHALE_BREATH, "entity.horse.breathe");
        borrow(SKY_WHALE_SWOOSH, "entity.phantom.flap");
        borrow(STORM_ELEMENTAL_RUMBLE, "entity.lightning_bolt.thunder");
        borrow(STORM_ELEMENTAL_GUST, "item.elytra.flying");
        borrow(STORM_ELEMENTAL_ZAP, "entity.lightning_bolt.impact");
        borrow(STORM_ELEMENTAL_THUD, "block.anvil.land");
        borrow(STORM_ELEMENTAL_RAIN, "weather.rain");
        borrow(STORM_PALADIN_STEP, "block.chain.step");
        borrow(STORM_PALADIN_SWING, "entity.player.attack.sweep");
        borrow(STORM_PALADIN_THUNDER, "entity.lightning_bolt.thunder");
        borrow(STORM_PALADIN_CRACK, "entity.lightning_bolt.impact");
        borrow(STORM_PALADIN_WIND, "item.elytra.flying");
        borrow(STORM_PALADIN_LAUGH, "entity.vindicator.celebrate");
        borrow(STORM_PALADIN_LAST_WORDS, "block.amethyst_block.chime");
        borrow(TEMPLAR_WHISPER, "ambient.soul_sand_valley.mood");
        npcSounds();
    }

    private void npcSounds() {
        borrow(ELOWEN_LAUGH, "entity.villager.celebrate");
        borrow(ELOWEN_CHIME, "block.amethyst_block.chime");
        borrow(ALDRIC_HM, "entity.villager.ambient");
        borrow(ALDRIC_LAUGH, "entity.villager.yes");
        borrow(ALDRIC_SIGH, "entity.villager.no");
        borrow(ALDRIC_SWING, "entity.player.attack.sweep");
        borrow(ALDRIC_GRUNT, "entity.villager.hurt");
        borrow(TRAVELLER_GREET, "entity.wandering_trader.yes");
        borrow(TRAVELLER_HUM, "entity.wandering_trader.ambient");
        borrow(TRAVELLER_JINGLE, "block.chain.step");
        borrow(TRAVELLER_GASP, "entity.wandering_trader.hurt");
        borrow(CLIFF_GOAT_BLEAT, "entity.goat.ambient");
        borrow(CLIFF_GOAT_LEAP, "entity.goat.long_jump");
        borrow(CLIFF_GOAT_RAM, "entity.goat.ram_impact");
        borrow(CLIFF_GOAT_HOOF, "block.stone.step");
    }

    private void borrow(RegistryObject<SoundEvent> event, String vanillaEvent) {
        add(event, SoundDefinition.definition()
                .subtitle("subtitles.crownfall." + event.getId().getPath())
                .with(SoundDefinition.Sound.sound(ResourceLocation.withDefaultNamespace(vanillaEvent), SoundDefinition.SoundType.EVENT)));
    }
}
