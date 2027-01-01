package thaumcraft.item.tool;

import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.PlayerTickEvents;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import thaumcraft.wand.WandItem;

public final class PlayerItemTickEvents {
    private PlayerItemTickEvents() {
    }

    public static void register() {
        PlayerTickEvents.END_PLAYER_TICK.register(PlayerItemTickEvents::tick);
    }

    private static void tick(Player player) {
        var inventory = player.getInventory();
        int selected = inventory.selected;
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
