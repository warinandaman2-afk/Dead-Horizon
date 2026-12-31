package com.yourname.deadhorizon.network;

import com.yourname.deadhorizon.item.GunItem;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public class ReloadPacket {
    public static void handle(ReloadPacket packet, Supplier<NetworkEvent.Context> context) {
        ServerPlayer player = context.get().getSender();
        if (player != null) {
            ItemStack stack = player.getMainHandItem();
            if (stack.getItem() instanceof GunItem gun) gun.startReload(player, stack);
        }
        context.get().setPacketHandled(true);
    }
}
