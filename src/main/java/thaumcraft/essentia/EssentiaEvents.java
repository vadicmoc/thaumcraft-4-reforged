package thaumcraft.essentia;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLevelEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import thaumcraft.Thaumcraft;

public final class EssentiaEvents {
    private EssentiaEvents() {
    }

    public static void register() {
        ServerLevelEvents.UNLOAD.register((server, level) -> EssentiaHandler.clearLevel(level));
        ServerLifecycleEvents.SERVER_STOPPED.register(server -> EssentiaHandler.clearAll());
    }
}
