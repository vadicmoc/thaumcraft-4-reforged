package thaumcraft.registry;

import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.inventory.MenuType;
import thaumcraft.Thaumcraft;
import thaumcraft.device.ArcaneBoreMenu;
import thaumcraft.device.ArcaneSpaMenu;
import thaumcraft.menu.AlchemicalFurnaceMenu;
import thaumcraft.menu.ArcaneWorkbenchMenu;
import thaumcraft.menu.DeconstructionTableMenu;
import thaumcraft.menu.FocalManipulatorMenu;
import thaumcraft.menu.FocusPouchMenu;
import thaumcraft.menu.HoverHarnessMenu;
import thaumcraft.menu.ResearchTableMenu;
import thaumcraft.menu.ThaumatoriumMenu;
import thaumcraft.menu.PechTradeMenu;
import thaumcraft.platform.Menus;
import thaumcraft.platform.registry.RegistryEntry;

public final class ModMenus {
    public static final RegistryEntry<MenuType<ResearchTableMenu>> RESEARCH_TABLE = register("research_table", Menus.withPos(ResearchTableMenu::new));
    public static final RegistryEntry<MenuType<AlchemicalFurnaceMenu>> ALCHEMICAL_FURNACE = register("alchemical_furnace", Menus.withPos(AlchemicalFurnaceMenu::new));
    public static final RegistryEntry<MenuType<ThaumatoriumMenu>> THAUMATORIUM = register("thaumatorium", Menus.withPos(ThaumatoriumMenu::new));
    public static final RegistryEntry<MenuType<ArcaneWorkbenchMenu>> ARCANE_WORKBENCH = register("arcane_workbench", Menus.withPos(ArcaneWorkbenchMenu::new));
    public static final RegistryEntry<MenuType<DeconstructionTableMenu>> DECONSTRUCTION_TABLE = register("deconstruction_table", Menus.withPos(DeconstructionTableMenu::new));
    public static final RegistryEntry<MenuType<FocalManipulatorMenu>> FOCAL_MANIPULATOR = register("focal_manipulator", Menus.withPos(FocalManipulatorMenu::new));
    public static final RegistryEntry<MenuType<FocusPouchMenu>> FOCUS_POUCH = register("focus_pouch", Menus.simple(FocusPouchMenu::new));
    public static final RegistryEntry<MenuType<HoverHarnessMenu>> HOVER_HARNESS = register("hover_harness", Menus.simple(HoverHarnessMenu::new));
    public static final RegistryEntry<MenuType<thaumcraft.device.HandMirrorMenu>> HAND_MIRROR = register("hand_mirror", Menus.simple(thaumcraft.device.HandMirrorMenu::new));
    public static final RegistryEntry<MenuType<ArcaneBoreMenu>> ARCANE_BORE = register("arcane_bore", Menus.withPos(ArcaneBoreMenu::new));
    public static final RegistryEntry<MenuType<ArcaneSpaMenu>> ARCANE_SPA = register("arcane_spa", Menus.withPos(ArcaneSpaMenu::new));
    public static final RegistryEntry<MenuType<PechTradeMenu>> PECH_TRADE = register("pech_trade", Menus.withEntity(PechTradeMenu::new));
    public static final RegistryEntry<MenuType<thaumcraft.menu.GolemMenu>> GOLEM = register("golem", Menus.withEntity(thaumcraft.menu.GolemMenu::new));
    public static final RegistryEntry<MenuType<thaumcraft.menu.TravelingTrunkMenu>> TRAVELING_TRUNK = register("traveling_trunk", Menus.withEntity(thaumcraft.menu.TravelingTrunkMenu::new));

    private ModMenus() {
    }

    private static <T extends net.minecraft.world.inventory.AbstractContainerMenu> RegistryEntry<MenuType<T>> register(String name, MenuType<T> type) {
        var id = Thaumcraft.id(name);
        return new RegistryEntry<>(id, Registry.register(BuiltInRegistries.MENU, id, type));
    }

    public static void register() {
        // Entries are registered eagerly when this class is initialized.
    }
}
