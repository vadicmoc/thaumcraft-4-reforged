package thaumcraft.client.mixin;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.client.multiplayer.ClientCommonPacketListenerImpl;
import net.minecraft.network.protocol.game.ClientboundContainerSetContentPacket;
import net.minecraft.network.protocol.game.ClientboundContainerSetSlotPacket;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientCommonPacketListenerImpl.class)
public abstract class ClientPacketListenerMixin {
    @Inject(method = "handleContainerSetSlot", at = @At("TAIL"))
    private void thaumcraft$refreshSlotWidgets(ClientboundContainerSetSlotPacket packet, CallbackInfo callbackInfo) {
        thaumcraft$refreshOpenContainer();
    }

    @Inject(method = "handleContainerContent", at = @At("TAIL"))
    private void thaumcraft$refreshContainerWidgets(ClientboundContainerSetContentPacket packet, CallbackInfo callbackInfo) {
        thaumcraft$refreshOpenContainer();
    }

    private static void thaumcraft$refreshOpenContainer() {
        Screen screen = Minecraft.getInstance().gui.screen();
        if (screen instanceof AbstractContainerScreen<?> containerScreen) {
            ((AbstractContainerScreenAccessor) containerScreen).thaumcraft$updateSlotWidgets();
        }
    }
}
