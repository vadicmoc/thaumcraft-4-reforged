package thaumcraft.world.gen;

import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import thaumcraft.Thaumcraft;

public final class ModBiomeFeatures {
    private static final ResourceKey<PlacedFeature> WORLD_GENERATION =
        ResourceKey.create(Registries.PLACED_FEATURE, Thaumcraft.id("world_generation"));

    private ModBiomeFeatures() {
    }

    public static void register() {
        BiomeModifications.addFeature(
            BiomeSelectors.foundInOverworld(),
            GenerationStep.Decoration.TOP_LAYER_MODIFICATION,
            WORLD_GENERATION
        );
        BiomeModifications.addFeature(
            BiomeSelectors.foundInTheNether(),
            GenerationStep.Decoration.TOP_LAYER_MODIFICATION,
            WORLD_GENERATION
        );
    }
}
