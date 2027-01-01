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
import thaumcraft.platform.baubles.BaubleMenus;
import thaumcraft.platform.baubles.OpenBaublesPayload;

public final class BaublesClientEvents {
    public static final KeyMapping OPEN_KEY = new KeyMapping("key.thaumcraft.baubles", InputConstants.KEY_B, KeyMapping.Category.INVENTORY);

    private BaublesClientEvents() {
    }

    public static void register() {
        KeyMappingHelper.registerKeyMapping(OPEN_KEY);
        net.minecraft.core.Registry.register(
            net.minecraft.client.core.registries.BuiltInClientRegistries.MENU_SCREEN,
            Thaumcraft.id("baubles"),
            (net.minecraft.client.gui.screens.MenuScreens.ScreenConstructor) (menu, inventory, title) -> new BaublesScreen((thaumcraft.platform.baubles.BaublesMenu) menu, inventory, title)
        );
        ClientTickEvents.END_CLIENT_TICK.register(minecraft -> {
            while (OPEN_KEY.consumeClick()) {
                if (minecraft.player != null && minecraft.gui.screen() == null) {
                    ClientNetwork.sendToServer(new OpenBaublesPayload());
                }
            }
        });
        ScreenEvents.AFTER_INIT.register((client, screen, width, height) -> {
            if (screen instanceof InventoryScreen inventory) {
                Screens.getWidgets(screen).add(new BaublesButton(width / 2 - 88 + 66, height / 2 - 83 + 9, Component.translatable("button.thaumcraft.baubles"), () -> ClientNetwork.sendToServer(new OpenBaublesPayload())));
            } else if (screen instanceof BaublesScreen baubles) {
                Screens.getWidgets(screen).add(new BaublesButton(width / 2 - 88 + 66, height / 2 - 83 + 9, Component.translatable("button.thaumcraft.normal"), () -> {
                    Minecraft minecraft = Minecraft.getInstance();
                    minecraft.player.connection.send(new ServerboundContainerClosePacket(baubles.getMenu().containerId));
                    minecraft.player.containerMenu = minecraft.player.inventoryMenu;
                    minecraft.setScreenAndShow(new InventoryScreen(minecraft.player));
                }));
            }
        });
    }
}
