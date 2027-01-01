package thaumcraft.client.item.armor;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import thaumcraft.item.armor.ArmorEvents;

public final class ArmorClientEvents {
    private ArmorClientEvents() {
    }

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null) {
                ArmorEvents.tickClientPlayer(client.player);
            }
        });
    }
}
