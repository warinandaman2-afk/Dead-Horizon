package com.yourname.deadhorizon.event;

import com.yourname.deadhorizon.DeadHorizon;
import com.yourname.deadhorizon.entity.ai.*;
import com.yourname.deadhorizon.registry.ModEffects;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.monster.ZombifiedPiglin;
import net.minecraft.world.entity.player.Player;
import net.minecraftforge.event.entity.EntityJoinLevelEvent;
import net.minecraftforge.event.entity.living.LivingDamageEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.event.level.ExplosionEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DeadHorizon.MOD_ID)
public final class ZombieEvents {
    @SubscribeEvent
    public static void onJoin(EntityJoinLevelEvent event) {
        if (event.getLevel().isClientSide || !(event.getEntity() instanceof Zombie zombie)
                || zombie instanceof ZombifiedPiglin) return;
        if (!zombie.getPersistentData().contains("dhBreaker")) {
            zombie.getPersistentData().putBoolean("dhBreaker", zombie.getRandom().nextFloat() < 0.35F);
        }
        if (zombie.getPersistentData().getBoolean("dhBreaker")) {
            zombie.goalSelector.addGoal(1, new BreakWeakBlockGoal(zombie));
        }
        zombie.goalSelector.addGoal(1, new HordeGoal(zombie));
        zombie.goalSelector.addGoal(4, new InvestigateGoal(zombie));
    }

    @SubscribeEvent
    public static void onBite(LivingDamageEvent event) {
        if (!(event.getEntity() instanceof Player player) || player.level().isClientSide
                || !(event.getSource().getDirectEntity() instanceof Zombie)
                || event.getAmount() <= 0) return;
        if (player.getRandom().nextFloat() < 0.25F) {
            player.addEffect(new MobEffectInstance(ModEffects.BLEEDING.get(), 600));
        }
        if (player.getRandom().nextFloat() < 0.10F) {
            player.addEffect(new MobEffectInstance(ModEffects.INFECTION.get(),
                    MobEffectInstance.INFINITE_DURATION));
        }
    }

    @SubscribeEvent
    public static void onBreak(BlockEvent.BreakEvent event) {
        if (event.getLevel() instanceof ServerLevel level) Noise.alert(level, event.getPos(), 32);
    }

    @SubscribeEvent
    public static void onPlace(BlockEvent.EntityPlaceEvent event) {
        if (event.getLevel() instanceof ServerLevel level) Noise.alert(level, event.getPos(), 16);
    }

    @SubscribeEvent
    public static void onExplosion(ExplosionEvent.Detonate event) {
        if (event.getLevel() instanceof ServerLevel level) {
            Noise.alert(level, BlockPos.containing(event.getExplosion().getPosition()), 64);
        }
    }
}
