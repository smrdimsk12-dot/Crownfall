package com.crownfall.entity.harpy;

import com.crownfall.Crownfall;
import com.crownfall.entity.common.CrownfallMob;
import com.crownfall.entity.common.TimedAttack;
import com.crownfall.entity.common.TimedAttackGoal;
import com.crownfall.item.StoryItem;
import com.crownfall.registry.ModSounds;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.syncher.EntityDataAccessor;
import net.minecraft.network.syncher.EntityDataSerializers;
import net.minecraft.network.syncher.SynchedEntityData;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.AttributeSupplier;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.control.FlyingMoveControl;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.ai.goal.LookAtPlayerGoal;
import net.minecraft.world.entity.ai.goal.RandomLookAroundGoal;
import net.minecraft.world.entity.ai.goal.WaterAvoidingRandomFlyingGoal;
import net.minecraft.world.entity.ai.goal.target.HurtByTargetGoal;
import net.minecraft.world.entity.ai.goal.target.NearestAttackableTargetGoal;
import net.minecraft.world.entity.ai.navigation.FlyingPathNavigation;
import net.minecraft.world.entity.ai.navigation.PathNavigation;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.Nullable;
import software.bernie.geckolib.core.animation.AnimationState;
import software.bernie.geckolib.core.animation.RawAnimation;

import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;

/**
 * Sky harpies (sky-harpy.md): giant thieving storm birds of the Shattered Sky. They circle, dive with
 * their talons and sometimes snatch an item from a player's hotbar, then fly off laughing. A thief
 * carries its prize until it is killed (it drops it) or until it finds a nest (a hay bale, the builders'
 * stand-in for harpy nests) and leaves it there. With nothing to hunt they land and perch.
 */
public class SkyHarpyEntity extends CrownfallMob {
    /** Hit 0.90 s: the talons strike at the bottom of the dive. */
    public static final TimedAttack DIVE = TimedAttack.melee("dive", 28, 18, 2.0, 1.0, 0.4, 30);
    /** Grab 0.70 s: takes a random hotbar item. */
    public static final TimedAttack SNATCH = TimedAttack.melee("snatch", 24, 14, 2.0, 0.4, 0, 200);
    public static final int FLEE_TICKS = 200;
    public static final int NEST_SEARCH = 16;

    private static final EntityDataAccessor<Boolean> DATA_PERCHED = SynchedEntityData.defineId(SkyHarpyEntity.class, EntityDataSerializers.BOOLEAN);

    private ItemStack stolen = ItemStack.EMPTY;
    private int fleeTicks;
    private int perchTicks;

    public SkyHarpyEntity(EntityType<? extends Monster> type, Level level) {
        super(type, level, "sky_harpy");
        xpReward = 10;
        moveControl = new FlyingMoveControl(this, 20, true);
        setNoGravity(true);
    }

    public static AttributeSupplier.Builder createAttributes() {
        return Monster.createMonsterAttributes()
                .add(Attributes.MAX_HEALTH, 36)
                .add(Attributes.ATTACK_DAMAGE, 9)
                .add(Attributes.ARMOR, 4)
                .add(Attributes.MOVEMENT_SPEED, 0.3)
                .add(Attributes.FLYING_SPEED, 0.6)
                .add(Attributes.FOLLOW_RANGE, 32);
    }

    @Override
    protected void defineSynchedData() {
        super.defineSynchedData();
        entityData.define(DATA_PERCHED, false);
    }

    @Override
    protected PathNavigation createNavigation(Level level) {
        FlyingPathNavigation nav = new FlyingPathNavigation(this, level);
        nav.setCanOpenDoors(false);
        nav.setCanFloat(true);
        nav.setCanPassDoors(true);
        return nav;
    }

    @Override
    protected void registerGoals() {
        goalSelector.addGoal(1, new FleeWithLootGoal());
        goalSelector.addGoal(2, new TimedAttackGoal(this, 1.2) {
            @Override public boolean canUse() { return !isFleeing() && super.canUse(); }
        });
        goalSelector.addGoal(5, new WaterAvoidingRandomFlyingGoal(this, 0.8) {
            @Override public boolean canUse() { return !isPerched() && super.canUse(); }
        });
        goalSelector.addGoal(6, new LookAtPlayerGoal(this, Player.class, 12.0f));
        goalSelector.addGoal(7, new RandomLookAroundGoal(this));
        targetSelector.addGoal(1, new HurtByTargetGoal(this));
        targetSelector.addGoal(2, new NearestAttackableTargetGoal<>(this, Player.class, true) {
            @Override public boolean canUse() { return !isFleeing() && super.canUse(); }
        });
    }

    // ---------------------------------------------------------------- state

    public boolean isPerched() { return entityData.get(DATA_PERCHED); }
    public boolean isFleeing() { return fleeTicks > 0; }
    public ItemStack stolenItem() { return stolen; }

    private void setPerched(boolean perched) {
        if (perched == isPerched()) return;
        entityData.set(DATA_PERCHED, perched);
        setNoGravity(!perched);
        perchTicks = 0;
        if (!perched) {
            triggerAnim("action", "take_off");
            setDeltaMovement(getDeltaMovement().add(0, 0.5, 0));
        }
    }

    @Override public boolean causeFallDamage(float distance, float multiplier, DamageSource source) { return false; }
    @Override protected void checkFallDamage(double y, boolean onGround, net.minecraft.world.level.block.state.BlockState state, BlockPos pos) {}

    @Override
    protected ResourceLocation getDefaultLootTable() {
        return ResourceLocation.fromNamespaceAndPath(Crownfall.MOD_ID, "entities/sky_harpy");
    }

    @Override
    public boolean hurt(DamageSource source, float amount) {
        boolean hurt = super.hurt(source, amount);
        if (hurt && !level().isClientSide && isPerched()) setPerched(false);
        return hurt;
    }

    @Override
    public void setTarget(@Nullable LivingEntity target) {
        LivingEntity old = getTarget();
        super.setTarget(target);
        if (target != null && old == null && !level().isClientSide) {
            if (isPerched()) setPerched(false);
            else if (!isAttacking()) triggerAnim("action", "screech");
        }
    }

    // ---------------------------------------------------------------- attacks

    /** True if the player has something on the hotbar a harpy would take (never a key item or keepsake). */
    public static boolean hasStealable(Player p) {
        for (int i = 0; i < 9; i++) {
            ItemStack s = p.getInventory().getItem(i);
            if (!s.isEmpty() && !(s.getItem() instanceof StoryItem)) return true;
        }
        return false;
    }

    @Override
    protected @Nullable TimedAttack chooseAttack(LivingEntity target, double distance) {
        if (distance > 2.5) return null;
        if (stolen.isEmpty() && target instanceof Player p && !p.isCreative() && hasStealable(p) && random.nextFloat() < 0.3f) return SNATCH;
        return DIVE;
    }

    @Override
    public void tickAttack(@Nullable LivingEntity target) {
        super.tickAttack(target);
        // The dive: the bird folds its wings and drops onto the target before the strike.
        if (target != null && currentAttack() == DIVE && attackTick() == 10) {
            Vec3 to = target.position().add(0, target.getBbHeight() * 0.5, 0).subtract(position());
            if (to.lengthSqr() > 1.0E-4) setDeltaMovement(to.normalize().scale(0.7));
        }
    }

    @Override
    protected void onHit(TimedAttack a, LivingEntity target) {
        if (a == SNATCH) {
            double dist = distanceTo(target) - getBbWidth() / 2 - target.getBbWidth() / 2;
            if (dist > a.reach() + HIT_GRACE) return;
            super.onHit(a, target);
            if (target instanceof Player p && stolen.isEmpty()) steal(p);
            return;
        }
        super.onHit(a, target);
    }

    /** Takes a random non-story item from the player's hotbar. Public for GameTests. */
    public boolean steal(Player p) {
        List<Integer> slots = new ArrayList<>();
        for (int i = 0; i < 9; i++) {
            ItemStack s = p.getInventory().getItem(i);
            if (!s.isEmpty() && !(s.getItem() instanceof StoryItem)) slots.add(i);
        }
        if (slots.isEmpty()) return false;
        int slot = slots.get(random.nextInt(slots.size()));
        stolen = p.getInventory().removeItemNoUpdate(slot);
        p.getInventory().setChanged();
        setPersistenceRequired();
        fleeTicks = FLEE_TICKS;
        setTarget(null);
        playSound(ModSounds.SKY_HARPY_CACKLE.get(), 1.2f, 1.0f);
        return true;
    }

    /** At the end of its escape the thief leaves its prize in the nearest nest (a hay bale), if there is one. */
    private void stashInNest() {
        if (stolen.isEmpty()) return;
        BlockPos nest = null;
        double best = Double.MAX_VALUE;
        for (BlockPos p : BlockPos.betweenClosed(blockPosition().offset(-NEST_SEARCH, -8, -NEST_SEARCH), blockPosition().offset(NEST_SEARCH, 8, NEST_SEARCH))) {
            if (level().getBlockState(p).is(Blocks.HAY_BLOCK) && level().getBlockState(p.above()).isAir()) {
                double d = p.distSqr(blockPosition());
                if (d < best) {
                    best = d;
                    nest = p.immutable();
                }
            }
        }
        if (nest == null) return; // no nest near: it keeps the prize until it is killed
        ItemEntity item = new ItemEntity(level(), nest.getX() + 0.5, nest.getY() + 1.1, nest.getZ() + 0.5, stolen);
        item.setExtendedLifetime();
        level().addFreshEntity(item);
        stolen = ItemStack.EMPTY;
        playSound(ModSounds.SKY_HARPY_JINGLE.get(), 1.0f, 1.0f);
    }

    @Override
    protected void dropCustomDeathLoot(DamageSource source, int looting, boolean recentlyHit) {
        super.dropCustomDeathLoot(source, looting, recentlyHit);
        if (!stolen.isEmpty()) {
            spawnAtLocation(stolen);
            stolen = ItemStack.EMPTY;
        }
    }

    @Override
    public void aiStep() {
        super.aiStep();
        if (!(level() instanceof ServerLevel sl) || !isAlive()) return;
        if (fleeTicks > 0 && --fleeTicks == 0) stashInNest();
        // Perch when there's nothing to hunt and solid ground just below; take off again after a while.
        if (getTarget() == null && !isFleeing()) {
            perchTicks++;
            if (!isPerched() && perchTicks > 200 && random.nextInt(40) == 0 && groundBelow(6)) setPerched(true);
            else if (isPerched() && perchTicks > 600 + random.nextInt(600)) setPerched(false);
            if (isPerched() && random.nextInt(400) == 0) triggerAnim("action", "preen");
        } else {
            perchTicks = 0;
            if (isPerched()) setPerched(false);
        }
        if (!stolen.isEmpty() && tickCount % 10 == 0) sl.sendParticles(ParticleTypes.WAX_ON, getX(), getY() + 0.2, getZ(), 1, 0.1, 0.1, 0.1, 0);
    }

    private boolean groundBelow(int depth) {
        for (int i = 1; i <= depth; i++) {
            if (!level().getBlockState(blockPosition().below(i)).isAir()) return true;
        }
        return false;
    }

    @Override
    public void addAdditionalSaveData(CompoundTag tag) {
        super.addAdditionalSaveData(tag);
        if (!stolen.isEmpty()) tag.put("Stolen", stolen.save(new CompoundTag()));
        tag.putInt("FleeTicks", fleeTicks);
        tag.putBoolean("Perched", isPerched());
    }

    @Override
    public void readAdditionalSaveData(CompoundTag tag) {
        super.readAdditionalSaveData(tag);
        stolen = tag.contains("Stolen") ? ItemStack.of(tag.getCompound("Stolen")) : ItemStack.EMPTY;
        fleeTicks = tag.getInt("FleeTicks");
        entityData.set(DATA_PERCHED, tag.getBoolean("Perched"));
        setNoGravity(!isPerched());
    }

    /** After a snatch the thief climbs and flies away from the player it robbed. */
    private class FleeWithLootGoal extends Goal {
        FleeWithLootGoal() { setFlags(EnumSet.of(Flag.MOVE)); }

        @Override public boolean canUse() { return isFleeing(); }

        @Override
        public void tick() {
            if (getNavigation().isDone() || tickCount % 20 == 0) {
                Player p = level().getNearestPlayer(SkyHarpyEntity.this, 24);
                Vec3 away = p == null ? Vec3.directionFromRotation(0, getYRot())
                        : position().subtract(p.position()).multiply(1, 0, 1);
                if (away.lengthSqr() < 1.0E-4) away = new Vec3(1, 0, 0);
                Vec3 to = position().add(away.normalize().scale(12)).add(0, 4, 0);
                getMoveControl().setWantedPosition(to.x, to.y, to.z, 1.4);
            }
        }
    }

    // ---------------------------------------------------------------- GeckoLib

    @Override protected List<TimedAttack> attacks() { return List.of(DIVE, SNATCH); }
    @Override protected List<String> extraAnimations() { return List.of("take_off", "screech", "preen"); }
    @Override protected boolean hasHurtAnimation() { return false; } // the model has no hurt flinch
    @Override protected int deathTicks() { return 32; }

    @Override
    protected RawAnimation baseAnimation(AnimationState<? extends CrownfallMob> state) {
        if (isPerched()) return loop("perch");
        return state.isMoving() || isFleeing() || getTarget() != null ? loop("fly") : loop("glide");
    }

    @Override protected SoundEvent getAmbientSound() { return ModSounds.SKY_HARPY_SCREECH.get(); }
    @Override protected SoundEvent getHurtSound(DamageSource source) { return ModSounds.SKY_HARPY_SCREECH.get(); }
    @Override protected SoundEvent getDeathSound() { return ModSounds.SKY_HARPY_CACKLE.get(); }
    @Override public int getAmbientSoundInterval() { return 240; }
}
