package thaumcraft.platform;

import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.phys.Vec3;

public final class FollowingItemMotion {
    private FollowingItemMotion() {
    }

    public static void sync(ItemEntity item) {
        item.setDeltaMovement(item.getDeltaMovement());
    }

    public static void tick(ItemEntity item, Vec3 movement) {
        item.setNoGravity(true);
        item.noPhysics = true;
        item.setDeltaMovement(movement);
    }
}
