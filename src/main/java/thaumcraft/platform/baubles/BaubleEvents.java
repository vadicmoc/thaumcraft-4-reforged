package thaumcraft.platform.baubles;

import java.util.ArrayList;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.gamerules.GameRules;
import thaumcraft.platform.Bauble;
import thaumcraft.platform.Baubles;

public final class BaubleEvents {
    private BaubleEvents() {
    }

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                BaubleInventory inventory = BaubleAttachments.inventory(player);
                for (int slot = 0; slot < Baubles.slotCount(); slot++) {
                    ItemStack stack = inventory.getItem(slot);
                    if (stack.getItem() instanceof Bauble bauble) {
                        bauble.onWornTick(stack, player);
                    }
                }
            }
        });

        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
            if (entity instanceof Player player
                && player.level() instanceof ServerLevel level
                && !level.getGameRules().get(GameRules.KEEP_INVENTORY)) {
                ArrayList<ItemEntity> drops = new ArrayList<>();
                BaubleAttachments.inventory(player).dropAll(drops);
                for (ItemEntity drop : drops) {
                    level.addFreshEntity(drop);
                }
            }
        });
    }
}
