package thaumcraft.client.gear;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.fabricmc.fabric.api.client.item.v1.ItemTooltipCallback;
import thaumcraft.Thaumcraft;
import thaumcraft.infusion.InfusionHooks;
import thaumcraft.research.Warp;

public final class GearTooltips {
    private GearTooltips() {
    }

    public static void register() {
        ItemTooltipCallback.EVENT.register(GearTooltips::onTooltip);
    }

    private static void onTooltip(ItemStack stack, ItemStack.TooltipContext tooltipContext, net.minecraft.world.item.TooltipFlag tooltipFlag, List<Component> lines) {
        int charge = InfusionHooks.getFinalCharge(stack);
        if (charge > 0) {
            event.getToolTip().add(Component.translatable("item.runic.charge").append(" +" + charge).withStyle(ChatFormatting.GOLD));
        }
        Player player = net.minecraft.client.Minecraft.getInstance().player;
        int warp = player == null ? 0 : Warp.getFinalWarp(stack, player);
        if (warp > 0) {
            event.getToolTip().add(Component.translatable("item.warping").append(" " + warp).withStyle(ChatFormatting.DARK_PURPLE));
        }
    }
}
