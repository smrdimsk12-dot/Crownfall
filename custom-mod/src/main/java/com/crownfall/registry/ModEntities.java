package com.crownfall.registry;

import com.crownfall.Crownfall;
import com.crownfall.entity.bandit.BanditEntity;
import com.crownfall.entity.lord.BanditLordEntity;
import com.crownfall.entity.paladin.FallenPaladinEntity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES = DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, Crownfall.MOD_ID);

    /** One entity type, four variants (raider, archer, rogue, brute). The brute's bigger box comes from getDimensions. */
    public static final RegistryObject<EntityType<BanditEntity>> BANDIT = ENTITIES.register("bandit",
            () -> EntityType.Builder.of(BanditEntity::new, MobCategory.MONSTER)
                    .sized(0.6f, 1.95f).clientTrackingRange(10).build("crownfall:bandit"));

    /** 1.5x a player: 1.2 x 2.9 blocks (bandit-lord.md §1). */
    public static final RegistryObject<EntityType<BanditLordEntity>> BANDIT_LORD = ENTITIES.register("bandit_lord",
            () -> EntityType.Builder.of(BanditLordEntity::new, MobCategory.MONSTER)
                    .sized(1.2f, 2.9f).fireImmune().clientTrackingRange(10).build("crownfall:bandit_lord"));

    /** 1.4x a player: 1.0 x 2.6 blocks (fallen-paladin.md §1). */
    public static final RegistryObject<EntityType<FallenPaladinEntity>> FALLEN_PALADIN = ENTITIES.register("fallen_paladin",
            () -> EntityType.Builder.of(FallenPaladinEntity::new, MobCategory.MONSTER)
                    .sized(1.0f, 2.6f).fireImmune().clientTrackingRange(10).build("crownfall:fallen_paladin"));

    private ModEntities() {}
}
