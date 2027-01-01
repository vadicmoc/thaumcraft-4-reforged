package thaumcraft.item.tool;

import java.util.Map;
import java.util.WeakHashMap;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerEntityEvents;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.item.ItemEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;
import thaumcraft.platform.FollowingItemMotion;

public final class FollowingItems {
    private static final int START_AGE = 20;
    private static final double ATTRACT_RANGE = 2.0;
    private static final double ARRIVE_DISTANCE = 0.5;
    private static final Map<ItemEntity, Follow> FOLLOWING = new WeakHashMap<>();
    private static final ThreadLocal<Player> DROP_TARGET = new ThreadLocal<>();

    private static final class Follow {
        private final Entity target;
        private int age = START_AGE;

        private Follow(Entity target) {
            this.target = target;
        }
    }

    private FollowingItems() {
    }

    public static void register() {
        ServerEntityEvents.ENTITY_LOAD.register((entity, world) -> {
            if (!(entity instanceof ItemEntity item)) {
                return;
            }
            Player target = DROP_TARGET.get();
            if (target != null) {
                follow(item, target);
            } else if (ToolKeys.SAVED_GRAVITY.has(item) && !FOLLOWING.containsKey(item)) {
                release(item);
            }
        });
    }

    public static void beginDropContext(Entity breaker, ItemStack tool) {
        if (breaker instanceof Player player && tool.getItem() instanceof PrimalCrusherItem && !player.isShiftKeyDown()) {
            DROP_TARGET.set(player);
        }
    }

    public static void endDropContext() {
        DROP_TARGET.remove();
    }

    public static boolean isFollowing(ItemEntity item) {
        return item.level().isClientSide() ? ToolKeys.FOLLOWING.get(item) : FOLLOWING.containsKey(item);
    }

    public static void follow(ItemEntity item, Entity target) {
        if (item.level().isClientSide() || isFollowing(item)) {
            return;
        }
        FOLLOWING.put(item, new Follow(target));
        ToolKeys.SAVED_GRAVITY.set(item, item.isNoGravity());
        item.setNoGravity(true);
        item.noPhysics = true;
        item.setDeltaMovement(Vec3.ZERO);
        ToolKeys.FOLLOWING.set(item, true);
        ToolKeys.FOLLOWING.sync(item);
        FollowingItemMotion.sync(item);
    }

    public static void tick(ItemEntity item) {
        if (item.level().isClientSide()) {
            if (isFollowing(item)) {
                item.setNoGravity(true);
                item.noPhysics = true;
            }
            return;
        }
        Follow follow = FOLLOWING.get(item);
        if (follow == null) {
            return;
        }
        Entity target = follow.target;
        if (target == null || target.isRemoved() || target.level() != item.level()) {
            release(item);
            return;
        }
        Vec3 goal = new Vec3(target.getX(), target.getBoundingBox().minY + target.getBbHeight() / 2.0F, target.getZ());
        Vec3 offset = goal.subtract(item.position());
        if (follow.age > 1) {
            follow.age--;
        }
        double distance = offset.length();
        if (distance > ARRIVE_DISTANCE) {
            FollowingItemMotion.tick(item, offset.scale(1.0 / (distance * follow.age)));
        } else {
            item.setDeltaMovement(item.getDeltaMovement().scale(0.1));
            release(item);
        }
    }

    public static void attractNear(ServerLevel level, BlockPos pos, Entity target) {
        AABB area = new AABB(pos).inflate(ATTRACT_RANGE - 0.5);
        for (ItemEntity item : level.getEntitiesOfClass(ItemEntity.class, area)) {
            if (!item.isRemoved() && item.tickCount == 0 && !isFollowing(item)) {
                follow(item, target);
            }
        }
    }

    private static void release(ItemEntity item) {
        FOLLOWING.remove(item);
        item.setNoGravity(ToolKeys.SAVED_GRAVITY.get(item));
        ToolKeys.SAVED_GRAVITY.remove(item);
        item.noPhysics = false;
        ToolKeys.FOLLOWING.set(item, false);
        ToolKeys.FOLLOWING.sync(item);
        FollowingItemMotion.sync(item);
    }
}
