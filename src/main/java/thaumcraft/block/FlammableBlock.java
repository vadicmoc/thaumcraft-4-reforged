package thaumcraft.block;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;

public class FlammableBlock extends Block {
    private final int flammability;
    private final int fireSpread;

    public FlammableBlock(int flammability, int fireSpread, Properties properties) {
        super(properties);
        this.flammability = flammability;
        this.fireSpread = fireSpread;
    }

}
