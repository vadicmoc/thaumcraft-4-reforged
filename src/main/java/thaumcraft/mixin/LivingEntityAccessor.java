package thaumcraft.mixin;

import net.minecraft.world.entity.LivingEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(LivingEntity.class)
public interface LivingEntityAccessor {
    @Accessor("attackStrengthTicker")
    int thaumcraft$getAttackStrengthTicker();

    @Accessor("attackStrengthTicker")
    void thaumcraft$setAttackStrengthTicker(int value);

    @Accessor("lastHurt")
    float thaumcraft$getLastHurt();

    @Accessor("lastHurt")
    void thaumcraft$setLastHurt(float value);
}
