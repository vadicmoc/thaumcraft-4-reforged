package thaumcraft.client.aspect;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.world.item.ItemStack;
import net.fabricmc.fabric.api.client.screen.v1.ScreenEvents;
import thaumcraft.Thaumcraft;
import thaumcraft.client.ClientConfig;
import thaumcraft.aspect.Aspect;
import thaumcraft.aspect.AspectHelper;
import thaumcraft.aspect.AspectList;

public final class AspectSlotOverlay {
    private AspectSlotOverlay() {
    }

    public static void register() {
        ScreenEvents.BEFORE_INIT.register((client, screen, width, height) -> {
            if (screen instanceof AbstractContainerScreen<?>) {
                ScreenEvents.afterExtract(screen).register(AspectSlotOverlay::onScreenRender);
            }
        });
    }

    private static void onScreenRender(net.minecraft.client.gui.screens.Screen eventScreen, GuiGraphicsExtractor graphics) {
        if (!(eventScreen instanceof AbstractContainerScreen<?> screen)) {
            return;
        }
        if (Minecraft.getInstance().hasShiftDown() == ClientConfig.showTags()) {
            return;
        }
        SlotWidget hovered = ((thaumcraft.mixin.client.AbstractContainerScreenAccessor) screen).thaumcraft$getHoveredSlot();
        if (hovered == null) {
            return;
        }
        var slot = hovered.slot();
        if (slot == null || !slot.hasItem()) {
            return;
        }
        ItemStack stack = slot.getItem();
        if (!AspectVisibility.isScanned(stack)) {
            return;
        }
        AspectList aspects = AspectHelper.getBonusTags(stack, AspectHelper.getObjectTags(stack));
        if (aspects.size() == 0) {
            return;
        }
        graphics.nextStratum();
        int index = 0;
        for (Aspect aspect : aspects.getAspectsSortedAmount()) {
            int x = graphics.mouseX() + 17 + index * 18 - 8;
            int y = graphics.mouseY() + 7 - 33 - 8;
            AspectRenderer.drawBack(graphics, x, y);
            if (AspectVisibility.isKnown(aspect)) {
                AspectRenderer.drawTag(graphics, x, y, aspect, aspects.getAmount(aspect));
            } else {
                AspectRenderer.drawUnknown(graphics, x, y);
            }
            index++;
        }
    }
}
