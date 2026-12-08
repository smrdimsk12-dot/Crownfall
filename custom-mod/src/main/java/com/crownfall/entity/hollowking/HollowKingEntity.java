package com.crownfall.entity.hollowking;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import com.crownfall.entity.CrownfallAnimations;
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
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.entity.MobType;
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

import com.crownfall.entity.cryptlantern.CryptLanternEntity;
import com.crownfall.registry.ModEntities;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.block.CampfireBlock;
/**
 * The Hollow King, T6 story boss and fourth of the Pentarchy (docs/art/specs/hollow-king.md). Ser Hollin
 * the Steadfast stayed with his king so he wouldn't be alone, took the Shard of Stone, and has guarded the
 * false kings' tombs ever since, slowly turning to stone. His fight teaches light and darkness.
 *
 * <p>He waits seated on his throne and rises when the first player comes in. Phase 1 (100 % to 50 %), the
 * lit crypt: the cleave (a strip in front), the shield bash (it breaks a raised shield), the stone stomp (a
 * ring of slate spikes round him: get out) and his guard (hits from the front are blocked: go round him).
 * At 50 % he douses the lights (he can't be hurt while he does): every lit campfire in the arena goes out
 * and the players are left in the dark. Phase 2: he stalks, calls crypt lanterns, and whenever a player
 * relights a brazier (flint and steel on a doused campfire) the light hurts the Shard and he staggers
 * (2 s, he takes extra damage).
 *
 * <p>Arena rules match the other Pentarchs. Every brazier is relit on a wipe and when he dies. Everyone
 * who fought gets the Shard of Stone (the T6 gate) and his Keepsake, Aldric's old spur.
 */
public class HollowKingEntity extends Monster implements GeoEntity, com.crownfall.entity.common.FuryBoss {
    private static final EntityDataAccessor<Integer> DATA_PHASE = SynchedEntityData.defineId(HollowKingEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Integer> DATA_ACTION = SynchedEntityData.defineId(HollowKingEntity.class, EntityDataSerializers.INT);
    private static final EntityDataAccessor<Boolean> DATA_ENGAGED = SynchedEntityData.defineId(HollowKingEntity.class, EntityDataSerializers.BOOLEAN);

    public static final int DEATH_TICKS = 200;        // death animation: 10.0 s
    public static final int FACE_TICK = 100;          // 5.0 s: the visor light shows a tired man's face
    public static final int LAST_WORDS_TICK = 148;    // 7.4 s: the last line
    public static final ResourceLocation PERSONAL_LOOT = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bosses/hollow_king");

    private static final double PHASE1_SPEED = 0.2, PHASE2_SPEED = 0.24;
    public static final double CLEAVE_LENGTH = 6.0, CLEAVE_HALF_WIDTH = 1.3;
    public static final double BASH_REACH = 2.6, BASH_RADIUS = 1.8;
    public static final double STOMP_RADIUS = 4.5;
    /** Hits from within this angle of his front are blocked while he guards. */
    public static final double GUARD_HALF_ANGLE = 70;

    private static final RawAnimation IDLE_THRONE = RawAnimation.begin().thenLoop("animation.hollow_king.idle_throne");
    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.hollow_king.idle");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("animation.hollow_king.walk");
    private static final RawAnimation STALK = RawAnimation.begin().thenLoop("animation.hollow_king.stalk");
    private static final RawAnimation DEATH = RawAnimation.begin().thenPlayAndHold("animation.hollow_king.death");

    private final AnimatableInstanceCache cache = GeckoLibUtil.createInstanceCache(this);
    private final ServerBossEvent bossEvent = new ServerBossEvent(
            Component.translatable("entity.crownfall.hollow_king"), BossEvent.BossBarColor.WHITE, BossEvent.BossBarOverlay.NOTCHED_10);

    // ---- server-side fight state ----
    @Nullable private BlockPos home;
    private boolean initialized;
    private boolean introDone;
    private boolean stoneFloor;
    private int actionTick;
    private int idleGap;
    private int noPlayerTicks;
    private int partySize = 1;
    private int cleaveCooldown;
    private int bashCooldown;
    private int stompCooldown;
    private int guardCooldown;
    private int lanternCooldown;
    /** Every campfire in the arena that was lit when the fight began. */
    private final List<BlockPos> braziers = new ArrayList<>();
    /** The ones he put out that no one has relit yet. */
    private final List<BlockPos> doused = new ArrayList<>();
    private final List<UUID> lanterns = new ArrayList<>();
    private final Set<UUID> participants = new HashSet<>();
    @Nullable private DamageSource deathSource;
    private int wipeTicksOverride = -1;

    public HollowKingEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level);
        this.xpReward = 1200;
        setPersistenceRequired();
        setMaxUpStep(1.0f);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 3200.0)
                .add(Attributes.ARMOR, 14.0)
                .add(Attributes.ARMOR_TOUGHNESS, 8.0)
                .add(Attributes.ATTACK_DAMAGE, 20.0)
                .add(Attributes.MOVEMENT_SPEED, PHASE1_SPEED)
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
        // Movement, targeting and attacks are driven by customServerAiStep so they follow the arena rules.
    }

    // ================================================================ accessors (also used by GameTests and the renderer)

    public int getPhase() { return entityData.get(DATA_PHASE); }
    public boolean isInTheDark() { return getPhase() == 2; }
    public HollowKingAction getAction() { return HollowKingAction.byOrdinal(entityData.get(DATA_ACTION)); }
    public boolean isEngaged() { return entityData.get(DATA_ENGAGED); }
    public boolean isGuarding() { return getAction() == HollowKingAction.GUARD; }
    public boolean isStaggered() { return getAction() == HollowKingAction.STAGGER; }
    public int getPartySize() { return partySize; }
    public List<BlockPos> braziers() { return List.copyOf(braziers); }
    public List<BlockPos> dousedBraziers() { return List.copyOf(doused); }
    @Nullable public BlockPos getHome() { return home; }
    public void setHome(BlockPos pos) { this.home = pos.immutable(); }
    public void setWipeTicksOverride(int ticks) { this.wipeTicksOverride = ticks; }
    public int livingLanterns() { return (int) lanterns.stream().filter(this::lanternAlive).count(); }

    /** At 5.0 s into the death scene the visor light shows the designer's face patch (art/handoff-notes/hollow_king_notes.md). */
    public String textureName() { return isDeadOrDying() && deathTime >= FACE_TICK ? "hollow_king_face" : "hollow_king"; }
    public String glowTexture() { return isDeadOrDying() && deathTime >= FACE_TICK ? "hollow_king_face_glow" : "hollow_king_glow"; }

    /** Starts the fight without the rise (GameTests, or a server admin). */
    public void forceEngage() {
        ensureInitialized();
        entityData.set(DATA_ENGAGED, true);
        introDone = true;
        if (braziers.isEmpty()) findBraziers();
    }

    /** GameTest hook: start an action now. */
    public void testStartAction(HollowKingAction action) {
        ensureInitialized();
        startAction(action);
    }

    private static CrownfallConfig.Common cfg() { return CrownfallConfig.COMMON; }
    private int arenaRadius() { return cfg().hollowKingArenaRadius.get(); }

    private int wipeTicks() {
        return wipeTicksOverride > 0 ? wipeTicksOverride : cfg().hollowKingWipeResetSeconds.get() * 20;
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
        getAttribute(Attributes.ARMOR).setBaseValue(cfg().hollowKingArmor.get());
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
        tag.putLongArray("Braziers", braziers.stream().mapToLong(BlockPos::asLong).toArray());
        tag.putLongArray("Doused", doused.stream().mapToLong(BlockPos::asLong).toArray());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        if (tag.contains("Home")) home = NbtUtils.readBlockPos(tag.getCompound("Home"));
        initialized = tag.getBoolean("Initialized");
        setPhase(Math.max(1, tag.getInt("Phase")));
        introDone = tag.getBoolean("IntroDone");
        partySize = Math.max(1, tag.getInt("PartySize"));
        braziers.clear();
        for (long l : tag.getLongArray("Braziers")) braziers.add(BlockPos.of(l));
        doused.clear();
        for (long l : tag.getLongArray("Doused")) doused.add(BlockPos.of(l));
    }

    private void setPhase(int phase) {
        entityData.set(DATA_PHASE, phase);
        getAttribute(Attributes.MOVEMENT_SPEED).setBaseValue(phase == 2 ? PHASE2_SPEED : PHASE1_SPEED);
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
    @Override public boolean canBreatheUnderwater() { return true; }
    @Override public boolean fireImmune() { return true; }
    @Override public MobType getMobType() { return MobType.UNDEAD; }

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
        if (source.is(DamageTypeTags.IS_FALL) || source.is(DamageTypeTags.IS_DROWNING) || source.is(DamageTypes.IN_WALL)
                || source.is(DamageTypes.CRAMMING) || source.is(DamageTypes.CACTUS) || source.is(DamageTypeTags.IS_FIRE)) {
            return false;
        }
        Entity attacker = source.getEntity();
        if (attacker instanceof CryptLanternEntity) return false;
        if (attacker instanceof Player p) {
            if (!inArena(p)) return false;                                         // no damage from outside the arena
            if (source.isIndirect() && p.distanceTo(this) > 24) return false;       // no sniping from the far edge
            participants.add(p.getUUID());
            if (!isEngaged()) {
                engage();
                return false;                                                       // the first blow only wakes him
            }
        }
        if (!isEngaged()) return false;                                             // a statue on his throne
        if (guardCovers(source)) {
            playSound(SoundEvents.SHIELD_BLOCK, 1.4f, 0.6f);
            return false;
        }
        if (isStaggered()) amount *= cfg().hollowKingStaggerMultiplier.get().floatValue();
        boolean hurt = super.hurt(source, amount);
        if (hurt && getPhase() == 1 && getHealth() > 0 && getHealth() <= getMaxHealth() * 0.5f) {
            startAction(HollowKingAction.DOUSE_THE_LIGHTS);
        }
        return hurt;
    }

    /** While he guards, the tower shield stops anything that comes at his front. Public for GameTests. */
    public boolean guardCovers(DamageSource source) {
        if (!isGuarding() || source.is(DamageTypeTags.BYPASSES_SHIELD) || source.is(DamageTypeTags.BYPASSES_ARMOR)) return false;
        Vec3 from = source.getSourcePosition();
        if (from == null) return false;
        Vec3 to = new Vec3(from.x - getX(), 0, from.z - getZ());
        if (to.lengthSqr() < 1.0E-4) return false;
        return to.normalize().dot(forward()) >= Math.cos(Math.toRadians(GUARD_HALF_ANGLE));
    }

    // ================================================================ the fight

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        ensureInitialized();
        if (!MobLevels.has(this)) MobLevels.setFixed(this, cfg().hollowKingLevel.get());
        ServerLevel level = (ServerLevel) level();

        if (home != null) {
            double d2 = distanceToSqr(Vec3.atBottomCenterOf(home));
            if (d2 > Math.pow(arenaRadius() + 6, 2) || isInWall()) teleportHome();
        }

        List<Player> players = playersInArena();
        updateBossBar(players);
        tickCooldowns();

        if (!isEngaged()) {
            if (!players.isEmpty()) engage();
            else if (getAction() == HollowKingAction.NONE && home != null && distanceToSqr(Vec3.atBottomCenterOf(home)) > 4) {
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
            if (isInTheDark() && tickCount % 10 == 0) checkRelit();
        }

        if (getAction() != HollowKingAction.NONE) {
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
            startAction(HollowKingAction.RISE);
        }
    }

    private void setPartySize(int players) {
        partySize = players;
        double ratio = getMaxHealth() > 0 ? getHealth() / getMaxHealth() : 1;
        double max = cfg().hollowKingBaseHealth.get() * ScalingFormula.partyMultiplier(cfg().hollowKingPartyPerPlayer.get(), players);
        getAttribute(Attributes.MAX_HEALTH).setBaseValue(max);
        if (initialized && isAlive()) setHealth((float) (max * ratio));
    }

    private void resetFight() {
        participants.clear();
        entityData.set(DATA_ENGAGED, false);
        introDone = false;
        noPlayerTicks = 0;
        setPhase(1);
        stopTriggeredAnimation("action", null);
        setAction(HollowKingAction.NONE);
        setTarget(null);
        clearLanterns();
        relightBraziers();
        stoneFloor = false;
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
        if (cleaveCooldown > 0) cleaveCooldown--;
        if (bashCooldown > 0) bashCooldown--;
        if (stompCooldown > 0) stompCooldown--;
        if (guardCooldown > 0) guardCooldown--;
        if (lanternCooldown > 0) lanternCooldown--;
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
        boolean p2 = isInTheDark();
        int maxLanterns = Math.min(cfg().hollowKingMaxLanterns.get(), 2 + partySize);

        if (p2 && lanternCooldown <= 0 && livingLanterns() < maxLanterns) {
            startAction(HollowKingAction.CALL_LANTERNS);
        } else if (stompCooldown <= 0 && playersNear(STOMP_RADIUS) >= Math.max(1, Math.min(2, partySize))) {
            startAction(HollowKingAction.STONE_STOMP);
        } else if (bashCooldown <= 0 && dist < BASH_REACH + BASH_RADIUS - 0.5) {
            startAction(HollowKingAction.SHIELD_BASH);
        } else if (cleaveCooldown <= 0 && dist < CLEAVE_LENGTH - 0.5) {
            startAction(HollowKingAction.CLEAVE);
        } else if (!p2 && guardCooldown <= 0 && dist > 8 && target instanceof Player pl && pl.isUsingItem()) {
            startAction(HollowKingAction.GUARD);          // a bow drawn at him: up goes the shield
        } else if (dist > 2.5) {
            getNavigation().moveTo(target, 1.0);
        } else if (stompCooldown <= 0) {
            startAction(HollowKingAction.STONE_STOMP);
        }
    }

    private int playersNear(double radius) {
        int n = 0;
        for (Player p : playersInArena()) if (p.distanceTo(this) - getBbWidth() / 2 < radius) n++;
        return n;
    }

    private void setAction(HollowKingAction action) {
        entityData.set(DATA_ACTION, action.ordinal());
        actionTick = 0;
    }

    private void startAction(HollowKingAction action) {
        if (getAction() != HollowKingAction.NONE) stopTriggeredAnimation("action", null);
        setAction(action);
        getNavigation().stop();
        if (action.anim != null) triggerAnim("action", action.anim);
    }

    private void endAction(int gap) {
        setAction(HollowKingAction.NONE);
        idleGap = gap;
    }

    private void tickAction(ServerLevel level) {
        HollowKingAction a = getAction();
        int t = ++actionTick;
        LivingEntity target = getTarget();
        boolean p2 = isInTheDark();
        int gap = p2 ? 10 : 14;

        switch (a) {
            case RISE -> {
                if (target != null && t > 16) faceTarget(target);
                if (t == 2) {
                    playSound(ModSounds.HOLLOW_KING_HUM.get(), 3.0f, 0.8f);
                    showTitle();
                }
                if (t == 32) level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DEEPSLATE.defaultBlockState()),
                        getX(), getY() + 1.5, getZ(), 60, 1.0, 1.2, 1.0, 0.1);
                if (t >= a.length) {
                    showHint();
                    endAction(10);
                }
            }
            case CLEAVE -> {
                if (target != null && t < 12) faceTarget(target);
                if (t >= 6 && t < a.hitTicks[0] && t % 3 == 0) markBand(level, CLEAVE_LENGTH, CLEAVE_HALF_WIDTH);
                if (t == a.hitTicks[0]) cleave(level);
                if (t >= a.length) {
                    cleaveCooldown = p2 ? 40 : 55;
                    endAction(gap);
                }
            }
            case SHIELD_BASH -> {
                if (target != null && t < 10) faceTarget(target);
                Vec3 impact = position().add(forward().scale(BASH_REACH));
                if (t >= 4 && t < a.hitTicks[0] && t % 3 == 0) markCircle(level, impact, BASH_RADIUS);
                if (t == a.hitTicks[0]) shieldBash(level, impact);
                if (t >= a.length) {
                    bashCooldown = p2 ? 50 : 70;
                    endAction(gap);
                }
            }
            case STONE_STOMP -> {
                if (t >= 8 && t < a.hitTicks[0] && t % 3 == 0) markCircle(level, position(), STOMP_RADIUS);
                if (t == a.hitTicks[0]) stoneStomp(level);
                if (t >= a.length) {
                    stompCooldown = p2 ? 90 : 120;
                    endAction(gap);
                }
            }
            case GUARD -> {
                if (target != null) faceTarget(target);
                if (t >= a.length) {
                    guardCooldown = 100;
                    endAction(4);
                }
            }
            case DOUSE_THE_LIGHTS -> {
                if (t == a.hitTicks[0]) {
                    setPhase(2);
                    douseBraziers(level);
                }
                if (t >= a.length) {
                    setPhase(2);
                    lanternCooldown = 40;
                    endAction(8);
                }
            }
            case CALL_LANTERNS -> {
                if (t == a.hitTicks[0]) callLanterns(level);
                if (t >= a.length) {
                    lanternCooldown = 400;
                    endAction(gap);
                }
            }
            case STAGGER -> {
                if (t % 4 == 0) level.sendParticles(ParticleTypes.SOUL_FIRE_FLAME, getX(), getY() + 3.6, getZ(), 3, 0.3, 0.3, 0.3, 0.01);
                if (t >= a.length) endAction(6);
            }
            default -> endAction(0);
        }
    }

    // ---- the lights ----

    /** Every lit campfire (or soul campfire) in the arena, recorded when the fight begins. */
    private void findBraziers() {
        if (home == null) return;
        braziers.clear();
        int r = arenaRadius();
        for (BlockPos p : BlockPos.betweenClosed(home.offset(-r, -4, -r), home.offset(r, 12, r))) {
            if (!level().isLoaded(p)) continue;
            BlockState s = level().getBlockState(p);
            if (s.getBlock() instanceof CampfireBlock && s.getValue(CampfireBlock.LIT) && inArena(p)) braziers.add(p.immutable());
        }
    }

    private boolean inArena(BlockPos p) {
        if (home == null) return true;
        double dx = p.getX() - home.getX(), dz = p.getZ() - home.getZ();
        return dx * dx + dz * dz <= (double) arenaRadius() * arenaRadius();
    }

    /** He breathes out and every brazier goes dark; the players are left in the dark. Public for GameTests. */
    public int douseBraziers(ServerLevel level) {
        if (braziers.isEmpty()) findBraziers();
        int n = 0;
        for (BlockPos p : braziers) {
            BlockState s = level.getBlockState(p);
            if (s.getBlock() instanceof CampfireBlock && s.getValue(CampfireBlock.LIT)) {
                level.setBlock(p, s.setValue(CampfireBlock.LIT, false), 3);
                level.sendParticles(ParticleTypes.LARGE_SMOKE, p.getX() + 0.5, p.getY() + 0.8, p.getZ() + 0.5, 8, 0.2, 0.3, 0.2, 0.02);
                if (!doused.contains(p)) doused.add(p);
                n++;
            }
        }
        playSound(ModSounds.HOLLOW_KING_DOUSE.get(), 3.0f, 0.8f);
        for (Player p : playersInArena()) p.addEffect(new MobEffectInstance(MobEffects.DARKNESS, 100, 0, false, false), this);
        return n;
    }

    /** A relit brazier hurts the Shard: he staggers. Public for GameTests. */
    public boolean checkRelit() {
        BlockPos relit = null;
        for (BlockPos p : doused) {
            BlockState s = level().getBlockState(p);
            if (s.getBlock() instanceof CampfireBlock && s.getValue(CampfireBlock.LIT)) {
                relit = p;
                break;
            }
        }
        if (relit == null) return false;
        doused.remove(relit);
        if (isAlive() && !getAction().invulnerable()) startAction(HollowKingAction.STAGGER);
        if (level() instanceof ServerLevel sl) {
            sl.sendParticles(ParticleTypes.FLAME, relit.getX() + 0.5, relit.getY() + 1, relit.getZ() + 0.5, 20, 0.3, 0.5, 0.3, 0.02);
        }
        return true;
    }

    private void relightBraziers() {
        for (BlockPos p : braziers) {
            BlockState s = level().getBlockState(p);
            if (s.getBlock() instanceof CampfireBlock && !s.getValue(CampfireBlock.LIT) && !s.getValue(CampfireBlock.WATERLOGGED)) {
                level().setBlock(p, s.setValue(CampfireBlock.LIT, true), 3);
            }
        }
        doused.clear();
    }

    // ---- attacks ----

    /** The cleave: a strip straight in front of him. Public for GameTests. */
    public int cleave(ServerLevel level) {
        Vec3 fwd = forward();
        Vec3 side = new Vec3(-fwd.z, 0, fwd.x);
        float dmg = cfg().hollowKingCleaveDamage.get().floatValue();
        int hits = 0;
        for (LivingEntity e : victims(getBoundingBox().inflate(CLEAVE_LENGTH, 2, CLEAVE_LENGTH))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            double along = to.dot(fwd);
            if (along < 0 || along > CLEAVE_LENGTH + e.getBbWidth() / 2 || Math.abs(to.dot(side)) > CLEAVE_HALF_WIDTH + e.getBbWidth() / 2) continue;
            if (e.hurt(damageSources().mobAttack(this), dmg)) {
                hits++;
                e.knockback(0.6, -fwd.x, -fwd.z);
            }
        }
        groundCrackAt(level, position().add(fwd.scale(3.5)), 1.5);
        return hits;
    }

    private void shieldBash(ServerLevel level, Vec3 impact) {
        for (LivingEntity e : victims(new AABB(impact, impact).inflate(BASH_RADIUS + 1, 2.5, BASH_RADIUS + 1))) {
            if (e instanceof Player p && p.isBlocking()) p.disableShield(true); // the tower shield breaks a raised one
        }
        hitCircle(level, impact, BASH_RADIUS, cfg().hollowKingBashDamage.get(), 1.6);
    }

    /** The stomp: slate spikes rise in a ring round him and throw everyone near upward. Public for GameTests. */
    public int stoneStomp(ServerLevel level) {
        int hits = 0;
        for (LivingEntity e : victims(getBoundingBox().inflate(STOMP_RADIUS, 2, STOMP_RADIUS))) {
            Vec3 to = new Vec3(e.getX() - getX(), 0, e.getZ() - getZ());
            if (to.length() - e.getBbWidth() / 2 - getBbWidth() / 2 > STOMP_RADIUS) continue;
            if (e.hurt(damageSources().mobAttack(this), cfg().hollowKingStompDamage.get().floatValue())) {
                hits++;
                e.setDeltaMovement(e.getDeltaMovement().x, 0.7, e.getDeltaMovement().z);
                e.hurtMarked = true;
            }
        }
        BlockState slate = Blocks.DEEPSLATE.defaultBlockState();
        for (int i = 0; i < 24; i++) {
            double ang = i * Math.PI * 2 / 24;
            double r = getBbWidth() / 2 + 1.5 + random.nextDouble() * (STOMP_RADIUS - 1.5);
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, slate), getX() + Math.cos(ang) * r, getY() + 0.3, getZ() + Math.sin(ang) * r,
                    12, 0.15, 0.6, 0.15, 0.2);
        }
        return hits;
    }

    // ---- call lanterns (phase 2) ----

    /** Crypt lanterns flicker up round the players. Public for GameTests. */
    public int callLanterns(ServerLevel level) {
        lanterns.removeIf(id -> !lanternAlive(id));
        int max = Math.min(cfg().hollowKingMaxLanterns.get(), 2 + partySize);
        int toSpawn = Math.max(0, Math.min(1 + partySize, max - livingLanterns()));
        List<Player> players = playersInArena();
        int n = 0;
        for (int i = 0; i < toSpawn && !players.isEmpty(); i++) {
            Player near = players.get(i % players.size());
            CryptLanternEntity w = ModEntities.CRYPT_LANTERN.get().create(level);
            if (w == null) break;
            double ang = random.nextDouble() * Math.PI * 2;
            w.moveTo(near.getX() + Math.cos(ang) * 5, near.getY() + 2.5, near.getZ() + Math.sin(ang) * 5, random.nextFloat() * 360, 0);
            if (!level.noCollision(w)) w.moveTo(near.getX(), near.getY() + 2.5, near.getZ(), 0, 0);
            w.finalizeSpawn(level, level.getCurrentDifficultyAt(near.blockPosition()), MobSpawnType.MOB_SUMMONED, null, null);
            w.setPersistenceRequired();
            level.addFreshEntity(w);
            w.setTarget(near);
            level.sendParticles(ParticleTypes.SOUL, w.getX(), w.getY(), w.getZ(), 12, 0.2, 0.2, 0.2, 0.02);
            lanterns.add(w.getUUID());
            n++;
        }
        return n;
    }

    private boolean lanternAlive(UUID id) {
        return level() instanceof ServerLevel sl && sl.getEntity(id) instanceof CryptLanternEntity w && w.isAlive();
    }

    private void clearLanterns() {
        if (level() instanceof ServerLevel sl) {
            for (UUID id : lanterns) if (sl.getEntity(id) instanceof CryptLanternEntity w) w.discard();
        }
        lanterns.clear();
    }

    // ---- area hits ----

    private Vec3 forward() {
        float yaw = yBodyRot * Mth.DEG_TO_RAD;
        return new Vec3(-Mth.sin(yaw), 0, Mth.cos(yaw));
    }

    private static Vec3 rotate(Vec3 v, double degrees) {
        double r = Math.toRadians(degrees);
        double c = Math.cos(r), s = Math.sin(r);
        return new Vec3(v.x * c - v.z * s, 0, v.x * s + v.z * c);
    }

    private void faceTarget(LivingEntity target) {
        float yaw = (float) (Mth.atan2(target.getZ() - getZ(), target.getX() - getX()) * Mth.RAD_TO_DEG) - 90f;
        setYRot(yaw);
        yBodyRot = yaw;
        yHeadRot = yaw;
        getLookControl().setLookAt(target, 30, 30);
    }

    private List<LivingEntity> victims(AABB box) {
        return level().getEntitiesOfClass(LivingEntity.class, box, e -> e != this && e.isAlive()
                && !(e instanceof Player p && (p.isCreative() || p.isSpectator())));
    }

    /** The hammer lands: a circle where its head hits. Public for GameTests. */
    public int hitCircle(ServerLevel level, Vec3 at, double radius, double damage, double knockback) {
        int hits = 0;
        for (LivingEntity e : victims(new AABB(at, at).inflate(radius + 1, 2.5, radius + 1))) {
            Vec3 to = new Vec3(e.getX() - at.x, 0, e.getZ() - at.z);
            if (to.length() - e.getBbWidth() / 2 > radius) continue;
            if (e.hurt(damageSources().mobAttack(this), (float) damage)) {
                hits++;
                Vec3 push = to.lengthSqr() > 1.0E-4 ? to.normalize() : forward();
                if (knockback > 0) e.knockback(knockback, -push.x, -push.z);
            }
        }
        groundCrackAt(level, at, radius);
        level.sendParticles(ParticleTypes.EXPLOSION, at.x, at.y + 0.3, at.z, 1, 0, 0, 0, 0);
        return hits;
    }

    /** The hammer sweeps a wide pie slice in front of him. Public for GameTests. */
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

    // ---- telegraphs and effects ----

    private static final DustParticleOptions MARKER = new DustParticleOptions(new Vector3f(0.4f, 0.85f, 0.8f), 1.6f);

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

    private void markBand(ServerLevel level, double length, double halfWidth) {
        Vec3 fwd = forward();
        Vec3 side = new Vec3(-fwd.z, 0, fwd.x);
        for (double d = 1.5; d <= length; d += 1.0) {
            for (double s : new double[]{-halfWidth, halfWidth}) {
                Vec3 at = position().add(fwd.scale(d)).add(side.scale(s));
                level.sendParticles(MARKER, at.x, getY() + 0.15, at.z, 1, 0.02, 0, 0.02, 0);
            }
        }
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
                sp.connection.send(new ClientboundSetTitleTextPacket(Component.translatable("entity.crownfall.hollow_king").withStyle(ChatFormatting.DARK_AQUA)));
                sp.connection.send(new ClientboundSetSubtitleTextPacket(Component.translatable("boss.crownfall.hollow_king.subtitle").withStyle(ChatFormatting.GRAY)));
            }
        }
    }

    /** One line that teaches the lesson the first time: the light is your weapon. */
    private void showHint() {
        Component hint = Component.translatable("boss.crownfall.hollow_king.hint").withStyle(ChatFormatting.GOLD);
        for (Player p : playersInArena()) p.displayClientMessage(hint, true);
    }

    // ================================================================ death scene and loot

    @Override
    public void die(DamageSource source) {
        deathSource = source;
        stopTriggeredAnimation("action", null);
        setAction(HollowKingAction.NONE);
        super.die(source);
        bossEvent.setProgress(0);
        clearLanterns();
        relightBraziers(); // the light comes back
        if (source.getEntity() instanceof Player p) participants.add(p.getUUID());
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        setDeltaMovement(0, getDeltaMovement().y, 0);
        if (level().isClientSide) return;
        ServerLevel level = (ServerLevel) level();
        if (deathTime == LAST_WORDS_TICK) say("boss.crownfall.hollow_king.last_words");
        if (deathTime >= DEATH_TICKS && !isRemoved()) {
            // The whole armor turns to stone and crumbles.
            level.sendParticles(new BlockParticleOption(ParticleTypes.BLOCK, Blocks.DEEPSLATE.defaultBlockState()),
                    getX(), getY() + 2, getZ(), 200, 1.0, 1.6, 1.0, 0.1);
            level.sendParticles(ParticleTypes.SOUL, getX(), getY() + 3.5, getZ(), 30, 0.4, 0.4, 0.4, 0.03);
            givePersonalLoot();
            bossEvent.removeAllPlayers();
            remove(RemovalReason.KILLED);
        }
    }

    private void say(String key) {
        Component line = Component.translatable(key).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC);
        for (Player p : level().getEntitiesOfClass(Player.class, getBoundingBox().inflate(32))) p.displayClientMessage(line, true);
    }

    /** Every player who fought gets their own roll: the Shard of Stone, his Keepsake and the rest. */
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
        if (reason.shouldDestroy()) {
            relightBraziers();
            clearLanterns();
        }
    }

    @Override protected SoundEvent getAmbientSound() { return null; } // the idle animation hums
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.IRON_GOLEM_HURT; }
    @Override protected SoundEvent getDeathSound() { return null; } // the death animation breathes out
    @Override protected float getSoundVolume() { return 1.4f; }
    @Override public float getVoicePitch() { return 0.6f; }

    // ================================================================ GeckoLib

    @Override
    public void registerControllers(AnimatableManager.ControllerRegistrar controllers) {
        controllers.add(new AnimationController<>(this, "base", 6, state -> {
            if (isDeadOrDying()) return state.setAndContinue(DEATH);
            if (!isEngaged() && getAction() == HollowKingAction.NONE) return state.setAndContinue(IDLE_THRONE);
            if (isInTheDark()) return state.setAndContinue(state.isMoving() ? STALK : IDLE);
            return state.setAndContinue(state.isMoving() ? WALK : IDLE);
        }).setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound));
        AnimationController<HollowKingEntity> action = new AnimationController<>(this, "action", 4, state -> PlayState.STOP);
        for (HollowKingAction a : HollowKingAction.values()) {
            if (a.anim != null) action.triggerableAnim(a.anim, RawAnimation.begin().thenPlay("animation.hollow_king." + a.anim));
        }
        action.setSoundKeyframeHandler(CrownfallAnimations::playKeyframeSound);
        controllers.add(action);
    }

    @Override
    public AnimatableInstanceCache getAnimatableInstanceCache() {
        return cache;
    }
}
