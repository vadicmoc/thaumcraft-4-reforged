package thaumcraft.essentia;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;
import thaumcraft.aspect.Aspect;
import thaumcraft.registry.ModBlockEntities;

public class VoidJarBlockEntity extends JarBlockEntity {
    public VoidJarBlockEntity(BlockPos pos, BlockState state) {
        this(ModBlockEntities.VOID_JAR.get(), pos, state);
    }

    protected VoidJarBlockEntity(BlockEntityType<?> type, BlockPos pos, BlockState state) {
        super(type, pos, state);
    }

    @Override
    public boolean isVoid() {
        return true;
    }

    @Override
    protected boolean canFill() {
        return true;
    }

    @Override
    public int addToContainer(Aspect added, int addedAmount) {
        if (addedAmount <= 0 || !doesContainerAccept(added) || getAmount() > 0 && added != getAspect()) {
            return addedAmount;
        }
        int accepted = Math.min(addedAmount, getMaxAmount() - getAmount());
        if (accepted <= 0) {
            return addedAmount;
        }
        setAspect(added);
        setAmount(getAmount() + accepted);
        sync();
        return addedAmount - accepted;
    }

    @Override
    public int getMinimumSuction() {
        return getAspectFilter() != null ? 48 : 32;
    }

    @Override
    public int getSuctionAmount(@Nullable Direction face) {
        return getAspectFilter() != null && getAmount() < getMaxAmount() ? 48 : 32;
    }
}
