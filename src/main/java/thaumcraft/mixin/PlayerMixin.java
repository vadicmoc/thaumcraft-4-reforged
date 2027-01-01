package thaumcraft.mixin;

import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.state.BlockState;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import thaumcraft.item.armor.ArmorEvents;

@Mixin(Player.class)
public abstract class PlayerMixin {
    @Inject(method = "getDestroySpeed", at = @At("RETURN"), cancellable = true)
    private void thaumcraft$modifyBreakSpeed(BlockState state, CallbackInfoReturnable<Float> callbackInfo) {
        Player player = (Player) (Object) this;
        callbackInfo.setReturnValue(ArmorEvents.onBreakSpeed(player, state, callbackInfo.getReturnValue()));
    }
}
