package thaumcraft.client.platform;

import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.blaze3d.pipeline.RenderPipeline;
import java.util.Optional;
import net.minecraft.client.renderer.BindGroupLayouts;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.pipeline.RenderPipelines.EntityParameters;
import net.minecraft.client.renderer.pipeline.RenderPipelines.GuiParameters;
import net.minecraft.client.renderer.pipeline.RenderPipelines.ParticleParameters;
import net.minecraft.client.renderer.pipeline.variant.EntityRenderPipelineVariant;
import net.minecraft.client.renderer.pipeline.variant.GuiRenderPipelineVariant;
import net.minecraft.client.renderer.pipeline.variant.ParticleRenderPipelineVariant;
import thaumcraft.Thaumcraft;

public final class ModRenderPipelines {
    private static RenderPipeline particleBase() {
        return RenderPipelines.particle(new ParticleParameters(ParticleRenderPipelineVariant.TRANSLUCENT, null));
    }

    public static final RenderPipeline ELDRITCH_PORTAL = particleBase().toBuilder()
        .withLocation(Thaumcraft.id("pipeline/eldritch_portal"))
        .withCull(false)
        .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
        .withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, true))
        .build();

    public static final RenderPipeline ELDRITCH_SURFACE = particleBase().toBuilder()
        .withLocation(Thaumcraft.id("pipeline/eldritch_surface"))
        .withCull(false)
        .withColorTargetState(ColorTargetState.DEFAULT)
        .withDepthStencilState(new DepthStencilState(DepthTest.GREATER_THAN_OR_EQUAL, true))
        .build();

    public static final RenderPipeline ADDITIVE_PARTICLE = particleBase().toBuilder()
        .withLocation(Thaumcraft.id("pipeline/additive_particle"))
        .withCull(false)
        .withColorTargetState(new ColorTargetState(BlendFunction.LIGHTNING))
        .withDepthStencilState(new DepthStencilState(DepthTest.GREATER_THAN_OR_EQUAL, false))
        .build();

    public static final RenderPipeline TRANSLUCENT_PARTICLE = particleBase().toBuilder()
        .withLocation(Thaumcraft.id("pipeline/translucent_particle"))
        .withCull(false)
        .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
        .withDepthStencilState(new DepthStencilState(DepthTest.GREATER_THAN_OR_EQUAL, false))
        .build();

    public static final RenderPipeline ADDITIVE_NO_DEPTH = particleBase().toBuilder()
        .withLocation(Thaumcraft.id("pipeline/additive_no_depth"))
        .withCull(false)
        .withColorTargetState(new ColorTargetState(BlendFunction.LIGHTNING))
        .withDepthStencilState(Optional.empty())
        .build();

    public static final RenderPipeline TRANSLUCENT_NO_DEPTH = particleBase().toBuilder()
        .withLocation(Thaumcraft.id("pipeline/translucent_no_depth"))
        .withCull(false)
        .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
        .withDepthStencilState(Optional.empty())
        .build();

    public static final RenderPipeline ENTITY_TRANSLUCENT_NO_DEPTH =
        RenderPipelines.entity(new EntityParameters(EntityRenderPipelineVariant.TRANSLUCENT, null)).toBuilder()
            .withLocation(Thaumcraft.id("pipeline/entity_translucent_no_depth"))
            .withShaderDefine("ALPHA_CUTOUT", 0.1F)
            .withShaderDefine("PER_FACE_LIGHTING")
            .withBindGroupLayout(BindGroupLayouts.SAMPLER1)
            .withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
            .withDepthStencilState(new DepthStencilState(DepthTest.GREATER_THAN_OR_EQUAL, false))
            .withCull(false)
            .build();

    public static final RenderPipeline GUI_ADDITIVE =
        RenderPipelines.gui(new GuiParameters(GuiRenderPipelineVariant.DEFAULT)).toBuilder()
            .withLocation(Thaumcraft.id("pipeline/gui_additive"))
            .withColorTargetState(new ColorTargetState(BlendFunction.LIGHTNING))
            .build();

    public static final RenderPipeline GUI_TEXTURED_ADDITIVE =
        RenderPipelines.gui(new GuiParameters(GuiRenderPipelineVariant.TEXTURED)).toBuilder()
            .withLocation(Thaumcraft.id("pipeline/gui_textured_additive"))
            .withColorTargetState(new ColorTargetState(BlendFunction.LIGHTNING))
            .build();

    private ModRenderPipelines() {
    }
}
