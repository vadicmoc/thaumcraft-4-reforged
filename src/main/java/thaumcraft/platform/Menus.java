package thaumcraft.platform;

import net.fabricmc.fabric.api.screenhandler.v1.ExtendedScreenHandlerType;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraft.world.flag.FeatureFlags;
import thaumcraft.platform.Menus.PosFactory;
import thaumcraft.platform.Menus.EntityFactory;

public final class Menus {
    private Menus() {
    }

    @FunctionalInterface
    public interface PosFactory<M extends AbstractContainerMenu> {
        M create(int containerId, Inventory inventory, BlockPos pos);
    }

    public static <M extends AbstractContainerMenu> MenuType<M> withPos(PosFactory<M> factory) {
        return new ExtendedScreenHandlerType<>(factory::create, BlockPos.STREAM_CODEC);
    }

    @FunctionalInterface
    public interface EntityFactory<M extends AbstractContainerMenu> {
        M create(int containerId, Inventory inventory, int entityId);
    }

    public static <M extends AbstractContainerMenu> MenuType<M> withEntity(EntityFactory<M> factory) {
        return new ExtendedScreenHandlerType<>(factory::create, net.minecraft.network.codec.ByteBufCodecs.VAR_INT);
    }

    public static <M extends AbstractContainerMenu> MenuType<M> simple(MenuType.MenuSupplier<M> factory) {
        return new MenuType<>(factory, FeatureFlags.DEFAULT_FLAGS);
    }
}
