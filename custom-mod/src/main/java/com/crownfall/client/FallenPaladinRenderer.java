package com.crownfall.client;

import com.crownfall.entity.paladin.FallenPaladinEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class FallenPaladinRenderer extends GeoEntityRenderer<FallenPaladinEntity> {
    public FallenPaladinRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new FallenPaladinModel());
        this.shadowRadius = 0.9f;
    }

    @Override
    protected float getDeathMaxRotation(FallenPaladinEntity paladin) {
        return 0; // he kneels and knights the player in the death animation; no vanilla tip-over
    }

    @Override
    public int getPackedOverlay(FallenPaladinEntity paladin, float u, float partialTick) {
        // No red tint during the 7-second death scene; only flash red when hit while alive.
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(paladin.hurtTime > 0 && !paladin.isDeadOrDying()));
    }
}
