package com.crownfall.gametest;

import com.crownfall.Crownfall;
import com.crownfall.item.EndgameEffects;
import com.crownfall.registry.EndgameItems;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.SwordItem;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;

/** GameTests for the T7/T8 gear batch: set budgets, weapon DPS bands and the Rosary arithmetic. */
@GameTestHolder(Crownfall.MOD_ID)
@PrefixGameTestTemplate(false)
public final class EndgameGameTests {
    private static final String PLATFORM = "gametest_platform";

    private EndgameGameTests() {}

    private static double sum(java.util.List<net.minecraftforge.registries.RegistryObject<ArmorItem>> set, boolean toughness) {
        double total = 0;
        for (var piece : set) total += toughness ? piece.get().getToughness() : piece.get().getDefense();
        return total;
    }

    @GameTest(template = PLATFORM)
    public static void armorSetsMatchTheBudget(GameTestHelper h) {
        h.assertTrue(sum(EndgameItems.crownsteelArmor(), false) == 26, "T7 armor 26");
        h.assertTrue(sum(EndgameItems.crownsteelArmor(), true) == 16, "T7 toughness 16");
        h.assertTrue(sum(EndgameItems.eterniumArmor(), false) == 28, "T8 armor 28");
        h.assertTrue(sum(EndgameItems.eterniumArmor(), true) == 18, "T8 toughness 18");
        h.succeed();
    }

    private static double dps(SwordItem sword) {
        ItemStack s = new ItemStack(sword);
        double dmg = 1, speed = 4;
        for (var m : s.getAttributeModifiers(EquipmentSlot.MAINHAND).get(Attributes.ATTACK_DAMAGE)) dmg += m.getAmount();
        for (var m : s.getAttributeModifiers(EquipmentSlot.MAINHAND).get(Attributes.ATTACK_SPEED)) speed += m.getAmount();
        return dmg * speed;
    }

    @GameTest(template = PLATFORM)
    public static void weaponsStayInTheirDpsBand(GameTestHelper h) {
        for (var w : EndgameItems.crownsteelMelee()) {
            double d = dps(w.get());
            h.assertTrue(d >= 22 && d <= 26, w.getId() + " DPS " + d + " should be about 24");
        }
        for (var w : EndgameItems.eterniumMelee()) {
            double d = dps(w.get());
            h.assertTrue(d >= 24 && d <= 28, w.getId() + " DPS " + d + " should be about 26");
        }
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void rosaryStacksDifferentElementsOnly(GameTestHelper h) {
        var p = h.makeMockPlayer();
        float one = EndgameEffects.rosaryMultiplier(p, 0);
        float again = EndgameEffects.rosaryMultiplier(p, 0);
        float two = EndgameEffects.rosaryMultiplier(p, 1);
        h.assertTrue(Math.abs(one - 1.05f) < 1e-4 && Math.abs(again - 1.05f) < 1e-4, "the same element twice stays at +5 %");
        h.assertTrue(Math.abs(two - 1.10f) < 1e-4, "a second element makes +10 %");
        h.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void coreGradesCountOncePerGrade(GameTestHelper h) {
        var p = h.makeMockPlayer();
        h.assertTrue(EndgameEffects.coreGrades(p) == 0, "no cores, no grades");
        p.getInventory().add(new ItemStack(EndgameItems.ASCENSION_CORES.get(0).get(), 3));
        p.getInventory().add(new ItemStack(EndgameItems.ASCENSION_CORES.get(2).get()));
        h.assertTrue(EndgameEffects.coreGrades(p) == 2, "two grades carried");
        h.succeed();
    }
}
