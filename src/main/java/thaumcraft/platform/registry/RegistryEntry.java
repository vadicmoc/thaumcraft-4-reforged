package thaumcraft.platform.registry;

import java.util.function.Supplier;
import net.minecraft.resources.Identifier;

/**
 * Small eager registry reference used by the Fabric port.
 * Keeps the supplier-style access pattern used by the original content code.
 */
public final class RegistryEntry<T> implements Supplier<T> {
    private final Identifier id;
    private final T value;

    public RegistryEntry(Identifier id, T value) {
        this.id = id;
        this.value = value;
    }

    @Override
    public T get() {
        return value;
    }

    public T value() {
        return value;
    }

    public Identifier getId() {
        return id;
    }
}
