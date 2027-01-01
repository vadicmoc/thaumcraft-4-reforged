package thaumcraft.platform;

import net.minecraft.core.component.DataComponentPatch;
import net.minecraft.world.level.material.Fluid;

/** Millibucket-based fluid stack adapter for Thaumcraft machine APIs. */
public final class FluidStack {
    public static final FluidStack EMPTY = new FluidStack(null, 0, DataComponentPatch.EMPTY);

    private final Fluid fluid;
    private final int amount;
    private final DataComponentPatch componentsPatch;

    public FluidStack(Fluid fluid, int amount) {
        this(fluid, amount, DataComponentPatch.EMPTY);
    }

    public FluidStack(Fluid fluid, int amount, DataComponentPatch componentsPatch) {
        this.fluid = fluid;
        this.amount = Math.max(0, amount);
        this.componentsPatch = componentsPatch == null ? DataComponentPatch.EMPTY : componentsPatch;
    }

    public Fluid getFluid() {
        return this.fluid;
    }

    public int getAmount() {
        return this.amount;
    }

    public DataComponentPatch getComponentsPatch() {
        return this.componentsPatch;
    }

    public boolean isEmpty() {
        return this.fluid == null || this.amount <= 0;
    }

    public FluidStack copyWithAmount(int amount) {
        return amount <= 0 || this.fluid == null ? EMPTY : new FluidStack(this.fluid, amount, this.componentsPatch);
    }
}
