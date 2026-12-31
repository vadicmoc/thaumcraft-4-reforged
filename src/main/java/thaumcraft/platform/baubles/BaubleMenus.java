package thaumcraft.platform.baubles;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import thaumcraft.Thaumcraft;

public final class BaubleMenus {
    public static final MenuType<BaublesMenu> EXPANDED = Registry.register(
        BuiltInRegistries.MENU,
        Thaumcraft.id("baubles"),
        new MenuType<>(BaublesMenu::new, FeatureFlags.DEFAULT_FLAGS)
    );

    private BaubleMenus() {
    }

    public static void register() {
        // The menu type is registered during class initialization.
    }
}
