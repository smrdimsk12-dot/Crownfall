package com.crownfall.entity.witchqueen;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import com.crownfall.entity.common.ArenaBoss;
import com.crownfall.entity.hag.MireHagEntity;
import com.crownfall.entity.troll.BogTrollEntity;
import com.crownfall.registry.ModEntities;
import com.crownfall.registry.ModSounds;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.BossEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * The Witch-Queen of the Mire, optional T3/T4 boss in the Bog Heart (docs/art/specs/witch-queen.md). Mother Agnes
 * Fenwick, the marsh healer who bargained with the bog: it gave her power over sickness, but only to give it.
 *
 * <p>Her fight teaches <b>cleansing</b>. She never walks: she sinks into one mound and rises out of another. Every
 * attack that lands puts a <b>hex</b> on the player (a debuff plus one hex mark); a player who goes over the hex
 * limit is claimed by the bog (a burst of magic damage). Only the <b>clean springs</b> (spring:N markers) wash
 * the marks and the debuffs off, and she aims at whoever stands in one. Phase 1 (100-50 %) the queen: hex bottles,
 * a spreading hex ring to jump, a staff sweep. Phase 2 (50-0 %) the bog: the mud hand grabs marked spots and her
 * coven (mire hags) rises at the hag-spirit points.
 *
 * <p>Arena rules as the other arena bosses (leash, no damage from outside, pillars broken, party scaling, wipe
 * reset). Everyone who fought gets Agnes' thimble; she sinks holding the doll, and leaves a clean spring.
 */
public class WitchQueenEntity extends ArenaBoss {
    public static final ResourceLocation PERSONAL_LOOT = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bosses/witch_queen");
    public static final String HEX_TAG = "crownfall_mire_hex";
    public static final int DEATH_TICKS = 160;      // death animation: 8.0 s
    public static final int HAND_GONE_TICK = 20;    // 1.0 s: the mud hand crumbles
    public static final int LAST_WORDS_TICK = 100;  // 5.0 s
    public static final double HEX_RADIUS = 2.2, SWEEP_RADIUS = 4.5, GRAB_RADIUS = 2.5;
    public static final double SPRING_RADIUS = 2.5;
    public static final int HEX_TICKS = 200;        // each debuff lasts 10 s
    public static final int SINK_EVERY = 320;

    private static final DustParticleOptions HEX = new DustParticleOptions(new Vector3f(0.45f, 0.95f, 0.35f), 1.6f);   // hex green
    private static final DustParticleOptions MUD = new DustParticleOptions(new Vector3f(0.36f, 0.27f, 0.18f), 1.8f);   // swamp mud
    private static final MobEffect[] HEXES = {MobEffects.MOVEMENT_SLOWDOWN, MobEffects.WEAKNESS, MobEffects.POISON, MobEffects.BLINDNESS};

    // ---- arena points (explicit ones come from /crownfall arena) ----
    private List<BlockPos> springs = new ArrayList<>();
    private List<BlockPos> mounds = new ArrayList<>();
    private List<BlockPos> hagSpots = new ArrayList<>();
    private List<BlockPos> trollSpots = new ArrayList<>();

    // ---- fight state ----
    private int throwCooldown = 20, waveCooldown = 80, sweepCooldown, grabCooldown = 40, covenCooldown = 60, sinkTimer = SINK_EVERY;
    private int moundIndex = -1;
    @Nullable private Vec3 lockedSpot;
    private final Set<UUID> waveHit = new HashSet<>();
    private final List<UUID> coven = new ArrayList<>();
    private final List<UUID> guards = new ArrayList<>();

    public WitchQueenEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "witch_queen", BossEvent.BossBarColor.GREEN);
        this.xpReward = 600;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 1700.0)
                .add(Attributes.ARMOR, 8.0)
                .add(Attributes.ARMOR_TOUGHNESS, 4.0)
                .add(Attributes.ATTACK_DAMAGE, 10.0)
                .add(Attributes.MOVEMENT_SPEED, 0.0) // she never walks: she sinks and rises
                .add(Attributes.FOLLOW_RANGE, 40.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    private static CrownfallConfig.Common cfg() { return CrownfallConfig.COMMON; }

    @Override protected ArenaBoss.Action[] actions() { return WitchQueenAction.values(); }
    @Override protected double baseHealth() { return cfg().witchQueenBaseHealth.get(); }
    @Override protected double partyPerPlayer() { return cfg().witchQueenPartyPerPlayer.get(); }
    @Override protected int arenaRadius() { return cfg().witchQueenArenaRadius.get(); }
    @Override protected int wipeSeconds() { return cfg().witchQueenWipeResetSeconds.get(); }
    @Override protected int bossLevel() { return cfg().witchQueenLevel.get(); }
    @Override protected ResourceLocation personalLoot() { return PERSONAL_LOOT; }

    public WitchQueenAction action() { return (WitchQueenAction) getAction(); }
    public List<UUID> coven() { return coven; }

    /** The mud hand shows in phase 2, until it crumbles 1 s into her death. */
    public boolean showsMudHand() {
        if (isDeadOrDying()) return deathTime < HAND_GONE_TICK;
        return getPhase() >= 2;
    }

    @Override
    protected void ensureInitialized() {
        boolean first = !initialized;
        super.ensureInitialized();
        if (first) getAttribute(Attributes.ARMOR).setBaseValue(cfg().witchQueenArmor.get());
    }

    /** The /crownfall arena command hands over the placed arena's points (no markers to read). */
    public void setArenaPoints(BlockPos center, List<BlockPos> springs, List<BlockPos> mounds, List<BlockPos> hags, List<BlockPos> trolls) {
        setArenaCenter(center);
        this.springs = new ArrayList<>(springs);
        this.mounds = new ArrayList<>(mounds);
        this.hagSpots = new ArrayList<>(hags);
        this.trollSpots = new ArrayList<>(trolls);
    }

    /** The clean springs. Public for GameTests. */
    public List<BlockPos> springs() {
        return arenaPoints("spring", springs, () -> ring(centre(), 4, 15, 0, 0));
    }

    public List<BlockPos> mounds() {
        return arenaPoints("mound", mounds, () -> {
            List<BlockPos> out = new ArrayList<>();
            out.add(home != null ? home : centre());
            out.addAll(ring(centre(), 4, 9, 0, 45));
            return out;
        });
    }

    private List<BlockPos> hagSpots() {
        return arenaPoints("spawn:hag_spirit", hagSpots, () -> ring(centre(), 4, 13, 0, 45));
    }

    private List<BlockPos> trollSpots() {
        return arenaPoints("spawn:bog_troll", trollSpots, List::of);
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putLongArray("Springs", pack(springs));
        tag.putLongArray("Mounds", pack(mounds));
        tag.putLongArray("HagSpots", pack(hagSpots));
        tag.putLongArray("TrollSpots", pack(trollSpots));
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        springs = unpack(tag.getLongArray("Springs"));
        mounds = unpack(tag.getLongArray("Mounds"));
        hagSpots = unpack(tag.getLongArray("HagSpots"));
        trollSpots = unpack(tag.getLongArray("TrollSpots"));
    }

    @Override
    protected boolean isFoe(LivingEntity e) {
        return super.isFoe(e) && !(e instanceof MireHagEntity) && !(e instanceof BogTrollEntity);
    }

    // ================================================================ taking hits

    @Override
    protected float phaseFloor() {
        return getPhase() == 1 ? 0.5f : 0f;
    }

    @Override
    protected void afterHurt() {
        if (getHealth() <= 0 || getPhase() != 1 || action() == WitchQueenAction.BOG_WAKES) return;
        if (getHealth() <= getMaxHealth() * 0.5f + 0.5f) startAction(WitchQueenAction.BOG_WAKES);
    }

    @Override
    protected float modifyDamage(DamageSource source, float amount) {
        return action().isOpen(actionTick) ? amount * 1.25f : amount;
    }

    // ================================================================ hexes and springs

    public static int hexes(Player p) {
        return p.getPersistentData().getInt(HEX_TAG);
    }

    /** One hex: a debuff and a hex mark; over the limit, the bog claims them. Public for GameTests. */
    public void hex(Player p) {
        MobEffect effect = HEXES[random.nextInt(HEXES.length)];
        int duration = effect == MobEffects.BLINDNESS ? 60 : HEX_TICKS;
        p.addEffect(new MobEffectInstance(effect, duration, 0), this);
        int marks = hexes(p) + 1;
        if (marks > cfg().witchQueenHexLimit.get()) {
            marks = 0;
            p.hurt(damageSources().indirectMagic(this, this), cfg().witchQueenHexBurstDamage.get().floatValue());
            if (level() instanceof ServerLevel sl) sl.sendParticles(ParticleTypes.WITCH, p.getX(), p.getY() + 1, p.getZ(), 40, 0.5, 0.8, 0.5, 0.1);
            p.displayClientMessage(Component.translatable("boss.crownfall.witch_queen.claimed").withStyle(ChatFormatting.DARK_GREEN), true);
        } else {
            p.displayClientMessage(Component.translatable("boss.crownfall.witch_queen.hexed", marks, cfg().witchQueenHexLimit.get())
                    .withStyle(ChatFormatting.GREEN), true);
        }
        p.getPersistentData().putInt(HEX_TAG, marks);
    }

    @Override
    protected void onHitLanded(LivingEntity e) {
        if (e instanceof Player p) hex(p);
    }

    /** True if the player stands in a clean spring. Public for GameTests. */
    public boolean inSpring(Player p) {
        for (BlockPos s : springs()) {
            double dx = p.getX() - (s.getX() + 0.5), dz = p.getZ() - (s.getZ() + 0.5);
            if (dx * dx + dz * dz <= SPRING_RADIUS * SPRING_RADIUS && Math.abs(p.getY() - s.getY()) <= 3) return true;
        }
        return false;
    }

    /** A clean spring washes off every hex mark and every harmful effect. Public for GameTests. */
    public static boolean cleanse(Player p) {
        boolean any = hexes(p) > 0;
        p.getPersistentData().remove(HEX_TAG);
        for (MobEffectInstance inst : List.copyOf(p.getActiveEffects())) {
            if (inst.getEffect().getCategory() == MobEffectCategory.HARMFUL) {
                p.removeEffect(inst.getEffect());
                any = true;
            }
        }
        if (any) {
            p.level().playSound(null, p.getX(), p.getY(), p.getZ(), SoundEvents.BUCKET_EMPTY, SoundSource.PLAYERS, 0.8f, 1.3f);
            if (p.level() instanceof ServerLevel sl) sl.sendParticles(ParticleTypes.SPLASH, p.getX(), p.getY() + 0.5, p.getZ(), 20, 0.4, 0.4, 0.4, 0.1);
        }
        return any;
    }

    private void clearHexes(List<Player> players) {
        for (Player p : players) p.getPersistentData().remove(HEX_TAG);
    }

    // ================================================================ the fight

    @Override
    protected void onEngage(ServerLevel level, boolean first) {
        if (!first) return;
        playSound(ModSounds.WITCH_QUEEN_HUM.get(), 3.0f, 0.9f);
        showTitle(ChatFormatting.DARK_GREEN);
        clearHexes(playersInArena());
        for (BlockPos at : trollSpots()) {
            BogTrollEntity troll = ModEntities.BOG_TROLL.get().create(level);
            if (troll == null) continue;
            troll.moveTo(at.getX() + 0.5, at.getY(), at.getZ() + 0.5, random.nextFloat() * 360, 0);
            troll.finalizeSpawn(level, level.getCurrentDifficultyAt(at), MobSpawnType.MOB_SUMMONED, null, null);
            troll.setPersistenceRequired();
            troll.setTarget(getTarget());
            level.addFreshEntity(troll);
            guards.add(troll.getUUID());
        }
        idleGap = 30;
    }

    @Override
    protected void onReset(ServerLevel level) {
        fadeCoven(level);
        moundIndex = -1;
        lockedSpot = null;
        sinkTimer = SINK_EVERY;
        throwCooldown = 20;
        waveCooldown = 80;
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (throwCooldown > 0) throwCooldown--;
        if (waveCooldown > 0) waveCooldown--;
        if (sweepCooldown > 0) sweepCooldown--;
        if (grabCooldown > 0) grabCooldown--;
        if (covenCooldown > 0) covenCooldown--;
        if (isEngaged() && sinkTimer > 0) sinkTimer--;
        setDeltaMovement(0, getDeltaMovement().y, 0);
    }

    @Override
    protected void tickFight(ServerLevel level, List<Player> players) {
        coven.removeIf(id -> !(level.getEntity(id) instanceof LivingEntity e) || !e.isAlive());
        if (tickCount % 10 == 0) {
            for (BlockPos s : springs()) {
                level.sendParticles(ParticleTypes.SPLASH, s.getX() + 0.5, s.getY() + 1.1, s.getZ() + 0.5, 6, 0.8, 0.1, 0.8, 0.02);
                level.sendParticles(ParticleTypes.HAPPY_VILLAGER, s.getX() + 0.5, s.getY() + 1.4, s.getZ() + 0.5, 1, 0.6, 0.2, 0.6, 0);
            }
            for (Player p : players) if (inSpring(p)) cleanse(p);
        }
    }

    /** Whom she aims at: anyone washing in a spring first (she keeps them from the springs), else her target. */
    @Nullable
    private Player springSitter() {
        for (Player p : playersInArena()) if (inSpring(p)) return p;
        return null;
    }

    @Override
    protected void chooseNext(ServerLevel level, LivingEntity target, double dist) {
        Player sitter = springSitter();
        if (sitter != null && random.nextInt(2) == 0) {
            setTarget(sitter);
            target = sitter;
            dist = distanceTo(sitter);
        }
        faceTarget(target);
        boolean bog = getPhase() == 2;
        if (sinkTimer <= 0 || (dist < 3 && sweepCooldown > 0)) {
            startAction(WitchQueenAction.SINK);
        } else if (dist < SWEEP_RADIUS && sweepCooldown <= 0) {
            startAction(WitchQueenAction.STAFF_SWEEP);
        } else if (bog && covenCooldown <= 0 && coven.size() < cfg().witchQueenMaxCoven.get()) {
            startAction(WitchQueenAction.CALL_THE_COVEN);
        } else if (bog && grabCooldown <= 0) {
            startAction(WitchQueenAction.MUD_GRAB);
        } else if (!bog && waveCooldown <= 0 && dist < 12) {
            startAction(WitchQueenAction.HEX_WAVE);
        } else if (throwCooldown <= 0) {
            startAction(WitchQueenAction.HEX_THROW);
        }
    }

    @Override
    protected void tickAction(ServerLevel level, ArenaBoss.Action action, int t) {
        WitchQueenAction a = (WitchQueenAction) action;
        LivingEntity target = getTarget();
        int gap = getPhase() == 2 ? 8 : 12;
        switch (a) {
            case HEX_THROW -> {
                if (t == 4) lockedSpot = target != null ? target.position() : position();
                if (lockedSpot != null && t >= 4 && t < a.hitTicks[0] && t % 2 == 0) markCircle(level, HEX, lockedSpot, HEX_RADIUS);
                if (t == a.hitTicks[0] && lockedSpot != null) {
                    level.sendParticles(ParticleTypes.WITCH, lockedSpot.x, lockedSpot.y + 0.3, lockedSpot.z, 30, HEX_RADIUS / 2, 0.3, HEX_RADIUS / 2, 0.05);
                    playSound(ModSounds.WITCH_QUEEN_SHATTER.get(), 1.5f, 1.0f);
                    hitCircle(lockedSpot, HEX_RADIUS, cfg().witchQueenHexThrowDamage.get(), 0.2, false);
                    lockedSpot = null;
                }
                if (t >= a.length) {
                    throwCooldown = getPhase() == 2 ? 50 : 40;
                    endAction(gap);
                }
            }
            case HEX_WAVE -> {
                if (t >= 8 && t < a.hitTicks[0] && t % 3 == 0) markCircle(level, HEX, position(), 3.0);
                if (t == a.hitTicks[0]) waveHit.clear();
                if (t >= a.hitTicks[0]) hexWaveTick(level, t - a.hitTicks[0]);
                if (t >= a.length) {
                    waveCooldown = 140;
                    endAction(gap);
                }
            }
            case STAFF_SWEEP -> {
                if (t >= 6 && t < a.hitTicks[0] && t % 3 == 0) markCircle(level, HEX, position(), SWEEP_RADIUS);
                if (t == a.hitTicks[0]) staffSweep();
                if (t >= a.length) {
                    sweepCooldown = 60;
                    endAction(gap);
                }
            }
            case SINK -> {
                if (t % 4 == 0) level.sendParticles(MUD, getX(), getY() + 0.3, getZ(), 12, 1.4, 0.2, 1.4, 0);
                if (t >= a.length) {
                    moveToMound(nextMound());
                    sinkTimer = SINK_EVERY;
                    startAction(WitchQueenAction.RISE);
                }
            }
            case RISE -> {
                if (t % 4 == 0) level.sendParticles(MUD, getX(), getY() + 0.3, getZ(), 12, 1.4, 0.2, 1.4, 0);
                if (t >= a.length) endAction(gap);
            }
            case BOG_WAKES -> {
                if (t == 1) say("boss.crownfall.witch_queen.bog_wakes");
                if (t == 40) level.sendParticles(MUD, getX(), getY() + 1, getZ(), 60, 2.0, 0.6, 2.0, 0);
                if (t >= a.length) {
                    setPhase(2);
                    covenCooldown = 0;
                    grabCooldown = 20;
                    endAction(6);
                }
            }
            case MUD_GRAB -> {
                if (t == 8) lockedSpot = target != null ? target.position() : position();
                if (lockedSpot != null && t >= 8 && t < a.hitTicks[0] && t % 2 == 0) markCircle(level, MUD, lockedSpot, GRAB_RADIUS);
                if (t == a.hitTicks[0] && lockedSpot != null) mudGrab(level, lockedSpot);
                if (t >= a.length) {
                    grabCooldown = 70;
                    endAction(gap);
                }
            }
            case CALL_THE_COVEN -> {
                if (t == a.hitTicks[0]) callTheCoven(level);
                if (t >= a.length) {
                    covenCooldown = 400;
                    endAction(gap);
                }
            }
            default -> endAction(0);
        }
    }

    // ---- attacks ----

    /** The staff sweep: a circle round her. Blockable. Public for GameTests. */
    public int staffSweep() {
        if (level() instanceof ServerLevel sl) sl.sendParticles(ParticleTypes.SWEEP_ATTACK, getX(), getY() + 1, getZ(), 8, SWEEP_RADIUS / 2, 0.2, SWEEP_RADIUS / 2, 0);
        return hitCircle(position(), SWEEP_RADIUS, cfg().witchQueenStaffSweepDamage.get(), 1.2, true);
    }

    /** The ring of hex spreads 0.8 blocks a tick; anyone on the ground where it passes is hexed (jump it). */
    private void hexWaveTick(ServerLevel level, int since) {
        double r = 1.5 + since * 0.8;
        if (r > arenaRadius()) return;
        int points = (int) Math.max(12, r * 5);
        for (int i = 0; i < points; i++) {
            double ang = i * Math.PI * 2 / points;
            level.sendParticles(ParticleTypes.WITCH, getX() + Math.cos(ang) * r, getY() + 0.2, getZ() + Math.sin(ang) * r, 1, 0.05, 0.05, 0.05, 0);
        }
        for (Player p : playersInArena()) {
            if (waveHit.contains(p.getUUID()) || !p.onGround()) continue;
            double d = Math.sqrt(Math.pow(p.getX() - getX(), 2) + Math.pow(p.getZ() - getZ(), 2));
            if (Math.abs(d - r) > 0.9 || Math.abs(p.getY() - getY()) > 3) continue;
            waveHit.add(p.getUUID());
            if (p.hurt(damageSources().indirectMagic(this, this), cfg().witchQueenHexWaveDamage.get().floatValue())) hex(p);
        }
    }

    /** The mud hand closes on the marked spot: damage, a hex, and the player is held fast for 1.5 s. Public for GameTests. */
    public int mudGrab(ServerLevel level, Vec3 at) {
        level.sendParticles(MUD, at.x, at.y + 0.5, at.z, 50, GRAB_RADIUS / 2, 0.6, GRAB_RADIUS / 2, 0);
        int hits = hitCircle(at, GRAB_RADIUS, cfg().witchQueenMudGrabDamage.get(), 0, false);
        for (Player p : level.getEntitiesOfClass(Player.class, new net.minecraft.world.phys.AABB(at, at).inflate(GRAB_RADIUS, 2, GRAB_RADIUS))) {
            if (!p.isCreative() && !p.isSpectator()) p.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 30, 6), this);
        }
        lockedSpot = null;
        return hits;
    }

    /** Her coven rises at the hag-spirit points, up to the cap. Public for GameTests. */
    public int callTheCoven(ServerLevel level) {
        int room = cfg().witchQueenMaxCoven.get() - coven.size();
        int count = Math.min(room, 1 + partySize);
        List<BlockPos> spots = hagSpots();
        int raised = 0;
        for (int i = 0; i < count && !spots.isEmpty(); i++) {
            BlockPos at = spots.get((tickCount / 20 + i) % spots.size());
            MireHagEntity hag = ModEntities.MIRE_HAG.get().create(level);
            if (hag == null) continue;
            hag.moveTo(at.getX() + 0.5, at.getY(), at.getZ() + 0.5, random.nextFloat() * 360, 0);
            hag.finalizeSpawn(level, level.getCurrentDifficultyAt(at), MobSpawnType.MOB_SUMMONED, null, null);
            hag.setPersistenceRequired();
            hag.setTarget(getTarget());
            level.addFreshEntity(hag);
            level.sendParticles(ParticleTypes.WITCH, at.getX() + 0.5, at.getY() + 1, at.getZ() + 0.5, 20, 0.4, 0.8, 0.4, 0.05);
            coven.add(hag.getUUID());
            raised++;
        }
        return raised;
    }

    private BlockPos nextMound() {
        List<BlockPos> all = mounds();
        if (all.size() <= 1) return all.isEmpty() ? blockPosition() : all.get(0);
        int next = random.nextInt(all.size() - 1);
        if (next >= moundIndex && moundIndex >= 0) next++;
        moundIndex = Math.min(next, all.size() - 1);
        return all.get(moundIndex);
    }

    /** Stands her on top of the mound marker (or the first open block above it). */
    private void moveToMound(BlockPos at) {
        BlockPos.MutableBlockPos p = at.mutable();
        for (int i = 0; i < 4 && !level().getBlockState(p).getCollisionShape(level(), p).isEmpty(); i++) p.move(0, 1, 0);
        teleportTo(p.getX() + 0.5, p.getY(), p.getZ() + 0.5);
        setDeltaMovement(Vec3.ZERO);
        if (level() instanceof ServerLevel sl) sl.sendParticles(MUD, getX(), getY() + 0.3, getZ(), 30, 1.4, 0.2, 1.4, 0);
    }

    private void fadeCoven(ServerLevel level) {
        coven.addAll(guards);
        guards.clear();
        for (UUID id : coven) {
            Entity e = level.getEntity(id);
            if (e instanceof Mob m && m.isAlive()) {
                level.sendParticles(ParticleTypes.WITCH, m.getX(), m.getY() + 1, m.getZ(), 15, 0.3, 0.6, 0.3, 0.05);
                m.discard();
            }
        }
        coven.clear();
    }

    // ================================================================ death scene and loot

    @Override
    public void die(DamageSource source) {
        super.die(source);
        if (level() instanceof ServerLevel sl) {
            fadeCoven(sl);
            clearHexes(playersInArena());
        }
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        setDeltaMovement(0, getDeltaMovement().y, 0);
        if (level().isClientSide) return;
        ServerLevel level = (ServerLevel) level();
        if (deathTime == LAST_WORDS_TICK) {
            say("boss.crownfall.witch_queen.last_words");
            tell("boss.crownfall.witch_queen.last_words", ChatFormatting.GRAY, ChatFormatting.ITALIC);
        }
        if (deathTime >= DEATH_TICKS && !isRemoved()) {
            level.sendParticles(ParticleTypes.SPLASH, getX(), getY() + 1, getZ(), 60, 1.2, 0.6, 1.2, 0.1);
            level.sendParticles(ParticleTypes.HAPPY_VILLAGER, getX(), getY() + 1, getZ(), 20, 1.0, 0.6, 1.0, 0);
            BlockPos at = blockPosition();
            if (level.getBlockState(at).isAir()) level.setBlock(at, Blocks.WATER.defaultBlockState(), 3); // the clean spring she leaves
            givePersonalLoot();
            bossEvent.removeAllPlayers();
            remove(RemovalReason.KILLED);
        }
    }

    @Override protected SoundEvent getAmbientSound() { return null; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return ModSounds.WITCH_QUEEN_SIGH.get(); }
    @Override protected SoundEvent getDeathSound() { return null; } // the death animation speaks

    // ================================================================ GeckoLib

    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.witch_queen.idle");
    private static final RawAnimation DEATH = RawAnimation.begin().thenPlayAndHold("animation.witch_queen.death");

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends ArenaBoss> state) {
        return IDLE;
    }

    @Override
    protected RawAnimation deathAnimation() { return DEATH; }
}
