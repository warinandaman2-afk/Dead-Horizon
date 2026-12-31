package com.yourname.deadhorizon.entity.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.LightLayer;

import java.util.EnumSet;

/** Walks toward the last noise heard, or toward lit places at night. */
public class InvestigateGoal extends Goal {
    private final Zombie zombie;

    public InvestigateGoal(Zombie zombie) {
        this.zombie = zombie;
        setFlags(EnumSet.of(Flag.MOVE));
    }

    @Override
    public boolean canUse() {
        if (zombie.getTarget() != null) return false;
        if (zombie.level().isNight() && zombie.getRandom().nextInt(60) == 0) lookForLight();
        return hasNoise();
    }

    private boolean hasNoise() {
        return zombie.getPersistentData().getLong(Noise.UNTIL) > zombie.level().getGameTime()
                && !destination().closerThan(zombie.blockPosition(), 3);
    }

    private void lookForLight() {
        for (int i = 0; i < 24; i++) {
            BlockPos pos = zombie.blockPosition().offset(
                    zombie.getRandom().nextInt(41) - 20,
                    zombie.getRandom().nextInt(7) - 3,
                    zombie.getRandom().nextInt(41) - 20);
            if (zombie.level().getBrightness(LightLayer.BLOCK, pos) >= 11) {
                Noise.remember(zombie, pos);
                return;
            }
        }
    }

    private BlockPos destination() {
        return BlockPos.of(zombie.getPersistentData().getLong(Noise.POS));
    }

    @Override
    public boolean canContinueToUse() {
        return zombie.getTarget() == null && hasNoise();
    }

    @Override
    public void tick() {
        if (zombie.getNavigation().isDone() || zombie.tickCount % 20 == 0) {
            BlockPos p = destination();
            zombie.getNavigation().moveTo(p.getX() + 0.5, p.getY(), p.getZ() + 0.5, 1.0);
        }
    }

    @Override
    public void stop() {
        zombie.getNavigation().stop();
    }
}
