package com.crownfall.portal;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.util.ITeleporter;

import java.util.function.Function;

/** Puts the traveller at an exact spot (the arrival hall is built before they go). */
public record PortalTeleporter(double x, double y, double z, float yRot) implements ITeleporter {
    @Override
    public Entity placeEntity(Entity entity, ServerLevel current, ServerLevel destination, float yaw, Function<Boolean, Entity> repositionEntity) {
        Entity moved = repositionEntity.apply(false);
        moved.moveTo(x, y, z, yRot, 0.0f);
        moved.setDeltaMovement(Vec3.ZERO);
        moved.fallDistance = 0.0f;
        return moved;
    }
}
