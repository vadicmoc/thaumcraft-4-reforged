package thaumcraft.platform.baubles;

import java.util.ArrayList;
import net.fabricmc.fabric.api.attachment.v1.AttachmentRegistry;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.core.NonNullList;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import thaumcraft.Thaumcraft;
import thaumcraft.platform.Baubles;

public final class BaubleAttachments {
    private static final AttachmentType<NonNullList<ItemStack>> BAUBLES = AttachmentRegistry.create(
        Thaumcraft.id("baubles"),
        builder -> builder
            .initializer(() -> NonNullList.withSize(Baubles.slotCount(), ItemStack.EMPTY))
            .persistent(ItemStack.OPTIONAL_CODEC.listOf().xmap(BaubleAttachments::toNonNullList, ArrayList::new))
            .syncWith(
                ItemStack.OPTIONAL_LIST_STREAM_CODEC.map(BaubleAttachments::toNonNullList, ArrayList::new),
                AttachmentSyncPredicate.all()
            )
    );

    private BaubleAttachments() {
    }

    /** Forces attachment type registration before player data is decoded. */
    public static void register() {
        // Calling this method initializes the class and its BAUBLES field.
    }

    private static NonNullList<ItemStack> toNonNullList(java.util.List<ItemStack> stacks) {
        NonNullList<ItemStack> result = NonNullList.withSize(Baubles.slotCount(), ItemStack.EMPTY);
        for (int slot = 0; slot < Math.min(result.size(), stacks.size()); slot++) {
            result.set(slot, stacks.get(slot));
        }
        return result;
    }

    public static void copyToRespawnedPlayer(Player oldPlayer, Player newPlayer) {
        NonNullList<ItemStack> source = oldPlayer.getAttachedOrCreate(
            BAUBLES,
            () -> NonNullList.withSize(Baubles.slotCount(), ItemStack.EMPTY)
        );
        NonNullList<ItemStack> copy = NonNullList.withSize(Baubles.slotCount(), ItemStack.EMPTY);
        for (int slot = 0; slot < Math.min(copy.size(), source.size()); slot++) {
            ItemStack stack = source.get(slot);
            copy.set(slot, stack.isEmpty() ? ItemStack.EMPTY : stack.copy());
        }
        newPlayer.setAttached(BAUBLES, copy);
    }

    public static BaubleInventory inventory(Player player) {
        NonNullList<ItemStack> stacks = player.getAttachedOrCreate(
            BAUBLES,
            () -> NonNullList.withSize(Baubles.slotCount(), ItemStack.EMPTY)
        );
        return new BaubleInventory(player, stacks);
    }

    static void sync(Player player, NonNullList<ItemStack> stacks) {
        player.setAttached(BAUBLES, stacks);
    }
}
