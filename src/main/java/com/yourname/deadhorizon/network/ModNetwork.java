package com.yourname.deadhorizon.network;

import com.yourname.deadhorizon.DeadHorizon;
import net.minecraft.server.level.ServerPlayer;
import net.minecraftforge.network.NetworkRegistry;
import net.minecraftforge.network.PacketDistributor;
import net.minecraftforge.network.simple.SimpleChannel;

public final class ModNetwork {
    private static final String VERSION = "1";

    public static final SimpleChannel CHANNEL = NetworkRegistry.newSimpleChannel(
            DeadHorizon.id("main"), () -> VERSION, VERSION::equals, VERSION::equals);

    /** Packets are added here from Phase 2 on, each with its own id. */
    public static void register() {
        CHANNEL.messageBuilder(ReloadPacket.class, 0, net.minecraftforge.network.NetworkDirection.PLAY_TO_SERVER)
                .encoder((packet, buf) -> {})
                .decoder(buf -> new ReloadPacket())
                .consumerMainThread(ReloadPacket::handle)
                .add();
        CHANNEL.messageBuilder(ShootPacket.class, 1, net.minecraftforge.network.NetworkDirection.PLAY_TO_SERVER)
                .encoder((packet, buf) -> buf.writeBoolean(packet.aiming()))
                .decoder(buf -> new ShootPacket(buf.readBoolean()))
                .consumerMainThread(ShootPacket::handle)
                .add();
    }

    public static void toServer(Object packet) {
        CHANNEL.sendToServer(packet);
    }

    public static void toPlayer(ServerPlayer player, Object packet) {
        CHANNEL.send(PacketDistributor.PLAYER.with(() -> player), packet);
    }
}
