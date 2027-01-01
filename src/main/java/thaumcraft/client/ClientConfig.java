package thaumcraft.client;

import thaumcraft.platform.config.FabricConfig;

public final class ClientConfig {
    private static final FabricConfig CONFIG = new FabricConfig("thaumcraft-client.properties");
    public static final FabricConfig.BooleanValue COLOR_BLIND = CONFIG.bool("general.color_blind", false);
    public static final FabricConfig.BooleanValue SHADERS = CONFIG.bool("general.shaders", true);
    public static final FabricConfig.BooleanValue CROOKED = CONFIG.bool("general.crooked", true);
    public static final FabricConfig.BooleanValue SHOW_TAGS = CONFIG.bool("general.display_aspects", false);
    public static final FabricConfig.BooleanValue DIAL_BOTTOM = CONFIG.bool("general.wand_dial_bottom", false);
    public static final FabricConfig.IntValue NOTIFICATION_DELAY = CONFIG.integer("general.notification_delay", 5000, 500, 60000);
    public static final FabricConfig.IntValue NOTIFICATION_MAX = CONFIG.integer("general.notification_max", 15, 1, 50);
    public static final FabricConfig.BooleanValue GLOWY_TAINT = CONFIG.bool("general.glowing_taint", true);

    public static void load() {
        CONFIG.load();
    }

    private ClientConfig() {
    }

    private static boolean flag(FabricConfig.BooleanValue value) {
        return value.getAsBoolean();
    }

    private static int number(FabricConfig.IntValue value) {
        return value.getAsInt();
    }

    public static boolean colorBlind() {
        return flag(COLOR_BLIND);
    }

    public static boolean shaders() {
        return flag(SHADERS);
    }

    public static boolean crooked() {
        return flag(CROOKED);
    }

    public static boolean showTags() {
        return flag(SHOW_TAGS);
    }

    public static boolean dialBottom() {
        return flag(DIAL_BOTTOM);
    }

    public static int notificationDelay() {
        return number(NOTIFICATION_DELAY);
    }

    public static int notificationMax() {
        return number(NOTIFICATION_MAX);
    }

    public static boolean glowyTaint() {
        return flag(GLOWY_TAINT);
    }
}
