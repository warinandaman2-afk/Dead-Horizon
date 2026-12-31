package com.yourname.deadhorizon.registry;

import com.yourname.deadhorizon.DeadHorizon;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, DeadHorizon.MOD_ID);
}
