package com.mongobus.client;

import com.mongobus.MongoBusMod;
import com.mongobus.entity.BusMongoEntity;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.resources.ResourceLocation;
import software.bernie.geckolib.model.DefaultedEntityGeoModel;
import software.bernie.geckolib.renderer.GeoEntityRenderer;

public class BusMongoRenderer extends GeoEntityRenderer<BusMongoEntity> {
    public BusMongoRenderer(EntityRendererProvider.Context context) {
        super(context, new DefaultedEntityGeoModel<>(new ResourceLocation(MongoBusMod.MOD_ID, "bus_mongo")));
        shadowRadius = 2.0F;
    }

    @Override
    protected float getDeathMaxRotation(BusMongoEntity entity) {
        return 0.0F; // a animação "death" já cuida da queda
    }
}
