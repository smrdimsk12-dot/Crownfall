package com.crownfall.entity.paladin;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import com.crownfall.entity.CrownfallAnimations;
import com.crownfall.item.TrinketEffects;
import com.crownfall.item.Trinkets;
import com.crownfall.registry.ModItems;
import com.crownfall.registry.ModSounds;
import com.crownfall.scaling.MobLevels;
import com.crownfall.scaling.ScalingFormula;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.BlockParticleOption;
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
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.util.Mth;
import net.minecraft.world.BossEvent;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.damagesource.DamageTypes;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobSpawnType;
import net.minecraft.world.entity.SpawnGroupData;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.Projectile;
import net.minecraft.world.item.AxeItem;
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
import net.minecraftforge.common.ToolActions;
import net.minecraftforge.items.ItemHandlerHelper;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import software.bernie.geckolib.animatable.GeoEntity;
import software.bernie.geckolib.core.animatable.instance.AnimatableInstanceCache;
import software.bernie.geckolib.core.animation.AnimatableManager;
import software.bernie.geckolib.core.animation.AnimationController;
import software.bernie.geckolib.core.animation.RawAnimation;
import software.bernie.geckolib.core.object.PlayState;
import software.bernie.geckolib.util.GeckoLibUtil;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/**
 * The Fallen Paladin, T2 story boss (docs/art/specs/fallen-paladin.md). His fight teaches blocking
 * and parrying: his sword attacks are fast and hard to dodge, but a shield blocks every one. Each
 * sword hit has a glint 0.15 s before it lands; a shield raised just in time (the parry window)
 * takes no damage and staggers him, as does blocking the last cut of his combo. A staggered
 * Paladin takes extra damage.
 *
 * <p>He raises his own shield when attacked from the front (an axe breaks his guard; hits from
 * behind get through) and answers a hit on it with a shield bash. The holy beams (both phases)
 * and the judgment leap (phase 2) cannot be blocked: dodge the red markers.
 *
 * <p>Arena rules match the Bandit Lord: leash to his home point, no damage from outside the
 * arena, party health scaling, wipe reset, invulnerable story beats, loot rolled per player.
 */
public class FallenPaladinEntity extends Monster implements GeoEntity, com.crownfall.entity.common.FuryBoss {
    private static final EntityDataAccessor<Integer> DATA_PHASE = SynchedEntityData.defineId(FallenPaladinEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_ACTION = SynchedEntityData.defineId(FallenPaladinEntity.class, EntityDataSerializers.INT);

    public static final int DEATH_TICKS = 140;       // death animation: 7.0 s
    public static final int CURSE_LIFTS_TICK = 32;   // 1.6 s: the curse bursts off him
    public static final int CLEANSE_TICK = 36;       // 1.8 s: the renderer swaps to the cleansed texture
    public static final int LAST_WORDS_TICK = 76;    // 3.8 s: visor open, he looks up at the player
    public static final int KNIGHTING_TICK = 100;    // 5.0 s: the sword touches the player's shoulder
    public static final ResourceLocation PERSONAL_LOOT = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bosses/fallen_paladin");

    private static final double PHASE1_SPEED = 0.25;
    private static final double PHASE2_SPEED = 0.29;
    private static final int LEAP_LAUNCH_TICK = 18;

    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.fallen_paladin.idle");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("animation.fallen_paladin.walk");
    private static final RawAnimation GUARD = RawAnimation.begin().thenLoop("animation.fallen_paladin.guard");
    private static final RawAnimation IDLE_P2 = RawAnimation.begin().thenLoop("animation.fallen_paladin.idle_phase2");
    private static final RawAnimation DEATH = RawAnimation.begin().thenPlayAndHold("animation.fallen_paladin.death");

    /** What happened when one of his sword swings reached someone. */
    public enum SwordOutcome { HIT, BLOCKED, PARRIED, MISSED }

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bossEvent = new ServerBossEvent(
            Component.translatable("entity.crownfall.fallen_paladin"), BossEvent.BossBarColor.BLUE, BossEvent.BossBarOverlay.NOTCHED_10);

    // ---- server-side fight state ----
    @Nullable private BlockPos home;
    private boolean initialized;
    private boolean engaged;
    private boolean introDone;
    private int actionTick;
    private int actionLength;
    private int idleGap;
    private int noPlayerTicks;
    private int partySize = 1;
    private int guardCooldown;
    private int comboCooldown;
    private int beamCooldown;
    private int leapCooldown;
    private boolean bashQueued;
    private boolean staggerQueued;
    private final List<Vec3> beamTargets = new ArrayList<>();
    private Vec3 leapFrom = Vec3.ZERO;
    private Vec3 leapTo = Vec3.ZERO;
    private final Set<UUID> participants = new HashSet<>();
    @Nullable private DamageSource deathSource;
    private int wipeTicksOverride = -1;

    public FallenPaladinEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 400;
        setPersistenceRequired();
        setMaxUpStep(1.0f);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 900.0)
                .add(Attributes.ARMOR, 10.0)
                .add(Attributes.ARMOR_TOUGHNESS, 4.0)
                .add(Attributes.ATTACK_DAMAGE, 12.0)
                .add(Attributes.MOVEMENT_SPEED, PHASE1_SPEED)
                .add(Attributes.FOLLOW_RANGE, 40.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_PHASE, 1);
        entityData.define(DATA_ACTION, 0);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        // Movement, targeting and attacks are driven by customServerAiStep so they follow the arena rules.
    }

    // ================================================================ accessors (also used by GameTests)

    public int getPhase() { return entityData.get(DATA_PHASE); }
    public PaladinAction getAction() { return PaladinAction.byOrdinal(entityData.get(DATA_ACTION)); }
    public boolean isEngaged() { return engaged; }
    public int getPartySize() { return partySize; }
    @Nullable public BlockPos getHome() { return home; }
    public void setHome(BlockPos pos) { this.home = pos.immutable(); }
    public void setWipeTicksOverride(int ticks) { this.wipeTicksOverride = ticks; }
    /** True once the curse has lifted in the death scene (the renderer shows the cleansed texture). */
    public boolean isCleansed() { return isDeadOrDying() && deathTime >= CLEANSE_TICK; }

    /** Starts the fight without the intro (GameTests, or a server admin). */
    public void forceEngage() {
        ensureInitialized();
        engaged = true;
        introDone = true;
    }

    /** GameTest hook: start an action now. */
    public void testStartAction(PaladinAction action) {
        ensureInitialized();
        startAction(action);
    }

    private int arenaRadius() { return CrownfallConfig.COMMON.paladinArenaRadius.get(); }

    private int wipeTicks() {
        return wipeTicksOverride > 0 ? wipeTicksOverride : CrownfallConfig.COMMON.paladinWipeResetSeconds.get() * 20;
    }

    // ================================================================ spawning and saving

    @Override
    public SpawnGroupData finalizeSpawn(ServerLevelAccessor level, DifficultyInstance difficulty, MobSpawnType reason,
                                        @Nullable SpawnGroupData data, @Nullable CompoundTag tag) {
        SpawnGroupData result = super.finalizeSpawn(level, difficulty, reason, data, tag);
        ensureInitialized();
        return result;
    }

    private void ensureInitialized() {
        if (home == null) home = blockPosition();
        if (initialized) return;
        initialized = true;
        getAttribute(Attributes.ARMOR).setBaseValue(CrownfallConfig.COMMON.paladinArmor.get());
        setPartySize(1);
        setHealth(getMaxHealth());
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (home != null) tag.put("Home", NbtUtils.writeBlockPos(home));
        tag.putBoolean("Initialized", initialized);
        tag.putInt("Phase", getPhase());
        tag.putBoolean("IntroDone", introDone);
        tag.putInt("PartySize", partySize);
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Home")) home = NbtUtils.readBlockPos(tag.getCompound("Home"));
        initialized = tag.getBoolean("Initialized");
        entityData.set(DATA_PHASE, Math.max(1, tag.getInt("Phase")));
        introDone = tag.getBoolean("IntroDone");
        partySize = Math.max(1, tag.getInt("PartySize"));
        if (getPhase() == 2) getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(PHASE2_SPEED);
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

    private boolean inArena(Entity e) {
        if (home == null) return true;
        double r = arenaRadius();
        double dx = e.getX() - (home.getX() + 0.5);
        double dz = e.getZ() - (home.getZ() + 0.5);
        return dx * dx + dz * dz <= r * r && Math.abs(e.getY() - home.getY()) <= 14;
    }

    private List<Player> playersInArena() {
        if (home == null) return List.of();
        double r = arenaRadius();
        AABB box = new AABB(home).inflate(r, 14, r);
        return level().getEntitiesOfClass(Player.class, box, p -> p.isAlive() && !p.isSpectator() && !p.isCreative() && inArena(p));
    }

    /** True if the source comes from in front of him (inside his shield's cover). */
    private boolean fromFront(DamageSource source) {
        Vec3 from = source.getSourcePosition();
        if (from == null) return false;
        Vec3 to = new Vec3(from.x - getX(), 0, from.z - getZ());
        return to.lengthSqr() < 1.0E-4 || to.normalize().dot(forward()) > 0.2;
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (level().isClientSide) return super.hurt(source, amount);
        if (source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return super.hurt(source, amount);
        if (getAction().invulnerable()) return false;
        if (source.is(DamageTypeTags.IS_FALL) || source.is(DamageTypes.IN_WALL) || source.is(DamageTypes.DROWN)
                || source.is(DamageTypes.CRAMMING) || source.is(DamageTypes.CACTUS) || source.is(DamageTypes.SWEET_BERRY_BUSH)) {
            return false;
        }
        Entity attacker = source.getEntity();
        if (attacker instanceof Player p) {
            if (!inArena(p)) return false;                                         // no damage from outside the arena
            if (source.isIndirect() && p.distanceTo(this) > 24) return false;       // no sniping from the far wall
            participants.add(p.getUUID());
            if (!engaged) engage();
        }

        // His raised shield stops hits from the front. An axe breaks his guard; from behind, it doesn't cover him.
        if (getAction() == PaladinAction.GUARD && attacker instanceof LivingEntity living && fromFront(source)
                && !source.is(DamageTypeTags.BYPASSES_SHIELD)) {
            if (!source.isIndirect() && living.getMainHandItem().getItem() instanceof AxeItem) {
                playSound(SoundEvents.SHIELD_BREAK, 1.0f, 0.8f);
                startAction(PaladinAction.STAGGER);
            } else {
                playSound(SoundEvents.SHIELD_BLOCK, 1.0f, 0.8f + random.nextFloat() * 0.2f);
                if (!source.isIndirect()) bashQueued = true;
                if (source.getDirectEntity() instanceof Projectile proj) proj.discard();
            }
            return false;
        }

        // A hit from the front while he's free may make him raise his shield (after it lands).
        boolean mayGuard = getAction() == PaladinAction.NONE && guardCooldown <= 0 && attacker instanceof LivingEntity && fromFront(source);

        if (getAction() == PaladinAction.STAGGER) amount *= CrownfallConfig.COMMON.paladinStaggerDamageMultiplier.get().floatValue();
        boolean hurt = super.hurt(source, amount);
        if (hurt && getPhase() == 1 && getHealth() > 0 && getHealth() <= getMaxHealth() * 0.5f) {
            startAction(PaladinAction.PHASE_TRANSITION);
        } else if (hurt && mayGuard && getHealth() > 0 && random.nextFloat() < (getPhase() == 1 ? 0.45f : 0.3f)) {
            startAction(PaladinAction.GUARD);
            actionLength = 30 + random.nextInt(25);
            guardCooldown = 100;
        }
        return hurt;
    }

    // ================================================================ the fight

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        ensureInitialized();
        if (!MobLevels.has(this)) MobLevels.setFixed(this, CrownfallConfig.COMMON.paladinLevel.get());
        ServerLevel level = (ServerLevel) level();

        // Leash: never far from home, never stuck in a wall (not while he's in the air during the leap).
        boolean leaping = getAction() == PaladinAction.JUDGMENT_LEAP && actionTick >= LEAP_LAUNCH_TICK && actionTick < PaladinAction.JUDGMENT_LEAP.hitTicks[0];
        if (!leaping && home != null && (distanceToSqr(Vec3.atBottomCenterOf(home)) > Math.pow(arenaRadius() + 8, 2) || isInWall())) {
            teleportHome();
        }

        List<Player> players = playersInArena();
        updateBossBar(players);
        tickCooldowns();

        if (!engaged) {
            if (!players.isEmpty()) engage();
            else if (getAction() == PaladinAction.NONE && home != null && distanceToSqr(Vec3.atBottomCenterOf(home)) > 4) {
                getNavigation().moveTo(home.getX() + 0.5, home.getY(), home.getZ() + 0.5, 0.8);
            }
        }

        if (engaged) {
            if (players.isEmpty()) {
                if (++noPlayerTicks >= wipeTicks()) resetFight();
            } else {
                noPlayerTicks = 0;
                if (players.size() > partySize) setPartySize(players.size());
            }
            LivingEntity target = getTarget();
            if (target == null || !target.isAlive() || !inArena(target) || (target instanceof Player p && (p.isCreative() || p.isSpectator()))) {
                setTarget(nearest(players));
            }
        }

        if (staggerQueued) {
            staggerQueued = false;
            startAction(PaladinAction.STAGGER);
        }

        if (getAction() != PaladinAction.NONE) {
            tickAction(level);
        } else if (engaged && getTarget() != null) {
            chooseNext();
        }
    }

    private void engage() {
        engaged = true;
        noPlayerTicks = 0;
        setPartySize(Math.max(1, playersInArena().size()));
        if (!introDone) {
            com.crownfall.entity.common.BossHealth.freshStart(this);
            introDone = true;
            startAction(PaladinAction.INTRO);
        }
    }

    private void setPartySize(int players) {
        partySize = players;
        double ratio = getMaxHealth() > 0 ? getHealth() / getMaxHealth() : 1;
        double max = CrownfallConfig.COMMON.paladinBaseHealth.get()
                * ScalingFormula.partyMultiplier(CrownfallConfig.COMMON.paladinPartyPerPlayer.get(), players);
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(max);
        if (initialized && isAlive()) setHealth((float) (max * ratio));
    }

    private void resetFight() {
        participants.clear();
        engaged = false;
        introDone = false;
        noPlayerTicks = 0;
        bashQueued = false;
        staggerQueued = false;
        entityData.set(DATA_PHASE, 1);
        getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(PHASE1_SPEED);
        stopTriggeredAnimation("action", null);
        setAction(PaladinAction.NONE);
        noPhysics = false;
        setTarget(null);
        partySize = 1;
        setPartySize(1);
        setHealth(getMaxHealth());
        bossEvent.removeAllPlayers();
        if (home != null) teleportHome();
    }

    private void teleportHome() {
        if (home == null) return;
        getNavigation().stop();
        teleportTo(home.getX() + 0.5, home.getY(), home.getZ() + 0.5);
        setDeltaMovement(Vec3.ZERO);
    }

    private void updateBossBar(List<Player> players) {
        bossEvent.setProgress(getHealth() / getMaxHealth());
        if (!engaged) {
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

    private void tickCooldowns() {
        if (idleGap > 0) idleGap--;
        if (guardCooldown > 0) guardCooldown--;
        if (comboCooldown > 0) comboCooldown--;
        if (beamCooldown > 0) beamCooldown--;
        if (leapCooldown > 0) leapCooldown--;
    }

    @Nullable
    private Player nearest(List<Player> players) {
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

    private void chooseNext() {
        LivingEntity target = getTarget();
        if (target == null) return;
        faceTarget(target);
        if (idleGap > 0) return;
        double dist = distanceTo(target) - getBbWidth() / 2;
        boolean outOfReach = target.getY() > getY() + 3.0;
        boolean p2 = getPhase() == 2;

        if (beamCooldown <= 0 && (outOfReach || (dist > 7 && random.nextFloat() < (p2 ? 0.5f : 0.3f)))) {
            startAction(PaladinAction.CAST_BEAMS);
        } else if (p2 && leapCooldown <= 0 && dist > 5 && !outOfReach) {
            startAction(PaladinAction.JUDGMENT_LEAP);
        } else if (dist < 3.4) {
            float r = random.nextFloat();
            if (comboCooldown <= 0 && r < (p2 ? 0.4f : 0.3f)) startAction(PaladinAction.COMBO);
            else if (r < 0.6f) startAction(PaladinAction.CUT);
            else startAction(PaladinAction.THRUST);
        } else if (dist < 5.2 && random.nextFloat() < 0.08f) {
            startAction(PaladinAction.THRUST); // the reach surprises; the glint warns
        } else {
            getNavigation().moveTo(target, 1.0);
        }
    }

    private void setAction(PaladinAction action) {
        entityData.set(DATA_ACTION, action.ordinal());
        actionTick = 0;
        actionLength = action.length;
    }

    private void startAction(PaladinAction action) {
        if (getAction() != PaladinAction.NONE) stopTriggeredAnimation("action", null);
        if (getAction() == PaladinAction.JUDGMENT_LEAP) noPhysics = false;
        setAction(action);
        getNavigation().stop();
        bashQueued = false;
        if (action == PaladinAction.GUARD) playSound(ModSounds.PALADIN_SHIELD_UP.get(), 1.0f, 1.0f);
        if (action.anim != null) triggerAnim("action", action.anim);
    }

    private void endAction(int gap) {
        setAction(PaladinAction.NONE);
        idleGap = gap;
    }

    private void tickAction(ServerLevel level) {
        PaladinAction a = getAction();
        int t = ++actionTick;
        LivingEntity target = getTarget();
        var cfg = CrownfallConfig.COMMON;
        int gap = getPhase() == 1 ? 12 : 7;

        switch (a) {
            case INTRO -> {
                if (target != null) faceTarget(target);
                if (t == 40) showTitle();
                if (t >= a.length) {
                    showHint();
                    endAction(10);
                }
            }
            case CUT -> {
                trackUntil(target, a.hitTicks[0] - PaladinAction.GLINT_LEAD);
                glint(level, a, t);
                if (t == a.hitTicks[0]) swingArc(3.8, 70, cfg.paladinCutDamage.get(), 0.6, false);
                if (t >= a.length) endAction(gap);
            }
            case THRUST -> {
                trackUntil(target, a.hitTicks[0] - PaladinAction.GLINT_LEAD);
                glint(level, a, t);
                if (t == a.hitTicks[0]) swingLine(5.5, 0.9, cfg.paladinThrustDamage.get(), 0.8, false);
                if (t >= a.length) endAction(gap);
            }
            case GUARD -> {
                if (target != null) faceTarget(target);
                if (bashQueued && t >= 3) {
                    startAction(PaladinAction.GUARD_BASH);
                } else if (t >= actionLength) {
                    endAction(4);
                }
            }
            case GUARD_BASH -> {
                trackUntil(target, a.hitTicks[0] - PaladinAction.GLINT_LEAD);
                glint(level, a, t);
                if (t == a.hitTicks[0]) swingArc(2.8, 55, cfg.paladinBashDamage.get(), 1.4, false);
                if (t >= a.length) endAction(gap);
            }
            case COMBO -> {
                int[] hits = a.hitTicks;
                int next = t <= hits[0] ? hits[0] : t <= hits[1] ? hits[1] : hits[2];
                trackUntil(target, next - PaladinAction.GLINT_LEAD);
                glint(level, a, t);
                if (t == hits[0] || t == hits[1]) swingArc(3.6, 75, cfg.paladinComboDamage.get(), 0.4, false);
                if (t == hits[2]) {
                    swingLine(4.6, 1.2, cfg.paladinComboFinisherDamage.get(), 0.7, true);
                    impactDust(level, 2.5);
                }
                if (t >= a.length) {
                    comboCooldown = 80;
                    endAction(gap + 4);
                }
            }
            case STAGGER -> {
                if (t >= a.length) endAction(4);
            }
            case CAST_BEAMS -> tickBeams(level, t, target);
            case PHASE_TRANSITION -> {
                if (t == 8) curseBurst(level, 40);
                if (t >= a.length) {
                    entityData.set(DATA_PHASE, 2);
                    getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(PHASE2_SPEED);
                    leapCooldown = 30;
                    beamCooldown = 60;
                    endAction(8);
                }
            }
            case JUDGMENT_LEAP -> tickLeap(level, t, target);
            default -> endAction(0);
        }
    }

    // ---- holy beams (unblockable; dodge the markers) ----

    private void tickBeams(ServerLevel level, int t, @Nullable LivingEntity target) {
        PaladinAction a = PaladinAction.CAST_BEAMS;
        int land = a.hitTicks[0];
        if (target != null && t < land) faceTarget(target);
        if (t <= 10) {
            // Markers follow the players for the first half second, then lock: step out of the circle.
            beamTargets.clear();
            int perPlayer = getPhase() == 1 ? 1 : 3;
            for (Player p : playersInArena()) {
                beamTargets.add(p.position());
                for (int i = 1; i < perPlayer; i++) {
                    double ang = (i / (double) perPlayer) * Math.PI * 2 + p.getId();
                    beamTargets.add(p.position().add(Math.cos(ang) * 2.6, 0, Math.sin(ang) * 2.6));
                }
            }
        }
        if (t < land && t % 3 == 0) for (Vec3 at : beamTargets) markCircle(level, at, 1.6);
        if (t == land) {
            float dmg = CrownfallConfig.COMMON.paladinBeamDamage.get().floatValue();
            Set<UUID> hit = new HashSet<>();
            for (Vec3 at : beamTargets) {
                level.sendParticles(ParticleTypes.END_ROD, at.x, at.y + 3, at.z, 40, 0.15, 3.0, 0.15, 0.01);
                level.sendParticles(ParticleTypes.FLASH, at.x, at.y + 0.5, at.z, 1, 0, 0, 0, 0);
                level.playSound(null, at.x, at.y, at.z, SoundEvents.BEACON_DEACTIVATE, SoundSource.HOSTILE, 1.2f, 1.6f);
                for (LivingEntity e : victims(new AABB(at, at).inflate(1.6, 3, 1.6))) {
                    if (e.distanceToSqr(at.x, e.getY(), at.z) > 1.6 * 1.6 + e.getBbWidth()) continue;
                    if (hit.add(e.getUUID())) e.hurt(damageSources().magic(), dmg);
                }
            }
        }
        if (t >= a.length) {
            beamCooldown = getPhase() == 1 ? 200 : 120;
            endAction(getPhase() == 1 ? 12 : 7);
        }
    }

    // ---- judgment leap (phase 2; breaks shields; dodge the marker) ----

    private void tickLeap(ServerLevel level, int t, @Nullable LivingEntity target) {
        PaladinAction a = PaladinAction.JUDGMENT_LEAP;
        int land = a.hitTicks[0];
        if (t < LEAP_LAUNCH_TICK - 2 && target != null) {
            faceTarget(target);
            leapTo = target.position();
        }
        if (t < land && t % 3 == 0) markCircle(level, leapTo, 3.0);
        if (t == LEAP_LAUNCH_TICK) {
            leapFrom = position();
            noPhysics = true;
        }
        if (t >= LEAP_LAUNCH_TICK && t < land) {
            double f = (t - LEAP_LAUNCH_TICK + 1) / (double) (land - LEAP_LAUNCH_TICK);
            double y = Mth.lerp(f, leapFrom.y, leapTo.y) + Math.sin(Math.PI * f) * 4.0;
            setPos(Mth.lerp(f, leapFrom.x, leapTo.x), y, Mth.lerp(f, leapFrom.z, leapTo.z));
            setDeltaMovement(Vec3.ZERO);
        }
        if (t == land) {
            noPhysics = false;
            setPos(leapTo.x, leapTo.y, leapTo.z);
            setDeltaMovement(Vec3.ZERO);
            shockwave(level, leapTo, 3.5, CrownfallConfig.COMMON.paladinLeapDamage.get().floatValue());
        }
        if (t >= a.length) {
            leapCooldown = 140;
            endAction(7);
        }
    }

    /** The landing: knocks raised shields aside (like an axe), then hits everyone in the ring. */
    void shockwave(ServerLevel level, Vec3 at, double radius, float damage) {
        for (LivingEntity e : victims(new AABB(at, at).inflate(radius, 2.5, radius))) {
            if (e.distanceToSqr(at.x, e.getY(), at.z) > radius * radius) continue;
            if (e instanceof Player p && p.isBlocking()) p.disableShield(true);
            else if (e.isUsingItem()) e.stopUsingItem();
            if (e.hurt(damageSources().mobAttack(this), damage)) {
                Vec3 push = new Vec3(e.getX() - at.x, 0, e.getZ() - at.z);
                if (push.lengthSqr() > 1.0E-4) push = push.normalize();
                e.knockback(1.2, -push.x, -push.z);
            }
        }
        BlockState ground = level.getBlockState(BlockPos.containing(at.x, at.y - 0.5, at.z));
        if (!ground.isAir()) {
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, ground), at.x, at.y + 0.1, at.z, 80, radius / 2, 0.1, radius / 2, 0.2);
        }
        level.sendParticles(ParticleTypes.END_ROD, at.x, at.y + 0.3, at.z, 30, radius / 2, 0.1, radius / 2, 0.05);
    }

    // ---- sword work (blockable, parryable) ----

    /** Turn toward the target while winding up; stop turning at the glint, so the read is honest. */
    private void trackUntil(@Nullable LivingEntity target, int lockTick) {
        if (target != null && actionTick < lockTick) faceTarget(target);
        else {
            setYRot(yBodyRot);
            yHeadRot = yBodyRot;
        }
    }

    private void faceTarget(LivingEntity target) {
        float yaw = (float) (Mth.atan2(target.getZ() - getZ(), target.getX() - getX()) * Mth.RAD_TO_DEG) - 90f;
        setYRot(yaw);
        yBodyRot = yaw;
        yHeadRot = yaw;
        getLookControl().setLookAt(target, 30, 30);
    }

    private Vec3 forward() {
        float yaw = yBodyRot * Mth.DEG_TO_RAD;
        return new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
    }

    private List<LivingEntity> victims(AABB box) {
        return level().getEntitiesOfClass(LivingEntity.class, box, e -> e != this && e.isAlive()
                && !(e instanceof Player p && (p.isCreative() || p.isSpectator())));
    }

    /** The parry cue: a flash of light on the blade 3 ticks before each sword hit. */
    private void glint(ServerLevel level, PaladinAction a, int t) {
        for (int hit : a.hitTicks) {
            if (t == hit - PaladinAction.GLINT_LEAD) {
                Vec3 fwd = forward();
                Vec3 side = new Vec3(-fwd.z, 0, fwd.x);
                Vec3 at = position().add(fwd.scale(1.2)).add(side.scale(-0.6)).add(0, 2.2, 0);
                level.sendParticles(ParticleTypes.ELECTRIC_SPARK, at.x, at.y, at.z, 12, 0.25, 0.25, 0.25, 0.25);
                level.sendParticles(ParticleTypes.END_ROD, at.x, at.y, at.z, 4, 0.1, 0.1, 0.1, 0.02);
            }
        }
    }

    /** True if e holds a raised shield that faces him. */
    private boolean shieldFacingMe(LivingEntity e) {
        if (!e.isUsingItem() || !e.getUseItem().canPerformAction(ToolActions.SHIELD_BLOCK)) return false;
        Vec3 view = e.getViewVector(1.0f);
        Vec3 toMe = new Vec3(getX() - e.getX(), 0, getZ() - e.getZ());
        if (toMe.lengthSqr() < 1.0E-4) return true;
        return new Vec3(view.x, 0, view.z).normalize().dot(toMe.normalize()) > 0;
    }

    /**
     * One sword hit on one target. A shield raised within the parry window takes no damage and
     * staggers him; a shield held longer blocks the usual way (and staggers him on the combo's last
     * cut). Public for GameTests.
     */
    public SwordOutcome swordHit(LivingEntity e, double damage, double knockback, boolean finisher) {
        Vec3 fwd = forward();
        int window = CrownfallConfig.COMMON.paladinParryWindowTicks.get()
                + (Trinkets.wears(e, ModItems.VIGIL_RING.get()) ? TrinketEffects.VIGIL_RING_PARRY_TICKS : 0);
        if (shieldFacingMe(e) && e.getTicksUsingItem() <= window) {
            level().playSound(null, e.getX(), e.getY(), e.getZ(), SoundEvents.SHIELD_BLOCK, SoundSource.PLAYERS, 1.2f, 1.5f);
            level().playSound(null, getX(), getY(), getZ(), SoundEvents.ANVIL_LAND, SoundSource.HOSTILE, 0.5f, 1.8f);
            if (level() instanceof ServerLevel sl) {
                sl.sendParticles(ParticleTypes.CRIT, e.getX(), e.getY() + 1.2, e.getZ(), 20, 0.3, 0.3, 0.3, 0.4);
            }
            if (e instanceof Player p) participants.add(p.getUUID());
            staggerQueued = true;
            return SwordOutcome.PARRIED;
        }
        boolean blocked = e.isDamageSourceBlocked(damageSources().mobAttack(this));
        boolean hurt = e.hurt(damageSources().mobAttack(this), (float) damage);
        if (blocked) {
            if (finisher) staggerQueued = true;
            return SwordOutcome.BLOCKED;
        }
        if (hurt && knockback > 0) e.knockback(knockback, -fwd.x, -fwd.z);
        return hurt ? SwordOutcome.HIT : SwordOutcome.MISSED;
    }

    /** Sword hits in a pie slice in front of him (cut, combo cuts, shield bash). */
    void swingArc(double radius, double halfAngleDeg, double damage, double knockback, boolean finisher) {
        Vec3 fwd = forward();
        double cos = Math.cos(Math.toRadians(halfAngleDeg));
        for (LivingEntity e : victims(getBoundingBox().inflate(radius, 1.5, radius))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            double d = to.length() - e.getBbWidth() / 2;
            if (d > radius) continue;
            if (to.lengthSqr() > 0.01 && to.normalize().dot(fwd) < cos) continue;
            swordHit(e, damage, knockback, finisher);
        }
    }

    /** Sword hits along a strip in front of him (thrust, the combo's last cut). */
    void swingLine(double length, double halfWidth, double damage, double knockback, boolean finisher) {
        Vec3 fwd = forward();
        Vec3 side = new Vec3(-fwd.z, 0, fwd.x);
        for (LivingEntity e : victims(getBoundingBox().inflate(length, 1.5, length))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            double along = to.dot(fwd);
            double across = Math.abs(to.dot(side));
            if (along < 0 || along > length + e.getBbWidth() / 2 || across > halfWidth + e.getBbWidth() / 2) continue;
            swordHit(e, damage, knockback, finisher);
        }
    }

    // ---- telegraphs and effects ----

    private static final DustParticleOptions MARKER = new DustParticleOptions(new Vector3f(0.9f, 0.1f, 0.08f), 1.6f);
    private static final DustParticleOptions CURSE = new DustParticleOptions(new Vector3f(0.16f, 0.2f, 0.15f), 2.0f);

    private void markCircle(ServerLevel level, Vec3 at, double radius) {
        level.sendParticles(MARKER, at.x, at.y + 0.15, at.z, 1, 0.05, 0, 0.05, 0);
        int points = (int) Math.max(8, radius * 6);
        for (int i = 0; i < points; i++) {
            double ang = i * Math.PI * 2 / points;
            level.sendParticles(MARKER, at.x + Math.cos(ang) * radius, at.y + 0.15, at.z + Math.sin(ang) * radius, 1, 0.02, 0, 0.02, 0);
        }
    }

    private void impactDust(ServerLevel level, double distance) {
        Vec3 at = position().add(forward().scale(distance));
        BlockState ground = level.getBlockState(BlockPos.containing(at.x, getY() - 0.5, at.z));
        if (!ground.isAir()) {
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, ground), at.x, getY() + 0.1, at.z, 30, 0.6, 0.1, 0.6, 0.15);
        }
    }

    private void curseBurst(ServerLevel level, int count) {
        level.sendParticles(CURSE, getX(), getY() + 1.6, getZ(), count, 0.6, 0.9, 0.6, 0.05);
        level.sendParticles(ParticleTypes.LARGE_SMOKE, getX(), getY() + 1.6, getZ(), count / 2, 0.5, 0.8, 0.5, 0.03);
    }

    // ---- set pieces ----

    private void showTitle() {
        for (Player p : playersInArena()) {
            if (p instanceof ServerPlayer sp) {
                sp.connection.send(new ClientboundSetTitlesAnimationPacket(10, 50, 20));
                sp.connection.send(new ClientboundSetTitleTextPacket(Component.translatable("entity.crownfall.fallen_paladin").withStyle(ChatFormatting.BLUE)));
                sp.connection.send(new ClientboundSetSubtitleTextPacket(Component.translatable("boss.crownfall.fallen_paladin.subtitle").withStyle(ChatFormatting.GRAY)));
            }
        }
    }

    /** One line that teaches the lesson the first time: watch the glint, raise the shield. */
    private void showHint() {
        Component hint = Component.translatable("boss.crownfall.fallen_paladin.hint").withStyle(ChatFormatting.GOLD);
        for (Player p : playersInArena()) p.displayClientMessage(hint, true);
    }

    // ================================================================ death scene and loot

    @Override
    public void die(DamageSource source) {
        deathSource = source;
        stopTriggeredAnimation("action", null);
        setAction(PaladinAction.NONE);
        noPhysics = false;
        super.die(source);
        bossEvent.setProgress(0);
        if (source.getEntity() instanceof Player p) participants.add(p.getUUID());
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        setDeltaMovement(0, getDeltaMovement().y, 0);
        if (level().isClientSide) return;
        ServerLevel level = (ServerLevel) level();
        if (deathTime == CURSE_LIFTS_TICK) curseBurst(level, 80);
        if (deathTime == LAST_WORDS_TICK) say("boss.crownfall.fallen_paladin.last_words");
        if (deathTime == KNIGHTING_TICK) say("boss.crownfall.fallen_paladin.knighting");
        if (deathTime >= DEATH_TICKS && !isRemoved()) {
            level.sendParticles(ParticleTypes.END_ROD, getX(), getY() + 1.4, getZ(), 60, 0.6, 1.2, 0.6, 0.03);
            givePersonalLoot();
            bossEvent.removeAllPlayers();
            remove(RemovalReason.KILLED);
        }
    }

    private void say(String key) {
        Component line = Component.translatable(key).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC);
        for (Player p : level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(32))) p.displayClientMessage(line, true);
    }

    /** Every player who fought gets their own roll: the Knight's Seal, his Keepsake and the rest. */
    private void givePersonalLoot() {
        ServerLevel level = (ServerLevel) level();
        LootTable table = level.getServer().getLootData().getLootTable(PERSONAL_LOOT);
        DamageSource source = deathSource != null ? deathSource : damageSources().generic();
        for (UUID id : participants) {
            Player player = level.getPlayerByUUID(id);
            if (!(player instanceof ServerPlayer sp) || sp.distanceToSqr(this) > 64 * 64) continue;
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
        }
    }

    @Override
    public void remove(RemovalReason reason) {
        super.remove(reason);
        bossEvent.removeAllPlayers();
    }

    @Override protected SoundEvent getAmbientSound() { return null; } // a knight at his post: silent
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.IRON_GOLEM_HURT; }
    @Override protected SoundEvent getDeathSound() { return SoundEvents.BEACON_DEACTIVATE; }
    @Override protected float getSoundVolume() { return 1.3f; }
    @Override public float getVoicePitch() { return 0.8f; }

    // ================================================================ GeckoLib

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "base", 5, state -> {
            if (isDeadOrDying()) return state.setAndContinue(DEATH);
            if (getAction() == PaladinAction.GUARD) return state.setAndContinue(GUARD);
            if (state.isMoving()) return state.setAndContinue(WALK);
            return state.setAndContinue(getPhase() == 2 ? IDLE_P2 : IDLE);
        }));
        AnimationController<FallenPaladinEntity> action = new AnimationController<>(this, "action", 3, state -> PlayState.STOP);
        for (PaladinAction a : PaladinAction.values()) {
            if (a.anim != null) action.triggerableAnim(a.anim, RawAnimation.begin().thenPlay("animation.fallen_paladin." + a.anim));
        }
        action.setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound);
        controllers.add(action);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
