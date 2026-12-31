package thaumcraft.registry;

import com.mojang.serialization.MapCodec;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.levelgen.feature.Feature;
import thaumcraft.Thaumcraft;
import thaumcraft.platform.registry.RegistryEntry;
import thaumcraft.world.biome.MagicalForestDecorationFeature;
import thaumcraft.world.biome.TaintDecorationFeature;
import thaumcraft.world.gen.ThaumcraftWorldGenFeature;

public final class ModFeatures {
    public static final RegistryEntry<MapCodec<ThaumcraftWorldGenFeature>> WORLD_GENERATION = register("world_generation", ThaumcraftWorldGenFeature.CODEC);
    public static final RegistryEntry<MapCodec<MagicalForestDecorationFeature>> MAGICAL_FOREST_DECORATION = register("magical_forest_decoration", MagicalForestDecorationFeature.CODEC);
    public static final RegistryEntry<MapCodec<TaintDecorationFeature>> TAINT_DECORATION = register("taint_decoration", TaintDecorationFeature.CODEC);

    private ModFeatures() {
    }

    @SuppressWarnings({"unchecked", "rawtypes"})
    private static <F extends Feature<?>> RegistryEntry<MapCodec<F>> register(String name, MapCodec<F> codec) {
        var id = Thaumcraft.id(name);
        MapCodec<? extends Feature<?>> registered = Registry.register((Registry) BuiltInRegistries.FEATURE_TYPE, id, codec);
        return new RegistryEntry<>(id, (MapCodec<F>) registered);
    }

    public static void register() {
        // Entries are registered eagerly when this class is initialized.
    }
}
