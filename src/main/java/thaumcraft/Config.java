package thaumcraft;

import thaumcraft.platform.config.FabricConfig;

public final class Config {
    private static final FabricConfig CONFIG = new FabricConfig("thaumcraft-common.properties");
    public static final FabricConfig.BooleanValue ALLOW_MIRRORS = CONFIG.bool("general.allow_mirrors", true);
    public static final FabricConfig.BooleanValue HARD_NODE = CONFIG.bool("general.hard_mode_nodes", true);
    public static final FabricConfig.BooleanValue WUSS = CONFIG.bool("general.wuss_mode", false);
    public static final FabricConfig.BooleanValue WARDED_STONE = CONFIG.bool("general.allow_warded_stone", true);
    public static final FabricConfig.IntValue GOLEM_DELAY = CONFIG.integer("general.golem_delay", 5, 1, 1200);
    public static final FabricConfig.IntValue NODE_RARITY = CONFIG.integer("general.node_rarity", 36, 1, 10000);
    public static final FabricConfig.IntValue SPECIAL_NODE_RARITY = CONFIG.integer("general.special_node_rarity", 18, 3, 10000);
    public static final FabricConfig.BooleanValue TAINT_FROM_FLUX = CONFIG.bool("general.biome_taint_from_flux", true);
    public static final FabricConfig.IntValue TAINT_SPREAD_RATE = CONFIG.integer("general.biome_taint_spread", 200, 0, 1000000);
    public static final FabricConfig.IntValue RESEARCH_DIFFICULTY = CONFIG.integer("research.research_difficulty", 0, -1, 1);
    public static final FabricConfig.IntValue ASPECT_TOTAL_CAP = CONFIG.integer("research.aspect_total_cap", 100, 1, 100000);
    public static final FabricConfig.BooleanValue GEN_AURA = CONFIG.bool("world_generation.generate_aura_nodes", true);
    public static final FabricConfig.BooleanValue GEN_STRUCTURE = CONFIG.bool("world_generation.generate_structures", true);
    public static final FabricConfig.BooleanValue GEN_CINNABAR = CONFIG.bool("world_generation.generate_cinnibar_ore", true);
    public static final FabricConfig.BooleanValue GEN_AMBER = CONFIG.bool("world_generation.generate_amber_ore", true);
    public static final FabricConfig.BooleanValue GEN_INFUSED_STONE = CONFIG.bool("world_generation.generate_infused_stone", true);
    public static final FabricConfig.BooleanValue GEN_TREES = CONFIG.bool("world_generation.generate_trees", true);
    public static final FabricConfig.BooleanValue SPAWN_ANGRY_ZOMBIE = CONFIG.bool("monster_spawning.spawn_angry_zombies", true);
    public static final FabricConfig.BooleanValue SPAWN_FIRE_BAT = CONFIG.bool("monster_spawning.spawn_fire_bats", true);
    public static final FabricConfig.BooleanValue SPAWN_WISP = CONFIG.bool("monster_spawning.spawn_wisps", true);
    public static final FabricConfig.BooleanValue SPAWN_TAINTACLE = CONFIG.bool("monster_spawning.spawn_taintacles", true);
    public static final FabricConfig.BooleanValue SPAWN_TAINT_SPORE = CONFIG.bool("monster_spawning.spawn_taint_spores", true);
    public static final FabricConfig.BooleanValue SPAWN_PECH = CONFIG.bool("monster_spawning.spawn_pechs", true);
    public static final FabricConfig.BooleanValue SPAWN_ELDER = CONFIG.bool("monster_spawning.spawn_eldercreatures", true);
    public static final FabricConfig.BooleanValue CHAMPION_MOBS = CONFIG.bool("monster_spawning.champion_mobs", true);
    public static final FabricConfig.IntValue SHIELD_RECHARGE = CONFIG.integer("runic_shielding.runic_recharge_speed", 2000, 500, 1000000);
    public static final FabricConfig.IntValue SHIELD_WAIT = CONFIG.integer("runic_shielding.runic_recharge_delay", 80, 0, 1000000);
    public static final FabricConfig.IntValue SHIELD_COST = CONFIG.integer("runic_shielding.runic_cost", 50, 0, 1000000);

    public static void load() {
        CONFIG.load();
    }

    private Config() {
    }

    private static boolean flag(FabricConfig.BooleanValue value) {
        return value.getAsBoolean();
    }

    private static int number(FabricConfig.IntValue value) {
        return value.getAsInt();
    }

    public static boolean allowMirrors() {
        return flag(ALLOW_MIRRORS);
    }

    public static boolean hardNode() {
        return flag(HARD_NODE);
    }

    public static boolean wuss() {
        return flag(WUSS);
    }

    public static boolean wardedStone() {
        return flag(WARDED_STONE);
    }

    public static int golemDelay() {
        return number(GOLEM_DELAY);
    }

    public static int nodeRarity() {
        return number(NODE_RARITY);
    }

    public static int specialNodeRarity() {
        return number(SPECIAL_NODE_RARITY);
    }

    public static boolean taintFromFlux() {
        return flag(TAINT_FROM_FLUX);
    }

    public static int taintSpreadRate() {
        return number(TAINT_SPREAD_RATE);
    }

    public static int researchDifficulty() {
        return number(RESEARCH_DIFFICULTY);
    }

    public static int aspectTotalCap() {
        return number(ASPECT_TOTAL_CAP);
    }

    public static boolean genAura() {
        return flag(GEN_AURA);
    }

    public static boolean genStructure() {
        return flag(GEN_STRUCTURE);
    }

    public static boolean genCinnabar() {
        return flag(GEN_CINNABAR);
    }

    public static boolean genAmber() {
        return flag(GEN_AMBER);
    }

    public static boolean genInfusedStone() {
        return flag(GEN_INFUSED_STONE);
    }

    public static boolean genTrees() {
        return flag(GEN_TREES);
    }

    public static boolean spawnAngryZombie() {
        return flag(SPAWN_ANGRY_ZOMBIE);
    }

    public static boolean spawnFireBat() {
        return flag(SPAWN_FIRE_BAT);
    }

    public static boolean spawnWisp() {
        return flag(SPAWN_WISP);
    }

    public static boolean spawnTaintacle() {
        return flag(SPAWN_TAINTACLE);
    }

    public static boolean spawnTaintSpore() {
        return flag(SPAWN_TAINT_SPORE);
    }

    public static boolean spawnPech() {
        return flag(SPAWN_PECH);
    }

    public static boolean spawnElder() {
        return flag(SPAWN_ELDER);
    }

    public static boolean championMobs() {
        return flag(CHAMPION_MOBS);
    }

    public static int shieldRecharge() {
        return number(SHIELD_RECHARGE);
    }

    public static int shieldWait() {
        return number(SHIELD_WAIT);
    }

    public static int shieldCost() {
        return number(SHIELD_COST);
    }
}
