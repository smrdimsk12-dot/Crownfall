package com.crownfall.registry;

import com.crownfall.Crownfall;
import com.crownfall.item.ShortbowItem;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;

/**
 * Items. Weapon damage = 1 (hand) + tier bonus 2.5 + the number below; speed = 4 + the modifier below.
 * The numbers and DPS are in docs/balance/weapons.csv. Better Combat movesets live in
 * data/crownfall/weapon_attributes/.
 */
public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, Crownfall.MOD_ID);

    // ---- Squire's Steel armor (T1) ----
    public static final RegistryObject<ArmorItem> SQUIRES_STEEL_HELMET = armor("squires_steel_helmet", ArmorItem.Type.HELMET);
    public static final RegistryObject<ArmorItem> SQUIRES_STEEL_CHESTPLATE = armor("squires_steel_chestplate", ArmorItem.Type.CHESTPLATE);
    public static final RegistryObject<ArmorItem> SQUIRES_STEEL_LEGGINGS = armor("squires_steel_leggings", ArmorItem.Type.LEGGINGS);
    public static final RegistryObject<ArmorItem> SQUIRES_STEEL_BOOTS = armor("squires_steel_boots", ArmorItem.Type.BOOTS);

    // ---- Squire's Steel weapons (T1) ----
    /** 8.5 damage, 1.2 speed, two-handed (Better Combat claymore). */
    public static final RegistryObject<SwordItem> SQUIRES_STEEL_LONGSWORD = sword("squires_steel_longsword", 5, -2.8f);
    /** 6.5 damage, 1.6 speed, one-handed (sword). */
    public static final RegistryObject<SwordItem> SQUIRES_STEEL_ARMING_SWORD = sword("squires_steel_arming_sword", 3, -2.4f);
    /** 7.5 damage, 1.2 speed, one-handed (mace). */
    public static final RegistryObject<SwordItem> SQUIRES_STEEL_MACE = sword("squires_steel_mace", 4, -2.8f);
    /** 6.5 damage, 1.4 speed, two-handed with long reach (spear). */
    public static final RegistryObject<SwordItem> SQUIRES_STEEL_SPEAR = sword("squires_steel_spear", 3, -2.6f);
    /** 4.5 damage, 2.2 speed, dual wield (dagger). */
    public static final RegistryObject<SwordItem> SQUIRES_STEEL_DAGGER = sword("squires_steel_dagger", 1, -1.8f);
    public static final RegistryObject<ShortbowItem> SQUIRES_STEEL_SHORTBOW = ITEMS.register("squires_steel_shortbow",
            () -> new ShortbowItem(new Item.Properties().durability(420)));

    // ---- spawn eggs ----
    public static final RegistryObject<ForgeSpawnEggItem> BANDIT_SPAWN_EGG = ITEMS.register("bandit_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BANDIT, 0x7A5232, 0xB02A2A, new Item.Properties()));
    public static final RegistryObject<ForgeSpawnEggItem> BANDIT_LORD_SPAWN_EGG = ITEMS.register("bandit_lord_spawn_egg",
            () -> new ForgeSpawnEggItem(ModEntities.BANDIT_LORD, 0x5B5E63, 0xB02A2A, new Item.Properties()));

    public static List<RegistryObject<? extends Item>> squiresSteelWeapons() {
        return List.of(SQUIRES_STEEL_LONGSWORD, SQUIRES_STEEL_ARMING_SWORD, SQUIRES_STEEL_MACE, SQUIRES_STEEL_SPEAR,
                SQUIRES_STEEL_DAGGER, SQUIRES_STEEL_SHORTBOW);
    }

    public static List<RegistryObject<? extends Item>> squiresSteelArmor() {
        return List.of(SQUIRES_STEEL_HELMET, SQUIRES_STEEL_CHESTPLATE, SQUIRES_STEEL_LEGGINGS, SQUIRES_STEEL_BOOTS);
    }

    private static RegistryObject<ArmorItem> armor(String name, ArmorItem.Type type) {
        return ITEMS.register(name, () -> new ArmorItem(ModMaterials.SQUIRES_STEEL_ARMOR, type, new Item.Properties()));
    }

    private static RegistryObject<SwordItem> sword(String name, int damage, float speed) {
        return ITEMS.register(name, () -> new SwordItem(ModMaterials.SQUIRES_STEEL_TIER, damage, speed, new Item.Properties()));
    }

    private ModItems() {}
}
