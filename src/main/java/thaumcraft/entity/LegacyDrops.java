package thaumcraft.entity;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.minecraft.world.entity.npc.villager.Villager;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import thaumcraft.registry.ModItems;

public final class LegacyDrops {
    private LegacyDrops() {
    }

    public static void register() {
        ServerLivingEntityEvents.AFTER_DEATH.register(LegacyDrops::onDeath);
    }

    private static void onDeath(LivingEntity mob, net.minecraft.world.damagesource.DamageSource source) {
        if (!(mob.level() instanceof ServerLevel level)) return;
        LivingEntity killer = source.getEntity() instanceof LivingEntity living ? living : null;
        boolean zombie = mob instanceof Zombie
            && !(mob instanceof thaumcraft.entity.monster.BrainyZombie)
            && killer != null;
        if (!zombie && !(mob instanceof Villager)) return;

        int looting = killer != null
            ? EnchantmentHelper.getEnchantmentLevel(
                level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT).getOrThrow(Enchantments.LOOTING),
                killer
            )
            : 0;
        if (mob.getRandom().nextInt(10) - looting < 1) {
            ItemStack drop = new ItemStack(zombie ? ModItems.ZOMBIE_BRAIN.get() : ModItems.GOLD_COIN.get());
            ItemEntity item = new ItemEntity(level, mob.getX(), mob.getY() + mob.getEyeHeight(), mob.getZ(), drop);
            level.addFreshEntity(item);
        }
    }
}
