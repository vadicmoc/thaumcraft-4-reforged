package thaumcraft.network;

import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.player.Player;
import thaumcraft.Thaumcraft;
import thaumcraft.registry.EldritchContent;
import thaumcraft.registry.ModSounds;
import thaumcraft.research.ResearchManager;

/**
 * Explicit serverbound fallback for Crimson Rites.
 *
 * The client sends this only on the rising edge of the use key while the item
 * is held. The server independently validates possession before granting
 * research, so this packet cannot be used to unlock CRIMSON remotely.
 */
public record CrimsonRitesUsePayload() implements CustomPacketPayload {
    public static final Type<CrimsonRitesUsePayload> TYPE =
        new Type<>(Thaumcraft.id("crimson_rites_use"));
    public static final StreamCodec<RegistryFriendlyByteBuf, CrimsonRitesUsePayload> STREAM_CODEC =
        StreamCodec.unit(new CrimsonRitesUsePayload());

    @Override
    public Type<CrimsonRitesUsePayload> type() {
        return TYPE;
    }

    public static void handle(CrimsonRitesUsePayload payload, Player player) {
        if (!(player instanceof ServerPlayer serverPlayer)) {
            return;
        }
        if (!player.getMainHandItem().is(EldritchContent.CRIMSON_RITES.get())
            && !player.getOffhandItem().is(EldritchContent.CRIMSON_RITES.get())) {
            return;
        }
        if (ResearchManager.complete(serverPlayer, "CRIMSON")) {
            player.level().playSound(null, player.getX(), player.getY(), player.getZ(),
                ModSounds.LEARN.get(), SoundSource.PLAYERS, 0.75F, 1.0F);
        }
    }
}
