package com.crownfall.registry;

import com.crownfall.Crownfall;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ArmorMaterial;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;

import java.util.EnumMap;

/**
 * T1 Squire's Steel: a little better than iron, clearly below diamond (docs/balance/armor.csv, weapons.csv).
 */
public final class ModMaterials {
    private ModMaterials() {}

    /** Tool tier for the Squire's Steel weapon line. Iron: 250 uses, +2 damage; diamond: 1561, +3. */
    public static final Tier SQUIRES_STEEL_TIER = new Tier() {
        @Override public int getUses() { return 375; }
        @Override public float getSpeed() { return 6.5f; }
        @Override public float getAttackDamageBonus() { return 2.5f; }
        @Override public int getLevel() { return 2; }
        @Override public int getEnchantmentValue() { return 14; }
        @Override public Ingredient getRepairIngredient() { return Ingredient.of(Items.IRON_INGOT); }
    };

    /** marko 2026-12-06: our armor broke too fast (players get hit a lot), so every Crownfall armor lasts 2.5x longer. */
    public static final double ARMOR_DURABILITY_SCALE = 2.5;

    static int scaled(int durability) { return (int) Math.round(durability * ARMOR_DURABILITY_SCALE); }

    public static final ArmorMaterial SQUIRES_STEEL_ARMOR = new ArmorMaterial() {
        // helmet 3, chest 6, legs 5, boots 2 = 16 (iron 15, diamond 20); toughness 1 (iron 0, diamond 2)
        private final EnumMap<ArmorItem.Type, Integer> defense = new EnumMap<>(ArmorItem.Type.class);
        {
            defense.put(ArmorItem.Type.HELMET, 3);
            defense.put(ArmorItem.Type.CHESTPLATE, 6);
            defense.put(ArmorItem.Type.LEGGINGS, 5);
            defense.put(ArmorItem.Type.BOOTS, 2);
        }
        private final EnumMap<ArmorItem.Type, Integer> durability = new EnumMap<>(ArmorItem.Type.class);
        {
            // vanilla base durability per slot (13, 15, 16, 11) times multiplier 20 (iron 15, diamond 33)
            durability.put(ArmorItem.Type.HELMET, 13 * 20);
            durability.put(ArmorItem.Type.CHESTPLATE, 16 * 20);
            durability.put(ArmorItem.Type.LEGGINGS, 15 * 20);
            durability.put(ArmorItem.Type.BOOTS, 11 * 20);
        }
        @Override public int getDurabilityForType(ArmorItem.Type type) { return scaled(durability.get(type)); }
        @Override public int getDefenseForType(ArmorItem.Type type) { return defense.get(type); }
        @Override public int getEnchantmentValue() { return 12; }
        @Override public SoundEvent getEquipSound() { return SoundEvents.ARMOR_EQUIP_IRON; }
        @Override public Ingredient getRepairIngredient() { return Ingredient.of(Items.IRON_INGOT); }
        /** Texture: assets/crownfall/textures/models/armor/squires_steel_layer_{1,2}.png */
        @Override public String getName() { return Crownfall.MOD_ID + ":squires_steel"; }
        @Override public float getToughness() { return 1.0f; }
        @Override public float getKnockbackResistance() { return 0.0f; }
    };

    // ================================================================ T2 and later, built from one recipe each

    /**
     * T2 Knightsteel: diamond-level. Armor 3/7/6/3 = 19, toughness 2 (diamond 20/2) but more durable
     * (x28) and more enchantable; weapons +3.5 (diamond +3).
     */
    public static final Tier KNIGHTSTEEL_TIER = tier(1100, 8.0f, 3.5f, 3, 16, () -> Ingredient.of(Items.DIAMOND));
    public static final ArmorMaterial KNIGHTSTEEL_ARMOR = armor("knightsteel", new int[]{3, 7, 6, 3}, 28, 15, 2.0f, 0.0f,
            SoundEvents.ARMOR_EQUIP_IRON, () -> Ingredient.of(Items.DIAMOND));

    /**
     * T3 Wildwood: living ancientwood bound in Twilight silver. Netherite-level mining, weapons +4,
     * armor 3/8/6/3 = 20 with toughness 2.5, very enchantable (elves).
     */
    public static final Tier WILDWOOD_TIER = tier(1600, 8.5f, 4.0f, 4, 20, () -> Ingredient.of(com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_PLANKS.get()));
    public static final ArmorMaterial WILDWOOD_ARMOR = armor("wildwood", new int[]{3, 8, 6, 3}, 33, 20, 2.5f, 0.05f,
            SoundEvents.ARMOR_EQUIP_LEATHER, () -> Ingredient.of(com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_PLANKS.get()));

    /** A tool tier from numbers (see docs/balance/weapons.csv). */
    /** T4 Emberforged steel (emberforged-armor.md): heavier than Wildwood, repaired with Emberforged ingots. */
    public static final Tier EMBERFORGED_TIER = tier(2000, 9.0f, 4.5f, 4, 14, () -> Ingredient.of(com.crownfall.registry.ModItems.EMBERFORGED_INGOT.get()));
    public static final ArmorMaterial EMBERFORGED_ARMOR = armor("emberforged", new int[]{4, 8, 7, 4}, 37, 12, 3.0f, 0.1f,
            SoundEvents.ARMOR_EQUIP_NETHERITE, () -> Ingredient.of(com.crownfall.registry.ModItems.EMBERFORGED_INGOT.get()));

    /** T5 Sunforged gold (sunforged-armor.md): the paladin's white-gold plate, very enchantable, repaired with Sunforged ingots. */
    public static final Tier SUNFORGED_TIER = tier(2400, 10.0f, 5.5f, 4, 18, () -> Ingredient.of(com.crownfall.registry.ModItems.SUNFORGED_INGOT.get()));
    public static final ArmorMaterial SUNFORGED_ARMOR = armor("sunforged", new int[]{4, 9, 7, 4}, 40, 18, 3.5f, 0.1f,
            SoundEvents.ARMOR_EQUIP_GOLD, () -> Ingredient.of(com.crownfall.registry.ModItems.SUNFORGED_INGOT.get()));

    /** T6 Abyssal iron (abyssal-armor.md): heavy lamellar from the deep, the toughest plate before the endgame. */
    public static final Tier ABYSSAL_TIER = tier(2800, 10.0f, 6.0f, 4, 12, () -> Ingredient.of(com.crownfall.registry.ModItems.ABYSSAL_INGOT.get()));
    public static final ArmorMaterial ABYSSAL_ARMOR = armor("abyssal", new int[]{4, 9, 8, 4}, 44, 12, 4.0f, 0.15f,
            SoundEvents.ARMOR_EQUIP_NETHERITE, () -> Ingredient.of(com.crownfall.registry.ModItems.ABYSSAL_INGOT.get()));

    /** T7 Crownsteel (crownsteel-armor.md): royal plate for the Crownbearer. Armor 5/9/8/4 = 26, toughness 4 x 4 = 16 (docs/balance/player_budget.csv). */
    public static final Tier CROWNSTEEL_TIER = tier(3400, 11.0f, 7.0f, 4, 25, () -> Ingredient.of(com.crownfall.registry.EndgameItems.CROWNSTEEL_INGOT.get()));
    public static final ArmorMaterial CROWNSTEEL_ARMOR = armor("crownsteel", new int[]{5, 9, 8, 4}, 48, 25, 4.0f, 0.15f,
            SoundEvents.ARMOR_EQUIP_NETHERITE, () -> Ingredient.of(com.crownfall.registry.EndgameItems.CROWNSTEEL_INGOT.get()));

    /** T8 Eternium (eternium-armor.md): the Legend's plate. Armor 5/10/9/4 = 28, toughness 4.5 x 4 = 18. */
    public static final Tier ETERNIUM_TIER = tier(4200, 12.0f, 8.0f, 4, 30, () -> Ingredient.of(com.crownfall.registry.EndgameItems.ETERNIUM_INGOT.get()));
    public static final ArmorMaterial ETERNIUM_ARMOR = armor("eternium", new int[]{5, 10, 9, 4}, 52, 30, 4.5f, 0.2f,
            SoundEvents.ARMOR_EQUIP_NETHERITE, () -> Ingredient.of(com.crownfall.registry.EndgameItems.ETERNIUM_INGOT.get()));

    public static Tier tier(int uses, float speed, float damageBonus, int level, int enchantability, java.util.function.Supplier<Ingredient> repair) {
        return new Tier() {
            @Override public int getUses() { return uses; }
            @Override public float getSpeed() { return speed; }
            @Override public float getAttackDamageBonus() { return damageBonus; }
            @Override public int getLevel() { return level; }
            @Override public int getEnchantmentValue() { return enchantability; }
            @Override public Ingredient getRepairIngredient() { return repair.get(); }
        };
    }

    /**
     * An armor material from numbers (see docs/balance/armor.csv). defense = helmet, chest, legs, boots.
     * Textures: assets/crownfall/textures/models/armor/{name}_layer_{1,2}.png
     */
    public static ArmorMaterial armor(String name, int[] defense, int durabilityMultiplier, int enchantability, float toughness,
                                      float knockbackResistance, SoundEvent equipSound, java.util.function.Supplier<Ingredient> repair) {
        int[] base = {13, 16, 15, 11}; // vanilla base durability: helmet, chest, legs, boots
        return new ArmorMaterial() {
            private int index(ArmorItem.Type type) {
                return switch (type) {
                    case HELMET -> 0;
                    case CHESTPLATE -> 1;
                    case LEGGINGS -> 2;
                    case BOOTS -> 3;
                };
            }
            @Override public int getDurabilityForType(ArmorItem.Type type) { return scaled(base[index(type)] * durabilityMultiplier); }
            @Override public int getDefenseForType(ArmorItem.Type type) { return defense[index(type)]; }
            @Override public int getEnchantmentValue() { return enchantability; }
            @Override public SoundEvent getEquipSound() { return equipSound; }
            @Override public Ingredient getRepairIngredient() { return repair.get(); }
            @Override public String getName() { return Crownfall.MOD_ID + ":" + name; }
            @Override public float getToughness() { return toughness; }
            @Override public float getKnockbackResistance() { return knockbackResistance; }
        };
    }
}
