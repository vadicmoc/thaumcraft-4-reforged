package thaumcraft.mixin;

import net.minecraft.world.entity.item.ItemEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.device.FluidItemEvents;
import thaumcraft.item.tool.FollowingItems;
import thaumcraft.item.BathSaltsItem;

@Mixin(ItemEntity.class)
public abstract class ItemEntityMixin {
    @Inject(method = "tick", at = @At("HEAD"))
    private void thaumcraft$onItemTick(CallbackInfo callbackInfo) {
        ItemEntity item = (ItemEntity) (Object) this;
        if (!item.level().isClientSide() && item.getAge() >= 5999) {
            FluidItemEvents.onItemExpire(item);
        }
        FollowingItems.tick(item);
        if (item.getItem().getItem() instanceof BathSaltsItem && item.getAge() >= 200) {
            item.discard();
        }
    }
}
