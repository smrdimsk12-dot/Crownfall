package com.crownfall.entity;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.entity.Entity;
import net.minecraftforge.registries.ForgeRegistries;
import software.bernie.geckolib.core.animatable.GeoAnimatable;
import software.bernie.geckolib.core.keyframe.event.SoundKeyframeEvent;

/** Shared GeckoLib helpers. Animations only run on the client, so these handlers only run there. */
public final class CrownfallAnimations {
    private CrownfallAnimations() {}

    /** Plays the sound named in an animation's sound keyframe (for example crownfall:entity.bandit.swing). */
    public static <T extends GeoAnimatable> void playKeyframeSound(SoundKeyframeEvent<T> event) {
        if (!(event.getAnimatable() instanceof Entity entity)) return;
        ResourceLocation id = ResourceLocation.tryParse(event.getKeyframeData().getSound());
        if (id == null) return;
        SoundEvent sound = ForgeRegistries.SOUND_EVENTS.getValue(id);
        if (sound == null) return;
        entity.level().playLocalSound(entity.getX(), entity.getY(), entity.getZ(), sound, entity.getSoundSource(), 1.0f,
                0.95f + entity.level().random.nextFloat() * 0.1f, false);
    }
}
