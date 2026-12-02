package com.crownfall.entity.common;

import com.crownfall.item.TrinketEffects;
import com.crownfall.item.Trinkets;
import com.crownfall.registry.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.ToolActions;

/**
 * The parry rule shared by Crownfall's sword fighters (the Fallen Paladin's lesson, taught first by the
 * Cursed Templars): a shield raised, facing the attacker, at most {@link #WINDOW} ticks before a
 * blockable hit lands takes no damage and staggers the attacker. The Vigil Ring adds a few ticks.
 */
public final class Parry {
    public static final int GLINT_LEAD = 3;
    public static final int WINDOW = 8;

    private Parry() {}

    public static boolean shieldFacing(LivingEntity defender, LivingEntity attacker) {
        if (!defender.isUsingItem() || !defender.getUseItem().canPerformAction(ToolActions.SHIELD_BLOCK)) return false;
        Vec3 view = defender.getViewVector(1.0f);
        Vec3 to = new Vec3(attacker.getX() - defender.getX(), 0, attacker.getZ() - defender.getZ());
        if (to.lengthSqr() < 1.0E-4) return true;
        return new Vec3(view.x, 0, view.z).normalize().dot(to.normalize()) > 0;
    }

    /** True if this hit is parried (call before dealing damage). Plays the parry effects. */
    public static boolean tryParry(LivingEntity defender, LivingEntity attacker, int window) {
        int w = window + (Trinkets.wears(defender, ModItems.VIGIL_RING.get()) ? TrinketEffects.VIGIL_RING_PARRY_TICKS : 0);
        if (!shieldFacing(defender, attacker) || defender.getTicksUsingItem() > w) return false;
        defender.level().playSound(null, defender.getX(), defender.getY(), defender.getZ(), SoundEvents.SHIELD_BLOCK, SoundSource.PLAYERS, 1.2f, 1.5f);
        if (defender.level() instanceof ServerLevel sl) {
            sl.sendParticles(ParticleTypes.CRIT, defender.getX(), defender.getY() + 1.2, defender.getZ(), 16, 0.3, 0.3, 0.3, 0.4);
        }
        return true;
    }

    /** The parry cue: a flash on the attacker's blade. */
    public static void glint(Mob attacker) {
        if (!(attacker.level() instanceof ServerLevel sl)) return;
        float yaw = attacker.yBodyRot * Mth.DEG_TO_RAD;
        Vec3 fwd = new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
        Vec3 side = new Vec3(-fwd.z, 0, fwd.x);
        Vec3 at = attacker.position().add(fwd.scale(0.8)).add(side.scale(-0.4)).add(0, attacker.getBbHeight() * 0.8, 0);
        sl.sendParticles(ParticleTypes.ELECTRIC_SPARK, at.x, at.y, at.z, 8, 0.2, 0.2, 0.2, 0.2);
        sl.sendParticles(ParticleTypes.END_ROD, at.x, at.y, at.z, 2, 0.05, 0.05, 0.05, 0.01);
    }
}
