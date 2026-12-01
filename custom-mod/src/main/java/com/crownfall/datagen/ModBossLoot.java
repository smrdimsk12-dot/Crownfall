package com.crownfall.datagen;

import com.crownfall.entity.lord.BanditLordEntity;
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
 * The Bandit Lord's Keepsake and the Squire's Spurs join this table with the T1 trinkets (t1-trinkets.md).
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

        out.accept(BanditLordEntity.PERSONAL_LOOT, LootTable.lootTable()
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.IRON_INGOT)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(4, 8)))))
                .withPool(LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.EMERALD)
                        .apply(SetItemCountFunction.setCount(UniformGenerator.between(2, 5)))))
                .withPool(weapon)
                .withPool(armor));
    }
}
