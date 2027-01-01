package thaumcraft.platform;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.world.level.material.Fluid;

/** Millibucket-based fluid stack adapter for Thaumcraft machine APIs. */
public final class FluidStack {
    public static final FluidStack EMPTY = new FluidStack(null, 0, DataComponentPatch.EMPTY);
    public static final Codec<FluidStack> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        BuiltInRegistries.FLUID.byNameCodec().fieldOf("fluid").forGetter(stack -> stack.fluid),
        Codec.INT.fieldOf("amount").forGetter(FluidStack::getAmount),
        DataComponentPatch.CODEC.optionalFieldOf("components", DataComponentPatch.EMPTY).forGetter(FluidStack::getComponentsPatch)
    ).apply(instance, FluidStack::new));
    public static final Codec<FluidStack> OPTIONAL_CODEC = Codec.optional(CODEC).xmap(value -> value.orElse(EMPTY), value -> value == null || value.isEmpty() ? java.util.Optional.empty() : java.util.Optional.of(value));
    public static final StreamCodec<RegistryFriendlyByteBuf, FluidStack> STREAM_CODEC = ByteBufCodecs.fromCodecWithRegistries(CODEC);

    private final Fluid fluid;
    private final int amount;
    private final DataComponentPatch componentsPatch;

    public FluidStack(Fluid fluid, int amount) { this(fluid, amount, DataComponentPatch.EMPTY); }
    public FluidStack(Fluid fluid, int amount, DataComponentPatch componentsPatch) {
        this.fluid = fluid;
        this.amount = Math.max(0, amount);
        this.componentsPatch = componentsPatch == null ? DataComponentPatch.EMPTY : componentsPatch;
    }
    public Fluid getFluid() { return this.fluid; }
    public int getAmount() { return this.amount; }
    public DataComponentPatch getComponentsPatch() { return this.componentsPatch; }
    public boolean isEmpty() { return this.fluid == null || this.amount <= 0; }
    public boolean is(Fluid fluid) { return !isEmpty() && this.fluid == fluid; }
    public FluidStack copy() { return isEmpty() ? EMPTY : new FluidStack(fluid, amount, componentsPatch); }
    public FluidStack copyWithAmount(int amount) {
        return amount <= 0 || this.fluid == null ? EMPTY : new FluidStack(this.fluid, amount, this.componentsPatch);
    }
    public static boolean isSameFluidSameComponents(FluidStack first, FluidStack second) {
        return first == second || first != null && second != null && first.fluid == second.fluid
            && first.componentsPatch.equals(second.componentsPatch);
    }
}
