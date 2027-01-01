package thaumcraft.client.render.device;

import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.util.ARGB;
import thaumcraft.Thaumcraft;
import thaumcraft.registry.ModBlockEntities;
import thaumcraft.registry.ModBlocks;

public final class DeviceRenderers {
    private DeviceRenderers() {
    }

    public static void register() {
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.ARCANE_LAMP.get()), LampNozzleRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.LAMP_OF_GROWTH.get()), LampNozzleRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.LAMP_OF_FERTILITY.get()), LampNozzleRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.CRYSTAL_CLUSTER.get()), CrystalClusterRenderer::new);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("crystal_cluster"), DeviceSpecialRenderers.CrystalCluster.Unbaked.MAP_CODEC);
        BlockColorRegistry.register(
            List.of(BlockTintSources.constant(ARGB.opaque(0x00A000)), BlockTintSources.constant(ARGB.opaque(0xDD11FF))),
            ModBlocks.ARCANE_LEVITATOR.get()
        );
    }
}
