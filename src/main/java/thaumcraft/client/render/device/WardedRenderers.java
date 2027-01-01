package thaumcraft.client.render.device;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import thaumcraft.Thaumcraft;
import thaumcraft.registry.ModBlockEntities;

public final class WardedRenderers {
    private WardedRenderers() {
    }

    public static void register() {
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.HUNGRY_CHEST.getId(), HungryChestRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.BRAIN_JAR.getId(), BrainJarRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.BANNER.getId(), BannerRenderer::new);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("hungry_chest"), WardedSpecialRenderers.HungryChest.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("brain_jar"), WardedSpecialRenderers.BrainJar.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("banner"), WardedSpecialRenderers.Banner.Unbaked.MAP_CODEC);
    }
}
