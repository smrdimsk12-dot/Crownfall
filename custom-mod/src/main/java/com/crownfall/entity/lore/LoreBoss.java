package com.crownfall.entity.lore;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.ArenaBoss;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.BossEvent;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * The 0.6 lore bosses (Grubnak, Brother Osric, Kell, the Gravewarden): optional bosses called with an item
 * ({@link com.crownfall.item.BossCallItem}), each with a last line and a Keepsake.
 *
 * <p>Until the designer's models land (docs/art/specs/goblin-king.md and the others) each one wears a scaled-up
 * stand-in model and plays that model's animations: {@link #standIn()} names it. When the art lands, return
 * null there and the boss plays its own animation file under its own name.
 */
public abstract class LoreBoss extends ArenaBoss {
    protected final List<UUID> adds = new ArrayList<>();

    protected LoreBoss(EntityType<? extends Monster> type, Level level, String model, BossEvent.BossBarColor color) {
        super(type, level, model, color);
    }

    /** The stand-in model this boss borrows until its own art lands, or null once it has its own. */
    protected abstract String standIn();
    /** The texture the renderer uses (the stand-in's texture until the art lands). */
    public abstract String textureName();
    protected abstract int deathTicks();
    protected abstract int lastWordsTick();
    protected abstract String walkAnim();
    protected abstract String deathAnim();

    public String model() { return model; }
    public boolean usesStandIn() { return standIn() != null; }

    @Override
    protected String animModel() { return standIn() != null ? standIn() : model; }

    public static ResourceLocation loot(String id) {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bosses/" + id);
    }

    @Override
    protected ResourceLocation personalLoot() { return loot(model); }

    // ---- helpers ----

    /** Helpers alive right now (and forgets the dead). */
    public int addsAlive() {
        if (!(level() instanceof ServerLevel sl)) return 0;
        adds.removeIf(id -> !(sl.getEntity(id) instanceof LivingEntity e) || !e.isAlive());
        return adds.size();
    }

    /** Calls up to {@code count} helpers in a ring round the boss. Returns how many came. */
    protected int callAdds(ServerLevel level, EntityType<?> type, int count, double radius) {
        int n = 0;
        for (int i = 0; i < count; i++) {
            Entity e = type.create(level);
            if (e == null) continue;
            double a = random.nextDouble() * Math.PI * 2;
            e.moveTo(getX() + Math.cos(a) * radius, getY(), getZ() + Math.sin(a) * radius, random.nextFloat() * 360, 0);
            if (e instanceof Mob m) {
                m.finalizeSpawn(level, level.getCurrentDifficultyAt(m.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
                if (getTarget() != null) m.setTarget(getTarget());
            }
            level.addFreshEntity(e);
            level.sendParticles(ParticleTypes.POOF, e.getX(), e.getY() + 0.5, e.getZ(), 10, 0.3, 0.4, 0.3, 0.02);
            adds.add(e.getUUID());
            n++;
        }
        return n;
    }

    @Override
    protected void onReset(ServerLevel level) {
        for (UUID id : adds) {
            Entity e = level.getEntity(id);
            if (e != null) e.discard();
        }
        adds.clear();
    }

    /** A step along the ground toward where it faces (charges, dashes). */
    protected void stepForward(double blocks) {
        Vec3 f = forward().scale(blocks);
        move(net.minecraft.world.entity.MoverType.SELF, new Vec3(f.x, 0, f.z));
    }

    // ---- death scene and loot ----

    @Override
    protected void tickDeath() {
        ++deathTime;
        setDeltaMovement(0, getDeltaMovement().y, 0);
        if (level().isClientSide) return;
        ServerLevel level = (ServerLevel) level();
        if (deathTime == lastWordsTick()) {
            say("boss.crownfall." + model + ".last_words");
            tell("boss.crownfall." + model + ".last_words", ChatFormatting.GRAY, ChatFormatting.ITALIC);
        }
        if (deathTime >= deathTicks() && !isRemoved()) {
            level.sendParticles(ParticleTypes.POOF, getX(), getY() + 1, getZ(), 30, 0.6, 0.8, 0.6, 0.05);
            onReset(level);
            givePersonalLoot();
            bossEvent.removeAllPlayers();
            remove(RemovalReason.KILLED);
        }
    }

    @Override protected SoundEvent getAmbientSound() { return null; }
    @Override protected SoundEvent getDeathSound() { return null; }

    // ---- GeckoLib ----

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends ArenaBoss> state) {
        return state.isMoving()
                ? RawAnimation.begin().thenLoop("animation." + animModel() + "." + walkAnim())
                : RawAnimation.begin().thenLoop("animation." + animModel() + ".idle");
    }

    @Override
    protected RawAnimation deathAnimation() {
        return RawAnimation.begin().thenPlayAndHold("animation." + animModel() + "." + deathAnim());
    }

    /** One fight move: its real animation name and the stand-in model's, its length and its hit ticks. */
    public interface LoreAction extends ArenaBoss.Action {
        String real();
        String standInAnim();
    }
}
