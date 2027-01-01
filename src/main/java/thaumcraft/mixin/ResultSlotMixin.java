package thaumcraft.mixin;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.ResultSlot;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.research.WarpCraftingEvents;

@Mixin(ResultSlot.class)
public abstract class ResultSlotMixin {
    @Inject(method = "onTake", at = @At("TAIL"))
    private void thaumcraft$onCrafted(Player player, ItemStack crafted, CallbackInfo callbackInfo) {
        if (player instanceof ServerPlayer serverPlayer) {
            WarpCraftingEvents.onItemCrafted(serverPlayer, crafted);
        }
    }
}
