package thaumcraft.item.tool;

import net.fabricmc.fabric.api.event.player.AttackEntityCallback;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;

public final class ToolAttackEvents {
    private ToolAttackEvents() {
    }

    public static void register() {
        AttackEntityCallback.EVENT.register((player, level, hand, target, hitResult) -> {
            if (hand != InteractionHand.MAIN_HAND) return InteractionResult.PASS;
            var stack = player.getMainHandItem();
            if (stack.getItem() instanceof ElementalSwordItem item) {
                item.onLeftClickEntity(stack, player, target);
            } else if (stack.getItem() instanceof ElementalPickaxeItem item) {
                item.onLeftClickEntity(stack, player, target);
            } else if (stack.getItem() instanceof VoidPickaxeItem item) {
                item.onLeftClickEntity(stack, player, target);
            } else if (stack.getItem() instanceof VoidAxeItem item) {
                item.onLeftClickEntity(stack, player, target);
            } else if (stack.getItem() instanceof VoidShovelItem item) {
                item.onLeftClickEntity(stack, player, target);
            } else if (stack.getItem() instanceof VoidHoeItem item) {
                item.onLeftClickEntity(stack, player, target);
            }
            return InteractionResult.PASS;
        });
    }
}
