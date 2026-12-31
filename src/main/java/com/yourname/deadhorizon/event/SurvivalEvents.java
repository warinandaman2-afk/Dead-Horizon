package com.yourname.deadhorizon.event;

import com.yourname.deadhorizon.DeadHorizon;
import com.yourname.deadhorizon.entity.ai.Noise;
import com.yourname.deadhorizon.registry.ModEffects;
import net.minecraft.ChatFormatting;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.alchemy.PotionUtils;
import net.minecraft.world.item.alchemy.Potions;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.entity.living.LivingEntityUseItemEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DeadHorizon.MOD_ID)
public final class SurvivalEvents {
    private static final String THIRST = "dhThirst";
    private static final String SICK = "dhSickTicks";

    @SubscribeEvent
    public static void onTick(TickEvent.PlayerTickEvent event) {
        if (event.phase != TickEvent.Phase.END || !(event.player instanceof ServerPlayer player)
                || player.isCreative() || player.isSpectator() || !player.isAlive()) return;
        CompoundTag data = player.getPersistentData();
        if (!data.contains(THIRST)) data.putInt(THIRST, 100);

        if (player.isSprinting() && player.tickCount % 20 == 0) {
            Noise.alert(player.serverLevel(), player.blockPosition(), 24);
        }

        // Thirst: empties in about 20 minutes, twice as fast while sprinting.
        int interval = player.isSprinting() ? 120 : 240;
        if (player.tickCount % interval == 0) {
            data.putInt(THIRST, Math.max(0, data.getInt(THIRST) - 1));
        }
        int thirst = data.getInt(THIRST);
        if (player.tickCount % 100 == 0 && thirst <= 30) {
            player.displayClientMessage(Component.translatable("message.deadhorizon.thirst", thirst)
                    .withStyle(ChatFormatting.AQUA), true);
            if (thirst <= 10) {
                player.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SLOWDOWN, 120));
            }
            if (thirst == 0) player.hurt(player.damageSources().starve(), 1.0F);
        }

        // Infection starts doing damage after five minutes without antibiotics.
        if (player.hasEffect(ModEffects.INFECTION.get())) {
            int sick = data.getInt(SICK) + 1;
            data.putInt(SICK, sick);
            if (sick > 6000 && sick % 100 == 0) {
                player.hurt(player.damageSources().magic(), 1.0F);
            }
        } else {
            data.putInt(SICK, 0);
        }
    }

    @SubscribeEvent
    public static void onDrink(LivingEntityUseItemEvent.Finish event) {
        if (event.getEntity() instanceof ServerPlayer player && event.getItem().is(Items.POTION)
                && PotionUtils.getPotion(event.getItem()) == Potions.WATER) {
            CompoundTag data = player.getPersistentData();
            int thirst = data.contains(THIRST) ? data.getInt(THIRST) : 100;
            data.putInt(THIRST, Math.min(100, thirst + 35));
        }
    }
}
