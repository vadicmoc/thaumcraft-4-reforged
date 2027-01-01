package thaumcraft.client;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import thaumcraft.Thaumcraft;
import thaumcraft.client.platform.ArmorModels;
import thaumcraft.client.fx.ClientFx;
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

public final class ThaumcraftClient implements ClientModInitializer {
    @Override
    @SuppressWarnings("unchecked")
    public void onInitializeClient() {
        ClientConfig.load();
        ClientPayloadHandlers.register();
        thaumcraft.client.gear.GearTooltips.register();
        thaumcraft.client.wand.WandTooltips.register();
        thaumcraft.client.golem.GolemItemTooltips.register();
        thaumcraft.client.wand.WandKeyHandler.register();
        thaumcraft.client.research.ResearchHud.register();
        thaumcraft.client.screen.TravelingTrunkScreen.TrunkLifecycle.register();
        thaumcraft.client.fx.EssentiaSourceTracker.register();
        thaumcraft.client.fx.EldritchFx.register();
        thaumcraft.client.fx.BoltRenderer.register();
        thaumcraft.client.aspect.AspectSlotOverlay.register();
        thaumcraft.client.render.AspectContainerOverlay.register();
        thaumcraft.client.render.device.NoteOverlay.register();
        thaumcraft.client.render.ArchitectOverlay.register();
        thaumcraft.client.color.BlockTints.register();
        thaumcraft.client.render.ThaumometerEquip.register();
        thaumcraft.client.render.entity.ChampionFx.register();
        thaumcraft.client.render.entity.eldritch.EldritchBlockRenderer.register();
        thaumcraft.client.render.armor.HoverHarnessEffects.register();
        thaumcraft.client.platform.baubles.BaublesClientEvents.register();
        thaumcraft.client.render.entity.golem.GolemClientEvents.register();
        thaumcraft.client.render.device.DeviceMirrorClient.register();
        thaumcraft.client.render.device.DeviceRenderers.register();
        thaumcraft.client.render.device.MachineRenderers.register();
        thaumcraft.client.render.device.WardedRenderers.register();
        thaumcraft.client.render.entity.ModEntityRenderers.register();
        thaumcraft.client.render.entity.eldritch.EldritchBossRenderers.register();
        thaumcraft.client.research.ClientRecipes.register();
        thaumcraft.client.color.ClientColorRegistration.register();
        thaumcraft.client.render.ItemRenderers.register();
        thaumcraft.client.render.WorldRenderers.register();
        thaumcraft.client.platform.WorldFxRenderer.register();
        thaumcraft.client.golem.GolemMarkerOverlay.register();
        thaumcraft.client.WarpEffectClient.register();
        ArmorModels.register();
        Fx.set(new ClientFx());
        MachineFx.set(new MachineClientFx());
        ResearchClientHooks.setBookOpener(ResearchBrowserScreen::open);
        ThaumometerClient.register();

        Registry.register(BuiltInClientRegistries.MENU_SCREEN, Thaumcraft.id("research_table"), ResearchTableScreen::new);
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, Thaumcraft.id("arcane_workbench"), ArcaneWorkbenchScreen::new);
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, Thaumcraft.id("deconstruction_table"), DeconstructionTableScreen::new);
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, Thaumcraft.id("alchemical_furnace"), AlchemicalFurnaceScreen::new);
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, Thaumcraft.id("thaumatorium"), ThaumatoriumScreen::new);
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, Thaumcraft.id("focal_manipulator"), FocalManipulatorScreen::new);
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, Thaumcraft.id("focus_pouch"), FocusPouchScreen::new);
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, Thaumcraft.id("hover_harness"), HoverHarnessScreen::new);
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, Thaumcraft.id("arcane_bore"), ArcaneBoreScreen::new);
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, Thaumcraft.id("arcane_spa"), ArcaneSpaScreen::new);
        Registry.register(BuiltInClientRegistries.MENU_SCREEN, Thaumcraft.id("pech_trade"), PechTradeScreen::new);

    }

}
