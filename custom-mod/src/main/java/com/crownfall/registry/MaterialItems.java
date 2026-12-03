package com.crownfall.registry;

import com.crownfall.item.StoryItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Rarity;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

/**
 * Raw materials and ladder bars whose art exists (tier-materials.md), plus the last two Throne Gate keys
 * (Shard of Sky, Heart of the End). Registered into {@link ModItems#ITEMS}.
 */
public final class MaterialItems {
    private MaterialItems() {}

    /** Forces class loading from ModBlocks so these register with the rest. */
    static void init() {}

    public static final RegistryObject<Item> SQUIRES_STEEL_INGOT = ModItems.ITEMS.register("squires_steel_ingot", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> KNIGHTSTEEL_INGOT = ModItems.ITEMS.register("knightsteel_ingot", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> TWILIGHT_SILVER_INGOT = ModItems.ITEMS.register("twilight_silver_ingot", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> HEARTWOOD_PLANK_BUNDLE = ModItems.ITEMS.register("heartwood_plank_bundle", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> RAW_ABYSSAL_IRON = ModItems.ITEMS.register("raw_abyssal_iron", () -> new Item(new Item.Properties()));
    public static final RegistryObject<Item> CROWNSTEEL_INGOT = ModItems.ITEMS.register("crownsteel_ingot", () -> new Item(new Item.Properties().fireResistant()));
    public static final RegistryObject<Item> ETERNIUM_INGOT = ModItems.ITEMS.register("eternium_ingot", () -> new Item(new Item.Properties().fireResistant().rarity(Rarity.EPIC)));
    public static final RegistryObject<Item> ETERNIUM_DUST = ModItems.ITEMS.register("eternium_dust", () -> new Item(new Item.Properties().fireResistant().rarity(Rarity.EPIC)));

    /** The fifth shard (T7). Held by the Throne Gate. Source: the End's dragon fight (gate_6 to gate_7 in the scripts). */
    public static final RegistryObject<StoryItem> SHARD_OF_SKY = ModItems.ITEMS.register("shard_of_sky",
            () -> new StoryItem(new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC), "item.crownfall.shard_of_sky", 0));
    /** Crafted from the dragon egg (progression.md). It opens the Throne Gate. */
    public static final RegistryObject<StoryItem> HEART_OF_THE_END = ModItems.ITEMS.register("heart_of_the_end",
            () -> new StoryItem(new Item.Properties().stacksTo(1).fireResistant().rarity(Rarity.EPIC), "item.crownfall.heart_of_the_end", 0));

    /** Items that only need a flat inventory icon. */
    public static List<RegistryObject<? extends Item>> flat() {
        return List.of(SQUIRES_STEEL_INGOT, KNIGHTSTEEL_INGOT, TWILIGHT_SILVER_INGOT, HEARTWOOD_PLANK_BUNDLE, RAW_ABYSSAL_IRON, CROWNSTEEL_INGOT,
                ETERNIUM_INGOT, ETERNIUM_DUST, SHARD_OF_SKY, HEART_OF_THE_END);
    }
}
