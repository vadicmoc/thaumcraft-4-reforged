package thaumcraft.client.render;

import net.fabricmc.fabric.api.client.rendering.v1.hud.HudElementRegistry;
import net.fabricmc.fabric.api.client.rendering.v1.hud.VanillaHudElements;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.Minecraft;
import net.minecraft.core.Registry;
import thaumcraft.Thaumcraft;
import thaumcraft.client.hud.GearHud;
import thaumcraft.client.hud.SanityHud;
import thaumcraft.client.hud.WandHud;
import thaumcraft.client.wand.FocusRadial;

public final class ItemRenderers {
    private ItemRenderers() {
    }

    public static void register() {
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("wand"), WandSpecialRenderer.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("aura_node"), NodeItemRenderer.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("node_jar"), NodeJarItemRenderer.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("thaumometer"), ThaumometerItemRenderer.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("filled_jar"), EssentiaSpecialRenderers.FilledJar.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("centrifuge"), EssentiaSpecialRenderers.Centrifuge.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("essentia_crystallizer"), EssentiaSpecialRenderers.Crystallizer.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("essentia_reservoir"), EssentiaSpecialRenderers.Reservoir.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("tube_valve"), EssentiaSpecialRenderers.TubeValve.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("alembic"), AlchemySpecialRenderers.Alembic.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("flux_scrubber"), AlchemySpecialRenderers.FluxScrubber.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("arcane_bellows"), AlchemySpecialRenderers.Bellows.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.ITEM_MODEL_TYPE, Thaumcraft.id("special_owner"), OwnerSpecialModel.Unbaked.MAP_CODEC);

        HudElementRegistry.attachElementAfter(VanillaHudElements.HOTBAR, Thaumcraft.id("wand_hud"), graphics -> WandHud.render(graphics, Minecraft.getInstance().getDeltaTracker()));
        HudElementRegistry.attachElementAfter(VanillaHudElements.HOTBAR, Thaumcraft.id("sanity_hud"), graphics -> SanityHud.render(graphics, Minecraft.getInstance().getDeltaTracker()));
        HudElementRegistry.attachElementAfter(VanillaHudElements.HEALTH_BAR, Thaumcraft.id("gear_hud"), graphics -> GearHud.render(graphics, Minecraft.getInstance().getDeltaTracker()));
        HudElementRegistry.attachElementAfter(VanillaHudElements.HOTBAR, Thaumcraft.id("focus_radial"), graphics -> FocusRadial.render(graphics, Minecraft.getInstance().getDeltaTracker()));
    }
}
