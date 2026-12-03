package com.crownfall.entity.warlord;

import com.crownfall.Crownfall;
import com.crownfall.config.CrownfallConfig;
import com.crownfall.entity.bandit.BanditEntity;
import com.crownfall.entity.captain.BanditCaptainEntity;
import com.crownfall.entity.common.ArenaBoss;
import com.crownfall.registry.ModSounds;
import com.crownfall.world.KingdomSiege;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.DustParticleOptions;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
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
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.MoverType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.monster.Enemy;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.pathfinder.Path;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.event.ForgeEventFactory;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3f;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * The Siege Warlord, the Kingdom Siege boss (docs/art/specs/siege-warlord.md). Captain Varrick Stone-Gate built
 * the walls of half the old realm's towns; nobody paid him, so now he sells the other half of what he knows: how
 * to break walls. He fights at every tier: {@link #setTier} (1-8, the defender's gate stage) picks his health,
 * damage and level, and from tier 6 he is Hollow-bought (the hollow texture and crest).
 *
 * <p>His fight teaches <b>defence and using your army</b>. Phase 1 (100-50 %) the commander: he stays back by his
 * banner, blows the horn to send a wave of his troops and rallies them, and while any of them stand he takes only
 * a share of the damage (beat the waves first). Guards, golems and recruits may hurt him. When his troops are down
 * he steps up himself. If he cannot reach you he measures your wall with his plumb line and breaks it (config,
 * mobGriefing, soft blocks only, never blocks with contents). Phase 2 (50-0 %): he fights in front of his men,
 * shoulder charges and ram swings, and the horn sends fewer.
 *
 * <p>The arena is the base under siege: leash round it, wipe reset when no defender is near, no pillar breaking
 * (it is somebody's home). Everyone near the base when he falls gets the loot, rolled once more from tier 3.
 */
public class SiegeWarlordEntity extends ArenaBoss {
    public static final ResourceLocation PERSONAL_LOOT = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bosses/siege_warlord");
    public static final ResourceLocation HOLLOW_LOOT = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "bosses/siege_warlord_hollow");
    public static final int HOLLOW_TIER = 6;
    public static final int DEATH_TICKS = 100;     // death animation: 5.0 s
    public static final int LAST_WORDS_TICK = 60;  // 3.0 s
    public static final double RAM_RADIUS = 3.5, RAM_HALF_ANGLE = 50, BREAKER_LENGTH = 4.5, CHARGE_LENGTH = 7;

    private static final EntityDataAccessor<Integer> DATA_TIER = SynchedEntityData.defineId(SiegeWarlordEntity.class, EntityDataSerializers.INT);
    private static final DustParticleOptions RED = new DustParticleOptions(new Vector3f(0.78f, 0.20f, 0.16f), 1.6f);   // bandit red
    private static final DustParticleOptions TEAL = new DustParticleOptions(new Vector3f(0.25f, 0.88f, 0.77f), 1.6f);  // crypt teal

    private final List<UUID> troops = new ArrayList<>();
    private int hornCooldown = 40, rallyCooldown = 200, ramCooldown, chargeCooldown = 60, breakerCooldown, reachCheck;
    private boolean measured;

    public SiegeWarlordEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "siege_warlord", BossEvent.BossBarColor.RED);
        this.xpReward = 400;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 450.0)
                .add(Attributes.ARMOR, 8.0)
                .add(Attributes.ARMOR_TOUGHNESS, 4.0)
                .add(Attributes.ATTACK_DAMAGE, 10.0)
                .add(Attributes.MOVEMENT_SPEED, 0.26)
                .add(Attributes.FOLLOW_RANGE, 64.0)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.9);
    }

    private static CrownfallConfig.Common cfg() { return CrownfallConfig.COMMON; }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_TIER, 1);
    }

    @Override protected ArenaBoss.Action[] actions() { return SiegeWarlordAction.values(); }
    @Override protected double partyPerPlayer() { return cfg().warlordPartyPerPlayer.get(); }
    @Override protected int arenaRadius() { return cfg().warlordArenaRadius.get(); }
    @Override protected int wipeSeconds() { return cfg().warlordWipeResetSeconds.get(); }
    @Override protected boolean breaksPillars() { return false; }

    @Override
    protected double baseHealth() {
        return tierValue(cfg().warlordTierHealth.get(), 450.0);
    }

    @Override
    protected int bossLevel() {
        return (int) tierValue(cfg().warlordTierLevel.get(), 15);
    }

    /** The entry for his tier in a per-tier config list (the last entry if the list is short). */
    private double tierValue(List<? extends Number> list, double fallback) {
        if (list == null || list.isEmpty()) return fallback;
        return list.get(Math.min(getTier(), list.size()) - 1).doubleValue();
    }

    @Override
    protected ResourceLocation personalLoot() {
        return isHollow() ? HOLLOW_LOOT : PERSONAL_LOOT;
    }

    public SiegeWarlordAction action() { return (SiegeWarlordAction) getAction(); }
    public int getTier() { return entityData.get(DATA_TIER); }
    public boolean isHollow() { return getTier() >= HOLLOW_TIER; }
    public List<UUID> troops() { return troops; }

    /** His tier (1-8): health, damage and level; 6 and up is the Hollow-bought look. Call before he is added. */
    public void setTier(int tier) {
        entityData.set(DATA_TIER, Math.max(1, Math.min(8, tier)));
        if (initialized) {
            setPartySize(partySize);
            com.crownfall.scaling.MobLevels.setFixed(this, bossLevel());
        }
    }

    public String textureName() { return isHollow() ? "siege_warlord_hollow" : "siege_warlord"; }
    @Nullable public String glowTexture() { return isHollow() ? "siege_warlord_hollow_glow" : null; }
    public boolean shows(String bone) { return !"hollow_crest".equals(bone) || isHollow(); }

    private double dmg(double base) {
        return base * (1 + cfg().warlordDamagePerTier.get() * (getTier() - 1));
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        tag.putInt("Tier", getTier());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        if (tag.contains("Tier")) entityData.set(DATA_TIER, Math.max(1, Math.min(8, tag.getInt("Tier"))));
        super.readAdditionalSaveData(tag);
    }

    // ================================================================ sides

    private static boolean isHisSide(Entity e) {
        return e instanceof BanditEntity || e instanceof BanditCaptainEntity || e instanceof SiegeWarlordEntity;
    }

    @Override
    protected boolean isFoe(LivingEntity e) {
        if (e instanceof Player p) return !p.isCreative() && !p.isSpectator();
        return !isHisSide(e) && !(e instanceof Enemy) && !(e instanceof ArenaBoss);
    }

    /** The kingdom's army counts: guards, golems, recruits and wolves may hurt him, his own side and monsters may not. */
    @Override
    protected boolean acceptsDamageFrom(Entity attacker) {
        return !isHisSide(attacker) && !(attacker instanceof Enemy);
    }

    /** Troops of his still standing in the arena. */
    public int troopsStanding() {
        if (!(level() instanceof ServerLevel sl)) return 0;
        troops.removeIf(id -> !(sl.getEntity(id) instanceof LivingEntity e) || !e.isAlive());
        return troops.size();
    }

    // ================================================================ taking hits

    @Override
    protected float phaseFloor() {
        return 0f;
    }

    @Override
    protected void afterHurt() {
        if (getHealth() <= 0 || getPhase() != 1) return;
        if (getHealth() <= getMaxHealth() * 0.5f) {
            setPhase(2);
            say("boss.crownfall.siege_warlord.steps_up");
            startAction(SiegeWarlordAction.RALLY);
        }
    }

    @Override
    protected float modifyDamage(DamageSource source, float amount) {
        if (getPhase() == 1 && troopsStanding() > 0) {
            if (source.getEntity() instanceof Player p && tickCount % 20 == 0) {
                p.displayClientMessage(net.minecraft.network.chat.Component.translatable("boss.crownfall.siege_warlord.shielded")
                        .withStyle(ChatFormatting.GOLD), true);
            }
            amount *= cfg().warlordTroopDamageTaken.get().floatValue();
        }
        if (action().isOpen(actionTick)) amount *= 1.25f;
        return amount;
    }

    // ================================================================ the fight

    @Override
    protected void onEngage(ServerLevel level, boolean first) {
        if (!first) return;
        playSound(ModSounds.SIEGE_WARLORD_HORN.get(), 4.0f, 0.9f);
        showTitle(isHollow() ? ChatFormatting.DARK_PURPLE : ChatFormatting.RED);
        hornCooldown = 20;
        idleGap = 20;
    }

    @Override
    protected void onReset(ServerLevel level) {
        hornCooldown = 40;
        measured = false;
    }

    @Override
    protected void customServerAiStep() {
        super.customServerAiStep();
        if (hornCooldown > 0) hornCooldown--;
        if (rallyCooldown > 0) rallyCooldown--;
        if (ramCooldown > 0) ramCooldown--;
        if (chargeCooldown > 0) chargeCooldown--;
        if (breakerCooldown > 0) breakerCooldown--;
        if (reachCheck > 0) reachCheck--;
        if (!isIdle()) getNavigation().stop();
    }

    @Override
    protected void chooseNext(ServerLevel level, LivingEntity target, double dist) {
        boolean commander = getPhase() == 1 && troopsStanding() > 0;
        int cap = cfg().warlordMaxTroops.get();
        faceTarget(target);
        if (hornCooldown <= 0 && troopsStanding() < cap) {
            startAction(SiegeWarlordAction.BLOW_HORN);
        } else if (rallyCooldown <= 0 && troopsStanding() >= 3) {
            startAction(SiegeWarlordAction.RALLY);
        } else if (dist < RAM_RADIUS && ramCooldown <= 0) {
            startAction(SiegeWarlordAction.RAM_SWING);
        } else if (commander) {
            // He stays back by his banner while his troops fight.
            if (home != null && distanceToSqr(Vec3.atBottomCenterOf(home)) > 16) getNavigation().moveTo(home.getX() + 0.5, home.getY(), home.getZ() + 0.5, 1.0);
        } else if (measured && breakerCooldown <= 0) {
            startAction(SiegeWarlordAction.WALL_BREAKER);
        } else if (!measured && reachCheck <= 0 && cannotReach(target)) {
            reachCheck = 80;
            startAction(SiegeWarlordAction.MEASURE_THE_WALL);
        } else if (chargeCooldown <= 0 && dist > 3 && dist < CHARGE_LENGTH && (getPhase() == 2 || random.nextInt(3) == 0)) {
            startAction(SiegeWarlordAction.SHOULDER_CHARGE);
        } else {
            getNavigation().moveTo(target, 1.0);
        }
    }

    /** True if no path reaches the target (behind a wall). */
    private boolean cannotReach(LivingEntity target) {
        if (distanceTo(target) < 3) return false;
        Path path = getNavigation().createPath(target, 1);
        return path == null || !path.canReach();
    }

    @Override
    protected void tickAction(ServerLevel level, ArenaBoss.Action action, int t) {
        SiegeWarlordAction a = (SiegeWarlordAction) action;
        LivingEntity target = getTarget();
        DustParticleOptions marker = isHollow() ? TEAL : RED;
        int gap = getPhase() == 2 ? 8 : 14;
        switch (a) {
            case BLOW_HORN -> {
                if (t == a.hitTicks[0]) blowHorn(level);
                if (t >= a.length) {
                    hornCooldown = getPhase() == 1 ? 500 : 700;
                    endAction(gap);
                }
            }
            case RALLY -> {
                if (t == a.hitTicks[0]) rally(level);
                if (t >= a.length) {
                    rallyCooldown = 400;
                    endAction(gap);
                }
            }
            case RAM_SWING -> {
                if (target != null && t < 12) faceTarget(target);
                if (t >= 6 && t < a.hitTicks[0] && t % 3 == 0) markArc(level, marker, RAM_RADIUS, RAM_HALF_ANGLE);
                if (t == a.hitTicks[0]) ramSwing();
                if (t >= a.length) {
                    ramCooldown = 30;
                    endAction(gap);
                }
            }
            case WALL_BREAKER -> {
                if (target != null && t < 16) faceTarget(target);
                if (t >= 8 && t < a.hitTicks[0] && t % 3 == 0) markBand(level, marker, BREAKER_LENGTH, 1.5);
                if (t == a.hitTicks[0]) wallBreaker();
                if (t >= a.length) {
                    measured = false;
                    breakerCooldown = 60;
                    endAction(gap);
                }
            }
            case SHOULDER_CHARGE -> {
                if (target != null && t < 10) faceTarget(target);
                if (t >= 4 && t < 14 && t % 3 == 0) markBand(level, marker, CHARGE_LENGTH, 1.0);
                if (t >= 14 && t <= a.hitTicks[0]) {
                    Vec3 step = forward().scale(CHARGE_LENGTH / 5.0);
                    move(MoverType.SELF, new Vec3(step.x, 0, step.z));
                }
                if (t == a.hitTicks[0]) shoulderCharge();
                if (t >= a.length) {
                    chargeCooldown = getPhase() == 2 ? 70 : 120;
                    endAction(gap);
                }
            }
            case MEASURE_THE_WALL -> {
                if (target != null) faceTarget(target);
                if (t == 2) say("boss.crownfall.siege_warlord.measure");
                if (t >= a.length) {
                    measured = true;
                    breakerCooldown = 0;
                    endAction(4);
                }
            }
            default -> endAction(0);
        }
    }

    // ---- attacks ----

    /** The horn: a wave of his troops round his banner, up to the cap. Public for GameTests. */
    public int blowHorn(ServerLevel level) {
        say("boss.crownfall.siege_warlord.horn");
        int room = cfg().warlordMaxTroops.get() - troopsStanding();
        int count = Math.min(room, (getPhase() == 1 ? 2 : 1) + partySize + getTier() / 3);
        int raised = 0;
        BlockPos around = home != null ? home : blockPosition();
        for (int i = 0; i < count; i++) {
            Mob m = KingdomSiege.spawnRaider(level, around, getTier(), false, getTarget());
            if (m != null) {
                troops.add(m.getUUID());
                raised++;
            }
        }
        return raised;
    }

    /** Rally: his troops near him fight harder for 10 s. Public for GameTests. */
    public int rally(ServerLevel level) {
        int n = 0;
        for (Mob m : level.getEntitiesOfClass(Mob.class, getBoundingBox().inflate(16), SiegeWarlordEntity::isHisSide)) {
            if (m == this) continue;
            m.addEffect(new MobEffectInstance(MobEffects.DAMAGE_BOOST, 200, 0));
            m.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 200, 0));
            level.sendParticles(ParticleTypes.ANGRY_VILLAGER, m.getX(), m.getY() + m.getBbHeight() + 0.3, m.getZ(), 2, 0.2, 0.1, 0.2, 0);
            n++;
        }
        return n;
    }

    /** The ram swing: an arc in front. Blockable. Public for GameTests. */
    public int ramSwing() {
        if (level() instanceof ServerLevel sl) {
            Vec3 f = forward();
            sl.sendParticles(ParticleTypes.CRIT, getX() + f.x * 2, getY() + 0.3, getZ() + f.z * 2, 20, 1.0, 0.2, 1.0, 0.1);
        }
        return hitArc(RAM_RADIUS, RAM_HALF_ANGLE, dmg(cfg().warlordRamSwingDamage.get()), 1.0, true);
    }

    /** The wall breaker: a strip in front, and the wall in it comes down. Public for GameTests. */
    public int wallBreaker() {
        int hits = hitBand(BREAKER_LENGTH, 1.5, dmg(cfg().warlordWallBreakerDamage.get()), 1.4, true);
        breakWall();
        return hits;
    }

    /** Breaks the soft blocks in a 3-wide, 3-high, 3-deep box in front of him. Public for GameTests. */
    public int breakWall() {
        if (!cfg().warlordBreaksWalls.get() || !ForgeEventFactory.getMobGriefingEvent(level(), this)) return 0;
        Vec3 f = forward();
        Vec3 side = new Vec3(-f.z, 0, f.x);
        double maxHardness = cfg().warlordMaxBlockHardness.get();
        int broken = 0;
        for (int d = 1; d <= 3; d++) {
            for (int s = -1; s <= 1; s++) {
                for (int y = 0; y <= 2; y++) {
                    Vec3 at = position().add(f.scale(d + getBbWidth() / 2)).add(side.scale(s));
                    BlockPos pos = BlockPos.containing(at.x, getY() + y, at.z);
                    BlockState state = level().getBlockState(pos);
                    if (state.isAir() || !state.getFluidState().isEmpty() || level().getBlockEntity(pos) != null) continue;
                    float hardness = state.getDestroySpeed(level(), pos);
                    if (hardness < 0 || hardness > maxHardness) continue;
                    if (level().destroyBlock(pos, true, this)) broken++;
                }
            }
        }
        if (broken > 0) playSound(SoundEvents.ZOMBIE_BREAK_WOODEN_DOOR, 1.5f, 0.7f);
        return broken;
    }

    /** Where the shoulder charge ends: a short arc in front. Public for GameTests. */
    public int shoulderCharge() {
        return hitArc(2.5, 60, dmg(cfg().warlordChargeDamage.get()), 1.6, false);
    }

    // ================================================================ death scene and loot

    @Override
    public void die(DamageSource source) {
        super.die(source);
        for (Player p : playersInArena()) participants.add(p.getUUID()); // the defenders who used their army count too
    }

    @Override
    protected void tickDeath() {
        ++deathTime;
        setDeltaMovement(0, getDeltaMovement().y, 0);
        if (level().isClientSide) return;
        ServerLevel level = (ServerLevel) level();
        if (deathTime == LAST_WORDS_TICK) {
            say("boss.crownfall.siege_warlord.last_words");
            tell("boss.crownfall.siege_warlord.last_words", ChatFormatting.GRAY, ChatFormatting.ITALIC);
        }
        if (deathTime >= DEATH_TICKS && !isRemoved()) {
            level.sendParticles(ParticleTypes.POOF, getX(), getY() + 1, getZ(), 30, 0.5, 0.8, 0.5, 0.05);
            givePersonalLoot();
            if (getTier() >= 3) givePersonalLoot(); // bigger kingdoms, bigger rewards
            bossEvent.removeAllPlayers();
            remove(RemovalReason.KILLED);
        }
    }

    @Override protected SoundEvent getAmbientSound() { return null; }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return SoundEvents.VINDICATOR_HURT; }
    @Override protected SoundEvent getDeathSound() { return null; }

    // ================================================================ GeckoLib

    private static final RawAnimation IDLE = RawAnimation.begin().thenLoop("animation.siege_warlord.idle");
    private static final RawAnimation WALK = RawAnimation.begin().thenLoop("animation.siege_warlord.walk");
    private static final RawAnimation DEATH = RawAnimation.begin().thenPlayAndHold("animation.siege_warlord.death");

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends ArenaBoss> state) {
        return state.isMoving() ? WALK : IDLE;
    }

    @Override
    protected RawAnimation deathAnimation() { return DEATH; }
}
