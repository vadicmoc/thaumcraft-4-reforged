package thaumcraft.entity;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import thaumcraft.aspect.Aspect;
import thaumcraft.aspect.AspectHelper;
import thaumcraft.aspect.AspectList;
import thaumcraft.research.ScanManager;
import thaumcraft.registry.ModEffects;

public final class AspectOrbEvents {
    private AspectOrbEvents() {
    }

    public static void register() {
        ServerLivingEntityEvents.AFTER_DEATH.register(AspectOrbEvents::onLivingDeath);
    }

    private static void onLivingDeath(net.minecraft.world.entity.LivingEntity entity, net.minecraft.world.damagesource.DamageSource source) {
        if (entity.level().isClientSide() || entity.getLastHurtByPlayer() == null || (!(entity instanceof TaintedMob) && entity.hasEffect(ModEffects.TAINT_POISON))) {
            return;
        }
        AspectList aspects = ScanManager.entityAspects(entity);
        if (aspects == null || aspects.isEmpty()) {
            return;
        }
        AspectList primal = AspectHelper.reduceToPrimals(aspects, true);
        var random = entity.getRandom();
        for (Aspect aspect : primal.getAspects()) {
            if (random.nextBoolean()) {
                int amount = 1 + random.nextInt(Math.max(1, primal.getAmount(aspect)));
                AspectOrb orb = AspectOrb.create(entity.level(), entity.getX(), entity.getY() + entity.getBbHeight() * 0.5, entity.getZ(), aspect, amount);
                if (orb != null) {
                    entity.level().addFreshEntity(orb);
                }
            }
        }
    }
}
