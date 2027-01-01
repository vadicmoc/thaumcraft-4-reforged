package thaumcraft;

import thaumcraft.platform.config.FabricConfig;

public final class StartupConfig {
    private static final FabricConfig CONFIG = new FabricConfig("thaumcraft-startup.properties");
    public static final FabricConfig.BooleanValue GEN_TAINT = CONFIG.bool("world_generation.generate_taint", true);
    public static final FabricConfig.IntValue BIOME_TAINT_WEIGHT = CONFIG.integer("biomes.taint_biome_weight", 1, 1, 100);
    public static final FabricConfig.IntValue BIOME_MAGICAL_FOREST_WEIGHT = CONFIG.integer("biomes.magical_forest_biome_weight", 3, 1, 100);

    public static void load() {
        CONFIG.load();
    }

    private StartupConfig() {
    }

    public static boolean genTaint() {
        return GEN_TAINT.getAsBoolean();
    }

    public static int taintWeight() {
        return BIOME_TAINT_WEIGHT.getAsInt();
    }

    public static int magicalForestWeight() {
        return BIOME_MAGICAL_FOREST_WEIGHT.getAsInt();
    }
}
