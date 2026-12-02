package com.crownfall.client;

import com.crownfall.entity.lord.BanditLordEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.client.renderer.texture.OverlayTexture;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class BanditLordRenderer extends GeoEntityRenderer<BanditLordEntity> {
    public BanditLordRenderer(EntityRendererProvider.Context ctx) {
        super(ctx, new BanditLordModel());
        this.shadowRadius = 1.0f;
    }

    @Override
    protected float getDeathMaxRotation(BanditLordEntity lord) {
        return 0; // he kneels in the death animation; no vanilla tip-over
    }

    @Override
    public int getPackedOverlay(BanditLordEntity lord, float u, float partialTick) {
        // No red tint during the 6-second death scene; only flash red when hit while alive.
        return OverlayTexture.pack(OverlayTexture.u(u), OverlayTexture.v(lord.hurtTime > 0 && !lord.isDeadOrDying()));
    }
}
