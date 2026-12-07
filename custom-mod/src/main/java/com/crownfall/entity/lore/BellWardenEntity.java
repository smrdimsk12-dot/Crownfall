package com.crownfall.entity.lore;

import com.crownfall.entity.common.ArenaBoss;
import com.crownfall.entity.common.BossFury;
import com.crownfall.entity.templar.CursedTemplarEntity;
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
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

/**
 * Brother Osric, the Bell-Warden (T2 optional, docs/art/specs/bell-warden.md). For three years he rang the
 * cathedral bell every hour for the sick princess. When the curse came he would not stop. Now the broken bell is
 * chained to his back and he still rings it.
 *
 * <p>Phase 1: bell slam, chain whip (pulls you in), the toll (a shockwave ring: jump it). Phase 2 (50 %): he tears
 * the chain loose and keeps a <b>vigil</b>: he kneels and rings, and unless players strike the bell on his back
 * three times he lets out the Great Toll over the whole arena. Breaking the vigil staggers him.
 */
public class BellWardenEntity extends LoreBoss {
    public static final String ID = "bell_warden";
    /** Stand-in until bell_warden.geo.json lands: the Hollow priest, 1.7x. Null when the art is in. */
    public static final String STAND_IN = "hollow_cultist";
    public static final double SLAM_REACH = 2.5, SLAM_RADIUS = 2.6, WHIP_LENGTH = 7;
    public static final int VIGIL_STRIKES = 3;
    private static final DustParticleOptions MARK = new DustParticleOptions(new Vector3f(1f, 0.85f, 0.45f), 1.5f);

    public enum Act implements LoreBoss.LoreAction {
        NONE(0, null, null, false),
        /** Hit 1.10 s: the bell comes down in front of him. Stuck 1.20-1.70 s. */
        BELL_SLAM(36, "bell_slam", "cast_curse", false, 22),
        /** Hit 0.70 s: the chain lashes down a line and drags whoever it catches to him. */
        CHAIN_WHIP(24, "chain_whip", "cast_bolt", false, 14),
        /** Hit 1.50 s: the toll. A ring rolls out across the floor: jump it. Phase 2 tolls twice. */
        TOLL(48, "toll", "summon_wisps", false, 30),
        /** Phase 2: kneels and rings for 5 s. Strike the bell (from behind) 3 times or the Great Toll lands at 5.00 s. */
        VIGIL(110, "vigil", "chant", false, 100),
        /** The vigil broken: he reels, open the whole time. */
        STAGGER(50, "vigil_broken", "flee", false),
        /** Phase change: he tears the chain from the rafters. Can't be hurt. */
        UNCHAIN(50, "unchain", "summon_wisps", true);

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

    private int slamCd, whipCd = 30, tollCd = 60, vigilCd = 60, strikes;

    public BellWardenEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, ID, BossEvent.BossBarColor.YELLOW);
        this.xpReward = 350;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 1100.0)
                .add(Attributes.ARMOR, 8.0)
                .add(Attributes.ARMOR_TOUGHNESS, 2.0)
                .add(Attributes.ATTACK_DAMAGE, 11.0)
                .add(Attributes.MOVEMENT_SPEED, 0.24)
                .add(Attributes.FOLLOW_RANGE, 48.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.9);
    }

    @Override protected ArenaBoss.Action[] actions() { return Act.values(); }
    @Override protected double baseHealth() { return 1100; }
    @Override protected double partyPerPlayer() { return 0.6; }
    @Override protected int arenaRadius() { return 20; }
    @Override protected int wipeSeconds() { return 30; }
    @Override protected int bossLevel() { return 22; }
    @Override protected String standIn() { return STAND_IN; }
    @Override public String textureName() { return STAND_IN != null ? "hollow_priest" : ID; }
    @Override protected int deathTicks() { return 120; }
    @Override protected int lastWordsTick() { return 80; }
    @Override protected String walkAnim() { return "walk"; }
    @Override protected String deathAnim() { return "death"; }
    @Override protected float phaseFloor() { return getPhase() == 1 ? 0.5f : 0f; }
    @Override protected boolean loops(String anim) { return anim.equals(Act.VIGIL.anim()); }

    public Act act() { return (Act) getAction(); }
    public int vigilStrikes() { return strikes; }

    @Override protected boolean acceptsDamageFrom(Entity attacker) { return false; }

    @Override
    protected boolean isFoe(LivingEntity e) {
        return !(e instanceof CursedTemplarEntity) && super.isFoe(e);
    }

    @Override
    protected void afterHurt() {
        if (getPhase() == 1 && getHealth() <= getMaxHealth() * 0.5f) {
            setPhase(2);
            startAction(Act.UNCHAIN);
        }
    }

    /** True if the hit came from behind him (where the bell hangs). Public for GameTests. */
    public boolean fromBehind(Vec3 from) {
        Vec3 to = new Vec3(from.x - getX(), 0, from.z - getZ());
        return to.lengthSqr() > 0.01 && to.normalize().dot(forward()) < -0.2;
    }

    @Override
    protected float modifyDamage(DamageSource source, float amount) {
        Act a = act();
        if (a == Act.VIGIL && source.getEntity() instanceof Player p) {
            if (fromBehind(p.position())) {
                strikeBell();
                return amount;
            }
            return amount * 0.5f; // the vigil is held: only the bell can break it
        }
        if (a == Act.STAGGER) return amount * 1.4f;
        if (a == Act.BELL_SLAM && actionTick > 24) return amount * 1.2f;
        return amount;
    }

    /** A strike on the bell during the vigil. Public for GameTests. */
    public void strikeBell() {
        strikes++;
        playSound(SoundEvents.BELL_BLOCK, 1.5f, 0.6f + strikes * 0.2f);
        if (strikes >= VIGIL_STRIKES && act() == Act.VIGIL) {
            say("boss.crownfall.bell_warden.vigil_broken");
            startAction(Act.STAGGER);
        }
    }

    @Override
    protected void onEngage(ServerLevel level, boolean first) {
        if (first) {
            showTitle(ChatFormatting.GOLD);
            say("boss.crownfall.bell_warden.intro");
        }
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (slamCd > 0) slamCd--;
        if (whipCd > 0) whipCd--;
        if (tollCd > 0) tollCd--;
        if (vigilCd > 0) vigilCd--;
        if (!isIdle()) getNavigation().stop();
    }

    @Override
    protected void chooseNext(ServerLevel level, LivingEntity target, double dist) {
        faceTarget(target);
        if (getPhase() == 2 && vigilCd <= 0) startAction(Act.VIGIL);
        else if (tollCd <= 0) startAction(Act.TOLL);
        else if (dist < SLAM_REACH + SLAM_RADIUS && slamCd <= 0) startAction(Act.BELL_SLAM);
        else if (dist > 3 && dist < WHIP_LENGTH && whipCd <= 0) startAction(Act.CHAIN_WHIP);
        else getNavigation().moveTo(target, 1.0);
    }

    @Override
    protected void tickAction(ServerLevel level, ArenaBoss.Action action, int t) {
        Act a = (Act) action;
        LivingEntity target = getTarget();
        int gap = getPhase() == 2 ? 8 : 14;
        switch (a) {
            case BELL_SLAM -> {
                if (target != null && t < 12) faceTarget(target);
                Vec3 at = position().add(forward().scale(SLAM_REACH));
                if (t >= 8 && t < a.hits[0] && t % 3 == 0) markCircle(level, MARK, at, SLAM_RADIUS);
                if (t == a.hits[0]) {
                    hitCircle(at, SLAM_RADIUS, 13, 1.2, true);
                    playSound(SoundEvents.BELL_BLOCK, 2.0f, 0.5f);
                    level.sendParticles(ParticleTypes.CLOUD, at.x, at.y + 0.2, at.z, 20, 1.2, 0.1, 1.2, 0.03);
                }
                if (t >= a.length) { slamCd = 40; endAction(gap); }
            }
            case CHAIN_WHIP -> {
                if (target != null && t < 8) faceTarget(target);
                if (t >= 2 && t < a.hits[0] && t % 3 == 0) markBand(level, MARK, WHIP_LENGTH, 0.8);
                if (t == a.hits[0]) chainWhip();
                if (t >= a.length) { whipCd = 70; endAction(gap); }
            }
            case TOLL -> {
                if (t == a.hits[0] || (getPhase() == 2 && t == a.hits[0] + 14)) toll();
                if (t >= a.length) { tollCd = getPhase() == 2 ? 120 : 160; endAction(gap); }
            }
            case VIGIL -> {
                if (t == 1) {
                    strikes = 0;
                    say("boss.crownfall.bell_warden.vigil");
                }
                if (t % 20 == 0 && t < a.hits[0]) playSound(SoundEvents.BELL_BLOCK, 1.5f, 0.5f);
                if (t % 4 == 0 && t < a.hits[0]) markCircle(level, MARK, position(), 2 + t / 8.0);
                if (t == a.hits[0]) greatToll(level);
                if (t >= a.length) { vigilCd = 400; endAction(gap); }
            }
            case STAGGER -> {
                if (t >= a.length) { vigilCd = 400; endAction(gap); }
            }
            case UNCHAIN -> {
                if (t == 4) say("boss.crownfall.bell_warden.phase2");
                if (t == 30) callAdds(level, ModEntities.CURSED_TEMPLAR.get(), Math.min(4, 1 + partySize), 5);
                if (t >= a.length) { vigilCd = 60; endAction(4); }
            }
            default -> endAction(0);
        }
    }

    /** The chain: a line in front; whoever it catches is dragged to his feet. Public for GameTests. */
    public int chainWhip() {
        int hits = hitBand(WHIP_LENGTH, 0.8, 9, 0, false);
        for (LivingEntity e : victims(getBoundingBox().inflate(WHIP_LENGTH + 1, 2, WHIP_LENGTH + 1))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            double along = to.dot(forward());
            if (along > 1.5 && along < WHIP_LENGTH + 1 && Math.abs(to.dot(new Vec3(-forward().z, 0, forward().x))) < 1.3) {
                Vec3 pull = to.normalize().scale(-Math.min(1.6, along * 0.25));
                e.push(pull.x, 0.25, pull.z);
                e.hurtMarked = true;
            }
        }
        playSound(SoundEvents.CHAIN_BREAK, 1.5f, 0.6f);
        return hits;
    }

    /** The toll: a Fury shockwave ring from his feet. */
    private void toll() {
        BossFury.forceHazard(this, BossFury.Pattern.RING, position(), 1);
        playSound(SoundEvents.BELL_RESONATE, 3.0f, 0.5f);
    }

    /** The Great Toll: everyone in the arena. Public for GameTests. */
    public int greatToll(ServerLevel level) {
        say("boss.crownfall.bell_warden.great_toll");
        playSound(SoundEvents.BELL_RESONATE, 4.0f, 0.4f);
        int n = 0;
        for (Player p : playersInArena()) {
            p.hurt(damageSources().mobAttack(this), 18);
            p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 80, 1));
            p.addEffect(new MobEffectInstance(MobEffects.CONFUSION, 80, 0));
            n++;
        }
        level.sendParticles(ParticleTypes.SONIC_BOOM, getX(), getY() + 2, getZ(), 1, 0, 0, 0, 0);
        return n;
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.CHAIN_HIT; }
}
