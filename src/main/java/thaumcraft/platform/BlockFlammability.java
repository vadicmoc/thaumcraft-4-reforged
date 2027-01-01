package thaumcraft.platform;

import net.fabricmc.fabric.api.registry.FlammableBlockRegistry;
import thaumcraft.registry.ModBlocks;

public final class BlockFlammability {
    private BlockFlammability() {
    }

    public static void register() {
        FlammableBlockRegistry registry = FlammableBlockRegistry.getDefaultInstance();
        registry.add(ModBlocks.GREATWOOD_LOG.get(), 5, 5);
        registry.add(ModBlocks.SILVERWOOD_LOG.get(), 5, 5);
        registry.add(ModBlocks.SILVERWOOD_KNOT.get(), 5, 5);
        registry.add(ModBlocks.GREATWOOD_PLANKS.get(), 20, 5);
        registry.add(ModBlocks.SILVERWOOD_PLANKS.get(), 20, 5);
        registry.add(ModBlocks.GREATWOOD_LEAVES.get(), 60, 30);
        registry.add(ModBlocks.SILVERWOOD_LEAVES.get(), 60, 30);
        registry.add(ModBlocks.SHIMMERLEAF.get(), 100, 60);
        registry.add(ModBlocks.CINDERPEARL.get(), 100, 60);
        registry.add(ModBlocks.ETHEREAL_BLOOM.get(), 100, 60);
        registry.add(ModBlocks.VISHROOM.get(), 100, 60);
    }
}
