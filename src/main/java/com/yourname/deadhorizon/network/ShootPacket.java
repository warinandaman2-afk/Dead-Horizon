package com.yourname.deadhorizon.network;

import com.yourname.deadhorizon.item.GunItem;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.network.NetworkEvent;

import java.util.function.Supplier;

public record ShootPacket(boolean aiming) {
    public static void handle(ShootPacket packet, Supplier<NetworkEvent.Context> context) {
        ServerPlayer player = context.get().getSender();
        if (player != null && !player.isSpectator()) {
            ItemStack stack = player.getMainHandItem();
            if (stack.getItem() instanceof GunItem gun) gun.shoot(player, stack, packet.aiming());
        }
        context.get().setPacketHandled(true);
    }
}
