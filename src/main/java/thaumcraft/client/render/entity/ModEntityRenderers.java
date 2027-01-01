package thaumcraft.client.render.entity;

import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.entity.NoopRenderer;
import net.minecraft.core.Registry;
import thaumcraft.registry.ModEntities;

public final class ModEntityRenderers {
    private ModEntityRenderers() {
    }

    public static void register() {
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.FIREBAT.get()), FireBatRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.BRAINY_ZOMBIE.get()), BrainyZombieRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.GIANT_BRAINY_ZOMBIE.get()), GiantBrainyZombieRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.INHABITED_ZOMBIE.get()), InhabitedZombieRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.PECH.get()), PechRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.WISP.get()), WispRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.THAUMIC_SLIME.get()), ThaumicSlimeRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.EMBER.get()), EmberRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.SHOCK_ORB.get()), ShockOrbRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.GOLEM_ORB.get()), GolemOrbRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.ASPECT_ORB.get()), AspectOrbRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.EXPLOSIVE_ORB.get()), ExplosiveOrbRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.PRIMAL_ORB.get()), PrimalOrbRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.FROST_SHARD.get()), FrostShardRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.PECH_BLAST.get()), NoopRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.ALUMENTUM_PROJECTILE.get()), AlumentumRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.BOTTLE_TAINT.get()), BottleTaintRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.FALLING_TAINT.get()), FallingTaintRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.DART.get()), DartRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.PRIMAL_ARROW.get()), PrimalArrowRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.MIND_SPIDER.get()), thaumcraft.client.render.entity.eldritch.MindSpiderRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.ELDRITCH_GUARDIAN.get()), thaumcraft.client.render.entity.eldritch.EldritchGuardianRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.ELDRITCH_CRAB.get()), thaumcraft.client.render.entity.eldritch.EldritchCrabRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.CULTIST_KNIGHT.get()), CultistKnightRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.CULTIST_CLERIC.get()), CultistClericRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.ELDRITCH_ORB.get()), thaumcraft.client.render.entity.eldritch.EldritchOrbRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINT_SPIDER.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.SPIDER, 0.3F));
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINTACLE.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.TENTACLE, 0.5F));
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINTACLE_TINY.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.TENTACLE_TINY, 0.2F));
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINT_SPORE.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.SPORE, 0.3F));
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINT_SPORE_SWARMER.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.SWARMER, 0.7F));
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINT_SWARM.get()), NoopRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINTED_CHICKEN.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.CHICKEN, 0.3F));
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINTED_COW.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.COW, 0.7F));
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINTED_CREEPER.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.CREEPER, 0.5F));
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINTED_PIG.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.PIG, 0.7F));
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINTED_SHEEP.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.SHEEP, 0.7F));
        thaumcraft.client.platform.ClientRendererRegistry.entity(net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINTED_VILLAGER.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.VILLAGER, 0.5F));

        ModelLayerRegistry.registerModelLayer(FireBatModel.LAYER, FireBatModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(thaumcraft.client.render.entity.PechModel.LAYER, thaumcraft.client.render.entity.PechModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(thaumcraft.client.render.entity.eldritch.EldritchGuardianModel.LAYER, thaumcraft.client.render.entity.eldritch.EldritchGuardianModel::createBodyLayer);
        ModelLayerRegistry.registerModelLayer(thaumcraft.client.render.entity.eldritch.EldritchCrabModel.LAYER, thaumcraft.client.render.entity.eldritch.EldritchCrabModel::createBodyLayer);
        for (var kind : thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.values()) {
            ModelLayerRegistry.registerModelLayer(kind.layer(), () -> thaumcraft.client.render.entity.taint.TaintEntityModel.createLayer(kind));
        }
        ModelLayerRegistry.registerModelLayer(thaumcraft.client.render.entity.taint.TaintSheepFurModel.LAYER, thaumcraft.client.render.entity.taint.TaintSheepFurModel::createLayer);
        ModelLayerRegistry.registerModelLayer(thaumcraft.client.render.entity.taint.TaintSwarmerSporeModel.LAYER, thaumcraft.client.render.entity.taint.TaintSwarmerSporeModel::createLayer);
    }
}
