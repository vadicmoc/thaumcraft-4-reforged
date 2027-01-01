package thaumcraft.client.platform;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.RenderPipelines.EntityParameters;
import net.minecraft.client.renderer.pipeline.RenderPipelines.GuiParameters;
import net.minecraft.client.renderer.pipeline.RenderPipelines.ParticleParameters;
import net.minecraft.client.renderer.pipeline.variant.EntityRenderPipelineVariant;
import net.minecraft.client.renderer.pipeline.variant.GuiRenderPipelineVariant;
import net.minecraft.client.renderer.pipeline.variant.ParticleRenderPipelineVariant;

public final class ModRenderPipelines {
    private static RenderPipeline particle(ParticleRenderPipelineVariant variant) {
        return RenderPipelines.particle(new ParticleParameters(variant, null));
    }

    public static final RenderPipeline ELDRITCH_PORTAL = particle(ParticleRenderPipelineVariant.TRANSLUCENT);
    public static final RenderPipeline ELDRITCH_SURFACE = particle(ParticleRenderPipelineVariant.TRANSLUCENT);
    public static final RenderPipeline ADDITIVE_PARTICLE = particle(ParticleRenderPipelineVariant.OPAQUE);
    public static final RenderPipeline TRANSLUCENT_PARTICLE = particle(ParticleRenderPipelineVariant.TRANSLUCENT);
    public static final RenderPipeline ADDITIVE_NO_DEPTH = ADDITIVE_PARTICLE;
    public static final RenderPipeline TRANSLUCENT_NO_DEPTH = TRANSLUCENT_PARTICLE;
    public static final RenderPipeline ENTITY_TRANSLUCENT_NO_DEPTH =
        RenderPipelines.entity(new EntityParameters(EntityRenderPipelineVariant.TRANSLUCENT, null));
    public static final GuiPipeline GUI_ADDITIVE =
        GuiPipeline.of(() -> RenderPipelines.gui(new GuiParameters(GuiRenderPipelineVariant.DEFAULT)));
    public static final GuiPipeline GUI_TEXTURED_ADDITIVE =
        GuiPipeline.of(() -> RenderPipelines.gui(new GuiParameters(GuiRenderPipelineVariant.TEXTURED)));

    private ModRenderPipelines() {
    }
}
