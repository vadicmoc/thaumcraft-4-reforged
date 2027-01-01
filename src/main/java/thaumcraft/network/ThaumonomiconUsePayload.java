package thaumcraft.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import thaumcraft.Thaumcraft;
import thaumcraft.aspect.Aspect;
import thaumcraft.item.ThaumonomiconItem;
import thaumcraft.research.Knowledge;
import thaumcraft.research.ResearchCategories;
import thaumcraft.research.ResearchItem;
import thaumcraft.research.ResearchManager;

/**
 * Server-validated fallback for Thaumonomicon use on clients where the normal
 * item-use callback is not delivered. The server verifies that the player is
 * actually holding a Thaumonomicon before applying its mode-specific effect.
 */
public record ThaumonomiconUsePayload() implements CustomPacketPayload {
    public static final Type<ThaumonomiconUsePayload> TYPE =
        new Type<>(Thaumcraft.id("thaumonomicon_use"));
    public static final StreamCodec<RegistryFriendlyByteBuf, ThaumonomiconUsePayload> STREAM_CODEC =
        StreamCodec.unit(new ThaumonomiconUsePayload());

    @Override
    public Type<ThaumonomiconUsePayload> type() {
        return TYPE;
    }

    public static void handle(ThaumonomiconUsePayload payload, Player player) {
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }
        ThaumonomiconItem book = heldBook(player);
        if (book == null) {
            return;
        }

        if (book.isCheat()) {
            for (ResearchItem item : ResearchCategories.allResearch()) {
                ResearchManager.complete(serverPlayer, item.key(), false);
            }
            for (Aspect aspect : Aspect.values()) {
                if (!Knowledge.get(serverPlayer).hasDiscoveredAspect(aspect)) {
                    Knowledge.get(serverPlayer).setAspectPool(aspect, 50);
                }
            }
        } else {
            for (ResearchItem item : ResearchCategories.allResearch()) {
                if (ResearchManager.isComplete(serverPlayer, item.key())) {
                    for (String sibling : item.siblings()) {
                        ResearchManager.complete(serverPlayer, sibling, false);
                    }
                }
            }
        }
        Knowledge.sync(serverPlayer);
    }

    private static ThaumonomiconItem heldBook(Player player) {
        if (player.getMainHandItem().getItem() instanceof ThaumonomiconItem book) {
            return book;
        }
        if (player.getOffhandItem().getItem() instanceof ThaumonomiconItem book) {
            return book;
        }
        return null;
    }
}
