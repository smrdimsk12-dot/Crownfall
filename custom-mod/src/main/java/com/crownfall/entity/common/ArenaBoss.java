package com.crownfall.entity.common;

import com.crownfall.entity.CrownfallAnimations;
import com.crownfall.entity.lord.BanditLordEntity;
import com.crownfall.scaling.MobLevels;
import com.crownfall.scaling.ScalingFormula;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtUtils;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ClientboundSetSubtitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitleTextPacket;
import net.minecraft.network.protocol.game.ClientboundSetTitlesAnimationPacket;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerBossEvent;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;
import net.minecraftforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * The shared arena rules of the endgame bosses (the Void Sovereign and the Hollow Emperor), the same rules the
 * Pentarchs follow (spec §6.4): a boss bar and intro title, actions timed to their animations, a leash to the
 * arena, no damage from outside it or from the environment, pillars broken under players who tower up, health
 * scaled by the players in the arena, a full reset after a wipe, and loot rolled for every player who fought.
 *
 * <p>Subclasses list their actions (an enum implementing {@link Action}), choose the next one and run it.
 */
public abstract class ArenaBoss extends Monster implements GeoEntity, com.crownfall.entity.common.FuryBoss {
    /** One thing the boss can be doing, timed to its animation (20 ticks = 1 s). */
    public interface Action {
        int ordinal();
        /** Ticks until the action ends. */
        int length();
        /** The animation after "animation.&lt;model&gt;.", or null. */
        @Nullable String anim();
        int[] hitTicks();
        /** True while the boss can't be hurt (story beats, phase changes). */
        boolean invulnerable();
    }

    private static final EntityDataAccessor<Integer> DATA_PHASE = SynchedEntityData.defineId(ArenaBoss.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_ACTION = SynchedEntityData.defineId(ArenaBoss.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_ENGAGED = SynchedEntityData.defineId(ArenaBoss.class, EntityDataSerializers.BOOLEAN);

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    protected final ServerBossEvent bossEvent;
    protected final String model;

    @Nullable protected BlockPos home;
    /** The arena's centre, from the arena:center marker or the /crownfall arena command; else home. */
    @Nullable protected BlockPos arenaCenter;
    protected boolean initialized;
    private boolean centerResolved;
    protected boolean introDone;
    protected int actionTick;
    protected int idleGap;
    protected int noPlayerTicks;
    protected int partySize = 1;
    private int pillarTicks;
    private int wipeTicksOverride = -1;
    protected final Set<UUID> participants = new HashSet<>();
    @Nullable protected DamageSource deathSource;

    protected ArenaBoss(EntityType<? extends Monster> type, Level level, String model, BossEvent.BossBarColor color) {
        super(type, level);
        this.model = model;
        this.bossEvent = new ServerBossEvent(Component.translatable("entity.crownfall." + model), color, BossEvent.BossBarOverlay.NOTCHED_10);
        setPersistenceRequired();
    }

    // ================================================================ what subclasses provide

    protected abstract Action[] actions();
    protected abstract double baseHealth();
    protected abstract double partyPerPlayer();
    protected abstract int arenaRadius();
    protected abstract int wipeSeconds();
    protected abstract int bossLevel();
    protected abstract ResourceLocation personalLoot();
    /** Picks the next action (or moves) while nothing is running. */
    protected abstract void chooseNext(ServerLevel level, LivingEntity target, double dist);
    /** Runs one tick of the current action; call {@link #endAction(int)} when it is done. */
    protected abstract void tickAction(ServerLevel level, Action action, int t);
    /** The looping animation while alive. */
    protected abstract RawAnimation baseAnimation(AnimationState<? extends ArenaBoss> state);
    protected abstract RawAnimation deathAnimation();
    /** Extra one-shot animations (not actions) the boss triggers. */
    protected List<String> extraAnimations() { return List.of(); }
    /** The model whose animation file the actions play ("animation.&lt;this&gt;.&lt;anim&gt;"): a stand-in until the boss's own art lands. */
    protected String animModel() { return model; }
    /** True for an action animation that loops until the action ends (a held guard). */
    protected boolean loops(String anim) { return false; }
    /** The lowest health fraction allowed in the current phase (the phase change waits for it). */
    protected float phaseFloor() { return 0; }
    /** Called after damage lands (phase checks). */
    protected void afterHurt() {}
    /** The fight starts; {@code first} when the intro hasn't played since the last reset. */
    protected void onEngage(ServerLevel level, boolean first) {}
    /** A wipe: put the arena back. */
    protected void onReset(ServerLevel level) {}
    /** Every tick while engaged (hazards, adds). */
    protected void tickFight(ServerLevel level, List<Player> players) {}
    /** Damage after the boss's own rules (weak points, open windows); 0 or less blocks it. */
    protected float modifyDamage(DamageSource source, float amount) { return amount; }
    /** Whether a player in the arena wakes the boss. */
    protected boolean wakesFor(Player p) { return true; }
    /** Whether a non-player attacker may hurt the boss (a kingdom's guards against the Siege Warlord). */
    protected boolean acceptsDamageFrom(Entity attacker) { return false; }
    /** Whether the boss knocks out pillars under players who tower up (off where the arena is someone's home). */
    protected boolean breaksPillars() { return true; }

    // ================================================================ data

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_PHASE, 1);
        entityData.define(DATA_ACTION, 0);
        entityData.define(DATA_ENGAGED, false);
    }

    @Override
    protected void registerGoals() {
        // Movement, targeting and attacks are driven by customServerAiStep so they follow the arena rules.
    }

    public int getPhase() { return entityData.get(DATA_PHASE); }
    protected void setPhase(int phase) { entityData.set(DATA_PHASE, phase); }
    public boolean isEngaged() { return entityData.get(DATA_ENGAGED); }
    public int getPartySize() { return partySize; }
    public int actionTick() { return actionTick; }
    @Nullable public BlockPos getHome() { return home; }
    public void setHome(BlockPos pos) { home = pos.immutable(); }
    public void setArenaCenter(BlockPos pos) { arenaCenter = pos.immutable(); }
    public void setWipeTicksOverride(int ticks) { wipeTicksOverride = ticks; }
    public Set<UUID> participants() { return participants; }

    public Action getAction() {
        Action[] all = actions();
        int i = entityData.get(DATA_ACTION);
        return i >= 0 && i < all.length ? all[i] : all[0];
    }

    public boolean isIdle() { return getAction().ordinal() == 0; }

    protected BlockPos centre() {
        if (arenaCenter != null) return arenaCenter;
        return home != null ? home : blockPosition();
    }

    private int wipeTicks() { return wipeTicksOverride > 0 ? wipeTicksOverride : wipeSeconds() * 20; }

    /** Starts the fight without the intro (GameTests, or a server admin). */
    public void forceEngage() {
        ensureInitialized();
        introDone = true;
        entityData.set(DATA_ENGAGED, true);
    }

    /** GameTest hook: start an action now. */
    public void testStartAction(Action action) {
        ensureInitialized();
        startAction(action);
    }

    // ================================================================ spawning and saving

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        SpawnGroupData result = super.finalizeSpawn(level, difficulty, reason, data, tag);
        ensureInitialized();
        return result;
    }

    protected void ensureInitialized() {
        if (home == null) home = blockPosition();
        resolveCenter();
        if (initialized) return;
        initialized = true;
        setPartySize(1);
        setHealth(getMaxHealth());
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (home != null) tag.put("Home", NbtUtils.writeBlockPos(home));
        if (arenaCenter != null) tag.put("ArenaCenter", NbtUtils.writeBlockPos(arenaCenter));
        tag.putBoolean("Initialized", initialized);
        tag.putInt("Phase", getPhase());
        tag.putBoolean("IntroDone", introDone);
        tag.putInt("PartySize", partySize);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Home")) home = NbtUtils.readBlockPos(tag.getCompound("Home"));
        if (tag.contains("ArenaCenter")) arenaCenter = NbtUtils.readBlockPos(tag.getCompound("ArenaCenter"));
        initialized = tag.getBoolean("Initialized");
        setPhase(Math.max(1, tag.getInt("Phase")));
        introDone = tag.getBoolean("IntroDone");
        partySize = Math.max(1, tag.getInt("PartySize"));
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return BuiltInLootTables.EMPTY; // loot is rolled per player at the end of the death scene
    }

    // ================================================================ anti-cheese

    @Override public boolean removeWhenFarAway(double distance) { return false; }
    @Override public boolean canBeLeashed(Player player) { return false; }
    @Override public boolean startRiding(Entity vehicle, boolean force) { return false; }
    @Override public boolean isPushable() { return false; }
    @Override public boolean canChangeDimensions() { return false; }
    @Override public boolean causeFallDamage(float distance, float multiplier, DamageSource source) { return false; }
    @Override protected boolean canRide(Entity vehicle) { return false; }
    @Override public boolean isPushedByFluid() { return false; }
    @Override public boolean fireImmune() { return true; }
    @Override public void thunderHit(ServerLevel level, LightningBolt bolt) {}

    public boolean inArena(Entity e) {
        BlockPos c = centre();
        double r = arenaRadius();
        double dx = e.getX() - (c.getX() + 0.5);
        double dz = e.getZ() - (c.getZ() + 0.5);
        return dx * dx + dz * dz <= r * r && Math.abs(e.getY() - c.getY()) <= 20;
    }

    public List<Player> playersInArena() {
        BlockPos c = centre();
        double r = arenaRadius();
        return level().getEntitiesOfClass(Player.class, new AABB(c).inflate(r, 20, r),
                p -> p.isAlive() && !p.isSpectator() && !p.isCreative() && inArena(p));
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (level().isClientSide) return super.hurt(source, amount);
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return super.hurt(source, amount);
        if (getAction().invulnerable() || isDeadOrDying()) return false;
        if (source.is(DamageTypeTags.IS_FALL) || source.is(DamageTypeTags.IS_DROWNING) || source.is(DamageTypes.IN_WALL)
                || source.is(DamageTypes.CRAMMING) || source.is(DamageTypes.CACTUS) || source.is(DamageTypeTags.IS_FIRE)
                || source.is(DamageTypes.LIGHTNING_BOLT) || source.is(DamageTypes.FELL_OUT_OF_WORLD)) {
            return false;
        }
        Entity attacker = source.getEntity();
        if (attacker instanceof Player p) {
            if (!inArena(p)) return false;                                   // no damage from outside the arena
            if (source.isIndirect() && p.distanceTo(this) > 24) return false; // no sniping from the far edge
            participants.add(p.getUUID());
            if (!isEngaged() && level() instanceof ServerLevel sl) engage(sl);
        } else if (attacker != null && !(attacker instanceof Player) && !acceptsDamageFrom(attacker)) {
            return false; // its own Host, a stray skeleton's arrow: only players hurt it
        }
        if (!isEngaged() || getAction().invulnerable()) return false;
        amount = modifyDamage(source, amount);
        if (amount <= 0) return false;
        boolean hurt = super.hurt(source, amount);
        if (hurt) afterHurt();
        return hurt;
    }

    /** A phase change is never skipped: health stops at the phase floor until the change has played. */
    @Override
    protected void actuallyHurt(DamageSource source, float amount) {
        super.actuallyHurt(source, amount);
        float floor = phaseFloor() * getMaxHealth();
        if (floor > 0 && getHealth() < floor) setHealth(floor);
    }

    // ================================================================ the fight loop

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        ensureInitialized();
        if (!MobLevels.has(this)) MobLevels.setFixed(this, bossLevel());
        ServerLevel level = (ServerLevel) level();

        BlockPos c = centre();
        if (distanceToSqr(Vec3.atBottomCenterOf(c)) > Math.pow(arenaRadius() + 6, 2) || isInWall() || getY() < c.getY() - 8) teleportHome();

        List<Player> players = playersInArena();
        updateBossBar(players);
        if (idleGap > 0) idleGap--;

        if (!isEngaged()) {
            for (Player p : players) {
                if (wakesFor(p)) {
                    engage(level);
                    break;
                }
            }
        }

        if (isEngaged()) {
            if (players.isEmpty()) {
                if (++noPlayerTicks >= wipeTicks()) resetFight(level);
            } else {
                noPlayerTicks = 0;
                if (players.size() > partySize) setPartySize(players.size());
            }
            LivingEntity target = getTarget();
            if (target == null || !target.isAlive() || !inArena(target) || (target instanceof Player p && (p.isCreative() || p.isSpectator()))) {
                setTarget(nearest(players));
            }
            if (isEngaged()) {
                tickFight(level, players);
                tickPillarBreaking();
            }
        }

        if (!isIdle()) {
            tickAction(level, getAction(), ++actionTick);
        } else if (isEngaged() && getTarget() != null && idleGap <= 0) {
            LivingEntity target = getTarget();
            chooseNext(level, target, distanceTo(target) - getBbWidth() / 2 - target.getBbWidth() / 2);
        }
    }

    protected void engage(ServerLevel level) {
        entityData.set(DATA_ENGAGED, true);
        noPlayerTicks = 0;
        setPartySize(Math.max(1, playersInArena().size()));
        boolean first = !introDone;
        if (first) BossHealth.freshStart(this);
        introDone = true;
        onEngage(level, first);
    }

    protected void setPartySize(int players) {
        partySize = players;
        double ratio = getMaxHealth() > 0 ? getHealth() / getMaxHealth() : 1;
        double max = baseHealth() * ScalingFormula.partyMultiplier(partyPerPlayer(), players);
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(max);
        if (initialized && isAlive()) setHealth((float) (max * ratio));
    }

    /** A wipe: everything back to the start. Public for GameTests. */
    public void resetFight(ServerLevel level) {
        participants.clear();
        entityData.set(DATA_ENGAGED, false);
        introDone = false;
        noPlayerTicks = 0;
        setPhase(1);
        stopTriggeredAnimation("action", null);
        setAction(actions()[0]);
        setTarget(null);
        onReset(level);
        setPartySize(1);
        setHealth(getMaxHealth());
        bossEvent.removeAllPlayers();
        teleportHome();
    }

    protected void teleportHome() {
        BlockPos to = home != null ? home : centre();
        getNavigation().stop();
        teleportTo(to.getX() + 0.5, to.getY(), to.getZ() + 0.5);
        setDeltaMovement(Vec3.ZERO);
    }

    private void updateBossBar(List<Player> players) {
        bossEvent.setProgress(getHealth() / getMaxHealth());
        if (!isEngaged()) {
            if (!bossEvent.getPlayers().isEmpty()) bossEvent.removeAllPlayers();
            return;
        }
        for (Player p : players) if (p instanceof ServerPlayer sp) bossEvent.addPlayer(sp);
        for (ServerPlayer sp : List.copyOf(bossEvent.getPlayers())) {
            if (!sp.isAlive() || sp.level() != level() || sp.distanceToSqr(this) > Math.pow(arenaRadius() + 16, 2)) bossEvent.removePlayer(sp);
        }
    }

    @Override
    public void stopSeenByPlayer(ServerPlayer player) {
        super.stopSeenByPlayer(player);
        bossEvent.removePlayer(player);
    }

    @Nullable
    protected Player nearest(List<Player> players) {
        Player best = null;
        double bestD = Double.MAX_VALUE;
        for (Player p : players) {
            double d = distanceToSqr(p);
            if (d < bestD) {
                bestD = d;
                best = p;
            }
        }
        return best;
    }

    // ================================================================ actions

    protected void setAction(Action action) {
        entityData.set(DATA_ACTION, action.ordinal());
        actionTick = 0;
    }

    protected void startAction(Action action) {
        if (!isIdle()) stopTriggeredAnimation("action", null);
        setAction(action);
        getNavigation().stop();
        if (action.anim() != null) triggerAnim("action", action.anim());
    }

    protected void endAction(int gap) {
        Action a = getAction();
        if (a.anim() != null && loops(a.anim())) stopTriggeredAnimation("action", a.anim());
        setAction(actions()[0]);
        idleGap = gap;
    }

    /** Anti-cheese: a player who pillars up out of reach gets their pillar knocked out from under them. */
    private void tickPillarBreaking() {
        LivingEntity target = getTarget();
        if (target == null || !isIdle() || !breaksPillars()) {
            pillarTicks = 0;
            return;
        }
        int floor = centre().getY();
        boolean outOfReach = target.getY() > floor + 6.0 && target.onGround();
        pillarTicks = outOfReach ? pillarTicks + 1 : 0;
        if (pillarTicks < 60 || !ForgeEventFactory.getMobGriefingEvent(level(), this)) return;
        pillarTicks = 0;
        BlockPos.MutableBlockPos pos = target.blockPosition().below().mutable();
        int broken = 0;
        while (pos.getY() >= floor && broken < 12) {
            BlockState state = level().getBlockState(pos);
            if (state.is(BanditLordEntity.PILLAR_BREAKABLE)) {
                level().destroyBlock(pos, true, this);
                broken++;
            } else if (!state.isAir()) {
                break;
            }
            pos.move(0, -1, 0);
        }
    }

    // ================================================================ arena markers

    /**
     * Points of the arena: the builders' markers (ArenaMarkers), else the points the /crownfall arena command
     * handed over, else the fallback (positions relative to the spawn point).
     */
    protected List<BlockPos> arenaPoints(String marker, List<BlockPos> explicit, java.util.function.Supplier<List<BlockPos>> fallback) {
        if (level() instanceof ServerLevel sl && home != null) {
            List<BlockPos> found = com.crownfall.world.ArenaMarkers.get(sl, home, marker);
            if (!found.isEmpty()) return found;
        }
        return !explicit.isEmpty() ? explicit : fallback.get();
    }

    /** Reads arena:center once, if the builders placed one. */
    protected void resolveCenter() {
        if (centerResolved || arenaCenter != null || !(level() instanceof ServerLevel sl) || home == null) return;
        centerResolved = true;
        List<BlockPos> c = com.crownfall.world.ArenaMarkers.get(sl, home, "arena:center");
        if (!c.isEmpty()) arenaCenter = c.get(0);
    }

    protected static List<BlockPos> ring(BlockPos c, int count, double radius, int dy, double startDeg) {
        List<BlockPos> out = new ArrayList<>();
        for (int i = 0; i < count; i++) {
            double a = Math.toRadians(startDeg + 360.0 * i / count);
            out.add(c.offset((int) Math.round(Math.sin(a) * radius), dy, (int) Math.round(-Math.cos(a) * radius)));
        }
        return out;
    }

    protected static long[] pack(List<BlockPos> list) {
        return list.stream().mapToLong(BlockPos::asLong).toArray();
    }

    protected static List<BlockPos> unpack(long[] data) {
        List<BlockPos> out = new ArrayList<>();
        for (long l : data) out.add(BlockPos.of(l));
        return out;
    }

    // ================================================================ geometry and area hits

    protected Vec3 forward() {
        float yaw = yBodyRot * Mth.DEG_TO_RAD;
        return new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
    }

    protected static Vec3 rotate(Vec3 v, double degrees) {
        double r = Math.toRadians(degrees);
        double c = Math.cos(r), s = Math.sin(r);
        return new Vec3(v.x * c - v.z * s, 0, v.x * s + v.z * c);
    }

    protected void faceTarget(LivingEntity target) {
        faceTowards(target.position());
        getLookControl().setLookAt(target, 30, 30);
    }

    protected void faceTowards(Vec3 at) {
        float yaw = (float) (Mth.atan2(at.z - getZ(), at.x - getX()) * Mth.RAD_TO_DEG) - 90f;
        setYRot(yaw);
        yBodyRot = yaw;
        yHeadRot = yaw;
    }

    protected List<LivingEntity> victims(AABB box) {
        return level().getEntitiesOfClass(LivingEntity.class, box, e -> e != this && e.isAlive() && isFoe(e));
    }

    /** Players and anything not on the boss's side (the Hollow Host never hurts itself). */
    protected boolean isFoe(LivingEntity e) {
        if (e instanceof Player p) return !p.isCreative() && !p.isSpectator();
        return !(e instanceof com.crownfall.entity.hollowhost.HollowSoldierEntity) && !(e instanceof ArenaBoss);
    }

    private boolean deal(LivingEntity e, double damage, boolean blockable) {
        if (blockable && Parry.tryParry(e, this, Parry.WINDOW)) {
            onParried(e);
            return false;
        }
        boolean hurt = e.hurt(damageSources().mobAttack(this), (float) damage);
        if (hurt) onHitLanded(e);
        return hurt;
    }

    /** One of the area hits landed on {@code e} (riders such as hexes or roots go here). */
    protected void onHitLanded(LivingEntity e) {}

    /** A blockable hit was parried. */
    protected void onParried(LivingEntity by) {}

    /** A circle of damage. Public for GameTests. */
    public int hitCircle(Vec3 at, double radius, double damage, double knockback, boolean blockable) {
        int hits = 0;
        for (LivingEntity e : victims(new AABB(at, at).inflate(radius + 1, 2.5, radius + 1))) {
            Vec3 to = new Vec3(e.getX() - at.x, 0, e.getZ() - at.z);
            if (to.length() - e.getBbWidth() / 2 > radius) continue;
            if (deal(e, damage, blockable)) {
                hits++;
                Vec3 push = to.lengthSqr() > 1.0E-4 ? to.normalize() : forward();
                if (knockback > 0) e.knockback(knockback, -push.x, -push.z);
            }
        }
        return hits;
    }

    /** A strip straight in front. Public for GameTests. */
    public int hitBand(double length, double halfWidth, double damage, double knockback, boolean blockable) {
        Vec3 fwd = forward();
        Vec3 side = new Vec3(-fwd.z, 0, fwd.x);
        int hits = 0;
        for (LivingEntity e : victims(getBoundingBox().inflate(length + 1, 2.5, length + 1))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            double along = to.dot(fwd);
            if (along < 0 || along > length + getBbWidth() / 2 + e.getBbWidth() / 2
                    || Math.abs(to.dot(side)) > halfWidth + e.getBbWidth() / 2) continue;
            if (deal(e, damage, blockable)) {
                hits++;
                if (knockback > 0) e.knockback(knockback, -fwd.x, -fwd.z);
            }
        }
        return hits;
    }

    /** An arc in front. Public for GameTests. */
    public int hitArc(double radius, double halfAngleDeg, double damage, double knockback, boolean blockable) {
        Vec3 fwd = forward();
        double cos = Math.cos(Math.toRadians(halfAngleDeg));
        int hits = 0;
        for (LivingEntity e : victims(getBoundingBox().inflate(radius + 1, 2.5, radius + 1))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            if (to.length() - e.getBbWidth() / 2 - getBbWidth() / 2 > radius) continue;
            if (to.lengthSqr() > 0.01 && to.normalize().dot(fwd) < cos) continue;
            if (deal(e, damage, blockable)) {
                hits++;
                Vec3 push = to.lengthSqr() > 1.0E-4 ? to.normalize() : fwd;
                if (knockback > 0) e.knockback(knockback, -push.x, -push.z);
            }
        }
        return hits;
    }

    // ---- telegraphs: ground markers ----

    protected void markCircle(ServerLevel level, DustParticleOptions marker, Vec3 at, double radius) {
        level.sendParticles(marker, at.x, at.y + 0.15, at.z, 1, 0.05, 0, 0.05, 0);
        int points = (int) Math.max(8, radius * 6);
        for (int i = 0; i < points; i++) {
            double ang = i * Math.PI * 2 / points;
            level.sendParticles(marker, at.x + Math.cos(ang) * radius, at.y + 0.15, at.z + Math.sin(ang) * radius, 1, 0.02, 0, 0.02, 0);
        }
    }

    protected void markArc(ServerLevel level, DustParticleOptions marker, double radius, double halfAngleDeg) {
        Vec3 fwd = forward();
        double base = Math.atan2(fwd.z, fwd.x);
        double half = Math.toRadians(halfAngleDeg);
        double r = radius + getBbWidth() / 2;
        int points = (int) Math.max(6, r * half * 3);
        for (int i = 0; i <= points; i++) {
            double ang = base - half + 2 * half * i / points;
            level.sendParticles(marker, getX() + Math.cos(ang) * r, getY() + 0.15, getZ() + Math.sin(ang) * r, 1, 0.02, 0, 0.02, 0);
        }
    }

    protected void markBand(ServerLevel level, DustParticleOptions marker, double length, double halfWidth) {
        Vec3 fwd = forward();
        Vec3 side = new Vec3(-fwd.z, 0, fwd.x);
        for (double d = 1.0; d <= length + getBbWidth() / 2; d += 1.0) {
            for (double s : new double[]{-halfWidth, halfWidth}) {
                Vec3 at = position().add(fwd.scale(d)).add(side.scale(s));
                level.sendParticles(marker, at.x, getY() + 0.15, at.z, 1, 0.02, 0, 0.02, 0);
            }
        }
    }

    // ---- set pieces ----

    protected void showTitle(ChatFormatting color) {
        for (Player p : playersInArena()) {
            if (p instanceof ServerPlayer sp) {
                sp.connection.send(new ClientboundSetTitlesAnimationPacket(10, 60, 20));
                sp.connection.send(new ClientboundSetTitleTextPacket(Component.translatable("entity.crownfall." + model).withStyle(color)));
                sp.connection.send(new ClientboundSetSubtitleTextPacket(Component.translatable("boss.crownfall." + model + ".subtitle").withStyle(ChatFormatting.GRAY)));
                sp.displayClientMessage(Component.translatable("boss.crownfall." + model + ".hint").withStyle(ChatFormatting.GOLD), true);
            }
        }
    }

    /** A spoken line over everyone's hotbar. */
    protected void say(String key) {
        Component line = Component.translatable(key).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC);
        for (Player p : level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(48))) p.displayClientMessage(line, true);
    }

    /** A story line in chat, so it stays. */
    protected void tell(String key, ChatFormatting... style) {
        Component line = Component.translatable(key).withStyle(style);
        for (Player p : level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(64))) p.sendSystemMessage(line);
    }

    // ================================================================ death and loot

    @Override
    public void die(DamageSource source) {
        deathSource = source;
        stopTriggeredAnimation("action", null);
        setAction(actions()[0]);
        super.die(source);
        bossEvent.setProgress(0);
        if (source.getEntity() instanceof Player p) participants.add(p.getUUID());
    }

    /** Every player who fought gets their own roll of the loot table, straight into their inventory. */
    protected List<ServerPlayer> givePersonalLoot() {
        ServerLevel level = (ServerLevel) level();
        LootTable table = level.getServer().getLootData().getLootTable(personalLoot());
        DamageSource source = deathSource != null ? deathSource : damageSources().generic();
        List<ServerPlayer> given = new ArrayList<>();
        for (UUID id : participants) {
            Player player = level.getPlayerByUUID(id);
            if (!(player instanceof ServerPlayer sp) || sp.distanceToSqr(this) > 96 * 96) continue;
            LootParams params = new LootParams.Builder(level)
                    .withParameter(LootContextParams.THIS_ENTITY, this)
                    .withParameter(LootContextParams.ORIGIN, position())
                    .withParameter(LootContextParams.DAMAGE_SOURCE, source)
                    .withOptionalParameter(LootContextParams.KILLER_ENTITY, source.getEntity())
                    .withOptionalParameter(LootContextParams.DIRECT_KILLER_ENTITY, source.getDirectEntity())
                    .withParameter(LootContextParams.LAST_DAMAGE_PLAYER, sp)
                    .withLuck(sp.getLuck())
                    .create(LootContextParamSets.ENTITY);
            for (ItemStack stack : table.getRandomItems(params)) ItemHandlerHelper.giveItemToPlayer(sp, stack);
            given.add(sp);
        }
        return given;
    }

    @Override
    public void remove(RemovalReason reason) {
        super.remove(reason);
        bossEvent.removeAllPlayers();
    }

    // ================================================================ GeckoLib

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<ArenaBoss>(this, "base", 4, state ->
                state.setAndContinue(isDeadOrDying() ? deathAnimation() : baseAnimation(state)))
                .setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
        AnimationController<ArenaBoss> action = new AnimationController<>(this, "action", 3, state -> PlayState.STOP);
        Set<String> seen = new HashSet<>();
        for (Action a : actions()) {
            if (a.anim() != null && seen.add(a.anim())) action.triggerableAnim(a.anim(), loops(a.anim())
                    ? RawAnimation.begin().thenLoop("animation." + animModel() + "." + a.anim())
                    : RawAnimation.begin().thenPlay("animation." + animModel() + "." + a.anim()));
        }
        for (String extra : extraAnimations()) {
            if (seen.add(extra)) action.triggerableAnim(extra, RawAnimation.begin().thenPlay("animation." + animModel() + "." + extra));
        }
        action.setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound);
        controllers.add(action);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
