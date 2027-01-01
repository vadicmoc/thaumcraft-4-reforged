package thaumcraft.platform.registry;

import java.util.function.Supplier;
import net.minecraft.resources.Identifier;

/**
 * A registry entry whose value is populated when its owning registry is flushed.
 * This keeps registry declarations safe when registries refer to each other.
 */
public final class PendingRegistryEntry<T> implements Supplier<T> {
    private final Identifier id;
    private T value;

    public PendingRegistryEntry(Identifier id) {
        this.id = id;
    }

    public Identifier getId() {
        return this.id;
    }

    public void bind(T value) {
        if (this.value != null) {
            throw new IllegalStateException("Registry entry already bound: " + this.id);
        }
        this.value = value;
    }

    public T getOrNull() {
        return this.value;
    }

    @Override
    public T get() {
        if (this.value == null) {
            throw new IllegalStateException("Registry entry has not been registered yet: " + this.id);
        }
        return this.value;
    }
}
