package thaumcraft.device;

import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.GameRules;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.material.Fluids;
import thaumcraft.aspect.Aspect;
import thaumcraft.aspect.AspectList;
import thaumcraft.damage.ModDamageTypes;
import thaumcraft.item.BathSaltsItem;
import thaumcraft.item.AspectTooltips;
import thaumcraft.registry.ModBlocks;
import thaumcraft.registry.ModItems;
import thaumcraft.research.ScanManager;

public final class FluidItemEvents {
    private FluidItemEvents() {
    }

    public static void register() {
        ServerLivingEntityEvents.AFTER_DEATH.register(FluidItemEvents::onLivingDeath);
    }

    public static void onItemExpire(ItemEntity itemEntity) {
        if (!(itemEntity.getItem().getItem() instanceof BathSaltsItem)) {
            return;
        }
        Level level = itemEntity.level();
        BlockPos pos = itemEntity.blockPosition();
        if (level.getBlockState(pos).is(Blocks.WATER) && level.getFluidState(pos).isSource() && level.getFluidState(pos).getType() == Fluids.WATER) {
            level.setBlock(pos, ModBlocks.PURIFYING_FLUID.get().defaultBlockState(), 3);
        }
    }

    private static void onLivingDeath(LivingEntity entity, net.minecraft.world.damagesource.DamageSource source) {
        if (!source.is(ModDamageTypes.DISSOLVE) || !entity.level().getGameRules().getBoolean(GameRules.RULE_DOMOBLOOT)) {
            return;
        }
        AspectList aspects = ScanManager.entityAspects(entity);
        if (aspects == null || aspects.isEmpty()) {
            return;
        }
        for (Aspect aspect : aspects.getAspects()) {
            int aspectAmount = aspects.getAmount(aspect);
            if (aspectAmount < 1 || entity.getRandom().nextBoolean()) {
                continue;
            }
            int amount = Math.max(1, (1 + entity.getRandom().nextInt(aspectAmount)) / 2);
            ItemStack essence = new ItemStack(ModItems.CRYSTALLIZED_ESSENCE.get(), amount);
            AspectTooltips.setSingle(essence, aspect, 1);
            entity.level().addFreshEntity(new ItemEntity(entity.level(), entity.getX(), entity.getY() + entity.getEyeHeight(), entity.getZ(), essence));
        }
    }
}
