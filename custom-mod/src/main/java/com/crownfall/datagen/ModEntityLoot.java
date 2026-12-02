package com.crownfall.datagen;

import com.crownfall.Crownfall;
import com.crownfall.entity.bandit.BanditVariant;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.ModItems;
import net.minecraft.data.loot.EntityLootSubProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.LootingEnchantFunction;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemKilledByPlayerCondition;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceWithLootingCondition;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.minecraft.world.level.storage.loot.providers.number.UniformGenerator;

import java.util.stream.Stream;

/** Bandit drops per variant (docs/balance/loot_tiers.csv, T1). Hungry outlaws: food, leather, a little iron, rare emeralds. */
public class ModEntityLoot extends EntityLootSubProvider {
    public ModEntityLoot() {
        super(FeatureFlags.REGISTRY.allFlags());
    }

    @Override
    public void generate() {
        add(ModEntities.BANDIT.get(), LootTable.lootTable()); // unused: each variant has its own table below
        add(ModEntities.BANDIT_LORD.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/bandit_lord)
        add(ModEntities.FALLEN_PALADIN.get(), LootTable.lootTable()); // unused: loot is rolled per player (bosses/fallen_paladin)
        variant(BanditVariant.RAIDER, pool(Items.LEATHER, 0, 1), pool(Items.BREAD, 0, 1), pool(Items.IRON_NUGGET, 0, 2), emerald(0.08f), signet());
        variant(BanditVariant.ARCHER, pool(Items.ARROW, 0, 3), pool(Items.LEATHER, 0, 1), emerald(0.08f));
        variant(BanditVariant.ROGUE, pool(Items.IRON_NUGGET, 0, 2), pool(Items.BREAD, 0, 1), emerald(0.12f), signet());
        variant(BanditVariant.BRUTE, pool(Items.LEATHER, 0, 2), pool(Items.IRON_NUGGET, 1, 3), pool(Items.COOKED_BEEF, 0, 1), emerald(0.08f));
    }

    private void variant(BanditVariant v, LootPool.Builder... pools) {
        LootTable.Builder t = LootTable.lootTable();
        for (LootPool.Builder p : pools) t.withPool(p);
        add(ModEntities.BANDIT.get(), ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/bandit/" + v.id()), t);
    }

    private static LootPool.Builder pool(Item item, int min, int max) {
        return LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(item)
                .apply(SetItemCountFunction.setCount(UniformGenerator.between(min, max)))
                .apply(LootingEnchantFunction.lootingMultiplier(UniformGenerator.between(0, 1))));
    }

    private static LootPool.Builder emerald(float chance) {
        return LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(Items.EMERALD))
                .when(LootItemKilledByPlayerCondition.killedByPlayer())
                .when(LootItemRandomChanceWithLootingCondition.randomChanceAndLootingBoost(chance, 0.02f));
    }

    /** Bandit Signet: rare ring from raiders and rogues (2 %, +1 % per Looting level). */
    private static LootPool.Builder signet() {
        return LootPool.lootPool().setRolls(ConstantValue.exactly(1)).add(LootItem.lootTableItem(ModItems.BANDIT_SIGNET.get()))
                .when(LootItemKilledByPlayerCondition.killedByPlayer())
                .when(LootItemRandomChanceWithLootingCondition.randomChanceAndLootingBoost(0.02f, 0.01f));
    }

    @Override
    protected Stream<EntityType<?>> getKnownEntityTypes() {
        return ModEntities.ENTITIES.getEntries().stream().map(e -> (EntityType<?>) e.get());
    }
}
