package com.crownfall.entity.goblin;

import com.crownfall.registry.ModEntities;
import net.minecraft.core.particles.ItemParticleOption;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.EntityHitResult;
import net.minecraft.world.phys.HitResult;

/**
 * A thrown shot: a goblin's sling stone (flint), a thornling's thorn spit, a troll's boulder. Drawn as its
 * item (setItem), deals a fixed damage to what it hits, gone on any impact.
 */
public class SlingStone extends ThrowableItemProjectile {
    private float damage = 4;

    public SlingStone(EntityType<? extends SlingStone> type, Level level) {
        super(type, level);
    }

    public SlingStone(Level level, LivingEntity owner, float damage) {
        super(ModEntities.SLING_STONE.get(), owner, level);
        this.damage = damage;
    }

    public SlingStone(Level level, LivingEntity owner, float damage, ItemStack look) {
        this(level, owner, damage);
        setItem(look);
    }

    /** Throws a shot from the mob at the target's middle with a little arc. */
    public static SlingStone throwAt(LivingEntity from, LivingEntity target, float damage, ItemStack look, float speed, float spread) {
        SlingStone s = new SlingStone(from.level(), from, damage, look);
        double dx = target.getX() - from.getX();
        double dz = target.getZ() - from.getZ();
        double dy = target.getY(0.4) - s.getY();
        double flat = Math.sqrt(dx * dx + dz * dz);
        s.shoot(dx, dy + flat * 0.12, dz, speed, spread);
        from.level().addFreshEntity(s);
        return s;
    }

    @Override
    protected Item getDefaultItem() {
        return Items.FLINT;
    }

    @Override
    protected void onHitEntity(EntityHitResult hit) {
        super.onHitEntity(hit);
        hit.getEntity().hurt(damageSources().thrown(this, getOwner()), damage);
    }

    @Override
    protected void onHit(HitResult hit) {
        super.onHit(hit);
        if (!level().isClientSide) {
            level().broadcastEntityEvent(this, (byte) 3);
            discard();
        }
    }

    @Override
    public void handleEntityEvent(byte id) {
        if (id == 3) {
            ItemParticleOption p = new ItemParticleOption(ParticleTypes.ITEM, getItem());
            for (int i = 0; i < 6; i++) level().addParticle(p, getX(), getY(), getZ(), 0, 0, 0);
        }
    }
}
