package thaumcraft.client.aspect;

import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import thaumcraft.aspect.Aspect;
import thaumcraft.research.Knowledge;
import thaumcraft.research.ScanKind;
import thaumcraft.research.ScanManager;

public final class AspectVisibility {
    private AspectVisibility() {
    }

    public static boolean isScanned(ItemStack stack) {
        Player player = Minecraft.getInstance().player;
        if (player == null || stack.isEmpty()) {
            return false;
        }
        if (player.isCreative()) {
            return true;
        }

        // Use the same key resolution as the scan target. Item stacks with
        // components or bonus aspects may have a variant key rather than the
        // plain registry item id.
        ScanManager.Target target = ScanManager.resolveStack(stack);
        return target != null && Knowledge.get(player).isScanned(target.kind(), target.key());
    }

    public static boolean isKnown(Aspect aspect) {
        Player player = Minecraft.getInstance().player;
        return player != null && (player.isCreative() || Knowledge.get(player).hasDiscoveredAspect(aspect));
    }
}
