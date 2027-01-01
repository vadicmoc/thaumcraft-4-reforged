package thaumcraft.research;

import net.fabricmc.fabric.api.entity.event.v1.ServerEntityLevelChangeEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;

public final class ResearchEvents {
    private ResearchEvents() {
    }

    public static void register() {
        ServerPlayerEvents.JOIN.register(ResearchEvents::onLogin);
        ServerPlayerEvents.AFTER_RESPAWN.register((oldPlayer, newPlayer, alive) -> Knowledge.sync(newPlayer));
        ServerEntityLevelChangeEvents.AFTER_PLAYER_CHANGE_LEVEL.register((player, origin, destination) -> Knowledge.sync(player));
    }

    private static void onLogin(net.minecraft.server.level.ServerPlayer player) {
        if (!Knowledge.get(player).isStarted()) {
            ResearchManager.grantStartingPool(player);
        }
        ResearchManager.grantAutoUnlock(player);
        Knowledge.sync(player);
    }
}
