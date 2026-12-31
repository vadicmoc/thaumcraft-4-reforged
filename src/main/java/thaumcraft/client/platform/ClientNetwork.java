package thaumcraft.client.platform;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayNetworking;
import net.minecraft.client.Minecraft;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import thaumcraft.platform.ModNetwork;

public final class ClientNetwork {
    private ClientNetwork() {
    }

    public static <T extends CustomPacketPayload> void handle(
        CustomPacketPayload.Type<T> type,
        ModNetwork.Handler<T> handler
    ) {
        ClientPlayNetworking.registerGlobalReceiver(type, (payload, context) -> {
            Minecraft client = context.client();
            client.execute(() -> {
                var player = client.player;
                if (player != null) {
                    handler.handle(payload, player);
                }
            });
        });
    }

    public static void sendToServer(CustomPacketPayload payload) {
        ClientPlayNetworking.send(payload);
    }
}
