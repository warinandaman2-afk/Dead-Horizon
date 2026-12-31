package com.yourname.deadhorizon.registry;

import com.yourname.deadhorizon.DeadHorizon;
import net.minecraft.world.entity.EntityType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public final class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITIES =
            DeferredRegister.create(ForgeRegistries.ENTITY_TYPES, DeadHorizon.MOD_ID);

    public static final net.minecraftforge.registries.RegistryObject<EntityType<com.yourname.deadhorizon.entity.projectile.BulletEntity>> BULLET =
            ENTITIES.register("bullet", () -> EntityType.Builder
                    .<com.yourname.deadhorizon.entity.projectile.BulletEntity>of(
                            com.yourname.deadhorizon.entity.projectile.BulletEntity::new,
                            net.minecraft.world.entity.MobCategory.MISC)
                    .sized(0.2F, 0.2F).clientTrackingRange(8).updateInterval(1)
                    .build("bullet"));
}
