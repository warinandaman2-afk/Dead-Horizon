package com.yourname.deadhorizon.client;

import com.yourname.deadhorizon.DeadHorizon;
import com.yourname.deadhorizon.network.ModNetwork;
import com.yourname.deadhorizon.network.ReloadPacket;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod.EventBusSubscriber(modid = DeadHorizon.MOD_ID, value = Dist.CLIENT)
public final class ClientInput {
    @SubscribeEvent
    public static void tick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        while (ClientSetup.RELOAD.consumeClick()) {
            ModNetwork.toServer(new ReloadPacket());
        }
    }
}
