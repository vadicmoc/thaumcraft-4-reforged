package thaumcraft.client.platform;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.resources.Identifier;

public final class BrowserDraw {
    private static final Identifier TOAST_BACKGROUND = Identifier.withDefaultNamespace("toast/advancement");

    private BrowserDraw() {
    }

    public static void full(GuiGraphicsExtractor graphics, Identifier texture, int x, int y, int width, int height, int argb) {
        var textureView = Minecraft.getInstance().getTextureManager().getTexture(texture).textureView();
        int textureWidth = textureView.getWidth(0);
        int textureHeight = textureView.getHeight(0);
        graphics.blit(GuiPipeline.TEXTURED, texture, x, y, 0.0F, 0.0F, width, height, textureWidth, textureHeight, textureWidth, textureHeight, argb);
    }

    public static void reversed(GuiGraphicsExtractor graphics, Identifier texture, int x, int y, int width, int height, int u, int v, int textureWidth, int textureHeight) {
        graphics.blit(GuiPipeline.TEXTURED, texture, x, y, (float) u, (float) v, width, height, -width, height, textureWidth, textureHeight, 0xFFFFFFFF);
    }

    public static void toastBackground(GuiGraphicsExtractor graphics, int width, int height) {
        graphics.blitSprite(GuiPipeline.TEXTURED, TOAST_BACKGROUND, 0, 0, width, height);
    }
}
