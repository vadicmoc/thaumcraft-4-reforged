package thaumcraft.effect;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.phys.Vec3;
import thaumcraft.alchemy.AlchemyHooks;
import thaumcraft.entity.TaintedMob;
import thaumcraft.entity.monster.taint.TaintMobFactory;
import thaumcraft.registry.ModEffects;
import thaumcraft.registry.ModItems;

public final class TaintPoisonEvents {
    private TaintPoisonEvents() {
    }

    public static void register() {
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerLevel level : server.getAllLevels()) {
                for (var player : level.players()) {
                    carriedTaint(player);
                }
            }
        });
        ServerLivingEntityEvents.ALLOW_DEATH.register(TaintPoisonEvents::onLivingDeath);
    }

    private static void carriedTaint(net.minecraft.server.level.ServerPlayer player) {
        if (player.getType().builtInRegistryHolder().is(net.minecraft.tags.EntityTypeTags.UNDEAD) || player.hasEffect(ModEffects.TAINT_POISON)) {
            return;
        }
        for (int slot = 0; slot < player.getInventory().getContainerSize(); slot++) {
            var stack = player.getInventory().getItem(slot);
            if ((stack.is(ModItems.TAINTED_GOO.get()) || stack.is(ModItems.TAINT_TENDRIL.get())) && player.getRandom().nextInt(4321) <= stack.getCount()) {
                player.addEffect(new net.minecraft.world.effect.MobEffectInstance(ModEffects.TAINT_POISON, 120, 0, false, true));
                player.sendSystemMessage(net.minecraft.network.chat.Component.translatable("tc.taint_item_poison", stack.getHoverName().copy().withStyle(net.minecraft.ChatFormatting.DARK_PURPLE, net.minecraft.ChatFormatting.ITALIC)));
                stack.shrink(1);
                break;
            }
        }
    }

    private static boolean onLivingDeath(LivingEntity original, net.minecraft.world.damagesource.DamageSource source, float damageAmount) {
        if (!(original.level() instanceof ServerLevel level) || original instanceof TaintedMob || !original.hasEffect(ModEffects.TAINT_POISON)) {
            return true;
        }
        Entity replacement = TaintMobFactory.createReplacement(original);
        if (replacement != null) {
            if (level.addFreshEntity(replacement)) {
                original.discard();
                return false;
            }
            return true;
        }
        int size = (int) (1.0F + Math.min(original.getMaxHealth() / 10.0F, 6.0F));
        if (AlchemyHooks.spawnThaumicSlime(level, new Vec3(original.getX(), original.getY(), original.getZ()), size)) {
            original.discard();
            return false;
        }
        return true;
    }
}
