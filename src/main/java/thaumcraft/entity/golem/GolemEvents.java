package thaumcraft.entity.golem;

import java.util.ArrayList;
import net.fabricmc.fabric.api.entity.event.v1.ServerEntityLevelChangeEvents;
import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.world.InteractionResult;
import thaumcraft.item.golem.GolemBellItem;
import net.minecraft.server.level.ServerPlayer;
import thaumcraft.platform.Teleport;

public final class GolemEvents {
    private GolemEvents() {
    }

    public static void register() {
        ServerEntityLevelChangeEvents.AFTER_PLAYER_CHANGE_LEVEL.register(GolemEvents::changedDimension);
        AttackEntityCallback.EVENT.register((player, level, hand, target, hitResult) -> {
            if (player.getItemInHand(hand).getItem() instanceof GolemBellItem bell
                && bell.onLeftClickEntity(player.getItemInHand(hand), player, target)) {
                return InteractionResult.SUCCESS;
            }
            return InteractionResult.PASS;
        });
    }

    private static void changedDimension(ServerPlayer player, net.minecraft.server.level.ServerLevel source, net.minecraft.server.level.ServerLevel destination) {
        var followers = new ArrayList<TravelingTrunk>();
        for (var entity : source.getAllEntities()) {
            if (entity instanceof TravelingTrunk trunk && trunk.isAlive() && !trunk.getStay() && player.getUUID().equals(trunk.getOwnerUUID())) {
                followers.add(trunk);
            }
        }
        for (var trunk : followers) {
            Teleport.to(trunk, destination, player.position().add(0, 0.25, 0), trunk.getYRot(), trunk.getXRot());
        }
    }
}
