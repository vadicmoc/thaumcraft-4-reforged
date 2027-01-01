package thaumcraft.mixin;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.ItemInstance;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thaumcraft.item.tool.ElementalPickaxeItem;
import thaumcraft.item.tool.PrimalCrusherItem;
import thaumcraft.item.tool.SpecialMining;
import thaumcraft.wand.Wands;
import thaumcraft.wand.focus.ExcavationFocus;
import thaumcraft.wand.focus.FocusItem;

@Mixin(Block.class)
public abstract class BlockMixin {
    @Inject(
        method = "getDrops(Lnet/minecraft/world/level/block/state/BlockState;Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/core/BlockPos;Lnet/minecraft/world/level/block/entity/BlockEntity;Lnet/minecraft/world/entity/Entity;Lnet/minecraft/world/item/ItemInstance;)Ljava/util/List;",
        at = @At("RETURN"),
        cancellable = true
    )
    private static void thaumcraft$modifySpecialMiningDrops(
        BlockState state,
        ServerLevel level,
        BlockPos pos,
        BlockEntity blockEntity,
        Entity breaker,
        ItemInstance heldInstance,
        CallbackInfoReturnable<List<ItemStack>> callback
    ) {
        ItemStack held = (ItemStack) heldInstance;
        if (!(breaker instanceof Player player) || callback.getReturnValue().isEmpty()) {
            return;
        }
        int fortune;
        if (held.getItem() instanceof ElementalPickaxeItem || held.getItem() instanceof PrimalCrusherItem) {
            fortune = level.registryAccess().lookupOrThrow(net.minecraft.core.registries.Registries.ENCHANTMENT)
                .get(Enchantments.FORTUNE).map(holder -> EnchantmentHelper.getItemEnchantmentLevel(holder, held)).orElse(0);
        } else if (Wands.isWand(held) && Wands.getFocus(held) instanceof FocusItem focus && focus.isUpgradedWith(Wands.getFocusItem(held), ExcavationFocus.DOWSING)) {
            fortune = Wands.getFocusTreasure(held);
        } else {
            return;
        }
        List<ItemEntity> dropEntities = new ArrayList<>();
        for (ItemStack stack : callback.getReturnValue()) {
            dropEntities.add(new ItemEntity(level, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, stack.copy()));
        }
        if (SpecialMining.replaceDrops(state, dropEntities, 0.2F + fortune * 0.075F, level.getRandom())) {
            List<ItemStack> modified = dropEntities.stream().map(ItemEntity::getItem).toList();
            callback.setReturnValue(modified);
            level.playSound(null, pos.getX() + 0.5, pos.getY() + 0.5, pos.getZ() + 0.5, SoundEvents.EXPERIENCE_ORB_PICKUP, SoundSource.BLOCKS, 0.2F, 0.7F + level.getRandom().nextFloat() * 0.2F);
        }
    }
}
