package thaumcraft.client.platform.baubles;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.fabricmc.fabric.api.client.screen.v1.Screens;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import thaumcraft.Thaumcraft;
import thaumcraft.client.platform.ClientNetwork;
import thaumcraft.platform.baubles.BaublesMenu;
import thaumcraft.platform.baubles.OpenBaublesPayload;

public final class BaublesClientEvents {
    public static final KeyMapping OPEN_KEY = new KeyMapping("key.thaumcraft.baubles", InputConstants.KEY_B, KeyMapping.Category.INVENTORY);

    private BaublesClientEvents() {
    }

    public static void register() {
        KeyMappingHelper.registerKeyMapping(OPEN_KEY);
        thaumcraft.client.platform.ClientRendererRegistry.menu(
            Thaumcraft.id("baubles"),
            (net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor<BaublesMenu, BaublesScreen>) BaublesScreen::new
        );
        ClientTickEvents.END_CLIENT_TICK.register(minecraft -> {
            while (OPEN_KEY.consumeClick()) {
                if (minecraft.player != null && minecraft.gui.screen() == null) {
                    ClientNetwork.sendToServer(new OpenBaublesPayload());
                }
            }
        });
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (screen instanceof InventoryScreen) {
                Screens.getWidgets(screen).add(new BaublesButton(width / 2 - 88 + 66, height / 2 - 83 + 9, Component.translatable("button.thaumcraft.baubles"), () -> ClientNetwork.sendToServer(new OpenBaublesPayload())));
            } else if (screen instanceof BaublesScreen baubles) {
                Screens.getWidgets(screen).add(new BaublesButton(width / 2 - 88 + 66, height / 2 - 83 + 9, Component.translatable("button.thaumcraft.normal"), () -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    if (minecraft.player == null) {
                        return;
                    }
                    // Let the server restore the inventory menu when it receives
                    // the close packet. Do not replace containerMenu locally:
                    // that creates a client/server menu-id mismatch.
                    minecraft.player.connection.send(new ServerboundContainerClosePacket(baubles.getMenu().containerId));
                    minecraft.setScreenAndShow(new InventoryScreen(minecraft.player));
                }));
            }
        });
    }
}
