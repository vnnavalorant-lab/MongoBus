package com.mongobus;

import com.mongobus.entity.BusMongoEntity;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.ForgeSpawnEggItem;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;
import net.minecraftforge.event.entity.EntityAttributeCreationEvent;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;
import software.bernie.geckolib.GeckoLib;

@Mod(MongoBusMod.MOD_ID)
public class MongoBusMod {
    public static final String MOD_ID = "mongobus";

    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(Registries.ENTITY_TYPE, MOD_ID);
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, MOD_ID);

    public static final RegistryObject<EntityType<BusMongoEntity>> BUS_MONGO = ENTITIES.register("bus_mongo",
            () -> EntityType.Builder.of(BusMongoEntity::new, MobCategory.MONSTER)
                    .sized(2.5F, 2.8F)
                    .clientTrackingRange(10)
                    .build(MOD_ID + ":bus_mongo"));

    public static final RegistryObject<Item> BUS_MONGO_EGG = ITEMS.register("bus_mongo_spawn_egg",
            () -> new ForgeSpawnEggItem(BUS_MONGO, 0xF2C200, 0x222222, new Item.Properties()));

    public MongoBusMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        GeckoLib.initialize();
        ENTITIES.register(bus);
        ITEMS.register(bus);
        bus.addListener(this::registerAttributes);
        bus.addListener(this::addCreativeItems);
    }

    private void registerAttributes(EntityAttributeCreationEvent event) {
        event.put(BUS_MONGO.get(), BusMongoEntity.createAttributes().build());
    }

    private void addCreativeItems(BuildCreativeModeTabContentsEvent event) {
        if (event.getTabKey() == CreativeModeTabs.SPAWN_EGGS) {
            event.accept(BUS_MONGO_EGG);
        }
    }
}
