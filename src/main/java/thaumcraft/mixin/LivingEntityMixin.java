package thaumcraft.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.effect.WarpEffectEvents;

@Mixin(LivingEntity.class)
public abstract class LivingEntityMixin {
    @Inject(method = "completeUsingItem", at = @At("HEAD"))
    private void thaumcraft$onFinishedUsingItem(CallbackInfo callbackInfo) {
        LivingEntity entity = (LivingEntity) (Object) this;
        ItemStack consumed = entity.getUseItem().copy();
        WarpEffectEvents.finishedUsingItem(entity, consumed);
    }
}
