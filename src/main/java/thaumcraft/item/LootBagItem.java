package thaumcraft.item;

import java.util.function.Consumer;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.component.TooltipDisplay;
import net.minecraft.world.level.Level;
import thaumcraft.loot.TcLoot;
import thaumcraft.registry.ModSounds;

public class LootBagItem extends Item {
    public LootBagItem(Properties properties) {
        super(properties.stacksTo(16));
    }

    @Override
    public void appendHoverText(ItemStack stack, TooltipContext context, TooltipDisplay display, Consumer<Component> builder, TooltipFlag flag) {
        super.appendHoverText(stack, context, display, builder, flag);
        builder.accept(Component.translatable("tc.lootbag"));
    }

    private int tier(ItemStack stack) {
        String path = BuiltInRegistries.ITEM.getKey(stack.getItem()).getPath();
        return path.startsWith("rare") ? 2 : path.startsWith("uncommon") ? 1 : 0;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        if (!(level instanceof ServerLevel serverLevel)) {
            return InteractionResult.SUCCESS;
        }
        int tier = tier(stack);
        int rolls = 8 + level.getRandom().nextInt(5);
        java.util.List<ItemEntity> drops = new java.util.ArrayList<>(rolls);
        for (int index = 0; index < rolls; index++) {
            ItemStack loot = TcLoot.generateLoot(level.registryAccess(), tier, level.getRandom());
            if (!loot.isEmpty()) {
                drops.add(new ItemEntity(serverLevel, player.getX(), player.getY(), player.getZ(), loot));
            }
        }
        java.util.List<ItemEntity> spawned = new java.util.ArrayList<>(drops.size());
        for (ItemEntity drop : drops) {
            if (!serverLevel.addFreshEntity(drop)) {
                for (ItemEntity inserted : spawned) {
                    inserted.discard();
                }
                return InteractionResult.PASS;
            }
            spawned.add(drop);
        }
        serverLevel.playSound(null, player.getX(), player.getY(), player.getZ(), ModSounds.COINS.get(), SoundSource.PLAYERS, 0.75F, 1.0F);
        stack.consume(1, player);
        return InteractionResult.SUCCESS;
    }
}

