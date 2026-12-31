package thaumcraft.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import thaumcraft.Thaumcraft;
import thaumcraft.platform.registry.RegistryEntry;
import thaumcraft.world.dim.OuterLandsChunkGenerator;

public final class EldritchWorld {
    public static final RegistryEntry<com.mojang.serialization.MapCodec<? extends net.minecraft.world.level.chunk.ChunkGenerator>> OUTER_LANDS_GENERATOR =
        new RegistryEntry<>(Thaumcraft.id("outer_lands"), Registry.register(
            BuiltInRegistries.CHUNK_GENERATOR,
            Thaumcraft.id("outer_lands"),
            OuterLandsChunkGenerator.CODEC
        ));

    private EldritchWorld() {
    }

    public static void register() {
        // The chunk generator codec is registered during class initialization.
    }
}
