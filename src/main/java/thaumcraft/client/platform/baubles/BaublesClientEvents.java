package thaumcraft.client.platform.baubles;

import com.mojang.blaze3d.platform.InputConstants;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keymapping.v1.KeyMappingHelper;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.InventoryScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.protocol.game.ServerboundContainerClosePacket;
import thaumcraft.Thaumcraft;
import thaumcraft.client.mixin.ScreenAccessor;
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
            int x = width / 2 + 76;
            int y = height / 2 - 74;
            if (screen instanceof InventoryScreen) {
                Thaumcraft.LOGGER.info("Registering Baubles icon on inventory screen at ({}, {}) with size {}x{}", x, y, width, height);
                ((ScreenAccessor) screen).thaumcraft$addRenderableWidget(new BaublesButton(
                    x, y, Component.translatable("button.thaumcraft.baubles"),
                    () -> ClientNetwork.sendToServer(new OpenBaublesPayload())
                ));
            } else if (screen instanceof BaublesScreen baubles) {
                ((ScreenAccessor) screen).thaumcraft$addRenderableWidget(new BaublesButton(
                    x, y, Component.translatable("button.thaumcraft.normal"),
                    () -> {
                        if (client.player == null) {
                            return;
                        }
                        client.player.connection.send(new ServerboundContainerClosePacket(baubles.getMenu().containerId));
                        client.setScreenAndShow(new InventoryScreen(client.player));
                    }
                ));
            }
        });
    }
}
