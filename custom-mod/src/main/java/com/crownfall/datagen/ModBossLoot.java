package com.crownfall.datagen;

import com.crownfall.entity.lord.BanditLordEntity;
import com.crownfall.entity.paladin.FallenPaladinEntity;
import com.crownfall.registry.ModItems;
import net.minecraft.data.loot.LootTableSubProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.EmptyLootItem;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.function.BiConsumer;

/**
 * Boss loot, rolled once for every player who fought (BanditLordEntity#givePersonalLoot).
 * Trinkets that will live in fort and watchtower chests (t1-trinkets.md) also drop here until those chests exist.
 */
public class ModBossLoot implements LootTableSubProvider {
    @Override
    public void generate(BiConsumer<ResourceLocation, LootTable.Builder> out) {
        LootPool.Builder weapon = LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                .add(EmptyLootItem.emptyItem().setWeight(65));
        ModItems.squiresSteelWeapons().forEach(w -> weapon.add(LootItem.lootTableItem(w.get()).setWeight(6)));
        LootPool.Builder armor = LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                .add(EmptyLootItem.emptyItem().setWeight(70));
        ModItems.squiresSteelArmor().forEach(a -> armor.add(LootItem.lootTableItem(a.get()).setWeight(8)));

        LootPool.Builder trinket = LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                .add(EmptyLootItem.emptyItem().setWeight(70))
                .add(LootItem.lootTableItem(ModItems.LUCKY_HORSESHOE.get()).setWeight(8))
                .add(LootItem.lootTableItem(ModItems.WAYWATCHER_LANTERN.get()).setWeight(8))
                .add(LootItem.lootTableItem(ModItems.PILGRIMS_PENDANT.get()).setWeight(7))
                .add(LootItem.lootTableItem(ModItems.SQUIRES_BELT.get()).setWeight(7));

        out.accept(BanditLordEntity.PERSONAL_LOOT, LootTable.lootTable()
                // Every player who fought gets the Spurs (T1 gate) and his Keepsake.
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.SQUIRES_SPURS.get())))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.KEEPSAKE_BANDIT_LORD.get())))
                .withPool(trinket)
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.IRON_INGOT)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 8)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.EMERALD)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 5)))))
                .withPool(weapon)
                .withPool(armor)
                .withPool(unique(ModItems.BANDIT_LORDS_CLEAVER.get())));

        // The Fallen Paladin: the Seal, the Keepsake, valuables, the T2 trinkets whose homes (cathedral loot,
        // the cleansed Sun shrine, the crypt, the knight quest line) don't exist yet, and Oathkeeper.
        LootPool.Builder paladinTrinket = LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                .add(EmptyLootItem.emptyItem().setWeight(60))
                .add(LootItem.lootTableItem(ModItems.VIGIL_RING.get()).setWeight(10))
                .add(LootItem.lootTableItem(ModItems.SUN_MEDALLION.get()).setWeight(10))
                .add(LootItem.lootTableItem(ModItems.PRAYER_BEADS.get()).setWeight(10))
                .add(LootItem.lootTableItem(ModItems.KNIGHTS_PENNON.get()).setWeight(10));
        out.accept(FallenPaladinEntity.PERSONAL_LOOT, LootTable.lootTable()
                // Every player who fought gets the Knight's Seal (T2 gate) and his Keepsake.
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.KNIGHTS_SEAL.get())))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.KEEPSAKE_FALLEN_PALADIN.get())))
                .withPool(paladinTrinket)
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.GOLD_INGOT)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 8)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.EMERALD)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 8)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                        .add(EmptyLootItem.emptyItem().setWeight(60))
                        .add(LootItem.lootTableItem(Items.DIAMOND).setWeight(40)))
                .withPool(unique(ModItems.OATHKEEPER.get())));

        // The Thornmother: the Shard of Wood (T3 gate) and the carved bird for everyone who fought, Verdant
        // valuables, the T3 trinkets whose homes (Verdant Reach ruins and elf camps) don't exist yet, and her Embrace.
        LootPool.Builder t3Trinket = LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(EmptyLootItem.emptyItem().setWeight(55));
        ModItems.t3Trinkets().forEach(t -> t3Trinket.add(LootItem.lootTableItem(t.get()).setWeight(7)));
        LootPool.Builder wildwood = LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(EmptyLootItem.emptyItem().setWeight(60));
        ModItems.wildwoodWeapons().forEach(w -> wildwood.add(LootItem.lootTableItem(w.get()).setWeight(5)));
        ModItems.wildwoodArmor().forEach(a -> wildwood.add(LootItem.lootTableItem(a.get()).setWeight(3)));
        out.accept(com.crownfall.entity.thornmother.ThornmotherEntity.PERSONAL_LOOT, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.SHARD_OF_WOOD.get())))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.KEEPSAKE_CARVED_BIRD.get())))
                .withPool(t3Trinket)
                .withPool(wildwood)
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.DIAMOND)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.EMERALD)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(6, 12)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(
                                com.crownfall.registry.VerdantBlocks.ANCIENTWOOD_SAPLING.get())
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2)))))
                .withPool(unique(ModItems.THORNMOTHERS_EMBRACE.get())));
        forgefather(out);
        drownedKing(out);
        hollowKing(out);
        stormPaladin(out);
        endgame(out);
        OptionalBossData.loot(out);
        loreBosses(out);
    }

    /**
     * The Void Sovereign: the Heart of the End (gate_7, a second way past the Ender Dragon) for everyone who fought,
     * and valuables. The Hollow Emperor: the Crown of Dawn, restored, for everyone who fought. No T7/T8 gear set
     * exists in the mod yet, so neither table rolls gear (known issue).
     */
    private static void endgame(java.util.function.BiConsumer<ResourceLocation, LootTable.Builder> out) {
        out.accept(com.crownfall.entity.voidsovereign.VoidSovereignEntity.PERSONAL_LOOT, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.HEART_OF_THE_END.get())))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.ENDER_PEARL)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 8)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.DIAMOND)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 8)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.NETHERITE_SCRAP)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 3)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.EMERALD)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(16, 24))))));
        out.accept(com.crownfall.entity.emperor.HollowEmperorEntity.PERSONAL_LOOT, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.CROWN_OF_DAWN.get())))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.NETHERITE_INGOT)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(1, 2)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.DIAMOND)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(6, 10)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.EMERALD)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(24, 32))))));
    }

    /** The Forgefather: the Shard of Fire (T4 gate) and the unfinished ring for everyone who fought, Emberforge valuables, the T4 trinkets and his Hammer. */
    private static void forgefather(java.util.function.BiConsumer<ResourceLocation, LootTable.Builder> out) {
        LootPool.Builder t4Trinket = LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(EmptyLootItem.emptyItem().setWeight(55));
        ModItems.t4Trinkets().forEach(t -> t4Trinket.add(LootItem.lootTableItem(t.get()).setWeight(7)));
        LootPool.Builder emberforged = LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(EmptyLootItem.emptyItem().setWeight(60));
        ModItems.emberforgedWeapons().forEach(w -> emberforged.add(LootItem.lootTableItem(w.get()).setWeight(5)));
        ModItems.emberforgedArmor().forEach(a -> emberforged.add(LootItem.lootTableItem(a.get()).setWeight(3)));
        out.accept(com.crownfall.entity.forgefather.ForgefatherEntity.PERSONAL_LOOT, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.SHARD_OF_FIRE.get())))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.KEEPSAKE_UNFINISHED_RING.get())))
                .withPool(t4Trinket)
                .withPool(emberforged)
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.EMBERFORGED_INGOT.get())
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 4)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.DIAMOND)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 4)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.EMERALD)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(8, 14)))))
                .withPool(unique(ModItems.FORGEFATHERS_HAMMER.get()))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.BRANNOCS_TONGS.get()))));
    }

    /** The Drowned King: the Shard of Water (T5 gate) and the ship drawing for everyone who fought, Sunforged gear, the T5 trinkets and Tidebreaker. */
    private static void drownedKing(java.util.function.BiConsumer<ResourceLocation, LootTable.Builder> out) {
        LootPool.Builder t5Trinket = LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(EmptyLootItem.emptyItem().setWeight(55));
        ModItems.t5Trinkets().forEach(t -> t5Trinket.add(LootItem.lootTableItem(t.get()).setWeight(6)));
        LootPool.Builder sunforged = LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(EmptyLootItem.emptyItem().setWeight(60));
        ModItems.sunforgedWeapons().forEach(w -> sunforged.add(LootItem.lootTableItem(w.get()).setWeight(5)));
        ModItems.sunforgedArmor().forEach(a -> sunforged.add(LootItem.lootTableItem(a.get()).setWeight(3)));
        out.accept(com.crownfall.entity.drownedking.DrownedKingEntity.PERSONAL_LOOT, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.SHARD_OF_WATER.get())))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.KEEPSAKE_SHIP_DRAWING.get())))
                .withPool(t5Trinket)
                .withPool(sunforged)
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.SUNFORGED_INGOT.get())
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 4)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.DIAMOND)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 5)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.EMERALD)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(10, 16)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.HEART_OF_THE_SEA)
                        .when(net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition.randomChance(0.25f))))
                .withPool(unique(ModItems.TIDEBREAKER.get())));
    }

    /** The Hollow King: the Shard of Stone (T6 gate) and Aldric's spur for everyone who fought, Abyssal gear and the T6 trinkets. */
    private static void hollowKing(java.util.function.BiConsumer<ResourceLocation, LootTable.Builder> out) {
        LootPool.Builder t6Trinket = LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(EmptyLootItem.emptyItem().setWeight(55));
        ModItems.t6Trinkets().forEach(t -> t6Trinket.add(LootItem.lootTableItem(t.get()).setWeight(11)));
        LootPool.Builder abyssal = LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(EmptyLootItem.emptyItem().setWeight(55));
        ModItems.abyssalWeapons().forEach(w -> abyssal.add(LootItem.lootTableItem(w.get()).setWeight(6)));
        ModItems.abyssalArmor().forEach(a -> abyssal.add(LootItem.lootTableItem(a.get()).setWeight(4)));
        out.accept(com.crownfall.entity.hollowking.HollowKingEntity.PERSONAL_LOOT, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.SHARD_OF_STONE.get())))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.KEEPSAKE_OLD_SPUR.get())))
                .withPool(t6Trinket)
                .withPool(abyssal)
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.ABYSSAL_INGOT.get())
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 4)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.DIAMOND)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 6)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.ECHO_SHARD)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 4)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.EMERALD)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(12, 18))))));
    }

    /**
     * The Storm Paladin: the Shard of Sky (gate_6, like the Shard of Stone) and her ribbon for everyone who fought,
     * the Shattered Sky trinkets (the storm-glass ring and windrunner sash have no other home yet), Abyssal gear
     * (T6 has no sky gear set) and valuables.
     */
    private static void stormPaladin(java.util.function.BiConsumer<ResourceLocation, LootTable.Builder> out) {
        LootPool.Builder skyTrinket = LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(EmptyLootItem.emptyItem().setWeight(50));
        ModItems.skyTrinkets().forEach(t -> skyTrinket.add(LootItem.lootTableItem(t.get()).setWeight(12)));
        LootPool.Builder abyssal = LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(EmptyLootItem.emptyItem().setWeight(55));
        ModItems.abyssalWeapons().forEach(w -> abyssal.add(LootItem.lootTableItem(w.get()).setWeight(6)));
        ModItems.abyssalArmor().forEach(a -> abyssal.add(LootItem.lootTableItem(a.get()).setWeight(4)));
        out.accept(com.crownfall.entity.stormpaladin.StormPaladinEntity.PERSONAL_LOOT, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.SHARD_OF_SKY.get())))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.KEEPSAKE_SQUIRES_RIBBON.get())))
                .withPool(skyTrinket)
                .withPool(abyssal)
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.SKYGLASS_SHARD.get())
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 6)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.ABYSSAL_INGOT.get())
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 4)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.DIAMOND)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 6)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.EMERALD)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(12, 18))))));
    }

    /** A named unique: 12 % per player per kill. */
    private static LootPool.Builder unique(net.minecraft.world.level.ItemLike item) {
        return LootPool.lootPool().setRolls(ConstantValue.exactly(1))
                .add(EmptyLootItem.emptyItem().setWeight(88))
                .add(LootItem.lootTableItem(item).setWeight(12));
    }

    /** The 0.6 lore bosses: their Keepsake for everyone who fought, an Adventurer's Pack, tier valuables and trinkets. */
    private static void loreBosses(java.util.function.BiConsumer<ResourceLocation, LootTable.Builder> out) {
        out.accept(com.crownfall.entity.lore.LoreBoss.loot("goblin_king"), lore(ModItems.KEEPSAKE_PAPER_CROWN.get(),
                com.crownfall.registry.EndgameItems.REWARD_CRATE_RARE.get(), ModItems.t1Trinkets(), Items.IRON_INGOT, 3, 6, 6, 10));
        out.accept(com.crownfall.entity.lore.LoreBoss.loot("bell_warden"), lore(ModItems.KEEPSAKE_BELL_RIBBON.get(),
                com.crownfall.registry.EndgameItems.REWARD_CRATE_RARE.get(), ModItems.t2Trinkets(), Items.GOLD_INGOT, 2, 4, 8, 12));
        out.accept(com.crownfall.entity.lore.LoreBoss.loot("ash_apprentice"), lore(ModItems.KEEPSAKE_FIRST_NAIL.get(),
                com.crownfall.registry.EndgameItems.REWARD_CRATE_EPIC.get(), ModItems.t4Trinkets(), ModItems.EMBERFORGED_INGOT.get(), 3, 5, 10, 16)
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.DIAMOND)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 3))))));
        out.accept(com.crownfall.entity.lore.LoreBoss.loot("gravewarden"), lore(ModItems.KEEPSAKE_GRAVEDIGGERS_LEDGER.get(),
                com.crownfall.registry.EndgameItems.REWARD_CRATE_EPIC.get(), ModItems.t6Trinkets(), Items.ECHO_SHARD, 2, 4, 14, 20)
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.DIAMOND)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(3, 5)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(com.crownfall.registry.EndgameItems.REWARD_CRATE_LEGENDARY.get())
                        .when(net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition.randomChance(0.25f)))));
    }

    private static LootTable.Builder lore(net.minecraft.world.item.Item keepsake, net.minecraft.world.item.Item crate,
                                          java.util.List<? extends net.minecraftforge.registries.RegistryObject<? extends net.minecraft.world.item.Item>> trinkets,
                                          net.minecraft.world.item.Item valuable, int vMin, int vMax, int eMin, int eMax) {
        LootPool.Builder trinket = LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(EmptyLootItem.emptyItem().setWeight(50));
        trinkets.forEach(t -> trinket.add(LootItem.lootTableItem(t.get()).setWeight(8)));
        return LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(keepsake)))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(crate)))
                .withPool(trinket)
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(valuable)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(vMin, vMax)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.EMERALD)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(eMin, eMax)))));
    }
}
