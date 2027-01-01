package thaumcraft.vis;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLevelEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;

public final class VisNetEvents {
    private VisNetEvents() {
    }

    public static void register() {
        ServerLevelEvents.UNLOAD.register((server, level) -> VisNet.clearLevel(level.dimension()));
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> VisNet.clearAll());
    }
}
