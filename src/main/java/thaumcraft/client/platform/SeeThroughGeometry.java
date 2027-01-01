package thaumcraft.client.platform;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.Font;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.rendertype.RenderType;
import net.minecraft.util.FormattedCharSequence;

public final class SeeThroughGeometry {
    private SeeThroughGeometry() {
    }

    public static void submit(SubmitNodeCollector collector, PoseStack poseStack, RenderType renderType, SubmitNodeCollector.CustomGeometryRenderer renderer) {
        collector.submitCustomGeometry(poseStack, renderType, renderer);
    }

    public static void submit(SubmitNodeCollector collector, PoseStack poseStack, RenderType renderType, boolean seeThrough, SubmitNodeCollector.CustomGeometryRenderer renderer) {
        collector.submitCustomGeometry(poseStack, renderType, renderer);
    }

    public static void submitText(SubmitNodeCollector collector, PoseStack poseStack, float x, float y, FormattedCharSequence text, boolean dropShadow, int light, int color) {
        collector.submitText(poseStack, x, y, text, dropShadow, Font.DisplayMode.SEE_THROUGH, light, color, 0, 0);
    }
}
