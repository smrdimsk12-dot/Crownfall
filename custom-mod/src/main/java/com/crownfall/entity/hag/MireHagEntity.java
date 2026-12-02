package com.crownfall.entity.hag;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.tags.DamageTypeTags;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.goal.FloatGoal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomStrollGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.ThrownPotion;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.levelgen.Heightmap;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.List;

/**
 * Mire hags (mire-hag.md): herb-women the bog turned. They keep 8 to 14 blocks away, throw hex bottles
 * (poison, slowness or harming), now and then lay a curse (Weakness II and Slowness for 10 s), and when
 * you corner them they sink into the mud and come up 8 to 12 blocks away.
 */
public class MireHagEntity extends CrownfallMob {
    public static final TimedAttack HEX = TimedAttack.melee("throw_hex", 24, 15, 12, 1.0, 0, 30);
    public static final TimedAttack CURSE = TimedAttack.melee("cast_curse", 40, 26, 16, 0, 0, 40);
    public static final int CURSE_COOLDOWN = 300;
    public static final int SINK_TICKS = 24, EMERGE_TICKS = 24, SINK_COOLDOWN = 160;
    public static final double CORNERED_RANGE = 3;

    private int curseCooldown = 100;
    private int sinkCooldown;
    private int sinkTicks;
    private int emergeTicks;

    public MireHagEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "mire_hag");
        xpReward = 10;
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 26)
                .add(Attributes.ATTACK_DAMAGE, 4)
                .add(Attributes.MOVEMENT_SPEED, 0.25)
                .add(Attributes.FOLLOW_RANGE, 24);
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(0, new FloatGoal(this));
        goalSelector.addGoal(2, new TimedAttackGoal(this, 1.0, 8, 14));
        goalSelector.addGoal(5, new WaterAvoidingRandomStrollGoal(this, 0.7));
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 10.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this, MireHagEntity.class).setAlertOthers(MireHagEntity.class));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true));
    }

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/mire_hag");
    }

    // ---------------------------------------------------------------- sinking into the mud

    public boolean isSinking() { return sinkTicks > 0; }

    public void sink() {
        stopAttack();
        sinkTicks = SINK_TICKS;
        sinkCooldown = SINK_COOLDOWN;
        getNavigation().stop();
        triggerAnim("action", "sink");
    }

    /** Comes up 8 to 12 blocks from where it went down (stays put if nowhere fits). */
    private void resurface() {
        for (int i = 0; i < 16; i++) {
            double a = random.nextDouble() * Math.PI * 2;
            double r = 8 + random.nextDouble() * 4;
            int x = (int) Math.floor(getX() + Math.cos(a) * r);
            int z = (int) Math.floor(getZ() + Math.sin(a) * r);
            int y = level().getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
            if (Math.abs(y - getBlockY()) > 6) continue;
            BlockPos at = new BlockPos(x, y, z);
            if (!level().getBlockState(at.below()).isSolid()) continue;
            if (level().noCollision(this, getBoundingBox().move(x + 0.5 - getX(), y - getY(), z + 0.5 - getZ()))) {
                teleportTo(x + 0.5, y, z + 0.5);
                break;
            }
        }
        emergeTicks = EMERGE_TICKS;
        triggerAnim("action", "emerge");
        if (level() instanceof ServerLevel sl) sl.sendParticles(ParticleTypes.SQUID_INK, getX(), getY() + 0.3, getZ(), 15, 0.4, 0.2, 0.4, 0.02);
    }

    @Override protected boolean isImmobile() { return super.isImmobile() || sinkTicks > 0 || emergeTicks > 0; }

    @Override
    public boolean isInvulnerableTo(DamageSource source) {
        if (sinkTicks > 0 && sinkTicks < SINK_TICKS - 6 && !source.is(DamageTypeTags.BYPASSES_INVULNERABILITY)) return true;
        return super.isInvulnerableTo(source);
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (level().isClientSide || !isAlive()) return;
        if (curseCooldown > 0) curseCooldown--;
        if (sinkCooldown > 0) sinkCooldown--;
        if (emergeTicks > 0) emergeTicks--;
        if (sinkTicks > 0) {
            if (--sinkTicks == 0) resurface();
            return;
        }
        LivingEntity t = getTarget();
        if (t != null && sinkCooldown == 0 && emergeTicks == 0 && distanceTo(t) < CORNERED_RANGE) sink();
    }

    // ---------------------------------------------------------------- attacks

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (curseCooldown == 0 && distance <= CURSE.reach()) return CURSE;
        return distance <= HEX.reach() ? HEX : null;
    }

    @Override
    public void startAttack(TimedAttack a) {
        if (a == CURSE) curseCooldown = CURSE_COOLDOWN;
        super.startAttack(a);
    }

    @Override
    protected void onHit(TimedAttack a, LivingEntity target) {
        if (a == CURSE) {
            if (!hasLineOfSight(target)) return;
            target.addEffect(new MobEffectInstance(MobEffects.WEAKNESS, 200, 1), this);
            target.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 200, 0), this);
            if (level() instanceof ServerLevel sl) sl.sendParticles(ParticleTypes.WITCH, target.getX(), target.getY() + 1, target.getZ(), 30, 0.4, 0.6, 0.4, 0.05);
            if (random.nextBoolean()) triggerAnim("action", "cackle");
            return;
        }
        // Hex bottle: like a witch's throw.
        double dx = target.getX() + target.getDeltaMovement().x - getX();
        double dy = target.getEyeY() - 1.1 - getY();
        double dz = target.getZ() + target.getDeltaMovement().z - getZ();
        double flat = Math.sqrt(dx * dx + dz * dz);
        var potion = switch (random.nextInt(3)) {
            case 0 -> Potions.POISON;
            case 1 -> Potions.SLOWNESS;
            default -> Potions.HARMING;
        };
        if (target.getMobType() == net.minecraft.world.entity.MobType.UNDEAD && potion == Potions.HARMING) potion = Potions.SLOWNESS;
        ThrownPotion bottle = new ThrownPotion(level(), this);
        bottle.setItem(PotionUtils.setPotion(new ItemStack(Items.SPLASH_POTION), potion));
        bottle.setXRot(bottle.getXRot() + 20.0f);
        bottle.shoot(dx, dy + flat * 0.2, dz, 0.75f, 8.0f);
        level().addFreshEntity(bottle);
    }

    @Override protected List<TimedAttack> attacks() { return List.of(HEX, CURSE); }
    @Override protected List<String> extraAnimations() { return List.of("sink", "emerge", "cackle"); }
    @Override protected boolean playsHurtAnimation() { return sinkTicks == 0; }
    @Override protected int deathTicks() { return 32; }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        return state.isMoving() ? loop("walk") : loop("idle");
    }

    @Override protected SoundEvent getHurtSound(DamageSource source) { return null; }
    @Override protected SoundEvent getDeathSound() { return null; }
}
