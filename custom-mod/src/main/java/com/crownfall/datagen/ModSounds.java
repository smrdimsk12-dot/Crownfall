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
        borrow(TEMPLAR_WHISPER, "ambient.soul_sand_valley.mood");
    }

    private void borrow(RegistryObject<SoundEvent> event, String vanillaEvent) {
        add(event, SoundDefinition.definition()
                .subtitle("subtitles.crownfall." + event.getId().getPath())
                .with(SoundDefinition.Sound.sound(ResourceLocation.withDefaultNamespace(vanillaEvent), SoundDefinition.SoundType.EVENT)));
    }
}
