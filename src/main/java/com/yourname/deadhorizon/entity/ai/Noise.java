package com.yourname.deadhorizon.entity.ai;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.phys.AABB;

public final class Noise {
    public static final String POS = "dhNoisePos";
    public static final String UNTIL = "dhNoiseUntil";

    public static void alert(ServerLevel level, BlockPos source, int radius) {
        for (Zombie zombie : level.getEntitiesOfClass(Zombie.class, new AABB(source).inflate(radius))) {
            remember(zombie, source);
        }
    }

    public static void remember(Zombie zombie, BlockPos source) {
        zombie.getPersistentData().putLong(POS, source.asLong());
        zombie.getPersistentData().putLong(UNTIL, zombie.level().getGameTime() + 400);
    }
}
