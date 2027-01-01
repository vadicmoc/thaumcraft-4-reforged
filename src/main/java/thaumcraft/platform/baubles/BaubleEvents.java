package thaumcraft.platform.baubles;

import java.util.ArrayList;
import net.fabricmc.fabric.api.entity.event.v1.ServerLivingEntityEvents;
import net.fabricmc.fabric.api.entity.event.v1.ServerPlayerEvents;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.event.player.UseItemCallback;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.gamerules.GameRules;
import thaumcraft.platform.Bauble;
import thaumcraft.platform.BaubleType;
import thaumcraft.platform.Baubles;

public final class BaubleEvents {
    private BaubleEvents() {
    }

    public static void register() {
        UseItemCallback.EVENT.register((player, level, hand) -> {
            ItemStack held = player.getItemInHand(hand);
            if (held.isEmpty() || !(held.getItem() instanceof Bauble bauble) || player.isSpectator()) {
                return null;
            }

            BaubleType type = bauble.getBaubleType(held);
            BaubleInventory inventory = BaubleAttachments.inventory(player);
            for (int slot = 0; slot < Baubles.slotCount(); slot++) {
                if (Baubles.slotType(slot) != type || !inventory.getItem(slot).isEmpty()
                    || !BaubleInventory.isValidFor(type, held, player)) {
                    continue;
                }

                if (!level.isClientSide()) {
                    inventory.setItem(slot, held.copyWithCount(1));
                    if (!player.getAbilities().instabuild) {
                        held.shrink(1);
                        player.setItemInHand(hand, held.isEmpty() ? ItemStack.EMPTY : held);
                    }
                }
                return InteractionResult.SUCCESS;
            }
            return null;
        });

        ServerTickEvents.END_SERVER_TICK.register(server -> {
            for (ServerPlayer player : server.getPlayerList().getPlayers()) {
                BaubleInventory inventory = BaubleAttachments.inventory(player);
                for (int slot = 0; slot < Baubles.slotCount(); slot++) {
                    ItemStack stack = inventory.getItem(slot);
                    if (stack.getItem() instanceof Bauble bauble) {
                        bauble.onWornTick(stack, player);
                    }
                }
            }
        });

        ServerPlayerEvents.COPY_FROM.register((oldPlayer, newPlayer, alive) -> {
            boolean keepInventory = oldPlayer.level().getGameRules().get(GameRules.KEEP_INVENTORY);
            if (alive || keepInventory) {
                BaubleAttachments.copyToRespawnedPlayer(oldPlayer, newPlayer);
            }
        });

        ServerLivingEntityEvents.AFTER_DEATH.register((entity, damageSource) -> {
            if (entity instanceof Player player
                && player.level() instanceof ServerLevel level
                && !level.getGameRules().get(GameRules.KEEP_INVENTORY)) {
                ArrayList<ItemEntity> drops = new ArrayList<>();
                BaubleAttachments.inventory(player).dropAll(drops);
                for (ItemEntity drop : drops) {
                    level.addFreshEntity(drop);
                }
            }
        });
    }
}
