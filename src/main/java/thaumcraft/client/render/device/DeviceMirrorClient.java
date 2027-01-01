package thaumcraft.client.render.device;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import thaumcraft.Thaumcraft;
import thaumcraft.client.screen.HandMirrorScreen;
import thaumcraft.registry.ModBlockEntities;

public final class DeviceMirrorClient {
    private DeviceMirrorClient() {
    }

    public static void register() {
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.MAGIC_MIRROR.getId(), MirrorRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.ESSENTIA_MIRROR.getId(), MirrorRenderer::new);
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, Thaumcraft.id("hand_mirror"), HandMirrorScreen::new);
        Registry.register(BuiltInClientRegistries.CONDITIONAL_ITEM_MODEL_PROPERTY_TYPE, Thaumcraft.id("sinister_lodestone_active"), SinisterLodestoneActive.MAP_CODEC);
        ClientTickEvents.END_CLIENT_TICK.register(client -> SinisterNodes.tick(Minecraft.getInstance()));
    }
}
