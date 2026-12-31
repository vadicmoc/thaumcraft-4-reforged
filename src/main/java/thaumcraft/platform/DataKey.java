package thaumcraft.platform;

import com.mojang.serialization.Codec;
import java.util.function.Supplier;
import net.fabricmc.fabric.api.attachment.v1.AttachmentSyncPredicate;
import net.fabricmc.fabric.api.attachment.v1.AttachmentTarget;
import net.fabricmc.fabric.api.attachment.v1.AttachmentType;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.chunk.LevelChunk;
import org.jspecify.annotations.Nullable;

public final class DataKey<T> {
    private final AttachmentType<T> type;
    private final Supplier<T> defaultValue;

    DataKey(AttachmentType<T> type, Supplier<T> defaultValue) {
        this.type = type;
        this.defaultValue = defaultValue;
    }

    public static <T> Builder<T> builder(String name, Supplier<T> defaultValue) {
        return new Builder<>(name, defaultValue);
    }

    public T get(Entity holder) {
        return read(holder);
    }

    public T get(LevelChunk holder) {
        return read(holder);
    }

    public T get(ServerLevel holder) {
        return read((AttachmentTarget) holder);
    }

    public void set(Entity holder, T value) {
        write(holder, value);
    }

    public void set(LevelChunk holder, T value) {
        write(holder, value);
    }

    public void set(ServerLevel holder, T value) {
        write((AttachmentTarget) holder, value);
    }

    public boolean has(Entity holder) {
        return exists(holder);
    }

    public boolean has(LevelChunk holder) {
        return exists(holder);
    }

    public boolean has(ServerLevel holder) {
        return exists((AttachmentTarget) holder);
    }

    public void remove(Entity holder) {
        delete(holder);
    }

    public void remove(LevelChunk holder) {
        delete(holder);
    }

    public void remove(ServerLevel holder) {
        delete((AttachmentTarget) holder);
    }

    public void sync(Entity holder) {
        push(holder);
    }

    public void sync(LevelChunk holder) {
        push(holder);
    }

    public void sync(ServerLevel holder) {
        push((AttachmentTarget) holder);
    }

    private T read(AttachmentTarget holder) {
        return holder.getAttachedOrCreate(type, defaultValue);
    }

    private void write(AttachmentTarget holder, T value) {
        holder.setAttached(type, value);
    }

    private boolean exists(AttachmentTarget holder) {
        return holder.hasAttached(type);
    }

    private void delete(AttachmentTarget holder) {
        holder.removeAttached(type);
    }

    private void push(AttachmentTarget holder) {
        T value = holder.getAttachedOrCreate(type, defaultValue);
        holder.setAttached(type, value);
    }

    public static final class Builder<T> {
        private final String name;
        private final Supplier<T> defaultValue;
        private @Nullable Codec<T> codec;
        private boolean copyOnDeath;
        private @Nullable StreamCodec<? super RegistryFriendlyByteBuf, T> selfSync;
        private @Nullable StreamCodec<? super RegistryFriendlyByteBuf, T> allSync;

        private Builder(String name, Supplier<T> defaultValue) {
            this.name = name;
            this.defaultValue = defaultValue;
        }

        public Builder<T> codec(Codec<T> codec) {
            this.codec = codec;
            return this;
        }

        public Builder<T> copyOnDeath() {
            this.copyOnDeath = true;
            return this;
        }

        public Builder<T> syncToSelf(StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec) {
            this.selfSync = streamCodec;
            return this;
        }

        public Builder<T> syncToAll(StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec) {
            this.allSync = streamCodec;
            return this;
        }

        public DataKey<T> build() {
            AttachmentType<T> attachment = DataAttachments.register(name, builder -> {
                builder.initializer(defaultValue);
                if (codec != null) {
                    builder.persistent(codec.fieldOf("value").codec());
                    if (copyOnDeath) {
                        builder.copyOnDeath();
                    }
                }
                if (allSync != null) {
                    builder.syncWith(allSync, AttachmentSyncPredicate.all());
                } else if (selfSync != null) {
                    builder.syncWith(selfSync, AttachmentSyncPredicate.targetOnly());
                }
            });
            return new DataKey<>(attachment, defaultValue);
        }
    }
}
