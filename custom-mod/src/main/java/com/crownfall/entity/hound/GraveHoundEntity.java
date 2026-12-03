package com.crownfall.entity.hound;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import com.crownfall.registry.ModItems;
import com.crownfall.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobType;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.RandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.List;

/**
 * Grave hounds (grave-hound.md): the old kings' armored hunting hounds, filled with light, still guarding
 * their masters' tombs. They hunt in packs: one bays and the others come, they bite and pounce, and when
 * hurt they sometimes phase to mist and reappear a few blocks away. Once a player has freed the Hollow
 * King, hounds no longer hunt them: they sit, wag, and fade (a few leave their name tag behind).
 */
public class GraveHoundEntity extends CrownfallMob {
    public static final TimedAttack BITE = TimedAttack.melee("bite", 16, 9, 2.0, 1.0, 0.2, 10);
    public static final TimedAttack POUNCE = TimedAttack.melee("pounce", 24, 15, 6.0, 1.3, 0.5, 80);
    public static final double BAY_RANGE = 24;
    public static final int PHASE_OUT_TICKS = 16, PHASE_IN_TICKS = 12, FAREWELL_TICKS = 60;
    public static final float PHASE_CHANCE = 0.3f, TAG_CHANCE = 0.05f;
    public static final ResourceLocation KING_FREED = ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "hollow_king");

    private int bayCooldown;
    private int phaseCooldown;
    private int phaseTicks = -1;
    private int farewellTicks = -1;
    @Nullable private LivingEntity lastTarget;

    public GraveHoundEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "grave_hound");
        xpReward = 12;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 40)
                .add(Attributes.ATTACK_DAMAGE, 9)
                .add(Attributes.ARMOR, 8)
                .add(Attributes.MOVEMENT_SPEED, 0.33)
                .add(Attributes.FOLLOW_RANGE, 28)
                .add(Attributes.KNOCKBACK_RESISTANCE, 0.3);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(2, new TimedAttackGoal(this, 1.25));
        goalSelector.addGoal(5, new RandomStrollGoal(this, 0.7));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 10.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, 10, true, false, p -> !freedTheKing(p)));
    }

    /** True once the player has the Hollow King advancement (they set him free). */
    public static boolean freedTheKing(LivingEntity e) {
        if (!(e instanceof ServerPlayer sp)) return false;
        var adv = sp.server.getAdvancements().getAdvancement(KING_FREED);
        return adv != null && sp.getAdvancements().getOrStartProgress(adv).isDone();
    }

    @Override public MobType getMobType() { return MobType.UNDEAD; }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/grave_hound");
    }

    public boolean isPhasing() { return phaseTicks >= 0; }
    public boolean isSayingFarewell() { return farewellTicks >= 0; }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        if (isPhasing() && phaseTicks < PHASE_OUT_TICKS) return false; // it's mist
        boolean hurt = super.hurt(source, amount);
        if (hurt && !level().isClientSide && isAlive() && phaseCooldown <= 0 && !isAttacking() && random.nextFloat() < PHASE_CHANCE) startPhase();
        return hurt;
    }

    /** Fades to mist; it comes back 4–6 blocks from its target. Public for GameTests. */
    public void startPhase() {
        phaseTicks = 0;
        phaseCooldown = 160;
        getNavigation().stop();
        triggerAnim("action", "phase_out");
        playSound(ModSounds.GRAVE_HOUND_WHOOSH.get(), 1.0f, 1.0f);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide || !isAlive() || !(level() instanceof ServerLevel sl)) return;
        if (bayCooldown > 0) bayCooldown--;
        if (phaseCooldown > 0) phaseCooldown--;
        LivingEntity target = getTarget();
        if (target != null && target != lastTarget && bayCooldown <= 0 && !isAttacking()) {
            bayCooldown = 400;
            triggerAnim("action", "bay");
            callPack(target);
        }
        lastTarget = target;
        if (currentAttack() == POUNCE && attackTick() == 6 && target != null) leapAt(target);
        if (isPhasing()) tickPhase(sl, target);
        if (isSayingFarewell()) {
            tickFarewell(sl);
        } else if (target == null && tickCount % 20 == 0) {
            Player near = level().getNearestPlayer(this, 6);
            if (near != null && freedTheKing(near)) {
                farewellTicks = 0;
                getNavigation().stop();
                getLookControl().setLookAt(near);
                triggerAnim("action", "farewell");
            }
        }
    }

    private void leapAt(LivingEntity target) {
        Vec3 to = target.position().subtract(position());
        Vec3 flat = new Vec3(to.x, 0, to.z);
        if (flat.lengthSqr() < 1.0E-4) return;
        Vec3 v = flat.normalize().scale(Math.min(1.2, flat.length() * 0.22));
        setDeltaMovement(v.x, 0.45, v.z);
        hasImpulse = true;
    }

    private void tickPhase(ServerLevel sl, @Nullable LivingEntity target) {
        phaseTicks++;
        if (phaseTicks == PHASE_OUT_TICKS) {
            sl.sendParticles(ParticleTypes.SOUL, getX(), getY() + 0.6, getZ(), 12, 0.4, 0.4, 0.4, 0.02);
            Vec3 at = phaseSpot(target);
            if (at != null) teleportTo(at.x, at.y, at.z);
            triggerAnim("action", "phase_in");
        }
        if (phaseTicks >= PHASE_OUT_TICKS + PHASE_IN_TICKS) phaseTicks = -1;
    }

    @Nullable
    private Vec3 phaseSpot(@Nullable LivingEntity target) {
        Vec3 c = target != null ? target.position() : position();
        for (int tries = 0; tries < 12; tries++) {
            double ang = random.nextDouble() * Math.PI * 2;
            double r = 4 + random.nextDouble() * 2;
            BlockPos p = BlockPos.containing(c.x + Math.cos(ang) * r, c.y, c.z + Math.sin(ang) * r);
            for (int dy = 2; dy >= -2; dy--) {
                BlockPos at = p.above(dy);
                if (level().getBlockState(at.below()).isFaceSturdy(level(), at.below(), net.minecraft.core.Direction.UP)
                        && level().noCollision(this, getBoundingBox().move(Vec3.atBottomCenterOf(at).subtract(position())))) {
                    return Vec3.atBottomCenterOf(at);
                }
            }
        }
        return null;
    }

    private void tickFarewell(ServerLevel sl) {
        farewellTicks++;
        getNavigation().stop();
        if (farewellTicks >= FAREWELL_TICKS) {
            sl.sendParticles(ParticleTypes.SOUL, getX(), getY() + 0.6, getZ(), 20, 0.5, 0.4, 0.5, 0.02);
            if (random.nextFloat() < TAG_CHANCE) spawnAtLocation(ModItems.HOUND_TAG.get());
            discard();
        }
    }

    /** The bay: every hound within 24 blocks with nothing to hunt turns on the same target. Public for GameTests. */
    public int callPack(LivingEntity target) {
        int n = 0;
        for (GraveHoundEntity h : level().getEntitiesOfClass(GraveHoundEntity.class, getBoundingBox().inflate(BAY_RANGE), h -> h != this && h.isAlive())) {
            if (h.getTarget() == null && !h.isSayingFarewell()) {
                h.setTarget(target);
                n++;
            }
        }
        return n;
    }

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (isPhasing() || isSayingFarewell()) return null;
        if (distance <= BITE.reach()) return BITE;
        if (distance >= 3 && distance <= POUNCE.reach() && onGround() && hasLineOfSight(target)) return POUNCE;
        return null;
    }

    @Override protected List<TimedAttack> attacks() { return List.of(BITE, POUNCE); }
    @Override protected List<String> extraAnimations() { return List.of("bay", "phase_out", "phase_in", "farewell"); }
    @Override protected int deathTicks() { return 36; }
    @Override protected boolean hasHurtAnimation() { return false; }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        if (state.isMoving()) return getTarget() != null ? loop("run") : loop("walk");
        return loop("idle");
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return ModSounds.GRAVE_HOUND_WHINE.get(); }
    @Override protected SoundEvent getDeathSound() { return ModSounds.GRAVE_HOUND_WHINE.get(); }
    @Override protected SoundEvent getAmbientSound() { return null; } // the idle animation growls
    @Override protected void playStepSound(BlockPos pos, net.minecraft.world.level.block.state.BlockState state) {
        playSound(net.minecraft.sounds.SoundEvents.WOLF_STEP, 0.3f, 0.7f);
    }
}
