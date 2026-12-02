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

    private static RegistryObject<SoundEvent> reg(String name) {
        return SOUNDS.register(name, () -> SoundEvent.createVariableRangeEvent(ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, name)));
    }

    private ModSounds() {}
}
