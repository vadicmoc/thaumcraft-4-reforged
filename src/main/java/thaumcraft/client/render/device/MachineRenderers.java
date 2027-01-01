package thaumcraft.client.render.device;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import thaumcraft.Thaumcraft;
import thaumcraft.registry.ModBlockEntities;

public final class MachineRenderers {
    private MachineRenderers() {
    }

    public static void register() {
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.ARCANE_BORE.getId(), ArcaneBoreRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.ARCANE_BORE_BASE.getId(), ArcaneBoreBaseRenderer::new);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("arcane_bore_base"), MachineSpecialRenderers.BoreBase.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("arcane_bore"), MachineSpecialRenderers.Bore.Unbaked.MAP_CODEC);
    }
}
