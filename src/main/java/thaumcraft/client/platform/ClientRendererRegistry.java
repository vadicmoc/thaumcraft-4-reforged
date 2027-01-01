package thaumcraft.client.platform;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.entity.EntityRendererProvider;
import net.minecraft.core.Registry;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.level.block.entity.BlockEntity;

@SuppressWarnings({"rawtypes", "unchecked"})
public final class ClientRendererRegistry {
    private ClientRendererRegistry() {
    }

    public static <T extends Entity> void entity(Identifier id, EntityRendererProvider<T> provider) {
        Registry.register((Registry) BuiltInClientRegistries.ENTITY_RENDERER, id, provider);
    }

    public static <T extends BlockEntity, S extends BlockEntityRenderState> void blockEntity(
        Identifier id, BlockEntityRendererProvider<T, S> provider
    ) {
        Registry.register((Registry) BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, id, provider);
    }
}
