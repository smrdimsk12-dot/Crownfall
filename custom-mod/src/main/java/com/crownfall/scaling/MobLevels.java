package com.crownfall.scaling;

import com.crownfall.Crownfall;
import com.crownfall.network.CrownfallNetwork;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;

/** Where a mob's level is stored (entity persistent NBT, so it survives chunk unloads and restarts). */
public final class MobLevels {
    public static final String TAG = "crownfall_level";

    /** Mobs the engine never touches (bosses with fixed tier stats). */
    public static final TagKey<EntityType<?>> SCALING_EXEMPT = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "scaling_exempt"));
    /** Elite mobs: + eliteBonus levels and the party multiplier on health. */
    public static final TagKey<EntityType<?>> ELITES = TagKey.create(Registries.ENTITY_TYPE, ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "elites"));

    private MobLevels() {}

    public static int get(Entity entity) {
        return entity.getPersistentData().getInt(TAG);
    }

    public static boolean has(Entity entity) {
        return entity.getPersistentData().contains(TAG);
    }

    /** For bosses: show a fixed level without any stat change. */
    public static void setFixed(Entity entity, int level) {
        entity.getPersistentData().putInt(TAG, level);
        if (!entity.level().isClientSide) CrownfallNetwork.broadcastLevel(entity, level);
    }
}
