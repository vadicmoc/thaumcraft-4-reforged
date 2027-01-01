package thaumcraft.item.tool;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import thaumcraft.wand.WandItem;

public final class PlayerItemTickEvents {
    private PlayerItemTickEvents() {
    }

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) tick(player);
        });
    }

    public static void tick(Player player) {
        var inventory = player.getInventory();
        int selected = inventory.getSelectedSlot();
        for (int slot = 0; slot < inventory.getContainerSize(); slot++) {
            ItemStack stack = inventory.getItem(slot);
            if (stack.isEmpty()) continue;
            boolean isSelected = slot == selected;
            if (stack.getItem() instanceof WandItem wand) {
                wand.inventoryTick(stack, player.level(), player, slot, isSelected);
            } else if (stack.getItem() instanceof VoidPickaxeItem item) {
                item.inventoryTick(stack, player.level(), player, slot, isSelected);
            } else if (stack.getItem() instanceof VoidAxeItem item) {
                item.inventoryTick(stack, player.level(), player, slot, isSelected);
            } else if (stack.getItem() instanceof VoidShovelItem item) {
                item.inventoryTick(stack, player.level(), player, slot, isSelected);
            } else if (stack.getItem() instanceof VoidHoeItem item) {
                item.inventoryTick(stack, player.level(), player, slot, isSelected);
            }
        }
    }
}
