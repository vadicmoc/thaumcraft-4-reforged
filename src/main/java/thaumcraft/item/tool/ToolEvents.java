package thaumcraft.item.tool;

import net.fabricmc.fabric.api.event.player.PlayerBlockBreakEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.tags.BlockTags;
import thaumcraft.wand.Wands;

public final class ToolEvents {
    private ToolEvents() {
    }

    public static void register() {
        PlayerBlockBreakEvents.BEFORE.register(ToolEvents::onBreakBlock);
    }

    private static boolean onBreakBlock(net.minecraft.world.level.Level level, Player player, BlockPos pos, BlockState state, net.minecraft.world.level.block.entity.BlockEntity blockEntity) {
        ItemStack held = player.getMainHandItem();
        if (ToolHarvest.isHarvesting() || !(held.getItem() instanceof ElementalAxeItem) || player.isShiftKeyDown() || !state.is(BlockTags.LOGS)) {
            return true;
        }
        if (level instanceof ServerLevel serverLevel && player instanceof ServerPlayer serverPlayer
            && ElementalAxeItem.breakFurthest(serverLevel, serverPlayer, pos, state)) {
            held.hurtAndBreak(1, serverPlayer, EquipmentSlot.MAINHAND);
            return false;
        }
        return true;
    }
}
