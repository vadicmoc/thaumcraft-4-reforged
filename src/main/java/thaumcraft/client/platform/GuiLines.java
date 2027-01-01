package thaumcraft.client.platform;

import net.minecraft.client.gui.GuiGraphicsExtractor;

public final class GuiLines {
    private static final float LINE_WIDTH = 3.0F;

    private GuiLines() {
    }

    public static void strip(GuiGraphicsExtractor graphics, float[] xs, float[] ys, int[] colors, boolean additive) {
        if (xs.length < 2 || ys.length != xs.length || colors.length != xs.length) {
            return;
        }

        float radius = LINE_WIDTH * 0.5F;
        for (int index = 0; index < xs.length - 1; index++) {
            float x0 = xs[index];
            float y0 = ys[index];
            float x1 = xs[index + 1];
            float y1 = ys[index + 1];
            float dx = x1 - x0;
            float dy = y1 - y0;
            int steps = Math.max(1, (int) Math.ceil(Math.max(Math.abs(dx), Math.abs(dy)) * 1.5F));
            int color = colors[index];
            for (int step = 0; step <= steps; step++) {
                float progress = step / (float) steps;
                int x = Math.round(x0 + dx * progress);
                int y = Math.round(y0 + dy * progress);
                graphics.fill(
                    (int) Math.floor(x - radius),
                    (int) Math.floor(y - radius),
                    (int) Math.ceil(x + radius),
                    (int) Math.ceil(y + radius),
                    color
                );
            }
        }
    }
}
