package thaumcraft.platform;

import net.minecraft.server.level.ServerPlayer;

public final class FlightGuard {
    private FlightGuard() {
    }

    public static void reset(ServerPlayer player) {
        ((thaumcraft.mixin.ServerGamePacketListenerAccessor) player.connection).thaumcraft$setAboveGroundTickCount(0);
    }
}
