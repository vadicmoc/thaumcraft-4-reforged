package thaumcraft.device;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;

public final class WardedPearlEvents {
    private WardedPearlEvents() {
    }

    public static void register() {
        ServerEntityEvents.ENTITY_LOAD.register(WardedPearlEvents::onEntityLoad);
    }

    private static void onEntityLoad(Entity entity, net.minecraft.server.level.ServerLevel level) {
        if (!(entity instanceof ThrownEnderpearl pearl)) {
            return;
        }
        for (BlockPos pos : BlockPos.betweenClosed(pearl.blockPosition().offset(-5, -5, -5), pearl.blockPosition().offset(5, 5, 5))) {
            if (OwnedBlockEntity.at(level, pos) != null) {
                if (pearl.getOwner() instanceof Player player) {
                    player.sendSystemMessage(Component.literal("§5§oThe magic of a nearby warded object destroys the ender pearl."));
                }
                pearl.discard();
                return;
            }
        }
    }
}
