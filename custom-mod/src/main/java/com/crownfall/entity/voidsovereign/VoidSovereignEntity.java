package com.crownfall.entity.voidsovereign;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import com.crownfall.entity.common.ArenaBoss;
import com.crownfall.entity.hollowhost.HollowSoldierEntity;
import com.crownfall.registry.ModSounds;
import com.crownfall.world.EndgameState;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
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
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * The Void Sovereign, optional T7 boss in the outer End (docs/art/specs/void-sovereign.md). Lord Ostrin was the
 * Royal Herald; the oath took his face and his voice, and he waits at Herald's Landing to announce the Emperor.
 * Not a replacement for the Ender Dragon: he is a second way to the Heart of the End (gate_7).
 *
 * <p>His fight is <b>everything together</b>. He floats a block off the ground and fights with his staff (a
 * blockable knock: parry it and he staggers), his four tablets (a volley at marked spots: dodge; or a wall in
 * front of him: get behind him) and his scroll: every proclamation calls up an <b>echo</b> of an earlier
 * lesson. The Host (adds at the spawn:echo markers), fire (circles under each player that erupt: move),
 * darkness (the lamps go out) and the platforms (the void covers the floor: climb onto the platform:N
 * markers). Each phase is a new page of the scroll (100-66 %, 66-33 %, 33-0 %) with more echoes on it.
 *
 * <p>Arena rules as the Pentarchs (leash, no damage from outside, pillars broken, party scaling, wipe reset).
 * Everyone who fought gets the Heart of the End; when he dies the void clears to Ostrin's tired face, he rings
 * his bell once and says his last line.
 */
public class VoidSovereignEntity extends ArenaBoss {
    public enum Echo { HOST, FIRE, DARKNESS, PLATFORMS }

    public static final int DEATH_TICKS = 160;   // death animation: 8.0 s
    public static final int OSTRIN_TICK = 60;    // 3.0 s: the void clears to his face
    public static final int LAST_WORDS_TICK = 100; // 5.0 s
    public static final ResourceLocation PERSONAL_LOOT = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bosses/void_sovereign");

    public static final double STAFF_RADIUS = 4.5, STAFF_HALF_ANGLE = 55;
    public static final double TABLET_RADIUS = 1.8;
    public static final double FIRE_RADIUS = 2.5;
    public static final int FIRE_WARN = 30, FIRE_EVERY = 50;
    public static final int ECHO_TICKS = 220, PLATFORM_WARN = 60;
    public static final int STAGGER_TICKS = 40;

    private static final DustParticleOptions MARKER = new DustParticleOptions(new Vector3f(0.70f, 0.52f, 0.80f), 1.6f);   // end violet
    private static final DustParticleOptions GOLD = new DustParticleOptions(new Vector3f(1.0f, 0.78f, 0.28f), 1.4f);       // eclipse gold

    // ---- arena points (explicit ones come from /crownfall arena) ----
    private List<BlockPos> echoSpots = new ArrayList<>();
    private List<BlockPos> platforms = new ArrayList<>();
    private List<BlockPos> lamps = new ArrayList<>();

    // ---- fight state ----
    @Nullable private Echo echo;
    private int echoTicks;
    private int echoIndex;
    private int proclaimCooldown = 60, staffCooldown, volleyCooldown = 40, wallCooldown = 120;
    private int staggerTicks;
    private final Vec3[] tabletSpots = new Vec3[4];
    private final List<Vec3> fireSpots = new ArrayList<>();
    private int fireTimer;
    private final List<UUID> echoSoldiers = new ArrayList<>();

    public VoidSovereignEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "void_sovereign", BossEvent.BossBarColor.PURPLE);
        this.xpReward = 1500;
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 4200.0)
                .add(Attributes.ARMOR, 14.0)
                .add(Attributes.ARMOR_TOUGHNESS, 8.0)
                .add(Attributes.ATTACK_DAMAGE, 20.0)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FOLLOW_RANGE, 48.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    private static CrownfallConfig.Common cfg() { return CrownfallConfig.COMMON; }

    @Override protected ArenaBoss.Action[] actions() { return VoidSovereignAction.values(); }
    @Override protected double baseHealth() { return cfg().voidSovereignBaseHealth.get(); }
    @Override protected double partyPerPlayer() { return cfg().voidSovereignPartyPerPlayer.get(); }
    @Override protected int arenaRadius() { return cfg().voidSovereignArenaRadius.get(); }
    @Override protected int wipeSeconds() { return cfg().voidSovereignWipeResetSeconds.get(); }
    @Override protected int bossLevel() { return cfg().voidSovereignLevel.get(); }
    @Override protected ResourceLocation personalLoot() { return PERSONAL_LOOT; }
    @Override protected boolean loops(String anim) { return "tablet_wall".equals(anim); }

    public VoidSovereignAction action() { return (VoidSovereignAction) getAction(); }
    public int getPage() { return getPhase(); }
    @Nullable public Echo currentEcho() { return echo; }
    public List<UUID> echoSoldiers() { return echoSoldiers; }

    /** At 3.0 s into the death scene the void clears to Ostrin's face, and the stars stop glowing. */
    public boolean isOstrin() { return isDeadOrDying() && deathTime >= OSTRIN_TICK; }
    public String textureName() { return isOstrin() ? "void_sovereign_ostrin" : "void_sovereign"; }
    @Nullable public String glowTexture() { return isOstrin() ? null : "void_sovereign_glow"; }

    @Override
    protected void ensureInitialized() {
        boolean first = !initialized;
        super.ensureInitialized();
        if (first) getAttribute(Attributes.ARMOR).setBaseValue(cfg().voidSovereignArmor.get());
    }

    /** The /crownfall arena command hands over the placed arena's points (no markers to read). */
    public void setArenaPoints(BlockPos center, List<BlockPos> echoes, List<BlockPos> platforms, List<BlockPos> lamps) {
        setArenaCenter(center);
        this.echoSpots = new ArrayList<>(echoes);
        this.platforms = new ArrayList<>(platforms);
        this.lamps = new ArrayList<>(lamps);
    }

    private List<BlockPos> echoSpots() {
        return arenaPoints("spawn:echo", echoSpots, () -> ring(centre(), 4, 5.5, 0, 45));
    }

    /** The platforms to climb when the void covers the floor; none without markers (that echo is then skipped). */
    public List<BlockPos> platforms() {
        return arenaPoints("platform", platforms, List::of);
    }

    private List<BlockPos> lamps() {
        return arenaPoints("light:lamp", lamps, () -> ring(centre(), 8, 14, 3, 22.5));
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putLongArray("EchoSpots", pack(echoSpots));
        tag.putLongArray("Platforms", pack(platforms));
        tag.putLongArray("Lamps", pack(lamps));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        echoSpots = unpack(tag.getLongArray("EchoSpots"));
        platforms = unpack(tag.getLongArray("Platforms"));
        lamps = unpack(tag.getLongArray("Lamps"));
    }

    // ================================================================ taking hits

    @Override
    protected float phaseFloor() {
        return switch (getPage()) {
            case 1 -> 0.66f;
            case 2 -> 0.33f;
            default -> 0f;
        };
    }

    @Override
    protected void afterHurt() {
        if (getHealth() <= 0 || action() == VoidSovereignAction.TURN_THE_PAGE) return;
        if (getHealth() <= getMaxHealth() * phaseFloor() + 0.5f) startAction(VoidSovereignAction.TURN_THE_PAGE);
    }

    @Override
    protected float modifyDamage(DamageSource source, float amount) {
        VoidSovereignAction a = action();
        if (a == VoidSovereignAction.TABLET_WALL && fromFront(source)) {
            level().playSound(null, getX(), getY() + 2, getZ(), SoundEvents.SHIELD_BLOCK, SoundSource.HOSTILE, 1.2f, 0.6f);
            return 0; // the tablets stop it: get behind him
        }
        if (a == VoidSovereignAction.TABLET_WALL || a.isOpen(actionTick) || staggerTicks > 0) amount *= 1.25f;
        return amount;
    }

    /** True if the hit comes at his front (within about 70 degrees each side). Public for GameTests. */
    public boolean fromFront(DamageSource source) {
        Vec3 from = source.getSourcePosition();
        if (from == null) return false;
        Vec3 to = new Vec3(from.x - getX(), 0, from.z - getZ());
        if (to.lengthSqr() < 1.0E-4) return true;
        return forward().dot(to.normalize()) > 0.35;
    }

    @Override
    protected void onParried(LivingEntity by) {
        staggerTicks = STAGGER_TICKS;
        endAction(STAGGER_TICKS);
        playSound(ModSounds.VOID_SOVEREIGN_BELL.get(), 1.5f, 0.6f);
    }

    // ================================================================ the fight

    @Override
    protected void onEngage(ServerLevel level, boolean first) {
        if (!first) return;
        playSound(ModSounds.VOID_SOVEREIGN_BELL.get(), 3.0f, 1.0f);
        showTitle(ChatFormatting.LIGHT_PURPLE);
        proclaimCooldown = 60;
        idleGap = 40;
    }

    @Override
    protected void onReset(ServerLevel level) {
        endEcho(level);
        fadeEchoSoldiers(level);
        echoIndex = 0;
        proclaimCooldown = 60;
        staggerTicks = 0;
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (staggerTicks > 0) staggerTicks--;
        if (proclaimCooldown > 0) proclaimCooldown--;
        if (staffCooldown > 0) staffCooldown--;
        if (volleyCooldown > 0) volleyCooldown--;
        if (wallCooldown > 0) wallCooldown--;
        hover();
    }

    /** He floats a block above the floor and drifts to keep about 5 blocks from his target. */
    private void hover() {
        double hoverY = centre().getY() + 1.0;
        Vec3 goal = new Vec3(getX(), hoverY, getZ());
        LivingEntity target = getTarget();
        if (isEngaged() && isIdle() && target != null && staggerTicks <= 0) {
            Vec3 to = new Vec3(target.getX() - getX(), 0, target.getZ() - getZ());
            double d = to.length();
            if (d > 5.5) goal = goal.add(to.normalize().scale(Math.min(d - 5, 1)));
            else if (d < 3.0 && d > 0.01) goal = goal.subtract(to.normalize());
        } else if (!isEngaged() && home != null) {
            goal = new Vec3(home.getX() + 0.5, home.getY() + 1.0, home.getZ() + 0.5);
        }
        Vec3 delta = goal.subtract(position());
        double speed = getAttributeValue(Attributes.MOVEMENT_SPEED) * 0.6;
        Vec3 move = delta.length() > speed ? delta.normalize().scale(speed) : delta;
        setDeltaMovement(move);
    }

    @Override
    protected void tickFight(ServerLevel level, List<Player> players) {
        if (echo != null) tickEcho(level, players);
        echoSoldiers.removeIf(id -> !(level.getEntity(id) instanceof LivingEntity e) || !e.isAlive());
    }

    @Override
    protected void chooseNext(ServerLevel level, LivingEntity target, double dist) {
        faceTarget(target);
        if (staggerTicks > 0) return;
        if (echo == null && proclaimCooldown <= 0) {
            startAction(VoidSovereignAction.PROCLAIM);
        } else if (dist < STAFF_RADIUS - 0.5 && staffCooldown <= 0) {
            startAction(VoidSovereignAction.STAFF_STRIKE);
        } else if (wallCooldown <= 0 && dist < 7 && random.nextInt(3) == 0) {
            startAction(VoidSovereignAction.TABLET_WALL);
        } else if (volleyCooldown <= 0 && dist > 2.5) {
            startAction(VoidSovereignAction.TABLET_VOLLEY);
        }
    }

    @Override
    protected void tickAction(ServerLevel level, ArenaBoss.Action action, int t) {
        VoidSovereignAction a = (VoidSovereignAction) action;
        LivingEntity target = getTarget();
        int page = getPage();
        int gap = page == 3 ? 6 : 10;
        switch (a) {
            case STAFF_STRIKE -> {
                if (target != null && t < 12) faceTarget(target);
                if (t >= 6 && t < a.hitTicks[0] && t % 3 == 0) markArc(level, MARKER, STAFF_RADIUS, STAFF_HALF_ANGLE);
                if (t == a.hitTicks[0] - com.crownfall.entity.common.Parry.GLINT_LEAD) com.crownfall.entity.common.Parry.glint(this);
                if (t == a.hitTicks[0]) staffStrike();
                if (t >= a.length) {
                    staffCooldown = 50;
                    endAction(gap);
                }
            }
            case TABLET_VOLLEY -> {
                if (target != null && t < 12) faceTarget(target);
                for (int i = 0; i < 4; i++) {
                    int hit = a.hitTicks[i];
                    if (t == hit - 12) tabletSpots[i] = target != null ? target.position() : position();
                    if (tabletSpots[i] != null && t > hit - 12 && t < hit && t % 2 == 0) markCircle(level, MARKER, tabletSpots[i], TABLET_RADIUS);
                    if (t == hit) tabletLands(level, i);
                }
                if (t >= a.length) {
                    volleyCooldown = page == 1 ? 90 : 60;
                    endAction(gap);
                }
            }
            case PROCLAIM -> {
                if (target != null) faceTarget(target);
                if (t == a.hitTicks[0]) startEcho(level, nextEcho());
                if (t >= a.length) {
                    proclaimCooldown = switch (page) {
                        case 1 -> 400;
                        case 2 -> 340;
                        default -> 280;
                    };
                    endAction(gap);
                }
            }
            case TABLET_WALL -> {
                if (target != null) faceTarget(target);
                if (t % 5 == 0) {
                    Vec3 f = forward();
                    level.sendParticles(ParticleTypes.ENCHANT, getX() + f.x * 1.5, getY() + 2.5, getZ() + f.z * 1.5, 6, 0.6, 0.6, 0.6, 0.1);
                }
                if (t >= a.length) {
                    wallCooldown = 200;
                    endAction(gap);
                }
            }
            case TURN_THE_PAGE -> {
                if (t == 1) {
                    endEcho(level);
                    say("boss.crownfall.void_sovereign.page");
                }
                if (t >= a.length) {
                    setPhase(Math.min(3, page + 1));
                    proclaimCooldown = 20;
                    endAction(6);
                }
            }
            default -> endAction(0);
        }
    }

    // ---- attacks ----

    /** The herald's knock: an arc in front of him. Blockable (parry it). Public for GameTests. */
    public int staffStrike() {
        if (level() instanceof ServerLevel sl) {
            Vec3 f = forward();
            sl.sendParticles(ParticleTypes.REVERSE_PORTAL, getX() + f.x * 2.5, getY() + 0.3, getZ() + f.z * 2.5, 30, 1.2, 0.2, 1.2, 0.05);
        }
        return hitArc(STAFF_RADIUS, STAFF_HALF_ANGLE, cfg().voidSovereignStaffDamage.get(), 0.8, true);
    }

    private void tabletLands(ServerLevel level, int i) {
        Vec3 at = tabletSpots[i];
        tabletSpots[i] = null;
        if (at == null) return;
        Vec3 from = position().add(0, 2.5, 0);
        for (int k = 0; k <= 8; k++) {
            Vec3 p = from.lerp(at, k / 8.0);
            level.sendParticles(ParticleTypes.PORTAL, p.x, p.y, p.z, 2, 0.1, 0.1, 0.1, 0.0);
        }
        level.sendParticles(ParticleTypes.EXPLOSION, at.x, at.y + 0.3, at.z, 1, 0, 0, 0, 0);
        hitCircle(at, TABLET_RADIUS, cfg().voidSovereignTabletDamage.get(), 0.4, false);
    }

    // ---- echoes ----

    private Echo nextEcho() {
        List<Echo> page = switch (getPage()) {
            case 1 -> List.of(Echo.HOST, Echo.FIRE);
            case 2 -> List.of(Echo.DARKNESS, Echo.PLATFORMS, Echo.HOST);
            default -> List.of(Echo.FIRE, Echo.PLATFORMS, Echo.HOST, Echo.DARKNESS);
        };
        Echo e = page.get(echoIndex++ % page.size());
        if (e == Echo.PLATFORMS && platforms().isEmpty()) e = Echo.FIRE; // no platforms to climb: never unfair
        return e;
    }

    /** Starts an echo now. Public for GameTests. */
    public void startEcho(ServerLevel level, Echo e) {
        echo = e;
        echoTicks = 0;
        fireTimer = 10;
        fireSpots.clear();
        playSound(ModSounds.VOID_SOVEREIGN_PROCLAIM.get(), 3.0f, 1.0f);
        say("boss.crownfall.void_sovereign.echo." + e.name().toLowerCase(java.util.Locale.ROOT));
        switch (e) {
            case HOST -> raiseEchoes(level);
            case DARKNESS -> {
                for (Player p : playersInArena()) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, ECHO_TICKS, 0, false, false));
                for (BlockPos lamp : lamps()) {
                    level.sendParticles(ParticleTypes.LARGE_SMOKE, lamp.getX() + 0.5, lamp.getY() + 0.5, lamp.getZ() + 0.5, 12, 0.3, 0.3, 0.3, 0.02);
                }
            }
            default -> {}
        }
    }

    /** The Host answers the herald: soldiers at the echo points, up to the cap. Public for GameTests. */
    public int raiseEchoes(ServerLevel level) {
        int room = cfg().voidSovereignMaxEchoes.get() - echoSoldiers.size();
        int count = Math.min(room, 1 + partySize);
        List<BlockPos> spots = echoSpots();
        int raised = 0;
        for (int i = 0; i < count && !spots.isEmpty(); i++) {
            BlockPos at = spots.get((echoIndex + i) % spots.size());
            HollowSoldierEntity.Variant v = i % 2 == 0 ? HollowSoldierEntity.Variant.KNIGHT : HollowSoldierEntity.Variant.SQUIRE;
            HollowSoldierEntity s = HollowSoldierEntity.summon(level, at, v, getTarget(), true);
            if (s != null) {
                echoSoldiers.add(s.getUUID());
                raised++;
            }
        }
        return raised;
    }

    private void tickEcho(ServerLevel level, List<Player> players) {
        echoTicks++;
        switch (echo) {
            case FIRE -> {
                if (--fireTimer <= 0) {
                    fireTimer = FIRE_EVERY;
                    fireSpots.clear();
                    for (Player p : players) fireSpots.add(p.position());
                }
                int sinceLock = FIRE_EVERY - fireTimer;
                if (sinceLock < FIRE_WARN && sinceLock % 3 == 0) for (Vec3 s : fireSpots) markCircle(level, GOLD, s, FIRE_RADIUS);
                if (sinceLock == FIRE_WARN) {
                    for (Vec3 s : fireSpots) {
                        level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, s.x, s.y + 0.2, s.z, 30, FIRE_RADIUS / 2, 0.4, FIRE_RADIUS / 2, 0.05);
                        hitCircle(s, FIRE_RADIUS, cfg().voidSovereignFireDamage.get(), 0.3, false);
                    }
                    fireSpots.clear();
                }
                if (echoTicks >= ECHO_TICKS) endEcho(level);
            }
            case PLATFORMS -> {
                List<BlockPos> plats = platforms();
                if (echoTicks < PLATFORM_WARN) {
                    if (echoTicks % 4 == 0) {
                        for (BlockPos pl : plats) level.sendParticles(GOLD, pl.getX() + 0.5, pl.getY() + 0.3, pl.getZ() + 0.5, 4, 0.8, 0.1, 0.8, 0);
                        for (Player p : players) level.sendParticles(ParticleTypes.REVERSE_PORTAL, p.getX(), p.getY() + 0.1, p.getZ(), 6, 1.5, 0.05, 1.5, 0.01);
                    }
                } else {
                    if (echoTicks % 10 == 0) voidFloor(level, players);
                    if (echoTicks >= PLATFORM_WARN + 160) endEcho(level);
                }
            }
            case HOST, DARKNESS -> {
                if (echoTicks >= ECHO_TICKS) endEcho(level);
            }
        }
    }

    /** The void covers the floor: everyone standing on it (not up on a platform) is hurt. Public for GameTests. */
    public int voidFloor(ServerLevel level, List<Player> players) {
        double floorY = centre().getY() + 2.5;
        int hits = 0;
        for (Player p : players) {
            level.sendParticles(ParticleTypes.PORTAL, p.getX(), p.getY() + 0.1, p.getZ(), 4, 0.6, 0.05, 0.6, 0.2);
            if (p.getY() < floorY && p.hurt(damageSources().magic(), cfg().voidSovereignVoidFloorDamage.get().floatValue())) hits++;
        }
        return hits;
    }

    private void endEcho(ServerLevel level) {
        echo = null;
        echoTicks = 0;
        fireSpots.clear();
    }

    private void fadeEchoSoldiers(ServerLevel level) {
        for (UUID id : echoSoldiers) {
            Entity e = level.getEntity(id);
            if (e instanceof LivingEntity l && l.isAlive()) l.kill();
        }
        echoSoldiers.clear();
    }

    // ================================================================ death scene and loot

    @Override
    public void die(DamageSource source) {
        super.die(source);
        setNoGravity(false);
        if (level() instanceof ServerLevel sl) {
            endEcho(sl);
            fadeEchoSoldiers(sl);
        }
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        setDeltaMovement(0, getDeltaMovement().y, 0);
        if (level().isClientSide) return;
        ServerLevel level = (ServerLevel) level();
        if (deathTime == LAST_WORDS_TICK) {
            say("boss.crownfall.void_sovereign.last_words");
            tell("boss.crownfall.void_sovereign.last_words", ChatFormatting.GRAY, ChatFormatting.ITALIC);
        }
        if (deathTime >= DEATH_TICKS && !isRemoved()) {
            level.sendParticles(ParticleTypes.REVERSE_PORTAL, getX(), getY() + 2, getZ(), 80, 0.6, 1.4, 0.6, 0.05);
            level.sendParticles(ParticleTypes.END_ROD, getX(), getY() + 2, getZ(), 20, 0.4, 1.0, 0.4, 0.02);
            givePersonalLoot();
            EndgameState.setSovereignDefeated(level.getServer());
            bossEvent.removeAllPlayers();
            remove(RemovalReason.KILLED);
        }
    }

    @Override protected SoundEvent getAmbientSound() { return null; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.WITHER_SKELETON_HURT; }
    @Override protected SoundEvent getDeathSound() { return null; } // the death animation speaks

    // ================================================================ GeckoLib

    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.void_sovereign.idle");
    private static final RawAnimation GLIDE = RawAnimation.begin().thenLoop("animation.void_sovereign.glide");
    private static final RawAnimation DEATH = RawAnimation.begin().thenPlayAndHold("animation.void_sovereign.death");

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends ArenaBoss> state) {
        return state.isMoving() ? GLIDE : IDLE;
    }

    @Override
    protected RawAnimation deathAnimation() { return DEATH; }

    /** Used by the void floor check and GameTests: the box of the arena floor. */
    public AABB arenaBox() {
        BlockPos c = centre();
        return new AABB(c).inflate(arenaRadius(), 8, arenaRadius());
    }
}
