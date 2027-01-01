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
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, EldritchEntities.ELDRITCH_GOLEM.getId(), EldritchGolemRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, EldritchEntities.ELDRITCH_WARDEN.getId(), EldritchWardenRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, EldritchEntities.CULTIST_LEADER.getId(), CultistLeaderRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, EldritchEntities.TAINTACLE_GIANT.getId(), TaintacleGiantRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, EldritchEntities.CULTIST_PORTAL.getId(), CultistPortalRenderer::new);

        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, EldritchContent.ELDRITCH_BLOCK_ENTITY.getId(), EldritchBlockRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, EldritchContent.ELDRITCH_PORTAL_ENTITY.getId(), EldritchPortalBlockRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, EldritchContent.ELDRITCH_NOTHING_ENTITY.getId(), EldritchNothingRenderer::new);

        ModelLayerRegistry.registerModelLayer(EldritchGolemModel.LAYER, EldritchGolemModel::createBodyLayer);
    }
}
