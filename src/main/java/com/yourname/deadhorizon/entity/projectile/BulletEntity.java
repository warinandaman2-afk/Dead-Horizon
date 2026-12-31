package com.yourname.deadhorizon.entity.projectile;

import com.yourname.deadhorizon.registry.ModEntities;
import com.yourname.deadhorizon.registry.ModItems;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ThrowableItemProjectile;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.EntityHitResult;

public class BulletEntity extends ThrowableItemProjectile {
    private float damage = 5.0F;

    public BulletEntity(EntityType<? extends BulletEntity> type, Level level) {
        super(type, level);
    }

    public BulletEntity(LivingEntity shooter, Level level, float damage) {
        super(ModEntities.BULLET.get(), shooter, level);
        this.damage = damage;
    }

    @Override
    protected Item getDefaultItem() {
        return ModItems.PISTOL_AMMO.get();
    }

    @Override
    protected float getGravity() {
        return 0.01F;
    }

    @Override
    public void tick() {
        super.tick();
        if (!level().isClientSide && tickCount > 40) discard();
    }

    @Override
    protected void onHitEntity(EntityHitResult hit) {
        if (level().isClientSide) return;
        hit.getEntity().invulnerableTime = 0;
        hit.getEntity().hurt(damageSources().thrown(this, getOwner()), damage);
        discard();
    }

    @Override
    protected void onHitBlock(BlockHitResult hit) {
        super.onHitBlock(hit);
        if (level() instanceof ServerLevel server) {
            server.sendParticles(ParticleTypes.SMOKE, hit.getLocation().x, hit.getLocation().y,
                    hit.getLocation().z, 4, 0.05, 0.05, 0.05, 0.01);
            discard();
        }
    }
}
