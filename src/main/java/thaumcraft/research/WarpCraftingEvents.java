package thaumcraft.research;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.item.ItemStack;

public final class WarpCraftingEvents {
    private WarpCraftingEvents() {
    }

    public static void onItemCrafted(ServerPlayer player, ItemStack crafted) {
        Warp.onItemCrafted(player, crafted);
    }
}
