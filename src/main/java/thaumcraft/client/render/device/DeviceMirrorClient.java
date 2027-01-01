package thaumcraft.client.render.device;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import thaumcraft.Thaumcraft;
import thaumcraft.client.screen.HandMirrorScreen;
import thaumcraft.registry.ModBlockEntities;

public final class DeviceMirrorClient {
    private DeviceMirrorClient() {
    }

    public static void register() {
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.MAGIC_MIRROR.get()), MirrorRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.ESSENTIA_MIRROR.get()), MirrorRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.menu(Thaumcraft.id("hand_mirror"), HandMirrorScreen::new);
        Registry.register(BuiltInClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE, Thaumcraft.id("sinister_lodestone_active"), SinisterLodestoneActive.MAP_CODEC);
        ClientTickEvents.END_CLIENT_TICK.register(client -> SinisterNodes.tick(Minecraft.getInstance()));
    }
}
