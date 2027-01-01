package thaumcraft.client.render.device;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import thaumcraft.Thaumcraft;
import thaumcraft.registry.ModBlockEntities;

public final class WardedRenderers {
    private WardedRenderers() {
    }

    public static void register() {
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.HUNGRY_CHEST.get()), HungryChestRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.BRAIN_JAR.get()), BrainJarRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.BANNER.get()), BannerRenderer::new);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("hungry_chest"), WardedSpecialRenderers.HungryChest.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("brain_jar"), WardedSpecialRenderers.BrainJar.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("banner"), WardedSpecialRenderers.Banner.Unbaked.MAP_CODEC);
    }
}
