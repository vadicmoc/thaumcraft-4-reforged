package thaumcraft.mixin;

import net.minecraft.world.entity.Mob;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import thaumcraft.entity.monster.ChampionModifier;

@Mixin(Mob.class)
public abstract class MobMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void thaumcraft$championTick(CallbackInfo callbackInfo) {
        ChampionModifier.tick((Mob) (Object) this);
    }
}
