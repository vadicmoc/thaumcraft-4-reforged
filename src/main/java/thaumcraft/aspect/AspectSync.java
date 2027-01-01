package thaumcraft.aspect;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.function.Consumer;
import net.minecraft.server.MinecraftServer;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import thaumcraft.Thaumcraft;
import thaumcraft.network.AspectTagsPayload;
import thaumcraft.platform.ModNetwork;

public final class AspectSync {
    private static final List<Consumer<AspectRegistry>> REGISTRARS = new CopyOnWriteArrayList<>();

    private AspectSync() {
    }

    public static void addRegistrar(Consumer<AspectRegistry> registrar) {
        REGISTRARS.add(registrar);
    }

    public static void register() {
        ServerLifecycleEvents.SERVER_STARTED.register(AspectSync::rebuild);
        ServerLifecycleEvents.END_DATA_PACK_RELOAD.register((server, resourceManager, success) -> {
            if (success) rebuild(server);
        });
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> send(handler.player));
    }

    private static void send(net.minecraft.server.level.ServerPlayer player) {
        AspectRegistry registry = AspectRegistry.active();
        AspectTagsPayload payload = new AspectTagsPayload(registry.exportTags(), registry.exportEntities());
        ModNetwork.sendToPlayer(player, payload);
    }

    public static void rebuild(MinecraftServer server) {
        long start = System.currentTimeMillis();
        AspectRegistry registry = new AspectRegistry(server);
        ModernAspects modern = new ModernAspects(registry);
        modern.registerBase();
        new ConfigAspects(registry).registerAll();
        REGISTRARS.forEach(registrar -> registrar.accept(registry));
        modern.registerDerived();
        int items = registry.buildAll().size();
        List<String> missingItems = registry.findItemsWithoutAspects();
        List<String> missingEntities = registry.findEntitiesWithoutAspects();
        AspectRegistry.setActive(registry);
        Thaumcraft.LOGGER.info(
            "Aspect tags: {} items, {} entities ({} ms)",
            items,
            registry.exportEntities().size(),
            System.currentTimeMillis() - start
        );
        if (!missingItems.isEmpty()) {
            Thaumcraft.LOGGER.warn(
                "Items without aspect values ({}): {}",
                missingItems.size(),
                missingItems
            );
        }
        if (!missingEntities.isEmpty()) {
            Thaumcraft.LOGGER.warn(
                "Entities without aspect values ({}): {}",
                missingEntities.size(),
                missingEntities
            );
        }
    }
}
