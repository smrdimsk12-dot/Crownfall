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

/** A goblin slinger's stone: drawn as a flint item, a small thump on hit, gone on any impact. */
public class SlingStone extends ThrowableItemProjectile {
    private float damage = 4;

    public SlingStone(EntityType<? extends SlingStone> type, Level level) {
        super(type, level);
    }

    public SlingStone(Level level, LivingEntity owner, float damage) {
        super(ModEntities.SLING_STONE.get(), owner, level);
        this.damage = damage;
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
            ItemParticleOption p = new ItemParticleOption(ParticleTypes.ITEM, new ItemStack(Items.FLINT));
            for (int i = 0; i < 6; i++) level().addParticle(p, getX(), getY(), getZ(), 0, 0, 0);
        }
    }
}
