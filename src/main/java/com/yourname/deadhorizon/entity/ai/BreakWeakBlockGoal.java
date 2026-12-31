package com.yourname.deadhorizon.entity.ai;

import com.yourname.deadhorizon.DeadHorizon;
import com.yourname.deadhorizon.config.ModConfigs;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.ai.goal.Goal;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.event.ForgeEventFactory;

public class BreakWeakBlockGoal extends Goal {
    private static final TagKey<Block> BREAKABLE = BlockTags.create(DeadHorizon.id("zombie_breakable"));
    private static final int BREAK_TICKS = 80;

    private final Zombie zombie;
    private BlockPos pos;
    private int progress;

    public BreakWeakBlockGoal(Zombie zombie) {
        this.zombie = zombie;
    }

    @Override
    public boolean canUse() {
        if (!ModConfigs.ZOMBIES_BREAK_BLOCKS.get() || zombie.getTarget() == null
                || !zombie.horizontalCollision
                || !ForgeEventFactory.getMobGriefingEvent(zombie.level(), zombie)) return false;
        BlockPos front = zombie.blockPosition().relative(zombie.getDirection());
        for (BlockPos check : new BlockPos[]{front.above(), front}) {
            if (zombie.level().getBlockState(check).is(BREAKABLE)) {
                pos = check;
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean canContinueToUse() {
        return pos != null && zombie.level().getBlockState(pos).is(BREAKABLE)
                && pos.closerToCenterThan(zombie.position(), 3);
    }

    @Override
    public void start() {
        progress = 0;
    }

    @Override
    public boolean requiresUpdateEveryTick() {
        return true;
    }

    @Override
    public void tick() {
        if (zombie.getRandom().nextInt(10) == 0) zombie.swing(zombie.getUsedItemHand());
        progress++;
        zombie.level().destroyBlockProgress(zombie.getId(), pos, progress * 10 / BREAK_TICKS);
        if (progress >= BREAK_TICKS) zombie.level().destroyBlock(pos, true, zombie);
    }

    @Override
    public void stop() {
        if (pos != null) zombie.level().destroyBlockProgress(zombie.getId(), pos, -1);
        pos = null;
    }
}
