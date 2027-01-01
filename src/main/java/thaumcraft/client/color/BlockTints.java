package thaumcraft.client.color;

import java.util.List;
import net.fabricmc.fabric.api.client.rendering.v1.BlockColorRegistry;
import net.minecraft.client.color.block.BlockTintSource;
import net.minecraft.client.color.block.BlockTintSources;
import net.minecraft.util.ARGB;
import net.minecraft.world.level.block.Block;
import thaumcraft.block.InfusedStoneBlock;
import thaumcraft.registry.ModBlocks;

public final class BlockTints {
    private BlockTints() {
    }

    public static void register() {
        List<net.minecraft.world.level.block.Block> infusedStones = List.of(
            ModBlocks.AIR_INFUSED_STONE.get(), ModBlocks.FIRE_INFUSED_STONE.get(), ModBlocks.WATER_INFUSED_STONE.get(),
            ModBlocks.EARTH_INFUSED_STONE.get(), ModBlocks.ORDER_INFUSED_STONE.get(), ModBlocks.ENTROPY_INFUSED_STONE.get()
        );
        for (Block block : infusedStones) {
            BlockColorRegistry.register(List.of(constant(((InfusedStoneBlock) block).getColor())), block);
        }
        BlockColorRegistry.register(List.of(BlockTintSources.foliage()), ModBlocks.GREATWOOD_LEAVES.get());
        BlockColorRegistry.register(List.of(constant(0x8899AA)), ModBlocks.SILVERWOOD_LEAVES.get());
        for (int index = 0; index < ModBlocks.CANDLE_COLORS.length; index++) {
            Block candle = ModBlocks.CANDLES.get(ModBlocks.CANDLE_COLORS[index]).get();
            BlockColorRegistry.register(List.of(constant(ModBlocks.CANDLE_TINTS[index])), candle);
        }
    }

    private static BlockTintSource constant(int color) {
        return BlockTintSources.constant(ARGB.opaque(color));
    }
}
