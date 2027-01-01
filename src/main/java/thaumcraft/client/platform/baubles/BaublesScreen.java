package thaumcraft.client.platform.baubles;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.gui.screens.inventory.EffectsInInventory;
import net.minecraft.client.input.KeyEvent;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import thaumcraft.Thaumcraft;
import thaumcraft.platform.baubles.BaublesMenu;

public class BaublesScreen extends AbstractContainerScreen<BaublesMenu> {
    public static final Identifier TEXTURE = Thaumcraft.id("textures/gui/baubles/expanded_inventory.png");

    private final EffectsInInventory effects;

    public BaublesScreen(BaublesMenu menu, Inventory inventory, Component title) {
        super(menu, inventory, title, 176, 166);
        this.effects = new EffectsInInventory(this);
    }

    @Override
    public boolean showsActiveEffects() {
        return effects.canSeeEffects();
    }

    @Override
    public void extractRenderState(GuiGraphicsExtractor graphics) {
        effects.extractRenderState(graphics);
        super.extractRenderState(graphics);
    }

    @Override
    public void extractBackground(GuiGraphicsExtractor graphics) {
        super.extractBackground(graphics);
        graphics.blit(GuiPipeline.TEXTURED, TEXTURE, leftPos, topPos, 0.0F, 0.0F, imageWidth, imageHeight, 256, 256);
        for (int index = BaublesMenu.ARMOR_START; index < BaublesMenu.BAUBLE_END; index++) {
            Slot slot = menu.slots.get(index);
            if (index < BaublesMenu.ARMOR_END || slot.hasItem()) {
                graphics.blit(GuiPipeline.TEXTURED, TEXTURE, leftPos + slot.x, topPos + slot.y, 200.0F, 0.0F, 16, 16, 256, 256);
            }
        }
        // The player preview is rendered by the vanilla inventory screen renderer in 26.4.
    }

    @Override
    protected void extractLabels(GuiGraphicsExtractor graphics) {
        graphics.text(font, Component.translatable("container.crafting"), 106, 16, -12566464, false);
    }

    @Override
    public boolean keyPressed(KeyEvent event) {
        if (BaublesClientEvents.OPEN_KEY.matches(event)) {
            onClose();
            return true;
        }
        return super.keyPressed(event);
    }
}
