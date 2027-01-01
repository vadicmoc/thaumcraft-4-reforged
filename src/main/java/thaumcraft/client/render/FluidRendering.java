package thaumcraft.client.render;

import net.fabricmc.fabric.api.client.render.fluid.v1.FluidRenderingRegistry;
import net.minecraft.client.renderer.block.FluidModel;
import net.minecraft.client.resources.model.sprite.Material;
import thaumcraft.Thaumcraft;
import thaumcraft.registry.ModFluids;

public final class FluidRendering {
    private FluidRendering() {
    }

    public static void register() {
        FluidRenderingRegistry.register(
            ModFluids.PURIFYING_FLUID.get(),
            new FluidModel.Unbaked(
                new Material(Thaumcraft.id("block/fluidpure")),
                new Material(Thaumcraft.id("block/fluidpure")),
                null,
                null
            )
        );
        FluidRenderingRegistry.register(
            ModFluids.LIQUID_DEATH.get(),
            new FluidModel.Unbaked(
                new Material(Thaumcraft.id("block/fluiddeath")),
                new Material(Thaumcraft.id("block/fluiddeath")),
                null,
                null
            )
        );
    }
}
