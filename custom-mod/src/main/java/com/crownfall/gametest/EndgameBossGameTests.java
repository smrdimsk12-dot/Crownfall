package com.crownfall.gametest;

import com.crownfall.Crownfall;
import com.crownfall.entity.emperor.HollowEmperorAction;
import com.crownfall.entity.emperor.HollowEmperorEntity;
import com.crownfall.entity.hollowhost.HollowSoldierEntity;
import com.crownfall.entity.voidsovereign.VoidSovereignAction;
import com.crownfall.entity.voidsovereign.VoidSovereignEntity;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.ModItems;
import com.crownfall.world.EndgameState;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.animal.Pig;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

import java.util.List;

/** GameTests for the endgame: the Hollow Host, the Void Sovereign and the Hollow Emperor. */
@GameTestHolder(Crownfall.MOD_ID)
@PrefixGameTestTemplate(false)
public final class EndgameBossGameTests {
    private static final String PLATFORM = "gametest_platform";

    private EndgameBossGameTests() {}

    private static double base(LivingEntity e) {
        return e.getAttribute(Attributes.MAX_HEALTH).getBaseValue();
    }

    private static List<ItemStack> roll(GameTestHelper h, LivingEntity boss, ResourceLocation id) {
        LootTable table = h.getLevel().getServer().getLootData().getLootTable(id);
        LootParams params = new LootParams.Builder(h.getLevel())
                .withParameter(LootContextParams.THIS_ENTITY, boss)
                .withParameter(LootContextParams.ORIGIN, boss.position())
                .withParameter(LootContextParams.DAMAGE_SOURCE, boss.damageSources().generic())
                .create(LootContextParamSets.ENTITY);
        return table.getRandomItems(params);
    }

    private static boolean has(List<ItemStack> items, Item item) {
        return items.stream().anyMatch(s -> s.is(item));
    }

    @GameTest(template = PLATFORM)
    public static void endgameHealthAndHostVariants(GameTestHelper h) {
        HollowSoldierEntity knight = h.spawn(ModEntities.HOLLOW_SOLDIER.get(), new BlockPos(2, 2, 2));
        knight.setVariant(HollowSoldierEntity.Variant.KNIGHT);
        HollowSoldierEntity squire = h.spawn(ModEntities.HOLLOW_SOLDIER.get(), new BlockPos(6, 2, 2));
        squire.setVariant(HollowSoldierEntity.Variant.SQUIRE);
        h.assertTrue(base(knight) == 60 && base(squire) == 45, "knight 60 HP, squire 45 HP: " + base(knight) + " / " + base(squire));
        h.assertTrue(knight.getBbHeight() > squire.getBbHeight() + 0.2f, "a knight is 1.15x: " + knight.getBbHeight());
        h.assertTrue(knight.shows("tower_shield") && !knight.shows("spear") && squire.shows("lantern") && !squire.shows("great_helm"),
                "each variant shows its own gear");
        VoidSovereignEntity sov = h.spawn(ModEntities.VOID_SOVEREIGN.get(), new BlockPos(12, 2, 12));
        h.assertTrue(base(sov) == 4200, "Void Sovereign 4200 HP solo: " + base(sov));
        h.assertTrue(sov.isNoGravity(), "the herald floats");
        HollowEmperorEntity emp = h.spawn(ModEntities.HOLLOW_EMPEROR.get(), new BlockPos(18, 2, 18));
        h.assertTrue(base(emp) == 6000, "Hollow Emperor 6000 HP solo: " + base(emp));
        h.assertTrue(emp.isSeated() && !emp.hurt(emp.damageSources().generic(), 50), "seated on the throne he can't be hurt");
        sov.discard();
        emp.discard();
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void squireLanternCallsAKnight(GameTestHelper h) {
        HollowSoldierEntity squire = h.spawn(ModEntities.HOLLOW_SOLDIER.get(), new BlockPos(10, 2, 10));
        squire.setVariant(HollowSoldierEntity.Variant.SQUIRE);
        squire.setNoAi(true);
        int raised = squire.callTheHost(null);
        h.assertTrue(raised == 1, "alone, the lantern raises a knight: " + raised);
        List<HollowSoldierEntity> all = h.getLevel().getEntitiesOfClass(HollowSoldierEntity.class, squire.getBoundingBox().inflate(8));
        h.assertTrue(all.stream().anyMatch(s -> s.isSummoned() && s.isKnight()), "a summoned knight stands near");
        all.forEach(HollowSoldierEntity::discard);
        h.succeed();
    }

    @GameTest(template = PLATFORM, timeoutTicks = 160)
    public static void emperorNeverSkipsAPhase(GameTestHelper h) {
        HollowEmperorEntity emp = h.spawn(ModEntities.HOLLOW_EMPEROR.get(), new BlockPos(12, 1, 12));
        emp.forceEngage();
        emp.hurt(emp.damageSources().generic(), 99999);
        h.assertTrue(emp.isAlive() && Math.abs(emp.getHealth() - emp.getMaxHealth() * 0.6f) < 1, "a huge hit stops at 60 %: " + emp.getHealth());
        h.assertTrue(emp.action() == HollowEmperorAction.HOLLOWING, "and the armor comes apart: " + emp.action());
        h.assertTrue(!emp.hurt(emp.damageSources().generic(), 100), "he can't be hurt while it does");
        h.runAfterDelay(HollowEmperorAction.HOLLOWING.length + 3, () -> {
            h.assertTrue(emp.getPhase() == 2, "phase 2, the Hollow: " + emp.getPhase());
            float before = emp.getHealth();
            emp.invulnerableTime = 0;
            emp.hurt(emp.damageSources().generic(), 100);
            h.assertTrue(before - emp.getHealth() < 60, "the floating armor guards the empty middle: " + (before - emp.getHealth()));
            emp.discard();
            h.succeed();
        });
    }

    @GameTest(template = PLATFORM)
    public static void sovereignStaffAndPagesAndLoot(GameTestHelper h) {
        VoidSovereignEntity sov = h.spawn(ModEntities.VOID_SOVEREIGN.get(), new BlockPos(6, 1, 6));
        sov.setNoAi(true);
        sov.setYRot(0);
        sov.yBodyRot = 0; // facing south (+z)
        Pig pig = h.spawn(EntityType.PIG, new BlockPos(6, 1, 9));
        pig.setNoAi(true);
        h.assertTrue(sov.staffStrike() == 1, "the staff strike hits what is in front of him");
        sov.setNoAi(false);
        sov.forceEngage();
        sov.hurt(sov.damageSources().generic(), 99999);
        h.assertTrue(sov.isAlive() && sov.action() == VoidSovereignAction.TURN_THE_PAGE, "at 66 % he turns the page: " + sov.action());
        for (int i = 0; i < 5; i++) {
            List<ItemStack> items = roll(h, sov, VoidSovereignEntity.PERSONAL_LOOT);
            h.assertTrue(has(items, ModItems.HEART_OF_THE_END.get()), "every roll gives the Heart of the End");
        }
        HollowEmperorEntity emp = h.spawn(ModEntities.HOLLOW_EMPEROR.get(), new BlockPos(18, 1, 18));
        h.assertTrue(has(roll(h, emp, HollowEmperorEntity.PERSONAL_LOOT), ModItems.CROWN_OF_DAWN.get()), "the Emperor gives the Crown of Dawn");
        h.assertTrue(h.getLevel().getServer().getLootData().getLootTable(ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/hollow_soldier")) != LootTable.EMPTY,
                "missing loot table entities/hollow_soldier");
        boolean before = EndgameState.isEmperorDefeated(h.getLevel());
        emp.ending(h.getLevel());
        h.assertTrue(EndgameState.isEmperorDefeated(h.getLevel()), "the ending heals the eclipse sun");
        EndgameState.setEmperorDefeated(h.getLevel().getServer(), before);
        sov.discard();
        emp.discard();
        pig.discard();
        h.succeed();
    }
}
