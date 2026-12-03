package com.crownfall.registry;

import com.crownfall.item.FlavourItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

/** Items of the NPC and cliff goat batch: their spawn eggs and the goat's fleece. */
public final class NpcItems {
    private NpcItems() {}

    public static void init() {}

    /** A crafting material for warm clothes (Nightmare preset), from shearing a cliff goat. */
    public static final RegistryObject<FlavourItem> CLIFF_GOAT_FLEECE = ModItems.ITEMS.register("cliff_goat_fleece",
            () -> new FlavourItem(new Item.Properties(), "item.crownfall.cliff_goat_fleece"));

    public static final RegistryObject<ForgeSpawnEggItem> ELOWEN_SPAWN_EGG = ModItems.ITEMS.register("elowen_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.ELOWEN, 0xF2E6B8, 0xBA8C64, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> SER_ALDRIC_SPAWN_EGG = ModItems.ITEMS.register("ser_aldric_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.SER_ALDRIC, 0x707072, 0x2F5DA8, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> CAEDMON_SPAWN_EGG = ModItems.ITEMS.register("caedmon_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CAEDMON, 0xF2E6B8, 0xAEADAB, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> PILGRIM_MERCHANT_SPAWN_EGG = ModItems.ITEMS.register("pilgrim_merchant_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.PILGRIM_MERCHANT, 0xC9A43A, 0xB02A2A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> CLIFF_GOAT_SPAWN_EGG = ModItems.ITEMS.register("cliff_goat_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.CLIFF_GOAT, 0xE2DFD6, 0x7E6E58, new Item.Properties()));

    public static List<RegistryObject<ForgeSpawnEggItem>> spawnEggs() {
        return List.of(ELOWEN_SPAWN_EGG, SER_ALDRIC_SPAWN_EGG, CAEDMON_SPAWN_EGG, PILGRIM_MERCHANT_SPAWN_EGG, CLIFF_GOAT_SPAWN_EGG);
    }
}
