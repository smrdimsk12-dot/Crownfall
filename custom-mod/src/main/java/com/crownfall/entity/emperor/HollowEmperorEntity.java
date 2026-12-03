package com.crownfall.entity.emperor;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import com.crownfall.entity.common.ArenaBoss;
import com.crownfall.entity.common.Parry;
import com.crownfall.entity.hollowhost.HollowSoldierEntity;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.ModSounds;
import com.crownfall.world.EndgameState;
import net.minecraft.ChatFormatting;
import net.minecraft.advancements.Advancement;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/**
 * The Hollow Emperor, the T8 final boss (docs/art/specs/hollow-emperor.md). King Caedmon the Kind, hollowed out
 * by his own oath, on the Eclipse Throne of the Throne Realm. The fight teaches mastery: every lesson in one.
 *
 * <ul>
 *   <li><b>Before:</b> he sits on the throne (can't be hurt). A player in the arena wakes him and he rises.</li>
 *   <li><b>Phase 1, the Emperor (100-60 %):</b> the royal cleave (a strip: dodge sideways), the sweep (a wide
 *       arc that glints: parry it) and the summon: the Hollow Host pours in through the host gates (adds).</li>
 *   <li><b>Phase 2, the Hollow (60-25 %):</b> the armor comes apart and floats round an empty middle. The
 *       pieces guard the void (he takes little damage) except in his open windows (weak point); the pieces
 *       strike at marked spots (dodge) and the eclipse beam sweeps 60 degrees in front of him while the light
 *       goes out (darkness: get behind him).</li>
 *   <li><b>Phase 3, Caedmon (25-0 %):</b> the armor pulls back together, cracked, the man's light showing
 *       through. Desperate thrusts (glint), cleaves and sweeps, and he falters now and then (open).</li>
 * </ul>
 * The death scene (16 s): he kneels and lifts off his mask; Caedmon appears, then Elowen, who runs to him; his
 * last line; both fade. Then the ending: the eclipse sun heals (EndgameState), every player who fought gets
 * the Crown of Dawn and the {@code crownfall:story/hollow_emperor} advancement, and the credits title plays.
 * KubeJS grants {@code crownfall:gate_8} for the kill (pack/kubejs/server_scripts/crownfall/gates.js).
 */
public class HollowEmperorEntity extends ArenaBoss {
    private static final EntityDataAccessor<Boolean> DATA_CRACKED = SynchedEntityData.defineId(HollowEmperorEntity.class, EntityDataSerializers.BOOLEAN);

    public static final int DEATH_TICKS = 320;        // the death animation: 16.0 s (then it holds)
    public static final int CAEDMON_TICK = 120;       // 6.0 s
    public static final int ELOWEN_TICK = 160;        // 8.0 s
    public static final int RUN_TICK = 200;           // she runs to him
    public static final int HUG_TICK = 216;
    public static final int LAST_WORDS_TICK = 220;    // 11.0 s
    public static final int FADE_TICK = 280;          // 14.0 s
    public static final int ENDING_TICK = 320;        // the ending: the sun heals, the Crown, the credits
    public static final int REMOVE_TICK = 460;
    public static final int CRACK_TICK = 90;          // 4.5 s into remembering
    public static final ResourceLocation PERSONAL_LOOT = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bosses/hollow_emperor");
    public static final ResourceLocation STORY_ADVANCEMENT = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "story/hollow_emperor");

    public static final double CLEAVE_LENGTH = 7.0, CLEAVE_HALF_WIDTH = 1.5;
    public static final double SWEEP_RADIUS = 5.5, SWEEP_HALF_ANGLE = 80;
    public static final double THRUST_LENGTH = 8.0, THRUST_HALF_WIDTH = 1.2;
    public static final double STORM_RADIUS = 2.2;
    public static final double BEAM_LENGTH = 22, BEAM_HALF_WIDTH = 1.2, BEAM_ARC = 60;
    private static final double PHASE1_SPEED = 0.22, PHASE3_SPEED = 0.28;

    private static final DustParticleOptions MARKER = new DustParticleOptions(new Vector3f(1.0f, 0.78f, 0.28f), 1.8f);   // eclipse gold
    private static final DustParticleOptions LIGHT = new DustParticleOptions(new Vector3f(1.0f, 0.95f, 0.75f), 1.4f);    // white-gold

    private List<BlockPos> hostGates = new ArrayList<>();
    private final List<UUID> host = new ArrayList<>();
    private int cleaveCooldown, sweepCooldown, summonCooldown = 100, stormCooldown, beamCooldown = 60, thrustCooldown, falterCooldown = 200;
    private final Vec3[] stormSpots = new Vec3[3];
    private float beamStartYaw;
    @Nullable private EndingSpiritEntity caedmon, elowen;

    public HollowEmperorEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "hollow_emperor", BossEvent.BossBarColor.YELLOW);
        this.xpReward = 3000;
        setMaxUpStep(1.5f);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 6000.0)
                .add(Attributes.ARMOR, 16.0)
                .add(Attributes.ARMOR_TOUGHNESS, 10.0)
                .add(Attributes.ATTACK_DAMAGE, 24.0)
                .add(Attributes.MOVEMENT_SPEED, PHASE1_SPEED)
                .add(Attributes.FOLLOW_RANGE, 64.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_CRACKED, false);
    }

    private static CrownfallConfig.Common cfg() { return CrownfallConfig.COMMON; }

    @Override protected ArenaBoss.Action[] actions() { return HollowEmperorAction.values(); }
    @Override protected double baseHealth() { return cfg().hollowEmperorBaseHealth.get(); }
    @Override protected double partyPerPlayer() { return cfg().hollowEmperorPartyPerPlayer.get(); }
    @Override protected int arenaRadius() { return cfg().hollowEmperorArenaRadius.get(); }
    @Override protected int wipeSeconds() { return cfg().hollowEmperorWipeResetSeconds.get(); }
    @Override protected int bossLevel() { return cfg().hollowEmperorLevel.get(); }
    @Override protected ResourceLocation personalLoot() { return PERSONAL_LOOT; }

    public HollowEmperorAction action() { return (HollowEmperorAction) getAction(); }
    public boolean isCracked() { return entityData.get(DATA_CRACKED); }
    public boolean isSeated() { return !isEngaged() && !isDeadOrDying(); }
    public List<UUID> host() { return host; }

    public String textureName() { return isCracked() ? "hollow_emperor_cracked" : "hollow_emperor"; }
    public String glowTexture() { return isCracked() ? "hollow_emperor_cracked_glow" : "hollow_emperor_glow"; }

    @Override
    protected void ensureInitialized() {
        boolean first = !initialized;
        super.ensureInitialized();
        if (first) getAttribute(Attributes.ARMOR).setBaseValue(cfg().hollowEmperorArmor.get());
    }

    /** The /crownfall arena command hands over the placed arena's points (no markers to read). */
    public void setArenaPoints(BlockPos center, List<BlockPos> gates) {
        setArenaCenter(center);
        hostGates = new ArrayList<>(gates);
    }

    /** host_gate:1..6, where the Host pours in; without markers, six points round the arena. */
    public List<BlockPos> hostGates() {
        return arenaPoints("host_gate", hostGates, () -> ring(centre(), 6, Math.max(6, arenaRadius() - 6), 0, 30));
    }

    @Override
    protected void setPhase(int phase) {
        super.setPhase(phase);
        if (getAttribute(Attributes.MOVEMENT_SPEED) != null) {
            getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(phase == 3 ? PHASE3_SPEED : PHASE1_SPEED);
        }
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putLongArray("HostGates", pack(hostGates));
        tag.putBoolean("Cracked", isCracked());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        hostGates = unpack(tag.getLongArray("HostGates"));
        entityData.set(DATA_CRACKED, tag.getBoolean("Cracked"));
    }

    // ================================================================ taking hits

    @Override
    protected float phaseFloor() {
        return switch (getPhase()) {
            case 1 -> 0.60f;
            case 2 -> 0.25f;
            default -> 0f;
        };
    }

    @Override
    protected void afterHurt() {
        if (getHealth() <= 0) return;
        HollowEmperorAction a = action();
        if (a == HollowEmperorAction.HOLLOWING || a == HollowEmperorAction.REMEMBERING) return;
        if (getHealth() <= getMaxHealth() * phaseFloor() + 0.5f) {
            startAction(getPhase() == 1 ? HollowEmperorAction.HOLLOWING : HollowEmperorAction.REMEMBERING);
        }
    }

    @Override
    protected float modifyDamage(DamageSource source, float amount) {
        HollowEmperorAction a = action();
        boolean open = a.isOpen(actionTick);
        if (getPhase() == 2) {
            // The floating pieces guard the empty middle: it is only open while they are thrown out.
            return open ? amount * 1.5f : amount * cfg().hollowEmperorHollowResist.get().floatValue();
        }
        return open ? amount * 1.25f : amount;
    }

    @Override
    protected void onParried(LivingEntity by) {
        endAction(30);
        playSound(SoundEvents.ANVIL_LAND, 1.5f, 0.6f);
    }

    // ================================================================ the fight

    @Override
    protected boolean wakesFor(Player p) {
        // He rises once you are well inside the hall, not at the door.
        BlockPos c = centre();
        double dx = p.getX() - (c.getX() + 0.5), dz = p.getZ() - (c.getZ() + 0.5);
        return dx * dx + dz * dz <= Math.pow(arenaRadius() - 6, 2);
    }

    @Override
    protected void onEngage(ServerLevel level, boolean first) {
        if (!first) return;
        startAction(HollowEmperorAction.RISE);
        showTitle(ChatFormatting.GOLD);
    }

    @Override
    protected void onReset(ServerLevel level) {
        fadeHost(level);
        entityData.set(DATA_CRACKED, false);
        summonCooldown = 100;
        beamCooldown = 60;
        falterCooldown = 200;
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (cleaveCooldown > 0) cleaveCooldown--;
        if (sweepCooldown > 0) sweepCooldown--;
        if (summonCooldown > 0) summonCooldown--;
        if (stormCooldown > 0) stormCooldown--;
        if (beamCooldown > 0) beamCooldown--;
        if (thrustCooldown > 0) thrustCooldown--;
        if (falterCooldown > 0) falterCooldown--;
        if (!isEngaged() && home != null) {
            setYRot(0); // seated, facing down the hall (south)
            yBodyRot = 0;
        }
    }

    @Override
    protected void tickFight(ServerLevel level, List<Player> players) {
        host.removeIf(id -> !(level.getEntity(id) instanceof LivingEntity e) || !e.isAlive());
        if (getPhase() == 2 && tickCount % 4 == 0) {
            level.sendParticles(MARKER, getX(), getY() + 3.0, getZ(), 2, 0.5, 0.6, 0.5, 0); // the empty middle
        }
        if (isCracked() && tickCount % 6 == 0) {
            level.sendParticles(LIGHT, getX(), getY() + 3.2, getZ(), 2, 0.6, 1.0, 0.6, 0); // the man's light
        }
    }

    @Override
    protected void chooseNext(ServerLevel level, LivingEntity target, double dist) {
        faceTarget(target);
        int phase = getPhase();
        if (phase == 2) {
            if (beamCooldown <= 0 && dist > 3) startAction(HollowEmperorAction.ECLIPSE_BEAM);
            else if (stormCooldown <= 0) startAction(HollowEmperorAction.HOLLOW_STORM);
            return; // the Hollow doesn't walk: the pieces come to you
        }
        if (phase == 1 && summonCooldown <= 0 && host.size() < cfg().hollowEmperorMaxHost.get()) {
            startAction(HollowEmperorAction.SUMMON_HOST);
        } else if (phase == 3 && falterCooldown <= 0 && random.nextInt(4) == 0) {
            startAction(HollowEmperorAction.FALTER);
        } else if (sweepCooldown <= 0 && dist < SWEEP_RADIUS - 0.5) {
            startAction(HollowEmperorAction.SWEEP);
        } else if (phase == 3 && thrustCooldown <= 0 && dist < THRUST_LENGTH - 1 && dist > 2) {
            startAction(HollowEmperorAction.DESPERATE_THRUST);
        } else if (cleaveCooldown <= 0 && dist < CLEAVE_LENGTH - 1) {
            startAction(HollowEmperorAction.ROYAL_CLEAVE);
        } else if (dist > 2.5) {
            getNavigation().moveTo(target, 1.0);
        }
    }

    @Override
    protected void tickAction(ServerLevel level, ArenaBoss.Action action, int t) {
        HollowEmperorAction a = (HollowEmperorAction) action;
        LivingEntity target = getTarget();
        int phase = getPhase();
        int gap = phase == 3 ? 6 : 12;
        switch (a) {
            case RISE -> {
                if (t == 60) say("boss.crownfall.hollow_emperor.rise");
                if (t >= a.length) endAction(10);
            }
            case ROYAL_CLEAVE -> {
                if (target != null && t < 16) faceTarget(target);
                if (t >= 6 && t < a.hitTicks[0] && t % 3 == 0) markBand(level, MARKER, CLEAVE_LENGTH, CLEAVE_HALF_WIDTH);
                if (t == a.hitTicks[0]) royalCleave(level);
                if (t >= a.length) {
                    cleaveCooldown = phase == 3 ? 40 : 60;
                    endAction(gap);
                }
            }
            case SWEEP -> {
                if (target != null && t < 16) faceTarget(target);
                if (t >= 6 && t < a.hitTicks[0] && t % 3 == 0) markArc(level, MARKER, SWEEP_RADIUS, SWEEP_HALF_ANGLE);
                if (t == a.hitTicks[0] - Parry.GLINT_LEAD) Parry.glint(this);
                if (t == a.hitTicks[0]) sweep(level);
                if (t >= a.length) {
                    sweepCooldown = phase == 3 ? 50 : 70;
                    endAction(gap);
                }
            }
            case SUMMON_HOST -> {
                if (t == a.hitTicks[0]) summonHost(level);
                if (t >= a.length) {
                    summonCooldown = 360;
                    endAction(gap);
                }
            }
            case HOLLOWING -> {
                if (t == 1) say("boss.crownfall.hollow_emperor.hollowing");
                if (t == 50) level.sendParticles(ParticleTypes.EXPLOSION_EMITTER, getX(), getY() + 3, getZ(), 1, 0, 0, 0, 0);
                if (t >= a.length) {
                    setPhase(2);
                    stormCooldown = 10;
                    beamCooldown = 60;
                    for (Player p : playersInArena()) {
                        p.displayClientMessage(Component.translatable("boss.crownfall.hollow_emperor.hollow_hint").withStyle(ChatFormatting.GOLD), true);
                    }
                    endAction(10);
                }
            }
            case HOLLOW_STORM -> {
                for (int i = 0; i < 3; i++) {
                    int hit = a.hitTicks[i];
                    if (t == hit - 14) stormSpots[i] = target != null ? target.position() : position();
                    if (stormSpots[i] != null && t > hit - 14 && t < hit && t % 2 == 0) markCircle(level, MARKER, stormSpots[i], STORM_RADIUS);
                    if (t == hit) pieceStrikes(level, i);
                }
                if (t >= a.length) {
                    stormCooldown = 50;
                    endAction(gap);
                }
            }
            case ECLIPSE_BEAM -> {
                int from = a.hitTicks[0], to = a.hitTicks[1];
                if (t == 1) {
                    if (target != null) faceTarget(target);
                    beamStartYaw = yBodyRot - (float) (BEAM_ARC / 2);
                    for (Player p : playersInArena()) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 80, 0, false, false));
                }
                if (t < from && t % 3 == 0) {
                    markBeamEdge(level, beamStartYaw);
                    markBeamEdge(level, beamStartYaw + (float) BEAM_ARC);
                }
                if (t >= from && t <= to) {
                    float yaw = beamStartYaw + (float) BEAM_ARC * (t - from) / (to - from);
                    setYRot(yaw);
                    yBodyRot = yaw;
                    yHeadRot = yaw;
                    drawBeam(level);
                    if ((t - from) % 5 == 0) beam();
                }
                if (t >= a.length) {
                    beamCooldown = 140;
                    endAction(gap);
                }
            }
            case REMEMBERING -> {
                if (t == 1) fadeHost(level);
                if (t == 70) say("boss.crownfall.hollow_emperor.remembering");
                if (t == CRACK_TICK) {
                    entityData.set(DATA_CRACKED, true);
                    level.sendParticles(LIGHT, getX(), getY() + 3, getZ(), 60, 1.0, 1.6, 1.0, 0);
                }
                if (t >= a.length) {
                    setPhase(3);
                    falterCooldown = 200;
                    endAction(10);
                }
            }
            case DESPERATE_THRUST -> {
                if (target != null && t < 14) faceTarget(target);
                if (t >= 4 && t < a.hitTicks[0] && t % 3 == 0) markBand(level, MARKER, THRUST_LENGTH, THRUST_HALF_WIDTH);
                if (t == a.hitTicks[0] - Parry.GLINT_LEAD) Parry.glint(this);
                if (t == a.hitTicks[0]) desperateThrust(level);
                if (t >= a.length) {
                    thrustCooldown = 40;
                    endAction(gap);
                }
            }
            case FALTER -> {
                if (t == 10) say("boss.crownfall.hollow_emperor.whisper");
                if (t >= a.length) {
                    falterCooldown = 300;
                    endAction(gap);
                }
            }
            default -> endAction(0);
        }
    }

    // ---- attacks (public for GameTests) ----

    public int royalCleave(ServerLevel level) {
        Vec3 f = forward();
        level.sendParticles(ParticleTypes.CRIT, getX() + f.x * 3, getY() + 0.2, getZ() + f.z * 3, 30, 0.4, 0.1, 2.0, 0.2);
        playSound(ModSounds.HOLLOW_EMPEROR_SWING.get(), 2.0f, 0.7f);
        return hitBand(CLEAVE_LENGTH, CLEAVE_HALF_WIDTH, cfg().hollowEmperorCleaveDamage.get(), 0.6, false);
    }

    public int sweep(ServerLevel level) {
        level.sendParticles(ParticleTypes.SWEEP_ATTACK, getX(), getY() + 1.4, getZ(), 6, SWEEP_RADIUS / 2, 0.1, SWEEP_RADIUS / 2, 0);
        playSound(ModSounds.HOLLOW_EMPEROR_SWING.get(), 2.0f, 0.9f);
        return hitArc(SWEEP_RADIUS, SWEEP_HALF_ANGLE, cfg().hollowEmperorSweepDamage.get(), 1.0, true);
    }

    public int desperateThrust(ServerLevel level) {
        playSound(ModSounds.HOLLOW_EMPEROR_SWING.get(), 2.0f, 1.2f);
        return hitBand(THRUST_LENGTH, THRUST_HALF_WIDTH, cfg().hollowEmperorThrustDamage.get(), 0.4, true);
    }

    /** The Hollow Host pours in through the host gates, up to the cap. */
    public int summonHost(ServerLevel level) {
        int room = cfg().hollowEmperorMaxHost.get() - host.size();
        int count = Math.min(room, 2 + partySize);
        List<BlockPos> gates = new ArrayList<>(hostGates());
        Collections.shuffle(gates, new java.util.Random(random.nextLong()));
        int raised = 0;
        for (int i = 0; i < count && !gates.isEmpty(); i++) {
            BlockPos at = gates.get(i % gates.size());
            HollowSoldierEntity.Variant v = i % 3 == 2 ? HollowSoldierEntity.Variant.SQUIRE : HollowSoldierEntity.Variant.KNIGHT;
            LivingEntity t = getTarget();
            HollowSoldierEntity s = HollowSoldierEntity.summon(level, at, v, t, false);
            if (s != null) {
                host.add(s.getUUID());
                raised++;
            }
        }
        return raised;
    }

    private void pieceStrikes(ServerLevel level, int i) {
        Vec3 at = stormSpots[i];
        stormSpots[i] = null;
        if (at == null) return;
        level.sendParticles(ParticleTypes.EXPLOSION, at.x, at.y + 0.3, at.z, 1, 0, 0, 0, 0);
        playSound(ModSounds.HOLLOW_EMPEROR_ARMOR.get(), 2.0f, 0.8f);
        hitCircle(at, STORM_RADIUS, cfg().hollowEmperorStormDamage.get(), 0.6, false);
    }

    private Vec3 dir(float yaw) {
        float r = yaw * Mth.DEG_TO_RAD;
        return new Vec3(-Mth.sin(r), 0, Mth.cos(r));
    }

    private void markBeamEdge(ServerLevel level, float yaw) {
        Vec3 d = dir(yaw);
        for (double k = 2; k <= BEAM_LENGTH; k += 1.5) {
            level.sendParticles(MARKER, getX() + d.x * k, getY() + 0.15, getZ() + d.z * k, 1, 0.02, 0, 0.02, 0);
        }
    }

    private void drawBeam(ServerLevel level) {
        Vec3 d = forward();
        for (double k = 1.5; k <= BEAM_LENGTH; k += 1.0) {
            level.sendParticles(ParticleTypes.END_ROD, getX() + d.x * k, getY() + 1.0, getZ() + d.z * k, 1, 0.1, 0.1, 0.1, 0);
        }
    }

    /** One pulse of the eclipse beam along where he faces. Public for GameTests. */
    public int beam() {
        float dmg = cfg().hollowEmperorBeamDamage.get().floatValue();
        Vec3 d = forward();
        Vec3 side = new Vec3(-d.z, 0, d.x);
        int hits = 0;
        for (LivingEntity e : victims(new AABB(blockPosition()).inflate(BEAM_LENGTH + 1, 4, BEAM_LENGTH + 1))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            double along = to.dot(d);
            if (along < 0 || along > BEAM_LENGTH || Math.abs(to.dot(side)) > BEAM_HALF_WIDTH + e.getBbWidth() / 2) continue;
            if (e.hurt(damageSources().indirectMagic(this, this), dmg)) hits++;
        }
        return hits;
    }

    private void fadeHost(ServerLevel level) {
        for (UUID id : host) {
            Entity e = level.getEntity(id);
            if (e instanceof LivingEntity l && l.isAlive()) l.kill(); // the light goes out
        }
        host.clear();
    }

    // ================================================================ the ending

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (level() instanceof ServerLevel sl) fadeHost(sl);
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        setDeltaMovement(0, getDeltaMovement().y, 0);
        if (level().isClientSide) return;
        ServerLevel level = (ServerLevel) level();
        int t = deathTime;
        Vec3 f = forward();
        if (t == CAEDMON_TICK) {
            caedmon = spawnSpirit(level, ModEntities.CAEDMON.get(), position().add(f.scale(2.5)));
            if (caedmon != null) caedmon.play("appear");
        }
        if (t == ELOWEN_TICK) {
            elowen = spawnSpirit(level, ModEntities.ELOWEN.get(), position().add(f.scale(7.0)));
            if (elowen != null) elowen.play("appear");
        }
        if (t == RUN_TICK) {
            if (caedmon != null) caedmon.play("embrace");
            if (elowen != null && caedmon != null) elowen.runTo(caedmon.position().add(f.scale(0.9)));
        }
        if (t == HUG_TICK && elowen != null) elowen.play("hug");
        if (t == LAST_WORDS_TICK) {
            say("boss.crownfall.hollow_emperor.last_words");
            tell("boss.crownfall.hollow_emperor.last_words", ChatFormatting.GRAY, ChatFormatting.ITALIC);
        }
        if (t == FADE_TICK) {
            if (caedmon != null) caedmon.fadeOut();
            if (elowen != null) elowen.fadeOut();
        }
        if (t == ENDING_TICK) ending(level);
        if (t == ENDING_TICK + 50) tell("boss.crownfall.hollow_emperor.ending.2", ChatFormatting.GOLD);
        if (t == ENDING_TICK + 100) {
            tell("boss.crownfall.hollow_emperor.ending.3", ChatFormatting.GOLD);
            credits("boss.crownfall.hollow_emperor.credits.title", "boss.crownfall.hollow_emperor.credits.subtitle");
        }
        if (t >= REMOVE_TICK && !isRemoved()) {
            level.sendParticles(LIGHT, getX(), getY() + 2, getZ(), 80, 1.0, 1.6, 1.0, 0);
            bossEvent.removeAllPlayers();
            remove(RemovalReason.KILLED);
        }
    }

    @Nullable
    private EndingSpiritEntity spawnSpirit(ServerLevel level, EntityType<EndingSpiritEntity> type, Vec3 at) {
        EndingSpiritEntity e = type.create(level);
        if (e == null) return null;
        float yaw = yBodyRot + 180f; // facing him
        e.moveTo(at.x, getY(), at.z, yaw, 0);
        e.setYHeadRot(yaw);
        e.yBodyRot = yaw;
        e.finalizeSpawn(level, level.getCurrentDifficultyAt(BlockPos.containing(at)), MobSpawnType.EVENT, null, null);
        level.addFreshEntity(e);
        level.sendParticles(LIGHT, at.x, getY() + 1, at.z, 40, 0.4, 0.8, 0.4, 0);
        return e;
    }

    /** The Crown is whole: the sun heals, everyone who fought gets the Crown and the story advancement. Public for GameTests. */
    public List<ServerPlayer> ending(ServerLevel level) {
        EndgameState.setEmperorDefeated(level.getServer(), true);
        List<ServerPlayer> players = givePersonalLoot();
        Advancement adv = level.getServer().getAdvancements().getAdvancement(STORY_ADVANCEMENT);
        for (ServerPlayer sp : players) {
            if (adv != null) sp.getAdvancements().award(adv, "ending");
        }
        tell("boss.crownfall.hollow_emperor.ending.1", ChatFormatting.GOLD);
        credits("boss.crownfall.hollow_emperor.ending.title", "boss.crownfall.hollow_emperor.ending.subtitle");
        return players;
    }

    private void credits(String title, String subtitle) {
        for (Player p : level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(96))) {
            if (p instanceof ServerPlayer sp) {
                sp.connection.send(new ClientboundSetTitlesAnimationPacket(30, 80, 30));
                sp.connection.send(new ClientboundSetTitleTextPacket(Component.translatable(title).withStyle(ChatFormatting.GOLD)));
                sp.connection.send(new ClientboundSetSubtitleTextPacket(Component.translatable(subtitle).withStyle(ChatFormatting.WHITE)));
            }
        }
    }

    @Override
    public void remove(RemovalReason reason) {
        if (reason.shouldDestroy() && level() instanceof ServerLevel sl) {
            fadeHost(sl);
            if (caedmon != null) caedmon.discard();
            if (elowen != null) elowen.discard();
        }
        super.remove(reason);
    }

    @Override protected SoundEvent getAmbientSound() { return null; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.IRON_GOLEM_HURT; }
    @Override protected SoundEvent getDeathSound() { return null; } // the death animation speaks
    @Override protected float getSoundVolume() { return 1.5f; }

    // ================================================================ GeckoLib

    private static final RawAnimation THRONE = RawAnimation.begin().thenLoop("animation.hollow_emperor.idle_throne");
    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.hollow_emperor.idle");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("animation.hollow_emperor.walk");
    private static final RawAnimation HOLLOW_IDLE = RawAnimation.begin().thenLoop("animation.hollow_emperor.hollow_idle");
    private static final RawAnimation DEATH = RawAnimation.begin().thenPlayAndHold("animation.hollow_emperor.death");

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends ArenaBoss> state) {
        if (!isEngaged()) return THRONE;
        if (getPhase() == 2) return HOLLOW_IDLE;
        return state.isMoving() ? WALK : IDLE;
    }

    @Override
    protected RawAnimation deathAnimation() { return DEATH; }
}
