package com.crownfall.entity.lore;

import com.crownfall.entity.common.ArenaBoss;
import com.crownfall.entity.hound.GraveHoundEntity;
import com.crownfall.registry.ModEntities;
import net.minecraft.ChatFormatting;
import net.minecraft.core.particles.BlockParticleOption;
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
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import org.joml.Vector3f;

import javax.annotation.Nullable;
import java.util.UUID;

/**
 * The Gravewarden, Old Wenn (T6 optional, docs/art/specs/gravewarden.md). The Necropolis gravedigger who buried
 * every king who swore a false oath, and was told no one leaves. He took the order to heart: now he buries the
 * living. Called with a Grave-Key in the Hollow Necropolis.
 *
 * <p>Phase 1: spade sweep, spade slam, the coffin throw, and <b>bury</b>: he grabs a player and buries them to the
 * shoulders (rooted, hurt every second) until a friend hits him or 4 s pass. Phase 2 (50 %): he opens the graves:
 * grave hounds, faster burials, two coffins at once.
 */
public class GravewardenEntity extends LoreBoss {
    public static final String ID = "gravewarden";
    /** Stand-in until gravewarden.geo.json lands: the Hollow Knight, 1.8x. Null when the art is in. */
    public static final String STAND_IN = "hollow_soldier";
    public static final double SWEEP_RADIUS = 4, SLAM_REACH = 3, SLAM_RADIUS = 2.6, GRAB_RANGE = 4;
    public static final int BURY_TICKS = 80;
    private static final DustParticleOptions MARK = new DustParticleOptions(new Vector3f(0.25f, 0.88f, 0.77f), 1.6f);

    public enum Act implements LoreBoss.LoreAction {
        NONE(0, null, null, false),
        /** Hit 1.00 s: a wide spade sweep. */
        SPADE_SWEEP(32, "spade_sweep", "attack_cut", false, 20),
        /** Hit 1.20 s: the spade blade down in front (slows). Stuck 1.30-1.80 s. */
        SPADE_SLAM(36, "spade_slam", "shield_bash", false, 24),
        /** Hit 1.10 s: grabs the nearest player in reach and buries them. */
        BURY(50, "bury_grab", "attack_thrust", false, 22),
        /** Hit 1.20 s: throws a coffin onto a marked circle (two in phase 2). */
        COFFIN_THROW(44, "coffin_throw", "raise_lantern", false, 24),
        /** Phase change: he opens the graves. Can't be hurt. */
        OPEN_GRAVES(50, "open_the_graves", "salute", true);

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

    private int sweepCd, slamCd = 30, buryCd = 60, coffinCd = 50, houndCd = 200;
    @Nullable private UUID buried;
    private int buriedTicks;
    private final Vec3[] coffins = new Vec3[2];

    public GravewardenEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, ID, BossEvent.BossBarColor.BLUE);
        this.xpReward = 900;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 3600.0)
                .add(Attributes.ARMOR, 14.0)
                .add(Attributes.ARMOR_TOUGHNESS, 8.0)
                .add(Attributes.ATTACK_DAMAGE, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FOLLOW_RANGE, 48.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override protected ArenaBoss.Action[] actions() { return Act.values(); }
    @Override protected double baseHealth() { return 3600; }
    @Override protected double partyPerPlayer() { return 0.7; }
    @Override protected int arenaRadius() { return 22; }
    @Override protected int wipeSeconds() { return 30; }
    @Override protected int bossLevel() { return 55; }
    @Override protected String standIn() { return STAND_IN; }
    @Override public String textureName() { return STAND_IN != null ? "hollow_knight" : ID; }
    @Nullable public String glowTexture() { return STAND_IN != null ? "hollow_knight_glow" : ID + "_glow"; }
    @Override protected int deathTicks() { return 140; }
    @Override protected int lastWordsTick() { return 90; }
    @Override protected String walkAnim() { return STAND_IN != null ? "march" : "walk"; }
    @Override protected String deathAnim() { return "death"; }
    @Override protected float phaseFloor() { return getPhase() == 1 ? 0.5f : 0f; }

    public Act act() { return (Act) getAction(); }
    @Nullable public UUID buriedPlayer() { return buried; }

    @Override protected boolean acceptsDamageFrom(Entity attacker) { return false; }

    @Override
    protected boolean isFoe(LivingEntity e) {
        return !(e instanceof GraveHoundEntity) && super.isFoe(e);
    }

    @Override
    protected void afterHurt() {
        if (getPhase() == 1 && getHealth() <= getMaxHealth() * 0.5f) {
            setPhase(2);
            startAction(Act.OPEN_GRAVES);
        }
    }

    @Override
    protected float modifyDamage(DamageSource source, float amount) {
        // A friend digging the buried player out: any other player's hit frees them.
        if (buried != null && source.getEntity() instanceof Player p && !p.getUUID().equals(buried)) unbury(true);
        if (act() == Act.SPADE_SLAM && actionTick > 26) return amount * 1.25f;
        return amount;
    }

    @Override
    protected void onEngage(ServerLevel level, boolean first) {
        if (first) {
            showTitle(ChatFormatting.DARK_AQUA);
            say("boss.crownfall.gravewarden.intro");
        }
    }

    @Override
    protected void onReset(ServerLevel level) {
        super.onReset(level);
        unbury(false);
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (sweepCd > 0) sweepCd--;
        if (slamCd > 0) slamCd--;
        if (buryCd > 0) buryCd--;
        if (coffinCd > 0) coffinCd--;
        if (houndCd > 0) houndCd--;
        if (!isIdle()) getNavigation().stop();
        tickBuried();
    }

    private void tickBuried() {
        if (buried == null || !(level() instanceof ServerLevel sl)) return;
        Player p = sl.getPlayerByUUID(buried);
        if (p == null || !p.isAlive() || ++buriedTicks >= BURY_TICKS) {
            unbury(false);
            return;
        }
        p.setDeltaMovement(0, Math.min(0, p.getDeltaMovement().y), 0);
        p.hurtMarked = true;
        if (buriedTicks % 20 == 0) p.hurt(damageSources().mobAttack(this), getPhase() == 2 ? 6 : 4);
        if (buriedTicks % 5 == 0) sl.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DIRT.defaultBlockState()),
                p.getX(), p.getY() + 0.3, p.getZ(), 6, 0.3, 0.2, 0.3, 0.05);
    }

    private void unbury(boolean byFriend) {
        Player p = buried != null && level() instanceof ServerLevel sl ? sl.getPlayerByUUID(buried) : null;
        if (p != null) {
            p.removeEffect(MobEffects.MOVEMENT_SLOWDOWN);
            p.removeEffect(MobEffects.JUMP);
            if (byFriend) p.displayClientMessage(net.minecraft.network.chat.Component.translatable("boss.crownfall.gravewarden.dug_out"), true);
        }
        buried = null;
        buriedTicks = 0;
    }

    @Override
    protected void chooseNext(ServerLevel level, LivingEntity target, double dist) {
        faceTarget(target);
        boolean p2 = getPhase() == 2;
        if (p2 && houndCd <= 0 && addsAlive() < 2 + partySize) {
            houndCd = 400;
            callAdds(level, ModEntities.GRAVE_HOUND.get(), Math.min(4, 1 + partySize), 5);
            say("boss.crownfall.gravewarden.hounds");
        }
        if (buried == null && dist < GRAB_RANGE && buryCd <= 0 && (partySize > 1 || random.nextInt(2) == 0)) startAction(Act.BURY);
        else if (dist < SWEEP_RADIUS && sweepCd <= 0) startAction(Act.SPADE_SWEEP);
        else if (dist < SLAM_REACH + SLAM_RADIUS && slamCd <= 0) startAction(Act.SPADE_SLAM);
        else if (dist > 6 && coffinCd <= 0) startAction(Act.COFFIN_THROW);
        else getNavigation().moveTo(target, p2 ? 1.2 : 1.0);
    }

    @Override
    protected void tickAction(ServerLevel level, ArenaBoss.Action action, int t) {
        Act a = (Act) action;
        LivingEntity target = getTarget();
        int gap = getPhase() == 2 ? 6 : 12;
        switch (a) {
            case SPADE_SWEEP -> {
                if (target != null && t < 10) faceTarget(target);
                if (t >= 6 && t < a.hits[0] && t % 3 == 0) markArc(level, MARK, SWEEP_RADIUS, 70);
                if (t == a.hits[0]) hitArc(SWEEP_RADIUS, 70, 16, 1.2, true);
                if (t >= a.length) { sweepCd = 25; endAction(gap); }
            }
            case SPADE_SLAM -> {
                if (target != null && t < 12) faceTarget(target);
                Vec3 at = position().add(forward().scale(SLAM_REACH));
                if (t >= 8 && t < a.hits[0] && t % 3 == 0) markCircle(level, MARK, at, SLAM_RADIUS);
                if (t == a.hits[0]) {
                    hitCircle(at, SLAM_RADIUS, 22, 0.8, true);
                    for (LivingEntity e : victims(new net.minecraft.world.phys.AABB(at, at).inflate(SLAM_RADIUS, 2, SLAM_RADIUS))) {
                        e.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 60, 1));
                    }
                    level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DIRT.defaultBlockState()), at.x, at.y + 0.2, at.z, 30, 1.2, 0.2, 1.2, 0.1);
                    playSound(SoundEvents.ROOTED_DIRT_BREAK, 2f, 0.6f);
                }
                if (t >= a.length) { slamCd = 45; endAction(gap); }
            }
            case BURY -> {
                if (target != null && t < a.hits[0]) faceTarget(target);
                if (t >= 6 && t < a.hits[0] && t % 3 == 0) markArc(level, MARK, GRAB_RANGE, 40);
                if (t == a.hits[0]) buryNearest(level);
                if (t >= a.length) { buryCd = getPhase() == 2 ? 160 : 240; endAction(gap); }
            }
            case COFFIN_THROW -> {
                if (t < a.hits[0]) {
                    if (target != null) faceTarget(target);
                    coffins[0] = target != null ? target.position() : position();
                    var players = playersInArena();
                    coffins[1] = getPhase() == 2 && players.size() > 1 ? players.get(random.nextInt(players.size())).position() : null;
                }
                for (Vec3 c : coffins) if (c != null && t >= 8 && t < a.hits[0] + 12 && t % 3 == 0) markCircle(level, MARK, c, 2.2);
                if (t == a.hits[0] + 12) for (Vec3 c : coffins) if (c != null) coffinLands(level, c);
                if (t >= a.length) { coffinCd = 90; endAction(gap); }
            }
            case OPEN_GRAVES -> {
                if (t == 4) say("boss.crownfall.gravewarden.phase2");
                if (t == 30) {
                    callAdds(level, ModEntities.GRAVE_HOUND.get(), Math.min(4, 1 + partySize), 5);
                    houndCd = 400;
                }
                if (t >= a.length) endAction(4);
            }
            default -> endAction(0);
        }
    }

    /** Buries the nearest player within reach in front. Public for GameTests. */
    @Nullable
    public Player buryNearest(ServerLevel level) {
        Player best = null;
        double bestD = GRAB_RANGE * GRAB_RANGE + 1;
        for (Player p : playersInArena()) {
            double d = p.distanceToSqr(this);
            if (d < bestD && !p.isBlocking()) { best = p; bestD = d; }
        }
        if (best == null) return null;
        buried = best.getUUID();
        buriedTicks = 0;
        best.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, BURY_TICKS, 6));
        best.addEffect(new MobEffectInstance(MobEffects.JUMP, BURY_TICKS, 128)); // jump boost 129 = no jump
        best.displayClientMessage(net.minecraft.network.chat.Component.translatable("boss.crownfall.gravewarden.buried").withStyle(ChatFormatting.DARK_AQUA), true);
        playSound(SoundEvents.ROOTED_DIRT_PLACE, 2f, 0.5f);
        return best;
    }

    private void coffinLands(ServerLevel level, Vec3 at) {
        hitCircle(at, 2.2, 18, 1.0, false);
        level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.SPRUCE_PLANKS.defaultBlockState()), at.x, at.y + 0.5, at.z, 40, 1, 0.5, 1, 0.1);
        playSound(SoundEvents.ZOMBIE_BREAK_WOODEN_DOOR, 2f, 0.6f);
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.IRON_GOLEM_HURT; }
}
