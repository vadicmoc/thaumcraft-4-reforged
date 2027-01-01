package thaumcraft.client.platform.baubles;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.input.InputWithModifiers;
import net.minecraft.network.chat.Component;

public class BaublesButton extends AbstractButton {
    private final Runnable action;

    public BaublesButton(int x, int y, Component label, Runnable action) {
        super(x, y, 10, 10, label);
        this.action = action;
    }

    @Override
    public void onPress(InputWithModifiers input) {
        thaumcraft.Thaumcraft.LOGGER.info("Baubles GUI button pressed at ({}, {})", getX(), getY());
        action.run();
    }

    @Override
    protected void extractContents(GuiGraphicsExtractor graphics) {
        if (isHovered()) {
            graphics.blit(GuiPipeline.TEXTURED, BaublesScreen.TEXTURE, getX(), getY(), 210.0F, 48.0F, 10, 10, 256, 256);
            graphics.centeredText(Minecraft.getInstance().font, getMessage(), getX() + 5, getY() + getHeight(), -1);
        } else {
            graphics.blit(GuiPipeline.TEXTURED, BaublesScreen.TEXTURE, getX(), getY(), 200.0F, 48.0F, 10, 10, 256, 256);
        }
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput output) {
        defaultButtonNarrationText(output);
    }
}
