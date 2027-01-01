package thaumcraft.client.render.entity.golem;

import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import thaumcraft.Thaumcraft;
import thaumcraft.client.golem.GolemAdvancedProperty;
import thaumcraft.client.golem.GolemHasCoreProperty;
import thaumcraft.client.screen.GolemScreen;
import thaumcraft.client.screen.TravelingTrunkScreen;
import thaumcraft.registry.ModEntities;

public final class GolemClientEvents {
    private GolemClientEvents() {
    }

    public static void register() {
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.GOLEM.get()), GolemRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.TRAVELING_TRUNK.get()), TravelingTrunkRenderer::new);
        Registry.register(BuiltInClientRegistries.ENTITY_RENDERER, net.minecraft.core.registries.BuiltInRegistries.ENTITY_TYPE.getKey(ModEntities.GOLEM_BOBBER.get()), GolemBobberRenderer::new);

        ModelLayerRegistry.registerModelLayer(GolemModelLayers.GOLEM, GolemModelLayers::golem);
        ModelLayerRegistry.registerModelLayer(GolemModelLayers.ACCESSORIES, GolemModelLayers::accessories);
        ModelLayerRegistry.registerModelLayer(GolemModelLayers.MARKER, GolemModelLayers::marker);
        ModelLayerRegistry.registerModelLayer(GolemModelLayers.TRUNK, GolemModelLayers::trunk);

        Registry.register(BuiltInClientRegistries.MENU_SCREEN, Thaumcraft.id("golem"), GolemScreen::new);
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, Thaumcraft.id("traveling_trunk"), TravelingTrunkScreen::new);

        Registry.register(BuiltInClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE, Thaumcraft.id("golem_advanced"), GolemAdvancedProperty.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE, Thaumcraft.id("golem_has_core"), GolemHasCoreProperty.MAP_CODEC);
    }
}
