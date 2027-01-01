package thaumcraft.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.fabricmc.fabric.api.event.player.ItemEvents;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.HitResult;
import net.minecraft.core.Registry;
import thaumcraft.Thaumcraft;
import thaumcraft.client.platform.ArmorModels;
import thaumcraft.client.fx.ClientFx;
import thaumcraft.client.research.ResearchBrowserScreen;
import thaumcraft.item.ThaumonomiconItem;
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
import thaumcraft.registry.ModSounds;
import thaumcraft.research.ResearchClientHooks;

public final class ThaumcraftClient implements ClientModInitializer {
    private static boolean useKeyWasDown;

    @Override
    @SuppressWarnings("unchecked")
    public void onInitializeClient() {
        ClientConfig.load();
        thaumcraft.client.render.block.BlockModels.register();
        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.player != null) {
                thaumcraft.item.armor.ArmorEvents.tickPlayer(client.player);
            }
            boolean useKeyDown = client.player != null && client.options.keyUse.isDown();
            if (useKeyDown && !useKeyWasDown && client.player != null && client.getScreen() == null
                && (client.player.getMainHandItem().getItem() instanceof ThaumonomiconItem
                    || client.player.getOffhandItem().getItem() instanceof ThaumonomiconItem)
                && (client.hitResult == null || client.hitResult.getType() == HitResult.Type.MISS)) {
                Thaumcraft.LOGGER.info("Thaumonomicon right-click fallback invoked");
                client.level.playLocalSound(client.player.getX(), client.player.getY(), client.player.getZ(),
                    ModSounds.PAGE.get(), SoundSource.PLAYERS, 1.0F, 1.0F, false);
                ResearchClientHooks.openBook();
            }
            useKeyWasDown = useKeyDown;
        });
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
        UseItemCallback.EVENT.register((player, level, hand) -> {
            ItemStack stack = player.getItemInHand(hand);
            if (!level.isClientSide()
                || !(stack.getItem() instanceof ThaumonomiconItem)) {
                return null;
            }
            Thaumcraft.LOGGER.info("Thaumonomicon UseItemCallback invoked: hand={}, item={}", hand, stack.getItem());
            level.playLocalSound(player.getX(), player.getY(), player.getZ(), ModSounds.PAGE.get(), SoundSource.PLAYERS, 1.0F, 1.0F, false);
            ResearchClientHooks.openBook();
            return InteractionResult.SUCCESS;
        });
        // UseItemCallback only covers the general item-use interaction path. In 26.4,
        // ItemEvents.USE runs immediately before Item.use and also covers paths where
        // the item reaches its own use method through ItemStack.use.
        ItemEvents.USE.register((level, player, hand) -> {
            ItemStack stack = player.getItemInHand(hand);
            if (!level.isClientSide()
                || !(stack.getItem() instanceof ThaumonomiconItem)) {
                return null;
            }
            Thaumcraft.LOGGER.info("Thaumonomicon ItemEvents.USE invoked: hand={}, item={}", hand, stack.getItem());
            level.playLocalSound(player.getX(), player.getY(), player.getZ(), ModSounds.PAGE.get(), SoundSource.PLAYERS, 1.0F, 1.0F, false);
            ResearchClientHooks.openBook();
            return InteractionResult.SUCCESS;
        });
        ThaumometerClient.register();

        thaumcraft.client.platform.ClientRendererRegistry.menu(Thaumcraft.id("research_table"), ResearchTableScreen::new);
        thaumcraft.client.platform.ClientRendererRegistry.menu(Thaumcraft.id("arcane_workbench"), ArcaneWorkbenchScreen::new);
        thaumcraft.client.platform.ClientRendererRegistry.menu(Thaumcraft.id("deconstruction_table"), DeconstructionTableScreen::new);
        thaumcraft.client.platform.ClientRendererRegistry.menu(Thaumcraft.id("alchemical_furnace"), AlchemicalFurnaceScreen::new);
        thaumcraft.client.platform.ClientRendererRegistry.menu(Thaumcraft.id("thaumatorium"), ThaumatoriumScreen::new);
        thaumcraft.client.platform.ClientRendererRegistry.menu(Thaumcraft.id("focal_manipulator"), FocalManipulatorScreen::new);
        thaumcraft.client.platform.ClientRendererRegistry.menu(Thaumcraft.id("focus_pouch"), FocusPouchScreen::new);
        thaumcraft.client.platform.ClientRendererRegistry.menu(Thaumcraft.id("hover_harness"), HoverHarnessScreen::new);
        thaumcraft.client.platform.ClientRendererRegistry.menu(Thaumcraft.id("arcane_bore"), ArcaneBoreScreen::new);
        thaumcraft.client.platform.ClientRendererRegistry.menu(Thaumcraft.id("arcane_spa"), ArcaneSpaScreen::new);
        thaumcraft.client.platform.ClientRendererRegistry.menu(Thaumcraft.id("pech_trade"), PechTradeScreen::new);

    }

}
