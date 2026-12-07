package com.crownfall.entity.lore;

import com.crownfall.entity.common.ArenaBoss;
import com.crownfall.entity.goblin.GoblinEntity;
import com.crownfall.entity.goblin.SlingStone;
import com.crownfall.registry.ModEntities;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

/**
 * Grubnak, the Goblin King (T1 optional, docs/art/specs/goblin-king.md). The goblins only started raiding when the
 * Crown's grain stopped coming; Grubnak became "king" because nobody else would feed the little ones. He wears a
 * paper crown folded from a royal tax notice.
 *
 * <p>Phase 1: club sweep, belly slam, a fan of junk throws, the war drum (goblins). Phase 2 (50 %): the tantrum,
 * then he rolls across the arena like a boulder and throws twice as much junk.
 */
public class GoblinKingEntity extends LoreBoss {
    public static final String ID = "goblin_king";
    /** The stand-in until goblin_king.geo.json lands: the goblin, 2.2x. Set to null when the art is in. */
    public static final String STAND_IN = "goblin";
    public static final double SWEEP_RADIUS = 3.5, SLAM_RADIUS = 3.5, ROLL_LENGTH = 10;
    private static final DustParticleOptions MARK = new DustParticleOptions(new Vector3f(0.55f, 0.75f, 0.2f), 1.5f);

    public enum Act implements LoreBoss.LoreAction {
        NONE(0, null, null, false),
        /** Hit 0.90 s: a wide club sweep in front. */
        CLUB_SWEEP(30, "club_sweep", "attack_stab", false, 18),
        /** Hit 1.30 s: he flops onto his belly; a ring round him. Open 1.40-2.00 s while he gets up. */
        BELLY_SLAM(40, "belly_slam", "taunt", false, 26),
        /** Hit 1.00 s: a fan of junk (pots, bones of soup, boots) at the target. */
        THROW_JUNK(34, "throw_junk", "sling_throw", false, 20),
        /** Hit 1.20 s: the war drum calls goblins. Open the whole time. */
        DRUM_CALL(40, "drum_call", "drum_beat", false, 24),
        /** 0.7-1.7 s: rolls down a marked line, hitting everything in it. Dizzy after (open 1.8-2.6 s). */
        ROLL(52, "roll", "run", false, 14),
        /** Phase change: "MY TREASURE!" He can't be hurt. */
        TANTRUM(40, "tantrum", "taunt", true);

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

    private int sweepCd, slamCd = 40, junkCd = 30, drumCd = 60, rollCd = 40;
    private final Set<UUID> rollHit = new HashSet<>();

    public GoblinKingEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, ID, BossEvent.BossBarColor.GREEN);
        this.xpReward = 250;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 650.0)
                .add(Attributes.ARMOR, 4.0)
                .add(Attributes.ATTACK_DAMAGE, 9.0)
                .add(Attributes.MOVEMENT_SPEED, 0.24)
                .add(Attributes.FOLLOW_RANGE, 48.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.8);
    }

    @Override protected ArenaBoss.Action[] actions() { return Act.values(); }
    @Override protected double baseHealth() { return 650; }
    @Override protected double partyPerPlayer() { return 0.6; }
    @Override protected int arenaRadius() { return 20; }
    @Override protected int wipeSeconds() { return 30; }
    @Override protected int bossLevel() { return 12; }
    @Override protected String standIn() { return STAND_IN; }
    @Override public String textureName() { return STAND_IN != null ? "goblin_drummer" : ID; }
    @Override protected int deathTicks() { return 100; }
    @Override protected int lastWordsTick() { return 60; }
    @Override protected String walkAnim() { return "walk"; }
    @Override protected String deathAnim() { return "death"; }
    @Override protected float phaseFloor() { return getPhase() == 1 ? 0.5f : 0f; }

    public Act act() { return (Act) getAction(); }

    /** His goblins and other monsters can't hurt him. */
    @Override
    protected boolean acceptsDamageFrom(Entity attacker) { return false; }

    @Override
    protected boolean isFoe(LivingEntity e) {
        return !(e instanceof GoblinEntity) && super.isFoe(e);
    }

    @Override
    protected void afterHurt() {
        if (getPhase() == 1 && getHealth() <= getMaxHealth() * 0.5f) {
            setPhase(2);
            startAction(Act.TANTRUM);
        }
    }

    @Override
    protected float modifyDamage(DamageSource source, float amount) {
        Act a = act();
        if (a == Act.BELLY_SLAM && actionTick >= 28) return amount * 1.3f;  // getting up off his belly
        if (a == Act.ROLL && actionTick >= 36) return amount * 1.3f;        // dizzy
        if (a == Act.DRUM_CALL) return amount * 1.2f;
        return amount;
    }

    @Override
    protected void onEngage(ServerLevel level, boolean first) {
        if (first) {
            showTitle(ChatFormatting.GREEN);
            say("boss.crownfall.goblin_king.intro");
        }
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (sweepCd > 0) sweepCd--;
        if (slamCd > 0) slamCd--;
        if (junkCd > 0) junkCd--;
        if (drumCd > 0) drumCd--;
        if (rollCd > 0) rollCd--;
        if (!isIdle()) getNavigation().stop();
    }

    @Override
    protected void chooseNext(ServerLevel level, LivingEntity target, double dist) {
        faceTarget(target);
        boolean p2 = getPhase() == 2;
        if (drumCd <= 0 && addsAlive() < 2 + partySize) startAction(Act.DRUM_CALL);
        else if (p2 && rollCd <= 0 && dist > 4 && dist < ROLL_LENGTH) startAction(Act.ROLL);
        else if (dist < SLAM_RADIUS && slamCd <= 0) startAction(Act.BELLY_SLAM);
        else if (dist < SWEEP_RADIUS && sweepCd <= 0) startAction(Act.CLUB_SWEEP);
        else if (dist > 6 && junkCd <= 0) startAction(Act.THROW_JUNK);
        else getNavigation().moveTo(target, 1.0);
    }

    @Override
    protected void tickAction(ServerLevel level, ArenaBoss.Action action, int t) {
        Act a = (Act) action;
        LivingEntity target = getTarget();
        int gap = getPhase() == 2 ? 6 : 12;
        switch (a) {
            case CLUB_SWEEP -> {
                if (target != null && t < 10) faceTarget(target);
                if (t >= 6 && t < a.hits[0] && t % 3 == 0) markArc(level, MARK, SWEEP_RADIUS, 70);
                if (t == a.hits[0]) hitArc(SWEEP_RADIUS, 70, 9, 1.0, true);
                if (t >= a.length) { sweepCd = 25; endAction(gap); }
            }
            case BELLY_SLAM -> {
                if (t >= 8 && t < a.hits[0] && t % 3 == 0) markCircle(level, MARK, position(), SLAM_RADIUS);
                if (t == a.hits[0]) {
                    hitCircle(position(), SLAM_RADIUS, 11, 1.4, false);
                    level.sendParticles(ParticleTypes.CLOUD, getX(), getY() + 0.2, getZ(), 30, 2, 0.1, 2, 0.05);
                    playSound(SoundEvents.GENERIC_EXPLODE, 1.0f, 1.4f);
                }
                if (t >= a.length) { slamCd = 80; endAction(gap); }
            }
            case THROW_JUNK -> {
                if (target != null) faceTarget(target);
                if (t == a.hits[0] && target != null) throwJunk(target, getPhase() == 2 ? 5 : 3);
                if (t >= a.length) { junkCd = getPhase() == 2 ? 50 : 80; endAction(gap); }
            }
            case DRUM_CALL -> {
                if (t == 2) say("boss.crownfall.goblin_king.drum");
                if (t == a.hits[0]) callAdds(level, ModEntities.GOBLIN.get(), Math.min(6, 2 + partySize), 4);
                if (t >= a.length) { drumCd = 400; endAction(gap); }
            }
            case ROLL -> {
                if (target != null && t < 10) faceTarget(target);
                if (t >= 2 && t < a.hits[0] && t % 3 == 0) markBand(level, MARK, ROLL_LENGTH, 1.2);
                if (t == a.hits[0]) rollHit.clear();
                if (t >= a.hits[0] && t < a.hits[0] + 20) {
                    stepForward(ROLL_LENGTH / 20.0);
                    for (LivingEntity e : victims(getBoundingBox().inflate(0.6))) {
                        if (rollHit.add(e.getUUID())) hitCircle(e.position(), 0.3, 10, 1.6, false);
                    }
                }
                if (t == a.hits[0] + 20) say("boss.crownfall.goblin_king.dizzy");
                if (t >= a.length) { rollCd = 90; endAction(gap); }
            }
            case TANTRUM -> {
                if (t == 4) {
                    say("boss.crownfall.goblin_king.phase2");
                    playSound(SoundEvents.PIGLIN_ANGRY, 2.0f, 0.6f);
                }
                if (t >= a.length) { drumCd = 0; endAction(4); }
            }
            default -> endAction(0);
        }
    }

    /** A fan of junk at the target. Public for GameTests. */
    public int throwJunk(LivingEntity target, int count) {
        ItemStack[] junk = {new ItemStack(Items.FLOWER_POT), new ItemStack(Items.LEATHER_BOOTS), new ItemStack(Items.BOWL), new ItemStack(Items.BONE)};
        for (int i = 0; i < count; i++) {
            SlingStone s = SlingStone.throwAt(this, target, 6, junk[i % junk.length], 1.1f, 6 + i * 3f);
            Vec3 d = s.getDeltaMovement();
            double spread = (i - (count - 1) / 2.0) * 0.12;
            s.setDeltaMovement(d.x + d.z * spread, d.y, d.z - d.x * spread);
        }
        playSound(SoundEvents.WITCH_THROW, 1.0f, 0.8f);
        return count;
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.PIGLIN_HURT; }
}
