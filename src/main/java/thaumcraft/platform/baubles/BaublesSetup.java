package thaumcraft.platform.baubles;

public final class BaublesSetup {
    private BaublesSetup() {
    }

    public static void register() {
        BaubleEvents.register();
        BaubleMenus.register();
        OpenBaublesPayload.register();
    }
}
