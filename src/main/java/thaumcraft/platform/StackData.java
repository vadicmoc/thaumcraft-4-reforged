package thaumcraft.platform;

import com.mojang.serialization.Codec;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.item.component.DataComponentType;
import thaumcraft.Thaumcraft;

public final class StackData {
    private StackData() {
    }

    public static <T> StackKey<T> register(String name, Codec<T> codec, StreamCodec<? super RegistryFriendlyByteBuf, T> streamCodec) {
        DataComponentType<T> type = DataComponentType.<T>builder()
            .persistent(codec)
            .networkSynchronized(streamCodec)
            .build();
        return new StackKey<>(Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, Thaumcraft.id(name), type)::get);
    }

    public static <T> StackKey<T> registerTransient(String name) {
        DataComponentType<T> type = DataComponentType.<T>builder().build();
        return new StackKey<>(Registry.register(BuiltInRegistries.DATA_COMPONENT_TYPE, Thaumcraft.id(name), type)::get);
    }
}
