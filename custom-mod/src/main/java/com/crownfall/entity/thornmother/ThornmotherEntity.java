package com.crownfall.entity.thornmother;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import com.crownfall.entity.CrownfallAnimations;
import com.crownfall.entity.thornling.ThornlingEntity;
import com.crownfall.registry.ModEntities;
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
import net.minecraft.world.entity.projectile.AbstractArrow;
import net.minecraft.world.entity.projectile.Arrow;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import net.minecraft.world.level.storage.loot.LootParams;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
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
 * The Thornmother, T3 story boss and first of the Pentarchy (docs/art/specs/thornmother.md). Lady
 * Maelis of the Sylvan Court, rooted in the Heartwood Glade. Her fight teaches positioning and adds:
 * the vine lash sweeps a wide arc in front of her, roots burst up under marked ground, her living bow
 * looses three thorns, and thornlings pour out of the earth.
 *
 * <p>Phase 1 (100 % to 50 %) she is rooted and never moves. At 50 % she tears herself out of the
 * ground (she can't be hurt while she does) and walks on her roots, adding a three-strike lash combo
 * and a ring of bursting seed-pods around her. Fire burns her old wood for 1.5x damage.
 *
 * <p>Arena rules match the Paladin: leash to her home point, no damage from outside the arena, party
 * health scaling, wipe reset, invulnerable story beats, and loot rolled per player: every player who
 * fought gets the Shard of Wood (the T3 gate) and her Keepsake, the carved wooden bird.
 */
public class ThornmotherEntity extends Monster implements GeoEntity, com.crownfall.entity.common.FuryBoss {
    private static final EntityDataAccessor<Integer> DATA_PHASE = SynchedEntityData.defineId(ThornmotherEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_ACTION = SynchedEntityData.defineId(ThornmotherEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_ENGAGED = SynchedEntityData.defineId(ThornmotherEntity.class, EntityDataSerializers.BOOLEAN);

    public static final int DEATH_TICKS = 160;       // death animation: 8.0 s
    public static final int BLOSSOM_TICK = 60;       // 3.0 s: her crown blossoms
    public static final int BIRD_TICK = 88;          // 4.4 s: she takes the carved bird from her heart
    public static final int LAST_WORDS_TICK = 104;   // 5.2 s: she holds it out to the player
    public static final int STARLINGS_TICK = 128;    // 6.4 s: the starlings rise from the glade
    public static final ResourceLocation PERSONAL_LOOT = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bosses/thornmother");

    private static final double PHASE2_SPEED = 0.22;
    private static final double LASH_RADIUS = 6.5, LASH_HALF_ANGLE = 110;
    private static final double COMBO_RADIUS = 5.5, COMBO_HALF_ANGLE = 90;
    private static final double SPIKE_RADIUS = 1.5, SEED_RADIUS = 5.5;

    private static final RawAnimation IDLE_ROOTED = RawAnimation.begin().thenLoop("animation.thornmother.idle_rooted");
    private static final RawAnimation IDLE_P2 = RawAnimation.begin().thenLoop("animation.thornmother.idle_phase2");
    private static final RawAnimation WALK_P2 = RawAnimation.begin().thenLoop("animation.thornmother.walk_phase2");
    private static final RawAnimation DEATH = RawAnimation.begin().thenPlayAndHold("animation.thornmother.death");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bossEvent = new ServerBossEvent(
            Component.translatable("entity.crownfall.thornmother"), BossEvent.BossBarColor.GREEN, BossEvent.BossBarOverlay.NOTCHED_10);

    // ---- server-side fight state ----
    @Nullable private BlockPos home;
    private boolean initialized;
    private boolean introDone;
    private int actionTick;
    private int idleGap;
    private int noPlayerTicks;
    private int partySize = 1;
    private int lashCooldown;
    private int spikeCooldown;
    private int volleyCooldown;
    private int summonCooldown = 120;
    private int comboCooldown;
    private int seedCooldown;
    private final List<Vec3> spikeTargets = new ArrayList<>();
    private final List<UUID> thornlings = new ArrayList<>();
    private final Set<UUID> participants = new HashSet<>();
    @Nullable private DamageSource deathSource;
    private int wipeTicksOverride = -1;

    public ThornmotherEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 600;
        setPersistenceRequired();
        setMaxUpStep(1.0f);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 1400.0)
                .add(Attributes.ARMOR, 8.0)
                .add(Attributes.ARMOR_TOUGHNESS, 4.0)
                .add(Attributes.ATTACK_DAMAGE, 14.0)
                .add(Attributes.MOVEMENT_SPEED, PHASE2_SPEED)
                .add(Attributes.FOLLOW_RANGE, 48.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 1.0);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_PHASE, 1);
        entityData.define(DATA_ACTION, 0);
        entityData.define(DATA_ENGAGED, false);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        // Movement, targeting and attacks are driven by customServerAiStep so they follow the arena rules.
    }

    // ================================================================ accessors (also used by GameTests and the renderer)

    public int getPhase() { return entityData.get(DATA_PHASE); }
    public ThornmotherAction getAction() { return ThornmotherAction.byOrdinal(entityData.get(DATA_ACTION)); }
    public boolean isEngaged() { return entityData.get(DATA_ENGAGED); }
    public boolean isRooted() { return getPhase() == 1; }
    public int getPartySize() { return partySize; }
    @Nullable public BlockPos getHome() { return home; }
    public void setHome(BlockPos pos) { this.home = pos.immutable(); }
    public void setWipeTicksOverride(int ticks) { this.wipeTicksOverride = ticks; }
    public int livingThornlings() { return (int) thornlings.stream().filter(this::thornlingAlive).count(); }

    /** Death scene bone toggles (thornmother.md §7, death). */
    public boolean showsBlossoms() { return isDeadOrDying() && deathTime >= BLOSSOM_TICK; }
    public boolean holdsBird() { return isDeadOrDying() && deathTime >= BIRD_TICK; }

    /** Starts the fight without the intro (GameTests, or a server admin). */
    public void forceEngage() {
        ensureInitialized();
        entityData.set(DATA_ENGAGED, true);
        introDone = true;
    }

    /** GameTest hook: start an action now. */
    public void testStartAction(ThornmotherAction action) {
        ensureInitialized();
        startAction(action);
    }

    private static CrownfallConfig.Common cfg() { return CrownfallConfig.COMMON; }
    private int arenaRadius() { return cfg().thornmotherArenaRadius.get(); }

    private int wipeTicks() {
        return wipeTicksOverride > 0 ? wipeTicksOverride : cfg().thornmotherWipeResetSeconds.get() * 20;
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
        getAttribute(Attributes.ARMOR).setBaseValue(cfg().thornmotherArmor.get());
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

    private boolean inArena(Entity e) {
        if (home == null) return true;
        double r = arenaRadius();
        double dx = e.getX() - (home.getX() + 0.5);
        double dz = e.getZ() - (home.getZ() + 0.5);
        return dx * dx + dz * dz <= r * r && Math.abs(e.getY() - home.getY()) <= 16;
    }

    private List<Player> playersInArena() {
        if (home == null) return List.of();
        double r = arenaRadius();
        AABB box = new AABB(home).inflate(r, 16, r);
        return level().getEntitiesOfClass(Player.class, box, p -> p.isAlive() && !p.isSpectator() && !p.isCreative() && inArena(p));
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
        if (attacker instanceof ThornlingEntity) return false;
        if (attacker instanceof Player p) {
            if (!inArena(p)) return false;                                         // no damage from outside the arena
            if (source.isIndirect() && p.distanceTo(this) > 24) return false;       // no sniping from the far edge
            participants.add(p.getUUID());
            if (!isEngaged()) engage();
        }
        if (source.is(DamageTypeTags.IS_FIRE)) amount *= cfg().thornmotherFireMultiplier.get().floatValue(); // dry old wood
        boolean hurt = super.hurt(source, amount);
        if (hurt && getPhase() == 1 && getHealth() > 0 && getHealth() <= getMaxHealth() * 0.5f) {
            startAction(ThornmotherAction.PHASE_TRANSITION);
        }
        return hurt;
    }

    // ================================================================ the fight

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        ensureInitialized();
        if (!MobLevels.has(this)) MobLevels.setFixed(this, cfg().thornmotherLevel.get());
        ServerLevel level = (ServerLevel) level();

        // Leash. Rooted, she never leaves her spot; walking, she stays in her glade.
        if (home != null) {
            double d2 = distanceToSqr(Vec3.atBottomCenterOf(home));
            if ((isRooted() && d2 > 1.0) || d2 > Math.pow(arenaRadius() + 6, 2) || isInWall()) teleportHome();
        }
        if (isRooted()) {
            getNavigation().stop();
            setDeltaMovement(0, getDeltaMovement().y, 0);
        }

        List<Player> players = playersInArena();
        updateBossBar(players);
        tickCooldowns();

        if (!isEngaged()) {
            if (!players.isEmpty()) engage();
            else if (!isRooted() && getAction() == ThornmotherAction.NONE && home != null && distanceToSqr(Vec3.atBottomCenterOf(home)) > 4) {
                getNavigation().moveTo(home.getX() + 0.5, home.getY(), home.getZ() + 0.5, 0.8);
            }
        }

        if (isEngaged()) {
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

        if (getAction() != ThornmotherAction.NONE) {
            tickAction(level);
        } else if (isEngaged() && getTarget() != null) {
            chooseNext();
        }
    }

    private void engage() {
        entityData.set(DATA_ENGAGED, true);
        noPlayerTicks = 0;
        setPartySize(Math.max(1, playersInArena().size()));
        if (!introDone) {
            com.crownfall.entity.common.BossHealth.freshStart(this);
            introDone = true;
            startAction(ThornmotherAction.INTRO);
        }
    }

    private void setPartySize(int players) {
        partySize = players;
        double ratio = getMaxHealth() > 0 ? getHealth() / getMaxHealth() : 1;
        double max = cfg().thornmotherBaseHealth.get() * ScalingFormula.partyMultiplier(cfg().thornmotherPartyPerPlayer.get(), players);
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(max);
        if (initialized && isAlive()) setHealth((float) (max * ratio));
    }

    private void resetFight() {
        participants.clear();
        entityData.set(DATA_ENGAGED, false);
        introDone = false;
        noPlayerTicks = 0;
        entityData.set(DATA_PHASE, 1);
        stopTriggeredAnimation("action", null);
        setAction(ThornmotherAction.NONE);
        setTarget(null);
        clearThornlings();
        summonCooldown = 120;
        partySize = 1;
        setPartySize(1);
        setHealth(getMaxHealth());
        bossEvent.removeAllPlayers();
        teleportHome();
    }

    private void teleportHome() {
        if (home == null) return;
        getNavigation().stop();
        teleportTo(home.getX() + 0.5, home.getY(), home.getZ() + 0.5);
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

    private void tickCooldowns() {
        if (idleGap > 0) idleGap--;
        if (lashCooldown > 0) lashCooldown--;
        if (spikeCooldown > 0) spikeCooldown--;
        if (volleyCooldown > 0) volleyCooldown--;
        if (summonCooldown > 0) summonCooldown--;
        if (comboCooldown > 0) comboCooldown--;
        if (seedCooldown > 0) seedCooldown--;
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
        boolean p2 = !isRooted();
        int maxAdds = Math.min(cfg().thornmotherMaxThornlings.get(), 2 + partySize);

        if (summonCooldown <= 0 && livingThornlings() < maxAdds) {
            startAction(ThornmotherAction.SUMMON_THORNLINGS);
        } else if (p2 && seedCooldown <= 0 && dist < SEED_RADIUS - 1 && (playersNear(SEED_RADIUS) > 1 || random.nextFloat() < 0.35f)) {
            startAction(ThornmotherAction.SEED_BURST);
        } else if (p2 && comboCooldown <= 0 && dist < COMBO_RADIUS - 0.5) {
            startAction(ThornmotherAction.LASH_COMBO);
        } else if (lashCooldown <= 0 && dist < LASH_RADIUS - 0.5 && random.nextFloat() < 0.6f) {
            startAction(ThornmotherAction.VINE_LASH);
        } else if (spikeCooldown <= 0 && (dist > 4 || random.nextFloat() < 0.4f)) {
            startAction(ThornmotherAction.ROOT_SPIKES);
        } else if (volleyCooldown <= 0 && dist > 5) {
            startAction(ThornmotherAction.THORN_VOLLEY);
        } else if (p2 && dist > 3) {
            getNavigation().moveTo(target, 1.0);
        } else if (lashCooldown <= 0 && dist < LASH_RADIUS - 0.5) {
            startAction(ThornmotherAction.VINE_LASH);
        }
    }

    private int playersNear(double radius) {
        int n = 0;
        for (Player p : playersInArena()) if (p.distanceTo(this) - getBbWidth() / 2 < radius) n++;
        return n;
    }

    private void setAction(ThornmotherAction action) {
        entityData.set(DATA_ACTION, action.ordinal());
        actionTick = 0;
    }

    private void startAction(ThornmotherAction action) {
        if (getAction() != ThornmotherAction.NONE) stopTriggeredAnimation("action", null);
        setAction(action);
        getNavigation().stop();
        if (action.anim != null) triggerAnim("action", action.anim);
    }

    private void endAction(int gap) {
        setAction(ThornmotherAction.NONE);
        idleGap = gap;
    }

    private void tickAction(ServerLevel level) {
        ThornmotherAction a = getAction();
        int t = ++actionTick;
        LivingEntity target = getTarget();
        int gap = isRooted() ? 18 : 10;

        switch (a) {
            case INTRO -> {
                if (target != null && t > 40) faceTarget(target);
                if (t == 60) showTitle();
                if (t >= a.length) {
                    showHint();
                    endAction(10);
                }
            }
            case VINE_LASH -> {
                if (target != null && t < a.hitTicks[0] - 4) faceTarget(target);
                if (t >= 8 && t < a.hitTicks[0] && t % 3 == 0) markArc(level, LASH_RADIUS, LASH_HALF_ANGLE);
                if (t == a.hitTicks[0]) hitArc(level, LASH_RADIUS, LASH_HALF_ANGLE, cfg().thornmotherLashDamage.get(), 1.0);
                if (t >= a.length) {
                    lashCooldown = isRooted() ? 50 : 40;
                    endAction(gap);
                }
            }
            case ROOT_SPIKES -> tickSpikes(level, t);
            case THORN_VOLLEY -> {
                if (target != null) faceTarget(target);
                for (int hit : a.hitTicks) if (t == hit && target != null) shootThorn(target);
                if (t >= a.length) {
                    volleyCooldown = isRooted() ? 70 : 90;
                    endAction(gap);
                }
            }
            case SUMMON_THORNLINGS -> {
                if (t == a.hitTicks[0]) summonThornlings(level);
                if (t >= a.length) {
                    summonCooldown = isRooted() ? 360 : 300;
                    endAction(gap);
                }
            }
            case PHASE_TRANSITION -> {
                if (t == 24 || t == 40 || t == 50 || t == 60) groundCrack(level, 2.5);
                if (t >= a.length) {
                    entityData.set(DATA_PHASE, 2);
                    comboCooldown = 20;
                    seedCooldown = 60;
                    endAction(8);
                }
            }
            case LASH_COMBO -> {
                int[] hits = a.hitTicks;
                if (target != null && t < hits[2] - 8) faceTarget(target);
                if (t >= 6 && t < hits[1] && t % 3 == 0) markArc(level, COMBO_RADIUS, COMBO_HALF_ANGLE);
                if (t >= hits[1] + 2 && t < hits[2] && t % 3 == 0) markLine(level, 7.0);
                if (t == hits[0] || t == hits[1]) hitArc(level, COMBO_RADIUS, COMBO_HALF_ANGLE, cfg().thornmotherComboDamage.get(), 0.5);
                if (t == hits[2]) hitLine(level, 7.0, 1.2, cfg().thornmotherComboFinisherDamage.get());
                if (t >= a.length) {
                    comboCooldown = 80;
                    endAction(gap);
                }
            }
            case SEED_BURST -> {
                if (t >= 4 && t < a.hitTicks[0] && t % 3 == 0) markCircle(level, position(), SEED_RADIUS);
                if (t == a.hitTicks[0]) seedBurst(level);
                if (t >= a.length) {
                    seedCooldown = 160;
                    endAction(gap);
                }
            }
            default -> endAction(0);
        }
    }

    // ---- root spikes (markers at 0.3 s, roots burst at 1.2 s) ----

    private void tickSpikes(ServerLevel level, int t) {
        ThornmotherAction a = ThornmotherAction.ROOT_SPIKES;
        int burst = a.hitTicks[0];
        if (t == 6) {
            // The markers lock where everyone stands now: step out of the circle.
            spikeTargets.clear();
            int extra = isRooted() ? 0 : 2;
            for (Player p : playersInArena()) {
                spikeTargets.add(p.position());
                for (int i = 0; i < extra; i++) {
                    double ang = random.nextDouble() * Math.PI * 2;
                    spikeTargets.add(p.position().add(Math.cos(ang) * 3.0, 0, Math.sin(ang) * 3.0));
                }
            }
        }
        if (t >= 6 && t < burst && t % 3 == 0) for (Vec3 at : spikeTargets) markCircle(level, at, SPIKE_RADIUS);
        if (t == burst) {
            float dmg = cfg().thornmotherSpikeDamage.get().floatValue();
            Set<UUID> hit = new HashSet<>();
            for (Vec3 at : spikeTargets) {
                groundCrackAt(level, at, 0.8);
                level.sendParticles(ParticleTypes.CRIT, at.x, at.y + 1.0, at.z, 15, 0.3, 0.8, 0.3, 0.1);
                for (LivingEntity e : victims(new AABB(at, at).inflate(SPIKE_RADIUS, 2.5, SPIKE_RADIUS))) {
                    if (e.distanceToSqr(at.x, e.getY(), at.z) > SPIKE_RADIUS * SPIKE_RADIUS + e.getBbWidth()) continue;
                    if (hit.add(e.getUUID()) && e.hurt(damageSources().mobAttack(this), dmg)) {
                        e.setDeltaMovement(e.getDeltaMovement().x, 0.7, e.getDeltaMovement().z);
                        e.hurtMarked = true;
                    }
                }
            }
        }
        if (t >= a.length) {
            spikeCooldown = isRooted() ? 70 : 90;
            endAction(isRooted() ? 18 : 10);
        }
    }

    // ---- thorn volley ----

    private void shootThorn(LivingEntity target) {
        Arrow thorn = new Arrow(level(), this);
        Vec3 fwd = forward();
        thorn.setPos(getX() + fwd.x * 1.2 - fwd.z * 0.8, getY() + 2.6, getZ() + fwd.z * 1.2 + fwd.x * 0.8);
        double dx = target.getX() - thorn.getX();
        double dy = target.getY(0.4) - thorn.getY();
        double dz = target.getZ() - thorn.getZ();
        double flat = Math.sqrt(dx * dx + dz * dz);
        float speed = 2.0f;
        thorn.shoot(dx, dy + flat * 0.12, dz, speed, 2.0f);
        thorn.setBaseDamage(cfg().thornmotherThornDamage.get() / speed);
        thorn.pickup = AbstractArrow.Pickup.DISALLOWED;
        level().addFreshEntity(thorn);
    }

    // ---- thornlings ----

    private void summonThornlings(ServerLevel level) {
        int maxAdds = Math.min(cfg().thornmotherMaxThornlings.get(), 2 + partySize);
        int toSpawn = Math.max(0, Math.min(1 + partySize, maxAdds - livingThornlings()));
        thornlings.removeIf(id -> !thornlingAlive(id));
        List<Player> players = playersInArena();
        for (int i = 0; i < toSpawn && !players.isEmpty(); i++) {
            Player near = players.get(i % players.size());
            ThornlingEntity t = ModEntities.THORNLING.get().create(level);
            if (t == null) return;
            Vec3 at = null;
            for (int tries = 0; tries < 8 && at == null; tries++) {
                double ang = random.nextDouble() * Math.PI * 2;
                double r = 2.5 + random.nextDouble() * 2.5;
                int x = Mth.floor(near.getX() + Math.cos(ang) * r);
                int z = Mth.floor(near.getZ() + Math.sin(ang) * r);
                int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
                if (Math.abs(y - near.getY()) > 4) continue;
                Vec3 c = new Vec3(x + 0.5, y, z + 0.5);
                t.moveTo(c.x, c.y, c.z, random.nextFloat() * 360, 0);
                if (level.noCollision(t) && inArena(t)) at = c;
            }
            if (at == null) continue;
            t.finalizeSpawn(level, level.getCurrentDifficultyAt(BlockPos.containing(at)), MobSpawnType.MOB_SUMMONED, null, null);
            t.setPersistenceRequired();
            t.setBuried(true);
            level.addFreshEntity(t);
            t.emerge();
            t.setTarget(near);
            thornlings.add(t.getUUID());
        }
    }

    private boolean thornlingAlive(UUID id) {
        return level() instanceof ServerLevel sl && sl.getEntity(id) instanceof ThornlingEntity t && t.isAlive();
    }

    private void clearThornlings() {
        if (level() instanceof ServerLevel sl) {
            for (UUID id : thornlings) if (sl.getEntity(id) instanceof ThornlingEntity t) t.discard();
        }
        thornlings.clear();
    }

    // ---- seed burst (phase 2) ----

    private void seedBurst(ServerLevel level) {
        float dmg = cfg().thornmotherSeedBurstDamage.get().floatValue();
        for (LivingEntity e : victims(getBoundingBox().inflate(SEED_RADIUS, 2, SEED_RADIUS))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            if (to.length() - e.getBbWidth() / 2 > SEED_RADIUS) continue;
            if (e.hurt(damageSources().mobAttack(this), dmg)) {
                Vec3 push = to.lengthSqr() > 1.0E-4 ? to.normalize() : forward();
                e.knockback(1.4, -push.x, -push.z);
            }
        }
        level.sendParticles(ParticleTypes.SPORE_BLOSSOM_AIR, getX(), getY() + 1.5, getZ(), 80, SEED_RADIUS / 2, 0.6, SEED_RADIUS / 2, 0.1);
        level.sendParticles(ParticleTypes.COMPOSTER, getX(), getY() + 1.0, getZ(), 60, SEED_RADIUS / 2, 0.4, SEED_RADIUS / 2, 0.2);
    }

    // ---- area hits ----

    private Vec3 forward() {
        float yaw = yBodyRot * Mth.DEG_TO_RAD;
        return new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
    }

    private void faceTarget(LivingEntity target) {
        float yaw = (float) (Mth.atan2(target.getZ() - getZ(), target.getX() - getX()) * Mth.RAD_TO_DEG) - 90f;
        setYRot(yaw);
        yBodyRot = yaw;
        yHeadRot = yaw;
        getLookControl().setLookAt(target, 30, 30);
    }

    private List<LivingEntity> victims(AABB box) {
        return level().getEntitiesOfClass(LivingEntity.class, box, e -> e != this && e.isAlive() && !(e instanceof ThornlingEntity)
                && !(e instanceof Player p && (p.isCreative() || p.isSpectator())));
    }

    /** The whip sweeps a wide pie slice in front of her. Public for GameTests. */
    public int hitArc(ServerLevel level, double radius, double halfAngleDeg, double damage, double knockback) {
        Vec3 fwd = forward();
        double cos = Math.cos(Math.toRadians(halfAngleDeg));
        int hits = 0;
        for (LivingEntity e : victims(getBoundingBox().inflate(radius, 2, radius))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            if (to.length() - e.getBbWidth() / 2 - getBbWidth() / 2 > radius) continue;
            if (to.lengthSqr() > 0.01 && to.normalize().dot(fwd) < cos) continue;
            if (e.hurt(damageSources().mobAttack(this), (float) damage)) {
                hits++;
                if (knockback > 0) e.knockback(knockback, -to.normalize().x, -to.normalize().z);
            }
        }
        return hits;
    }

    /** The combo's overhead crack: a strip straight out in front of her. */
    private void hitLine(ServerLevel level, double length, double halfWidth, double damage) {
        Vec3 fwd = forward();
        Vec3 side = new Vec3(-fwd.z, 0, fwd.x);
        for (LivingEntity e : victims(getBoundingBox().inflate(length, 2, length))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            double along = to.dot(fwd);
            double across = Math.abs(to.dot(side));
            if (along < 0 || along > length + e.getBbWidth() / 2 || across > halfWidth + e.getBbWidth() / 2) continue;
            if (e.hurt(damageSources().mobAttack(this), (float) damage)) e.knockback(0.8, -fwd.x, -fwd.z);
        }
        for (double d = 1.5; d <= length; d += 1.5) groundCrackAt(level, position().add(fwd.scale(d)), 0.4);
    }

    // ---- telegraphs and effects ----

    private static final DustParticleOptions MARKER = new DustParticleOptions(new Vector3f(0.9f, 0.1f, 0.08f), 1.6f);

    private void markCircle(ServerLevel level, Vec3 at, double radius) {
        level.sendParticles(MARKER, at.x, at.y + 0.15, at.z, 1, 0.05, 0, 0.05, 0);
        int points = (int) Math.max(8, radius * 6);
        for (int i = 0; i < points; i++) {
            double ang = i * Math.PI * 2 / points;
            level.sendParticles(MARKER, at.x + Math.cos(ang) * radius, at.y + 0.15, at.z + Math.sin(ang) * radius, 1, 0.02, 0, 0.02, 0);
        }
    }

    private void markArc(ServerLevel level, double radius, double halfAngleDeg) {
        Vec3 fwd = forward();
        double base = Math.atan2(fwd.z, fwd.x);
        double half = Math.toRadians(halfAngleDeg);
        double r = radius + getBbWidth() / 2;
        int points = (int) (r * half * 3);
        for (int i = 0; i <= points; i++) {
            double ang = base - half + 2 * half * i / points;
            level.sendParticles(MARKER, getX() + Math.cos(ang) * r, getY() + 0.15, getZ() + Math.sin(ang) * r, 1, 0.02, 0, 0.02, 0);
        }
    }

    private void markLine(ServerLevel level, double length) {
        Vec3 fwd = forward();
        for (double d = 1.0; d <= length; d += 0.5) {
            Vec3 at = position().add(fwd.scale(d));
            level.sendParticles(MARKER, at.x, at.y + 0.15, at.z, 1, 0.05, 0, 0.05, 0);
        }
    }

    private void groundCrack(ServerLevel level, double radius) {
        groundCrackAt(level, position(), radius);
    }

    private void groundCrackAt(ServerLevel level, Vec3 at, double radius) {
        BlockState ground = level.getBlockState(BlockPos.containing(at.x, at.y - 0.5, at.z));
        if (!ground.isAir()) {
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, ground), at.x, at.y + 0.1, at.z, 40, radius / 2, 0.1, radius / 2, 0.2);
        }
    }

    // ---- set pieces ----

    private void showTitle() {
        for (Player p : playersInArena()) {
            if (p instanceof ServerPlayer sp) {
                sp.connection.send(new ClientboundSetTitlesAnimationPacket(10, 50, 20));
                sp.connection.send(new ClientboundSetTitleTextPacket(Component.translatable("entity.crownfall.thornmother").withStyle(ChatFormatting.DARK_GREEN)));
                sp.connection.send(new ClientboundSetSubtitleTextPacket(Component.translatable("boss.crownfall.thornmother.subtitle").withStyle(ChatFormatting.GRAY)));
            }
        }
    }

    /** One line that teaches the lesson the first time: watch the ground, keep moving. */
    private void showHint() {
        Component hint = Component.translatable("boss.crownfall.thornmother.hint").withStyle(ChatFormatting.GOLD);
        for (Player p : playersInArena()) p.displayClientMessage(hint, true);
    }

    // ================================================================ death scene and loot

    @Override
    public void die(DamageSource source) {
        deathSource = source;
        stopTriggeredAnimation("action", null);
        setAction(ThornmotherAction.NONE);
        super.die(source);
        bossEvent.setProgress(0);
        clearThornlings();
        if (source.getEntity() instanceof Player p) participants.add(p.getUUID());
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        setDeltaMovement(0, getDeltaMovement().y, 0);
        if (level().isClientSide) return;
        ServerLevel level = (ServerLevel) level();
        if (deathTime == BLOSSOM_TICK) {
            level.sendParticles(ParticleTypes.CHERRY_LEAVES, getX(), getY() + 4.2, getZ(), 30, 0.6, 0.3, 0.6, 0.02);
        }
        if (deathTime == LAST_WORDS_TICK) say("boss.crownfall.thornmother.last_words");
        if (deathTime == STARLINGS_TICK) {
            // The starlings rise from the glade.
            level.sendParticles(ParticleTypes.SPORE_BLOSSOM_AIR, getX(), getY() + 2, getZ(), 60, 6, 1, 6, 0.0);
            level.sendParticles(ParticleTypes.CLOUD, getX(), getY() + 6, getZ(), 20, 5, 2, 5, 0.05);
        }
        if (deathTime >= DEATH_TICKS && !isRemoved()) {
            level.sendParticles(ParticleTypes.CHERRY_LEAVES, getX(), getY() + 2, getZ(), 120, 1.0, 1.6, 1.0, 0.05);
            givePersonalLoot();
            bossEvent.removeAllPlayers();
            remove(RemovalReason.KILLED);
        }
    }

    private void say(String key) {
        Component line = Component.translatable(key).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC);
        for (Player p : level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(32))) p.displayClientMessage(line, true);
    }

    /** Every player who fought gets their own roll: the Shard of Wood, her Keepsake and the rest. */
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

    @Override protected SoundEvent getAmbientSound() { return null; } // the idle animation creaks
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.WOOD_HIT; }
    @Override protected SoundEvent getDeathSound() { return null; } // the death animation sighs
    @Override protected float getSoundVolume() { return 1.4f; }

    // ================================================================ GeckoLib

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "base", 6, state -> {
            if (isDeadOrDying()) return state.setAndContinue(DEATH);
            if (isRooted()) return state.setAndContinue(IDLE_ROOTED);
            if (state.isMoving()) return state.setAndContinue(WALK_P2);
            return state.setAndContinue(IDLE_P2);
        }).setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
        AnimationController<ThornmotherEntity> action = new AnimationController<>(this, "action", 4, state -> PlayState.STOP);
        for (ThornmotherAction a : ThornmotherAction.values()) {
            if (a.anim != null) action.triggerableAnim(a.anim, RawAnimation.begin().thenPlay("animation.thornmother." + a.anim));
        }
        action.setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound);
        controllers.add(action);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
