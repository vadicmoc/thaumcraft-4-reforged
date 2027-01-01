package thaumcraft.wand;

import net.fabricmc.fabric.api.event.player.AttackBlockCallback;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import thaumcraft.wand.focus.FocusItem;

public final class WandEvents {
    private WandEvents() {
    }

    public static void register() {
        AttackBlockCallback.EVENT.register(WandEvents::onLeftClickBlock);
    }

    private static InteractionResult onLeftClickBlock(Player player, net.minecraft.world.level.Level level, InteractionHand hand, net.minecraft.core.BlockPos pos, net.minecraft.core.Direction direction) {
        if (hand != InteractionHand.MAIN_HAND || player.isSpectator()) {
            return InteractionResult.PASS;
        }
        ItemStack stack = player.getMainHandItem();
        if (!Wands.isWand(stack)) {
            return InteractionResult.PASS;
        }
        FocusItem focus = Wands.getFocus(stack);
        if (focus == null || WandManager.isOnCooldown(player)) {
            return InteractionResult.PASS;
        }
        if (focus.onFocusBlockStartBreak(stack, pos, player)) {
            WandManager.setCooldown(player, focus.getActivationCooldown(Wands.getFocusItem(stack)));
            return InteractionResult.SUCCESS;
        }
        return InteractionResult.PASS;
    }
}
