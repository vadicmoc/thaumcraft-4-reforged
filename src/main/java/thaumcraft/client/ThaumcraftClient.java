package thaumcraft.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.loader.api.FabricLoader;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import thaumcraft.Thaumcraft;
import thaumcraft.client.fx.ClientFx;
import thaumcraft.client.platform.IrisCompat;
import thaumcraft.client.platform.ModRenderPipelines;
import thaumcraft.client.platform.NodeRenderTypes;
import thaumcraft.client.research.ResearchBrowserScreen;
import thaumcraft.client.research.ThaumometerClient;
import thaumcraft.client.fx.MachineClientFx;
import thaumcraft.client.screen.AlchemicalFurnaceScreen;
import thaumcraft.client.screen.ArcaneBoreScreen;
import thaumcraft.client.screen.ArcaneSpaScreen;
import thaumcraft.client.screen.ArcaneWorkbenchScreen;
import thaumcraft.client.screen.DeconstructionTableScreen;
import thaumcraft.client.screen.FocalManipulatorScreen;
import thaumcraft.client.screen.FocusPouchScreen;
import thaumcraft.client.screen.HoverHarnessScreen;
import thaumcraft.client.screen.ResearchTableScreen;
import thaumcraft.client.screen.ThaumatoriumScreen;
import thaumcraft.client.screen.PechTradeScreen;
import thaumcraft.device.MachineFx;
import thaumcraft.fx.Fx;
import thaumcraft.registry.ModMenus;
import thaumcraft.research.ResearchClientHooks;
import thaumcraft.client.platform.ClientNetwork;

public final class ThaumcraftClient implements ClientModInitializer {
    @Override
    @SuppressWarnings("unchecked")
    public void onInitializeClient() {
        ClientConfig.load();
        ClientPayloadHandlers.register();
        Fx.set(new ClientFx());
        MachineFx.set(new MachineClientFx());
        ResearchClientHooks.setBookOpener(ResearchBrowserScreen::open);
        ThaumometerClient.register();

        WritableRegistry<MenuScreens.ScreenConstructor<?, ?>> screens =
            (WritableRegistry<MenuScreens.ScreenConstructor<?, ?>>) BuiltInClientRegistries.MENU_SCREEN;
        MenuScreens.register(screens, ModMenus.RESEARCH_TABLE.get(), ResearchTableScreen::new);
        MenuScreens.register(screens, ModMenus.ARCANE_WORKBENCH.get(), ArcaneWorkbenchScreen::new);
        MenuScreens.register(screens, ModMenus.DECONSTRUCTION_TABLE.get(), DeconstructionTableScreen::new);
        MenuScreens.register(screens, ModMenus.ALCHEMICAL_FURNACE.get(), AlchemicalFurnaceScreen::new);
        MenuScreens.register(screens, ModMenus.THAUMATORIUM.get(), ThaumatoriumScreen::new);
        MenuScreens.register(screens, ModMenus.FOCAL_MANIPULATOR.get(), FocalManipulatorScreen::new);
        MenuScreens.register(screens, ModMenus.FOCUS_POUCH.get(), FocusPouchScreen::new);
        MenuScreens.register(screens, ModMenus.HOVER_HARNESS.get(), HoverHarnessScreen::new);
        MenuScreens.register(screens, ModMenus.ARCANE_BORE.get(), ArcaneBoreScreen::new);
        MenuScreens.register(screens, ModMenus.ARCANE_SPA.get(), ArcaneSpaScreen::new);
        MenuScreens.register(screens, ModMenus.PECH_TRADE.get(), PechTradeScreen::new);

        registerPipelines();
        if (FabricLoader.getInstance().isModLoaded("iris")) {
            IrisCompat.register();
        }
    }

    private static void registerPipelines() {
        net.minecraft.client.renderer.RenderPipelines.register(ModRenderPipelines.ELDRITCH_PORTAL);
        net.minecraft.client.renderer.RenderPipelines.register(ModRenderPipelines.ELDRITCH_SURFACE);
        net.minecraft.client.renderer.RenderPipelines.register(ModRenderPipelines.ADDITIVE_PARTICLE);
        net.minecraft.client.renderer.RenderPipelines.register(ModRenderPipelines.TRANSLUCENT_PARTICLE);
        net.minecraft.client.renderer.RenderPipelines.register(ModRenderPipelines.ADDITIVE_NO_DEPTH);
        net.minecraft.client.renderer.RenderPipelines.register(ModRenderPipelines.TRANSLUCENT_NO_DEPTH);
        net.minecraft.client.renderer.RenderPipelines.register(ModRenderPipelines.ENTITY_TRANSLUCENT_NO_DEPTH);
        net.minecraft.client.renderer.RenderPipelines.register(ModRenderPipelines.GUI_ADDITIVE);
        net.minecraft.client.renderer.RenderPipelines.register(ModRenderPipelines.GUI_TEXTURED_ADDITIVE);
        NodeRenderTypes.forEachPipeline(net.minecraft.client.renderer.RenderPipelines::register);
    }
}
