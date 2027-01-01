package thaumcraft.platform.registry;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.function.Supplier;
import java.util.function.UnaryOperator;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;

/**
 * Small two-phase registry helper for Fabric. Declarations are queued so
 * mutually-referencing blocks, items and fluids can be registered in order.
 */
public class FabricDeferredRegister<T> {
    private final Registry<T> registry;
    protected final String namespace;
    protected final List<Runnable> pending = new ArrayList<>();
    private boolean registered;

    protected FabricDeferredRegister(Registry<T> registry, String namespace) {
        this.registry = registry;
        this.namespace = namespace;
    }

    public static <T> FabricDeferredRegister<T> create(Registry<T> registry, String namespace) {
        return new FabricDeferredRegister<>(registry, namespace);
    }

    public static Blocks createBlocks(String namespace) {
        return new Blocks(namespace);
    }

    public static Items createItems(String namespace) {
        return new Items(namespace);
    }

    protected Identifier id(String path) {
        return Identifier.fromNamespaceAndPath(this.namespace, path);
    }

    public <V extends T> PendingRegistryEntry<V> register(String path, Supplier<? extends V> factory) {
        Identifier id = id(path);
        PendingRegistryEntry<V> entry = new PendingRegistryEntry<>(id);
        this.pending.add(() -> entry.bind(Registry.register(this.registry, id, factory.get())));
        return entry;
    }

    public void register() {
        if (this.registered) {
            return;
        }
        this.registered = true;
        for (Runnable registration : this.pending) {
            registration.run();
        }
        this.pending.clear();
    }

    public static final class Blocks extends FabricDeferredRegister<Block> {
        private Blocks(String namespace) {
            super(BuiltInRegistries.BLOCK, namespace);
        }

        public <B extends Block> PendingRegistryEntry<B> registerBlock(
            String path,
            Function<BlockBehaviour.Properties, B> factory,
            UnaryOperator<BlockBehaviour.Properties> properties
        ) {
            Identifier id = Identifier.fromNamespaceAndPath(namespace(), path);
            PendingRegistryEntry<B> entry = new PendingRegistryEntry<>(id);
            addPending(() -> {
                BlockBehaviour.Properties configured = properties.apply(
                    BlockBehaviour.Properties.of().setId(ResourceKey.create(Registries.BLOCK, id))
                );
                entry.bind(Registry.register(BuiltInRegistries.BLOCK, id, factory.apply(configured)));
            });
            return entry;
        }

        public PendingRegistryEntry<Block> registerSimpleBlock(String path, Function<BlockBehaviour.Properties, Block> factory) {
            return registerBlock(path, factory, UnaryOperator.identity());
        }

        public PendingRegistryEntry<Block> registerSimpleBlock(String path, UnaryOperator<BlockBehaviour.Properties> properties) {
            return registerBlock(path, Block::new, properties);
        }

        private String namespace() {
            return namespaceValue();
        }
    }

    public static final class Items extends FabricDeferredRegister<Item> {
        private Items(String namespace) {
            super(BuiltInRegistries.ITEM, namespace);
        }

        public <I extends Item> PendingRegistryEntry<I> registerItem(String path, Function<Item.Properties, I> factory) {
            return registerItem(path, factory, UnaryOperator.identity());
        }

        public <I extends Item> PendingRegistryEntry<I> registerItem(
            String path,
            Function<Item.Properties, I> factory,
            UnaryOperator<Item.Properties> properties
        ) {
            Identifier id = Identifier.fromNamespaceAndPath(namespaceValue(), path);
            PendingRegistryEntry<I> entry = new PendingRegistryEntry<>(id);
            addPending(() -> {
                Item.Properties configured = properties.apply(
                    new Item.Properties().setId(ResourceKey.create(Registries.ITEM, id))
                );
                entry.bind(Registry.register(BuiltInRegistries.ITEM, id, factory.apply(configured)));
            });
            return entry;
        }

        public PendingRegistryEntry<Item> registerSimpleItem(String path) {
            return registerItem(path, Item::new);
        }

        public PendingRegistryEntry<Item> registerSimpleItem(String path, UnaryOperator<Item.Properties> properties) {
            return registerItem(path, Item::new, properties);
        }

        public PendingRegistryEntry<BlockItem> registerSimpleBlockItem(PendingRegistryEntry<? extends Block> block) {
            return registerSimpleBlockItem(block, UnaryOperator.identity());
        }

        public PendingRegistryEntry<BlockItem> registerSimpleBlockItem(
            PendingRegistryEntry<? extends Block> block,
            UnaryOperator<Item.Properties> properties
        ) {
            String path = block.getId().getPath();
            return registerItem(path, itemProperties -> new BlockItem(block.get(), itemProperties), properties);
        }
    }

    protected final String namespaceValue() {
        return this.namespace;
    }

    protected final void addPending(Runnable action) {
        this.pending.add(action);
    }
}
