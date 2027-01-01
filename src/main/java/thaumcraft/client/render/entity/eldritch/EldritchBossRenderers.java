package thaumcraft.client.render.entity.eldritch;

import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import thaumcraft.Thaumcraft;
import thaumcraft.client.render.entity.CultistLeaderRenderer;
import thaumcraft.client.render.entity.taint.TaintacleGiantRenderer;
import thaumcraft.registry.EldritchEntities;
import thaumcraft.registry.EldritchContent;

public final class EldritchBossRenderers {
    private EldritchBossRenderers() {
    }

    public static void register() {
        thaumcraft.client.platform.ClientRendererRegistry.entity(EldritchEntities.ELDRITCH_GOLEM.getId(), EldritchGolemRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(EldritchEntities.ELDRITCH_WARDEN.getId(), EldritchWardenRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(EldritchEntities.CULTIST_LEADER.getId(), CultistLeaderRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(EldritchEntities.TAINTACLE_GIANT.getId(), TaintacleGiantRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(EldritchEntities.CULTIST_PORTAL.getId(), CultistPortalRenderer::new);

        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(EldritchContent.ELDRITCH_BLOCK_ENTITY.getId(), EldritchBlockRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(EldritchContent.ELDRITCH_PORTAL_ENTITY.getId(), EldritchPortalBlockRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(EldritchContent.ELDRITCH_NOTHING_ENTITY.getId(), EldritchNothingRenderer::new);

        ModelLayerRegistry.registerModelLayer(EldritchGolemModel.LAYER, EldritchGolemModel::createBodyLayer);
    }
}
