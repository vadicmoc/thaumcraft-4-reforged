package thaumcraft.platform;

import thaumcraft.platform.baubles.BaublesSetup;

public final class Platform {
    private Platform() {
    }

    public static void register() {
        BaublesSetup.register();
    }
}
