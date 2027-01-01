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
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.FIREBAT.getId(), FireBatRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.BRAINY_ZOMBIE.getId(), BrainyZombieRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.GIANT_BRAINY_ZOMBIE.getId(), GiantBrainyZombieRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.INHABITED_ZOMBIE.getId(), InhabitedZombieRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.PECH.getId(), PechRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.WISP.getId(), WispRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.THAUMIC_SLIME.getId(), ThaumicSlimeRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.EMBER.getId(), EmberRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.SHOCK_ORB.getId(), ShockOrbRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.GOLEM_ORB.getId(), GolemOrbRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.ASPECT_ORB.getId(), AspectOrbRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.EXPLOSIVE_ORB.getId(), ExplosiveOrbRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.PRIMAL_ORB.getId(), PrimalOrbRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.FROST_SHARD.getId(), FrostShardRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.PECH_BLAST.getId(), NoopRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.ALUMENTUM_PROJECTILE.getId(), AlumentumRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.BOTTLE_TAINT.getId(), BottleTaintRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.FALLING_TAINT.getId(), FallingTaintRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.DART.getId(), DartRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.PRIMAL_ARROW.getId(), PrimalArrowRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.MIND_SPIDER.getId(), thaumcraft.client.render.entity.eldritch.MindSpiderRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.ELDRITCH_GUARDIAN.getId(), thaumcraft.client.render.entity.eldritch.EldritchGuardianRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.ELDRITCH_CRAB.getId(), thaumcraft.client.render.entity.eldritch.EldritchCrabRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.CULTIST_KNIGHT.getId(), CultistKnightRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.CULTIST_CLERIC.getId(), CultistClericRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.ELDRITCH_ORB.getId(), thaumcraft.client.render.entity.eldritch.EldritchOrbRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.TAINT_SPIDER.getId(), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.SPIDER, 0.3F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.TAINTACLE.getId(), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.TENTACLE, 0.5F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.TAINTACLE_TINY.getId(), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.TENTACLE_TINY, 0.2F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.TAINT_SPORE.getId(), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.SPORE, 0.3F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.TAINT_SPORE_SWARMER.getId(), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.SWARMER, 0.7F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.TAINT_SWARM.getId(), NoopRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.TAINTED_CHICKEN.getId(), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.CHICKEN, 0.3F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.TAINTED_COW.getId(), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.COW, 0.7F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.TAINTED_CREEPER.getId(), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.CREEPER, 0.5F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.TAINTED_PIG.getId(), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.PIG, 0.7F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.TAINTED_SHEEP.getId(), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.SHEEP, 0.7F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, ModEntities.TAINTED_VILLAGER.getId(), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.VILLAGER, 0.5F));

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
