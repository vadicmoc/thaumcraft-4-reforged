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
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.FIREBAT.get()), FireBatRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.BRAINY_ZOMBIE.get()), BrainyZombieRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.GIANT_BRAINY_ZOMBIE.get()), GiantBrainyZombieRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.INHABITED_ZOMBIE.get()), InhabitedZombieRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.PECH.get()), PechRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.WISP.get()), WispRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.THAUMIC_SLIME.get()), ThaumicSlimeRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.EMBER.get()), EmberRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.SHOCK_ORB.get()), ShockOrbRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.GOLEM_ORB.get()), GolemOrbRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.ASPECT_ORB.get()), AspectOrbRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.EXPLOSIVE_ORB.get()), ExplosiveOrbRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.PRIMAL_ORB.get()), PrimalOrbRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.FROST_SHARD.get()), FrostShardRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.PECH_BLAST.get()), NoopRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.ALUMENTUM_PROJECTILE.get()), AlumentumRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.BOTTLE_TAINT.get()), BottleTaintRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.FALLING_TAINT.get()), FallingTaintRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.DART.get()), DartRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.PRIMAL_ARROW.get()), PrimalArrowRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.MIND_SPIDER.get()), thaumcraft.client.render.entity.eldritch.MindSpiderRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.ELDRITCH_GUARDIAN.get()), thaumcraft.client.render.entity.eldritch.EldritchGuardianRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.ELDRITCH_CRAB.get()), thaumcraft.client.render.entity.eldritch.EldritchCrabRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.CULTIST_KNIGHT.get()), CultistKnightRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.CULTIST_CLERIC.get()), CultistClericRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.ELDRITCH_ORB.get()), thaumcraft.client.render.entity.eldritch.EldritchOrbRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINT_SPIDER.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.SPIDER, 0.3F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINTACLE.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.TENTACLE, 0.5F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINTACLE_TINY.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.TENTACLE_TINY, 0.2F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINT_SPORE.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.SPORE, 0.3F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINT_SPORE_SWARMER.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.SWARMER, 0.7F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINT_SWARM.get()), NoopRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINTED_CHICKEN.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.CHICKEN, 0.3F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINTED_COW.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.COW, 0.7F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINTED_CREEPER.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.CREEPER, 0.5F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINTED_PIG.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.PIG, 0.7F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINTED_SHEEP.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.SHEEP, 0.7F));
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TAINTED_VILLAGER.get()), thaumcraft.client.render.entity.taint.TaintMobRenderer.provider(thaumcraft.client.render.entity.taint.TaintEntityModel.Kind.VILLAGER, 0.5F));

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
