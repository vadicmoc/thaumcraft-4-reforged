package thaumcraft.client.render.device;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import thaumcraft.Thaumcraft;
import thaumcraft.registry.ModBlockEntities;

public final class MachineRenderers {
    private MachineRenderers() {
    }

    public static void register() {
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.ARCANE_BORE.get()), ArcaneBoreRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.ARCANE_BORE_BASE.get()), ArcaneBoreBaseRenderer::new);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("arcane_bore_base"), MachineSpecialRenderers.BoreBase.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("arcane_bore"), MachineSpecialRenderers.Bore.Unbaked.MAP_CODEC);
    }
}
