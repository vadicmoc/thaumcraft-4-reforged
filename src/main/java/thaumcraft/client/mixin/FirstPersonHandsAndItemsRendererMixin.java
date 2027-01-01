package thaumcraft.client.mixin;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.FirstPersonHandsAndItemsRenderer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.client.render.ThaumometerHandRenderer;
import thaumcraft.registry.ModItems;

@Mixin(FirstPersonHandsAndItemsRenderer.class)
public abstract class FirstPersonHandsAndItemsRendererMixin {
    @Inject(method = "submitArmWithItem", at = @At("HEAD"), cancellable = true)
    private void thaumcraft$renderThaumometer(PlayerRenderState playerState,
                                               FirstPersonHandsAndItemsRenderState hands,
                                               float partialTicks,
                                               float xRot,
                                               InteractionHand hand,
                                               float attack,
                                               ItemStack itemStack,
                                               float inverseArmHeight,
                                               PoseStack poseStack,
                                               SubmitNodeCollector collector,
                                               int lightCoords,
                                               CallbackInfo callbackInfo) {
        if (hand != InteractionHand.MAIN_HAND || !itemStack.is(ModItems.THAUMOMETER.get())) {
            return;
        }
        ThaumometerHandRenderer.render(playerState, hands, attack, 1.0F - inverseArmHeight, poseStack, collector, lightCoords);
        callbackInfo.cancel();
    }
}
