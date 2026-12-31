package thaumcraft.platform;

import java.util.ArrayList;
import java.util.List;
import java.util.function.BiFunction;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.event.lifecycle.v1.ServerLifecycleEvents;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidStorage;
import net.fabricmc.fabric.api.transfer.v1.fluid.FluidVariant;
import net.fabricmc.fabric.api.transfer.v1.fluid.base.SingleFluidStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ContainerStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemStorage;
import net.fabricmc.fabric.api.transfer.v1.item.ItemVariant;
import net.fabricmc.fabric.api.transfer.v1.storage.Storage;
import net.fabricmc.fabric.api.transfer.v1.storage.StorageView;
import net.fabricmc.fabric.api.transfer.v1.transaction.Transaction;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.Container;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.fluids.FluidStack;
import org.jspecify.annotations.Nullable;

public final class Transfer {
    // Fabric measures fluid in droplets: 81,000 droplets per bucket (1,000 mB).
    private static final long DROPLETS_PER_MILLIBUCKET = 81L;
    private static final List<ItemExposure<?>> ITEMS = new ArrayList<>();
    private static final List<FluidExposure<?>> FLUIDS = new ArrayList<>();
    private static boolean registered;

    private Transfer() {
    }

    private record ItemExposure<B extends BlockEntity>(
        Supplier<? extends BlockEntityType<B>> type,
        BiFunction<B, @Nullable Direction, @Nullable Container> provider
    ) {
    }

    private record FluidExposure<B extends BlockEntity>(
        Supplier<? extends BlockEntityType<B>> type,
        BiFunction<B, @Nullable Direction, @Nullable FluidTank> provider
    ) {
    }

    public static final class FluidTank extends SingleFluidStorage {
        private final int capacityMillibuckets;
        private final Predicate<FluidStack> filter;
        private final boolean extractable;
        private final Runnable onChanged;

        public FluidTank(int capacity, Predicate<FluidStack> filter, boolean extractable, Runnable onChanged) {
            this.capacityMillibuckets = capacity;
            this.filter = filter;
            this.extractable = extractable;
            this.onChanged = onChanged;
        }

        public FluidStack getFluid() {
            if (amount <= 0 || variant.isBlank()) {
                return FluidStack.EMPTY;
            }
            return new FluidStack(variant.getFluid(), (int) (amount / DROPLETS_PER_MILLIBUCKET), variant.getComponentsPatch());
        }

        public void setFluid(FluidStack stack) {
            if (stack.isEmpty() || stack.getAmount() <= 0) {
                variant = FluidVariant.blank();
                amount = 0;
            } else {
                variant = FluidVariant.of(stack.getFluid(), stack.getComponentsPatch());
                amount = Math.min((long) stack.getAmount() * DROPLETS_PER_MILLIBUCKET, getCapacity(variant));
            }
            onChanged.run();
        }

        public int getAmount() {
            return (int) (amount / DROPLETS_PER_MILLIBUCKET);
        }

        public int getCapacity() {
            return capacityMillibuckets;
        }

        @Override
        protected long getCapacity(FluidVariant resource) {
            return (long) capacityMillibuckets * DROPLETS_PER_MILLIBUCKET;
        }

        @Override
        protected boolean canInsert(FluidVariant resource) {
            return !resource.isBlank() && filter.test(new FluidStack(
                resource.getFluid(), 1, resource.getComponentsPatch()
            ));
        }

        @Override
        protected boolean canExtract(FluidVariant resource) {
            return extractable;
        }

        @Override
        public boolean supportsExtraction() {
            return extractable;
        }

        @Override
        protected void onFinalCommit() {
            onChanged.run();
        }
    }

    public static <B extends BlockEntity> void exposeItems(
        Supplier<? extends BlockEntityType<B>> type,
        BiFunction<B, @Nullable Direction, @Nullable Container> provider
    ) {
        ITEMS.add(new ItemExposure<>(type, provider));
    }

    public static <B extends BlockEntity> void exposeFluids(
        Supplier<? extends BlockEntityType<B>> type,
        BiFunction<B, @Nullable Direction, @Nullable FluidTank> provider
    ) {
        FLUIDS.add(new FluidExposure<>(type, provider));
    }

    public static void register() {
        ServerLifecycleEvents.SERVER_STARTING.register(server -> {
            if (registered) return;
            registered = true;
            for (ItemExposure<?> exposure : ITEMS) {
                registerItems(exposure);
            }
            for (FluidExposure<?> exposure : FLUIDS) {
                registerFluids(exposure);
            }
        });
    }

    private static <B extends BlockEntity> void registerItems(ItemExposure<B> exposure) {
        ItemStorage.SIDED.registerForBlockEntity(
            (entity, side) -> {
                Container container = exposure.provider().apply(entity, side);
                return container == null ? null : ContainerStorage.of(container, side);
            },
            exposure.type().get()
        );
    }

    private static <B extends BlockEntity> void registerFluids(FluidExposure<B> exposure) {
        FluidStorage.SIDED.registerForBlockEntity(
            (entity, side) -> exposure.provider().apply(entity, side),
            exposure.type().get()
        );
    }

    private static @Nullable Storage<ItemVariant> items(Level level, BlockPos pos, @Nullable Direction side) {
        return ItemStorage.SIDED.find(level, pos, side);
    }

    private static @Nullable Storage<FluidVariant> fluids(Level level, BlockPos pos, @Nullable Direction side) {
        return FluidStorage.SIDED.find(level, pos, side);
    }

    public static boolean hasItems(Level level, BlockPos pos, @Nullable Direction side) {
        return items(level, pos, side) != null;
    }

    public static boolean hasFluids(Level level, BlockPos pos, @Nullable Direction side) {
        return fluids(level, pos, side) != null;
    }

    public static List<ItemStack> contents(Level level, BlockPos pos, @Nullable Direction side) {
        Storage<ItemVariant> storage = items(level, pos, side);
        if (storage == null) return List.of();
        List<ItemStack> result = new ArrayList<>();
        for (StorageView<ItemVariant> view : storage.nonEmptyViews()) {
            result.add(view.getResource().toStack((int) view.getAmount()));
        }
        return List.copyOf(result);
    }

    public static int count(Level level, BlockPos pos, @Nullable Direction side, Predicate<ItemStack> filter) {
        Storage<ItemVariant> storage = items(level, pos, side);
        if (storage == null) return 0;
        int total = 0;
        for (StorageView<ItemVariant> view : storage.nonEmptyViews()) {
            if (filter.test(view.getResource().toStack(1))) {
                total += (int) view.getAmount();
            }
        }
        return total;
    }

    public static ItemStack insert(Level level, BlockPos pos, @Nullable Direction side, ItemStack stack, boolean simulate) {
        Storage<ItemVariant> storage = items(level, pos, side);
        if (storage == null || stack.isEmpty()) return stack;
        long inserted;
        try (Transaction transaction = Transaction.openOuter()) {
            inserted = storage.insert(ItemVariant.of(stack), stack.getCount(), transaction);
            if (!simulate) transaction.commit();
        }
        return stack.copyWithCount(stack.getCount() - (int) inserted);
    }

    public static ItemStack extract(Level level, BlockPos pos, @Nullable Direction side, Predicate<ItemStack> filter, int maxAmount, boolean simulate) {
        Storage<ItemVariant> storage = items(level, pos, side);
        if (storage == null || maxAmount <= 0) return ItemStack.EMPTY;
        for (StorageView<ItemVariant> view : storage.nonEmptyViews()) {
            ItemVariant resource = view.getResource();
            if (!filter.test(resource.toStack(1))) continue;
            long extracted;
            try (Transaction transaction = Transaction.openOuter()) {
                extracted = storage.extract(resource, maxAmount, transaction);
                if (!simulate && extracted > 0) transaction.commit();
            }
            if (extracted > 0) return resource.toStack((int) extracted);
        }
        return ItemStack.EMPTY;
    }

    public static int countFluid(Level level, BlockPos pos, @Nullable Direction side, Predicate<FluidStack> filter) {
        Storage<FluidVariant> storage = fluids(level, pos, side);
        if (storage == null) return 0;
        long total = 0;
        for (StorageView<FluidVariant> view : storage.nonEmptyViews()) {
            FluidVariant resource = view.getResource();
            if (filter.test(new FluidStack(resource.getFluid(), 1, resource.getComponentsPatch()))) {
                total += view.getAmount();
            }
        }
        return (int) (total / DROPLETS_PER_MILLIBUCKET);
    }

    public static FluidStack insertFluid(Level level, BlockPos pos, @Nullable Direction side, FluidStack stack, boolean simulate) {
        Storage<FluidVariant> storage = fluids(level, pos, side);
        if (storage == null || stack.isEmpty()) return stack;
        long requested = (long) stack.getAmount() * DROPLETS_PER_MILLIBUCKET;
        long inserted;
        try (Transaction transaction = Transaction.openOuter()) {
            inserted = storage.insert(FluidVariant.of(stack.getFluid(), stack.getComponentsPatch()), requested, transaction);
            if (!simulate) transaction.commit();
        }
        int remaining = stack.getAmount() - (int) (inserted / DROPLETS_PER_MILLIBUCKET);
        return remaining > 0 ? stack.copyWithAmount(remaining) : FluidStack.EMPTY;
    }

    public static FluidStack extractFluid(Level level, BlockPos pos, @Nullable Direction side, Predicate<FluidStack> filter, int maxAmount, boolean simulate) {
        Storage<FluidVariant> storage = fluids(level, pos, side);
        if (storage == null || maxAmount <= 0) return FluidStack.EMPTY;
        for (StorageView<FluidVariant> view : storage.nonEmptyViews()) {
            FluidVariant resource = view.getResource();
            if (!filter.test(new FluidStack(resource.getFluid(), 1, resource.getComponentsPatch()))) continue;
            long extracted;
            try (Transaction transaction = Transaction.openOuter()) {
                extracted = storage.extract(resource, (long) maxAmount * DROPLETS_PER_MILLIBUCKET, transaction);
                if (!simulate && extracted > 0) transaction.commit();
            }
            if (extracted > 0) {
                int millibuckets = (int) (extracted / DROPLETS_PER_MILLIBUCKET);
                if (millibuckets > 0) {
                    return new FluidStack(resource.getFluid(), millibuckets, resource.getComponentsPatch());
                }
            }
        }
        return FluidStack.EMPTY;
    }
}
