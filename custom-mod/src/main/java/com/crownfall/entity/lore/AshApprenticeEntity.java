package com.crownfall.entity.lore;

import javax.annotation.Nullable;
import com.crownfall.entity.common.ArenaBoss;
import com.crownfall.entity.salamander.EmberSalamanderEntity;
import com.crownfall.registry.ModEntities;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/**
 * Kell the Ash-Apprentice (T4 optional, docs/art/specs/ash-apprentice.md). Brannoc's apprentice, a young dwarf who
 * stayed outside the sealed Great Forge for twenty years keeping the coals lit so his master could come home. The
 * fire got into him: he is half ash and cinder now. Called with Brannoc's Tongs (the Forgefather drops them).
 *
 * <p>Phase 1: a two-hit hammer combo, an overhead smash down a line that sets you alight, the bellows (a cone of
 * fire), a quench flask (steam: blind). Phase 2 (50 %): he stokes himself hotter: faster, an ember dash, and the
 * salamanders come to the heat.
 */
public class AshApprenticeEntity extends LoreBoss {
    public static final String ID = "ash_apprentice";
    /** Stand-in until ash_apprentice.geo.json lands: the Deepforge dwarf, 1.7x. Null when the art is in. */
    public static final String STAND_IN = null;
    public static final double COMBO_RADIUS = 3.2, SMASH_LENGTH = 6, BELLOWS_RADIUS = 6.5, DASH_LENGTH = 8;
    private static final DustParticleOptions MARK = new DustParticleOptions(new Vector3f(1f, 0.48f, 0.1f), 1.5f);

    public enum Act implements LoreBoss.LoreAction {
        NONE(0, null, null, false),
        /** Hits 0.70 s and 1.30 s: two hammer swings in front. */
        HAMMER_COMBO(36, "hammer_combo", "hammer", false, 14, 26),
        /** Hit 1.30 s: an overhead smash down a marked line; the line catches fire. Stuck 1.40-2.00 s. */
        OVERHEAD(40, "overhead_smash", "hammer", false, 26),
        /** 1.00-1.70 s: the bellows: a cone of fire in front. */
        BELLOWS(44, "bellows_blast", "whistle", false, 20),
        /** Hit 0.90 s: a quench flask at the target: a steam cloud (damage, blindness). */
        QUENCH(30, "quench_throw", "show_ore", false, 18),
        /** Phase 2. Hit 0.80 s: an ember dash down a marked line. */
        EMBER_DASH(28, "ember_dash", "hide", false, 16),
        /** Phase change: he stokes himself like a forge. Can't be hurt. */
        STOKE(60, "stoke", "remember", true);

        final int length;
        final String real, standIn;
        final boolean invulnerable;
        final int[] hits;

        Act(int length, String real, String standIn, boolean invulnerable, int... hits) {
            this.length = length;
            this.real = real;
            this.standIn = standIn;
            this.invulnerable = invulnerable;
            this.hits = hits;
        }

        @Override public int length() { return length; }
        @Override public String anim() { return STAND_IN != null ? standIn : real; }
        @Override public String real() { return real; }
        @Override public String standInAnim() { return standIn; }
        @Override public int[] hitTicks() { return hits; }
        @Override public boolean invulnerable() { return invulnerable; }
    }

    private int comboCd, smashCd = 40, bellowsCd = 60, quenchCd = 40, dashCd = 30;
    private Vec3 quenchAt = Vec3.ZERO;

    public AshApprenticeEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, ID, BossEvent.BossBarColor.RED);
        this.xpReward = 600;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 2000.0)
                .add(Attributes.ARMOR, 12.0)
                .add(Attributes.ARMOR_TOUGHNESS, 5.0)
                .add(Attributes.ATTACK_DAMAGE, 15.0)
                .add(Attributes.MOVEMENT_SPEED, 0.27)
                .add(Attributes.FOLLOW_RANGE, 48.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.9);
    }

    @Override protected ArenaBoss.Action[] actions() { return Act.values(); }
    @Override protected double baseHealth() { return 2000; }
    @Override protected double partyPerPlayer() { return 0.65; }
    @Override protected int arenaRadius() { return 22; }
    @Override protected int wipeSeconds() { return 30; }
    @Override protected int bossLevel() { return 36; }
    @Override protected String standIn() { return STAND_IN; }
    @Override public String textureName() { return STAND_IN != null ? "deepforge_smith" : ID; }
    @Override protected int deathTicks() { return 120; }
    @Override protected int lastWordsTick() { return 80; }
    @Override protected String walkAnim() { return "walk"; }
    @Override protected String deathAnim() { return STAND_IN != null ? "remember" : "death"; }
    @Override protected float phaseFloor() { return getPhase() == 1 ? 0.5f : 0f; }

    public Act act() { return (Act) getAction(); }
    public boolean isStoked() { return getPhase() == 2; }

    /** Client: tick count when the stoke animation was first seen (-1 when not stoking). */
    private int stokeSeen = -1;

    /** Emissive layer: base glow, the stoked map from 2.00 s into {@code stoke}, faded at 5.00 s of the death clip. */
    @Nullable
    public String glowTexture() {
        if (STAND_IN != null) return null;
        if (isDeadOrDying()) return deathTime >= 100 ? null : (isStoked() ? ID + "_stoked_glow" : ID + "_glow");
        if (act() == Act.STOKE) {
            if (stokeSeen < 0) stokeSeen = tickCount;
            if (tickCount - stokeSeen < 40) return ID + "_glow";
        } else stokeSeen = -1;
        return isStoked() ? ID + "_stoked_glow" : ID + "_glow";
    }

    @Override protected boolean acceptsDamageFrom(Entity attacker) { return false; }

    @Override
    protected boolean isFoe(LivingEntity e) {
        return !(e instanceof EmberSalamanderEntity) && super.isFoe(e);
    }

    @Override
    protected void afterHurt() {
        if (getPhase() == 1 && getHealth() <= getMaxHealth() * 0.5f) {
            setPhase(2);
            startAction(Act.STOKE);
        }
    }

    @Override
    protected float modifyDamage(DamageSource source, float amount) {
        if (act() == Act.OVERHEAD && actionTick > 28) return amount * 1.3f;
        if (act() == Act.BELLOWS && actionTick > 34) return amount * 1.2f;
        return amount;
    }

    @Override
    protected void onEngage(ServerLevel level, boolean first) {
        if (first) {
            showTitle(ChatFormatting.GOLD);
            say("boss.crownfall.ash_apprentice.intro");
        }
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (comboCd > 0) comboCd--;
        if (smashCd > 0) smashCd--;
        if (bellowsCd > 0) bellowsCd--;
        if (quenchCd > 0) quenchCd--;
        if (dashCd > 0) dashCd--;
        if (!isIdle()) getNavigation().stop();
        if (isStoked() && tickCount % 5 == 0 && level() instanceof ServerLevel sl) {
            sl.sendParticles(ParticleTypes.FLAME, getX(), getY() + 1.2, getZ(), 3, 0.5, 0.8, 0.5, 0.01);
        }
    }

    @Override
    protected void chooseNext(ServerLevel level, LivingEntity target, double dist) {
        faceTarget(target);
        boolean p2 = isStoked();
        if (p2 && dashCd <= 0 && dist > 4 && dist < DASH_LENGTH) startAction(Act.EMBER_DASH);
        else if (dist < BELLOWS_RADIUS && bellowsCd <= 0 && random.nextInt(3) == 0) startAction(Act.BELLOWS);
        else if (dist < COMBO_RADIUS && comboCd <= 0) startAction(Act.HAMMER_COMBO);
        else if (dist < SMASH_LENGTH && smashCd <= 0) startAction(Act.OVERHEAD);
        else if (dist > 5 && quenchCd <= 0) startAction(Act.QUENCH);
        else getNavigation().moveTo(target, p2 ? 1.25 : 1.0);
    }

    @Override
    protected void tickAction(ServerLevel level, ArenaBoss.Action action, int t) {
        Act a = (Act) action;
        LivingEntity target = getTarget();
        int gap = isStoked() ? 5 : 12;
        switch (a) {
            case HAMMER_COMBO -> {
                if (target != null && (t < 8 || (t > 16 && t < 20))) faceTarget(target);
                if ((t >= 4 && t < 14) || (t >= 18 && t < 26)) { if (t % 3 == 0) markArc(level, MARK, COMBO_RADIUS, 60); }
                if (t == a.hits[0]) hitArc(COMBO_RADIUS, 60, 11, 0.8, true);
                if (t == a.hits[1]) hitArc(COMBO_RADIUS, 60, 14, 1.2, true);
                if (t >= a.length) { comboCd = 20; endAction(gap); }
            }
            case OVERHEAD -> {
                if (target != null && t < 14) faceTarget(target);
                if (t >= 8 && t < a.hits[0] && t % 3 == 0) markBand(level, MARK, SMASH_LENGTH, 1.0);
                if (t == a.hits[0]) overheadSmash(level);
                if (t >= a.length) { smashCd = 60; endAction(gap); }
            }
            case BELLOWS -> {
                if (target != null && t < 18) faceTarget(target);
                if (t >= 4 && t < 20 && t % 3 == 0) markArc(level, MARK, BELLOWS_RADIUS, 30);
                if (t >= 20 && t <= 34) {
                    if (t % 4 == 0) hitArc(BELLOWS_RADIUS, 30, 4, 0.2, true);
                    Vec3 f = forward();
                    level.sendParticles(ParticleTypes.FLAME, getX() + f.x * 2, getY() + 1, getZ() + f.z * 2, 12, f.x * 1.5 + 0.3, 0.3, f.z * 1.5 + 0.3, 0.05);
                }
                if (t == 20) playSound(SoundEvents.BLAZE_SHOOT, 2f, 0.6f);
                if (t >= a.length) { bellowsCd = 120; endAction(gap); }
            }
            case QUENCH -> {
                if (target != null && t < a.hits[0]) {
                    faceTarget(target);
                    quenchAt = target.position();
                }
                if (t >= 6 && t <= a.hits[0] + 8 && t % 3 == 0) markCircle(level, MARK, quenchAt, 2.6);
                if (t == a.hits[0] + 8) steam(level, quenchAt);
                if (t >= a.length) { quenchCd = 100; endAction(gap); }
            }
            case EMBER_DASH -> {
                if (target != null && t < 8) faceTarget(target);
                if (t >= 2 && t < a.hits[0] && t % 3 == 0) markBand(level, MARK, DASH_LENGTH, 1.0);
                if (t == a.hits[0]) {
                    hitBand(DASH_LENGTH, 1.0, 14, 1.0, false);
                    for (double d = 1; d < DASH_LENGTH; d += 1) {
                        Vec3 at = position().add(forward().scale(d));
                        level.sendParticles(ParticleTypes.LAVA, at.x, at.y + 0.2, at.z, 2, 0.2, 0.1, 0.2, 0);
                    }
                    stepForward(DASH_LENGTH - 1);
                }
                if (t >= a.length) { dashCd = 70; endAction(gap); }
            }
            case STOKE -> {
                if (t == 4) say("boss.crownfall.ash_apprentice.phase2");
                if (t == 40) {
                    callAdds(level, ModEntities.EMBER_SALAMANDER.get(), Math.min(3, 1 + partySize / 2), 5);
                    level.sendParticles(ParticleTypes.LAVA, getX(), getY() + 1, getZ(), 40, 1.5, 1, 1.5, 0.1);
                    playSound(SoundEvents.FIRECHARGE_USE, 2f, 0.5f);
                }
                if (t >= a.length) endAction(4);
            }
            default -> endAction(0);
        }
    }

    /** The overhead smash: a line in front that sets everyone in it alight. Public for GameTests. */
    public int overheadSmash(ServerLevel level) {
        int hits = hitBand(SMASH_LENGTH, 1.0, 18, 1.0, true);
        for (LivingEntity e : victims(getBoundingBox().inflate(SMASH_LENGTH + 1, 2, SMASH_LENGTH + 1))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            double along = to.dot(forward());
            if (along > 0 && along < SMASH_LENGTH + 1 && Math.abs(to.dot(new Vec3(-forward().z, 0, forward().x))) < 1.4) e.setSecondsOnFire(4);
        }
        playSound(SoundEvents.ANVIL_LAND, 1.5f, 0.6f);
        return hits;
    }

    /** The quench flask: a steam cloud. Public for GameTests. */
    public int steam(ServerLevel level, Vec3 at) {
        level.sendParticles(ParticleTypes.CLOUD, at.x, at.y + 0.5, at.z, 40, 1.5, 0.6, 1.5, 0.03);
        playSound(SoundEvents.FIRE_EXTINGUISH, 2f, 0.7f);
        int hits = hitCircle(at, 2.6, 8, 0.3, false);
        for (LivingEntity e : victims(new net.minecraft.world.phys.AABB(at, at).inflate(2.6, 2, 2.6))) {
            e.addEffect(new MobEffectInstance(MobEffects.BLINDNESS, 60, 0));
        }
        return hits;
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.BLAZE_HURT; }
}
