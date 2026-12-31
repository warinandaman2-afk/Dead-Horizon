package com.yourname.deadhorizon.entity.ai;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Zombie;

/** Shares targets with nearby zombies, and lets them pile up to climb. */
public class HordeGoal extends Goal {
    private final Zombie zombie;

    public HordeGoal(Zombie zombie) {
        this.zombie = zombie;
    }

    @Override
    public boolean canUse() {
        return zombie.getTarget() != null;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        LivingEntity target = zombie.getTarget();
        if (target == null) return;
        if (zombie.tickCount % 40 == 0) {
            for (Zombie other : zombie.level().getEntitiesOfClass(Zombie.class,
                    zombie.getBoundingBox().inflate(16))) {
                if (other.getTarget() == null) Noise.remember(other, target.blockPosition());
            }
        }
        if (zombie.horizontalCollision && target.getY() > zombie.getY() + 1
                && !zombie.level().getEntitiesOfClass(Zombie.class,
                        zombie.getBoundingBox().inflate(0.4), z -> z != zombie).isEmpty()) {
            zombie.setDeltaMovement(zombie.getDeltaMovement().x, 0.22, zombie.getDeltaMovement().z);
        }
    }
}
