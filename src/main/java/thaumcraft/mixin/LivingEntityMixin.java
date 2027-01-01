package thaumcraft.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.ModifyVariable;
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
    @Inject(method = "jumpFromGround", at = @At("TAIL"))
    private void thaumcraft$onJump(CallbackInfo callbackInfo) {
        thaumcraft.item.armor.ArmorEvents.onJump((LivingEntity) (Object) this);
    }

    @ModifyVariable(method = "hurtServer", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private float thaumcraft$modifyIncomingDamage(float amount, ServerLevel level, DamageSource source) {
        LivingEntity entity = (LivingEntity) (Object) this;
        amount = thaumcraft.item.armor.ArmorEvents.onIncomingDamage(entity, source, amount);
        return thaumcraft.item.gear.RunicShield.onIncomingDamage(entity, source, amount);
    }

    @ModifyVariable(method = "actuallyHurt", at = @At("HEAD"), argsOnly = true, ordinal = 0)
    private float thaumcraft$modifyPostArmorDamage(float amount, ServerLevel level, DamageSource source) {
        return thaumcraft.item.armor.ArmorEvents.onDamage((LivingEntity) (Object) this, source, amount);
    }

}
