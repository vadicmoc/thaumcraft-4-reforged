package thaumcraft.registry;

import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.Fluid;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.WaterFluid;
import thaumcraft.Thaumcraft;
import thaumcraft.block.LiquidDeathBlock;
import thaumcraft.platform.registry.FabricDeferredRegister;
import thaumcraft.platform.registry.PendingRegistryEntry;

public final class ModFluids {
    private static final FabricDeferredRegister<Fluid> FLUIDS =
        FabricDeferredRegister.create(BuiltInRegistries.FLUID, Thaumcraft.MODID);

    public static final PendingRegistryEntry<PurifyingFluid> PURIFYING_FLUID = FLUIDS.register(
        "purifying_fluid",
        () -> new PurifyingFluid(bucketKey("purifying_fluid_bucket"))
    );
    public static final PendingRegistryEntry<LiquidDeathFluid> LIQUID_DEATH = FLUIDS.register(
        "liquid_death",
        () -> new LiquidDeathFluid(bucketKey("liquid_death_bucket"))
    );

    private ModFluids() {
    }

    private static Fluid.Properties bucketKey(String itemId) {
        return Fluid.Properties.of()
            .bucketItem(ResourceKey.create(Registries.ITEM, Thaumcraft.id(itemId)))
            .explosionResistance(100.0F);
    }

    public static final class PurifyingFluid extends WaterFluid {
        private PurifyingFluid(Fluid.Properties properties) {
            super(properties);
        }

        @Override
        protected boolean canConvertToSource(ServerLevel level) {
            return false;
        }

        @Override
        public int getSlopeFindDistance(LevelReader level) {
            return 4;
        }

        @Override
        public int getDropOff(LevelReader level) {
            return 1;
        }

        @Override
        public int getTickDelay(LevelReader level) {
            return 5;
        }

        @Override
        public BlockState createLegacyBlock(FluidState state) {
            int level = isSource(state) ? 0 : FlowingFluid.getLegacyLevel(state);
            return ModBlocks.PURIFYING_FLUID.get().defaultBlockState().setValue(LiquidBlock.LEVEL, level);
        }
    }

    public static final class LiquidDeathFluid extends WaterFluid {
        private LiquidDeathFluid(Fluid.Properties properties) {
            super(properties);
        }

        @Override
        protected boolean canConvertToSource(ServerLevel level) {
            return false;
        }

        @Override
        public int getSlopeFindDistance(LevelReader level) {
            return 4;
        }

        @Override
        public int getDropOff(LevelReader level) {
            return 1;
        }

        @Override
        public int getTickDelay(LevelReader level) {
            return 7;
        }

        @Override
        public int getAmount(FluidState state) {
            return isSource(state) ? LiquidDeathBlock.QUANTA_PER_BLOCK : state.getValue(FlowingFluid.LEVEL);
        }

        @Override
        public float getOwnHeight(FluidState state) {
            return getAmount(state) / (float) LiquidDeathBlock.QUANTA_PER_BLOCK;
        }

        @Override
        public BlockState createLegacyBlock(FluidState state) {
            int level = isSource(state) ? 0 : LiquidDeathBlock.QUANTA_PER_BLOCK - getAmount(state);
            return ModBlocks.LIQUID_DEATH.get().defaultBlockState().setValue(LiquidBlock.LEVEL, level);
        }

        @Override
        public void tick(ServerLevel level, BlockPos pos, BlockState blockState, FluidState fluidState) {
            if (blockState.getBlock() instanceof LiquidDeathBlock) {
                blockState.tick(level, pos, level.getRandom());
            }
        }
    }

    public static void register() {
        FLUIDS.register();
    }
}
