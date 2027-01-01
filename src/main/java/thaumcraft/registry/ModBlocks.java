package thaumcraft.registry;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.UnaryOperator;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.util.valueproviders.UniformInt;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.DropExperienceBlock;
import net.minecraft.world.level.block.SlabBlock;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.sounds.BlockSoundSets;
import net.minecraft.world.level.block.StairBlock;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import thaumcraft.Thaumcraft;
import thaumcraft.platform.registry.FabricDeferredRegister;
import thaumcraft.platform.registry.PendingRegistryEntry;
import thaumcraft.alchemy.AdvancedAlchemicalFurnaceBlock;
import thaumcraft.alchemy.AlchemicalFurnaceBlock;
import thaumcraft.alchemy.AlembicBlock;
import thaumcraft.alchemy.BellowsBlock;
import thaumcraft.alchemy.CrucibleBlock;
import thaumcraft.alchemy.FluxBlock;
import thaumcraft.alchemy.FluxGasBlock;
import thaumcraft.alchemy.FluxGooBlock;
import thaumcraft.alchemy.FluxScrubberBlock;
import thaumcraft.arcane.FocalManipulatorBlock;
import thaumcraft.alchemy.MnemonicMatrixBlock;
import thaumcraft.alchemy.ThaumatoriumBlock;
import thaumcraft.arcane.ArcaneWorkbenchBlock;
import thaumcraft.arcane.DeconstructionTableBlock;
import thaumcraft.arcane.VisChargeRelayBlock;
import thaumcraft.block.AmberBlock;
import thaumcraft.block.CandleBlock;
import thaumcraft.block.ChargedObsidianTotemBlock;
import thaumcraft.block.CustomPlantBlock;
import thaumcraft.block.FlammableBlock;
import thaumcraft.block.GolemFetterBlock;
import thaumcraft.block.HoleBlock;
import thaumcraft.block.InfusedStoneBlock;
import thaumcraft.block.LootBlock;
import thaumcraft.block.LiquidDeathBlock;
import thaumcraft.block.MagicalLeavesBlock;
import thaumcraft.block.MagicalLogBlock;
import thaumcraft.block.MagicalSaplingBlock;
import thaumcraft.block.ManaPodBlock;
import thaumcraft.block.NodeJarBlock;
import thaumcraft.block.ObsidianTotemBlock;
import thaumcraft.block.PurifyingFluidBlock;
import thaumcraft.block.RechargeFocusBlock;
import thaumcraft.block.ResearchTableBlock;
import thaumcraft.block.ResearchTablePartBlock;
import thaumcraft.block.SilverwoodKnotBlock;
import thaumcraft.block.TableBlock;
import thaumcraft.block.TravelPavingStoneBlock;
import thaumcraft.block.WandPedestalBlock;
import thaumcraft.block.WardedBlock;
import thaumcraft.block.WardingPavingStoneBlock;
import thaumcraft.device.ArcaneDoorBlock;
import thaumcraft.device.ArcaneDoorItem;
import thaumcraft.device.ArcanePressurePlateBlock;
import thaumcraft.device.BannerBlock;
import thaumcraft.device.BannerItem;
import thaumcraft.device.BrainJarBlock;
import thaumcraft.device.HungryChestBlock;
import thaumcraft.device.WardedGlassBlock;
import thaumcraft.device.ArcaneBoreBaseBlock;
import thaumcraft.device.ArcaneBoreBlock;
import thaumcraft.device.ArcaneSpaBlock;
import thaumcraft.device.InfernalFurnaceBlock;
import thaumcraft.essentia.CentrifugeBlock;
import thaumcraft.essentia.EssentiaBufferBlock;
import thaumcraft.essentia.EssentiaCrystallizerBlock;
import thaumcraft.essentia.EssentiaReservoirBlock;
import thaumcraft.essentia.FilledJarItem;
import thaumcraft.essentia.JarBlock;
import thaumcraft.essentia.TubeBlock;
import thaumcraft.infusion.InfusionMatrixBlock;
import thaumcraft.infusion.InfusionPillarBlock;
import thaumcraft.infusion.PedestalBlock;
import thaumcraft.item.ManaBeanItem;
import thaumcraft.item.NodeJarItem;
import thaumcraft.node.AuraNodeBlock;
import thaumcraft.node.EnergizedNodeBlock;
import thaumcraft.node.NodeStabilizerBlock;
import thaumcraft.node.NodeTransducerBlock;
import thaumcraft.platform.Registration;
import thaumcraft.taint.EtherealBloomBlock;
import thaumcraft.taint.TaintBlock;
import thaumcraft.taint.TaintFibresBlock;
import thaumcraft.vis.VisRelayBlock;

public final class ModBlocks {
    public static final FabricDeferredRegister.Blocks BLOCKS = FabricDeferredRegister.createBlocks(Thaumcraft.MODID);

    public static final PendingRegistryEntry<PurifyingFluidBlock> PURIFYING_FLUID = BLOCKS.registerBlock(
        "purifying_fluid",
        properties -> new PurifyingFluidBlock(ModFluids.PURIFYING_FLUID.get(), properties),
        properties -> properties.mapColor(MapColor.WATER).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.POPPED).lightLevel(state -> 10).noLootTable().liquid().sound(BlockSoundSets.EMPTY)
    );
    public static final PendingRegistryEntry<LiquidDeathBlock> LIQUID_DEATH = BLOCKS.registerBlock(
        "liquid_death",
        properties -> new LiquidDeathBlock(ModFluids.LIQUID_DEATH.get(), properties),
        properties -> properties.mapColor(MapColor.COLOR_PURPLE).replaceable().noCollision().strength(100.0F).pushReaction(PushReaction.POPPED).lightLevel(state -> 8).noLootTable().liquid().sound(BlockSoundSets.EMPTY)
    );

    public static final String[] CANDLE_COLORS = {
        "white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray",
        "light_gray", "cyan", "purple", "blue", "brown", "green", "red", "black",
    };
    public static final int[] CANDLE_TINTS = {
        15790320, 15435844, 12801229, 6719955, 14602026, 4312372, 14188952, 4408131,
        10526880, 2651799, 8073150, 2437522, 5320730, 3887386, 11743532, 1973019,
    };

    public static final PendingRegistryEntry<DropExperienceBlock> CINNABAR_ORE = withItem(BLOCKS.registerBlock(
        "cinnabar_ore",
        properties -> new DropExperienceBlock(ConstantInt.of(0), properties),
        properties -> rock(properties, 1.5F, 5.0F)
    ));
    public static final PendingRegistryEntry<InfusedStoneBlock> AIR_INFUSED_STONE = infusedStone("air_infused_stone", 0xFFFF7E);
    public static final PendingRegistryEntry<InfusedStoneBlock> FIRE_INFUSED_STONE = infusedStone("fire_infused_stone", 0xFF3C01);
    public static final PendingRegistryEntry<InfusedStoneBlock> WATER_INFUSED_STONE = infusedStone("water_infused_stone", 0x0090FF);
    public static final PendingRegistryEntry<InfusedStoneBlock> EARTH_INFUSED_STONE = infusedStone("earth_infused_stone", 0x00A000);
    public static final PendingRegistryEntry<InfusedStoneBlock> ORDER_INFUSED_STONE = infusedStone("order_infused_stone", 0xEECCFF);
    public static final PendingRegistryEntry<InfusedStoneBlock> ENTROPY_INFUSED_STONE = infusedStone("entropy_infused_stone", 0x555577);
    public static final PendingRegistryEntry<DropExperienceBlock> AMBER_ORE = withItem(BLOCKS.registerBlock(
        "amber_ore",
        properties -> new DropExperienceBlock(UniformInt.of(1, 4), properties),
        properties -> rock(properties, 1.5F, 5.0F)
    ));

    public static final PendingRegistryEntry<MagicalLogBlock> GREATWOOD_LOG = withItem(
        BLOCKS.registerBlock("greatwood_log", MagicalLogBlock::new, ModBlocks::log),
        properties -> Registration.fuel(properties, 400)
    );
    public static final PendingRegistryEntry<MagicalLogBlock> SILVERWOOD_LOG = withItem(
        BLOCKS.registerBlock("silverwood_log", MagicalLogBlock::new, ModBlocks::log),
        properties -> Registration.fuel(properties, 400)
    );
    public static final PendingRegistryEntry<MagicalLeavesBlock> GREATWOOD_LEAVES = withItem(BLOCKS.registerBlock(
        "greatwood_leaves",
        properties -> new MagicalLeavesBlock(() -> ModBlocks.GREATWOOD_SAPLING.get(), 200, false, properties),
        ModBlocks::leaves
    ));
    public static final PendingRegistryEntry<MagicalLeavesBlock> SILVERWOOD_LEAVES = withItem(BLOCKS.registerBlock(
        "silverwood_leaves",
        properties -> new MagicalLeavesBlock(() -> ModBlocks.SILVERWOOD_SAPLING.get(), 250, true, properties),
        properties -> leaves(properties).lightLevel(state -> 7)
    ));
    public static final PendingRegistryEntry<MagicalSaplingBlock> GREATWOOD_SAPLING = withItem(BLOCKS.registerBlock(
        "greatwood_sapling",
        properties -> new MagicalSaplingBlock(false, properties),
        properties -> plant(properties).randomTicks()
    ));
    public static final PendingRegistryEntry<MagicalSaplingBlock> SILVERWOOD_SAPLING = withItem(BLOCKS.registerBlock(
        "silverwood_sapling",
        properties -> new MagicalSaplingBlock(true, properties),
        properties -> plant(properties).randomTicks().lightLevel(state -> 8)
    ));
    public static final PendingRegistryEntry<CustomPlantBlock> SHIMMERLEAF = withItem(BLOCKS.registerBlock(
        "shimmerleaf",
        properties -> new CustomPlantBlock(CustomPlantBlock.Kind.SHIMMERLEAF, properties),
        properties -> plant(properties).lightLevel(state -> 8)
    ));
    public static final PendingRegistryEntry<CustomPlantBlock> CINDERPEARL = withItem(BLOCKS.registerBlock(
        "cinderpearl",
        properties -> new CustomPlantBlock(CustomPlantBlock.Kind.CINDERPEARL, properties),
        properties -> plant(properties).lightLevel(state -> 8)
    ));
    public static final PendingRegistryEntry<EtherealBloomBlock> ETHEREAL_BLOOM = withItem(BLOCKS.registerBlock(
        "ethereal_bloom",
        EtherealBloomBlock::new,
        properties -> plant(properties).lightLevel(state -> 15)
    ));
    public static final PendingRegistryEntry<CustomPlantBlock> VISHROOM = withItem(BLOCKS.registerBlock(
        "vishroom",
        properties -> new CustomPlantBlock(CustomPlantBlock.Kind.VISHROOM, properties),
        properties -> plant(properties).lightLevel(state -> 8)
    ));

    public static final PendingRegistryEntry<TaintBlock> CRUSTED_TAINT = withItem(BLOCKS.registerBlock(
        "crusted_taint",
        properties -> new TaintBlock(TaintBlock.Kind.CRUST, properties),
        properties -> properties.mapColor(MapColor.COLOR_PURPLE).strength(1.75F, 6.0F).sound(thaumcraft.taint.TaintBlock.GORE_SOUND)
    ));
    public static final PendingRegistryEntry<TaintBlock> TAINTED_SOIL = withItem(BLOCKS.registerBlock(
        "tainted_soil",
        properties -> new TaintBlock(TaintBlock.Kind.SOIL, properties),
        properties -> properties.mapColor(MapColor.COLOR_PURPLE).strength(1.5F, 6.0F).sound(BlockSoundSets.GRAVEL)
    ));
    public static final PendingRegistryEntry<TaintBlock> FLESH_BLOCK = withItem(BLOCKS.registerBlock(
        "flesh_block",
        properties -> new TaintBlock(TaintBlock.Kind.FLESH, properties),
        properties -> properties.mapColor(MapColor.COLOR_RED).strength(0.2F, 6.0F).sound(thaumcraft.taint.TaintBlock.GORE_SOUND)
    ));
    public static final PendingRegistryEntry<TaintFibresBlock> FIBROUS_TAINT = withItem(BLOCKS.registerBlock(
        "fibrous_taint",
        properties -> new TaintFibresBlock(TaintFibresBlock.Kind.FIBRES, properties),
        properties -> plant(properties).strength(1.0F, 3.0F).sound(thaumcraft.taint.TaintBlock.GORE_SOUND)
    ));
    public static final PendingRegistryEntry<TaintFibresBlock> TAINTED_GRASS = withItem(BLOCKS.registerBlock(
        "tainted_grass",
        properties -> new TaintFibresBlock(TaintFibresBlock.Kind.GRASS, properties),
        properties -> plant(properties).strength(1.0F, 3.0F)
    ));
    public static final PendingRegistryEntry<TaintFibresBlock> TAINTED_PLANT = withItem(BLOCKS.registerBlock(
        "tainted_plant",
        properties -> new TaintFibresBlock(TaintFibresBlock.Kind.PLANT, properties),
        properties -> plant(properties).strength(1.0F, 3.0F).lightLevel(state -> 8).sound(thaumcraft.taint.TaintBlock.GORE_SOUND)
    ));
    public static final PendingRegistryEntry<TaintFibresBlock> SPORE_STALK = withItem(BLOCKS.registerBlock(
        "spore_stalk",
        properties -> new TaintFibresBlock(TaintFibresBlock.Kind.STALK, properties),
        properties -> plant(properties).strength(1.0F, 3.0F)
    ));
    public static final PendingRegistryEntry<TaintFibresBlock> MATURE_SPORE_STALK = withItem(BLOCKS.registerBlock(
        "mature_spore_stalk",
        properties -> new TaintFibresBlock(TaintFibresBlock.Kind.MATURE_STALK, properties),
        properties -> plant(properties).strength(1.0F, 3.0F).lightLevel(state -> 10).sound(thaumcraft.taint.TaintBlock.GORE_SOUND)
    ));

    public static final PendingRegistryEntry<ManaPodBlock> MANA_POD = BLOCKS.registerBlock(
        "mana_pod",
        ManaPodBlock::new,
        properties -> properties
            .mapColor(MapColor.PLANT)
            .strength(0.5F)
            .sound(BlockSoundSets.GRASS)
            .randomTicks()
            .noOcclusion()
            .pushReaction(PushReaction.POPPED)
            .lightLevel(state -> state.getValue(ManaPodBlock.AGE))
    );
    public static final PendingRegistryEntry<ManaBeanItem> MANA_BEAN = ModItems.ITEMS.registerItem("mana_bean", ManaBeanItem::new, ManaBeanItem::properties);

    public static final PendingRegistryEntry<AmberBlock> AMBER_BLOCK = withItem(BLOCKS.registerBlock("amber_block", AmberBlock::new, ModBlocks::amber));
    public static final PendingRegistryEntry<AmberBlock> AMBER_BRICKS = withItem(BLOCKS.registerBlock("amber_bricks", AmberBlock::new, ModBlocks::amber));

    public static final PendingRegistryEntry<ObsidianTotemBlock> OBSIDIAN_TOTEM = withItem(BLOCKS.registerBlock(
        "obsidian_totem",
        ObsidianTotemBlock::new,
        properties -> obsidian(properties)
    ));
    public static final PendingRegistryEntry<Block> OBSIDIAN_TILE = withItem(BLOCKS.registerSimpleBlock("obsidian_tile", ModBlocks::obsidian));
    public static final PendingRegistryEntry<TravelPavingStoneBlock> TRAVEL_PAVING_STONE = withItem(BLOCKS.registerBlock(
        "travel_paving_stone",
        TravelPavingStoneBlock::new,
        properties -> noSpawn(rock(properties, 2.0F, 10.0F)).lightLevel(state -> 9)
    ));
    public static final PendingRegistryEntry<WardingPavingStoneBlock> WARDING_PAVING_STONE = withItem(BLOCKS.registerBlock(
        "warding_paving_stone",
        WardingPavingStoneBlock::new,
        properties -> noSpawn(rock(properties, 2.0F, 10.0F))
    ));
    public static final PendingRegistryEntry<Block> THAUMIUM_BLOCK = withItem(BLOCKS.registerSimpleBlock(
        "thaumium_block",
        properties -> rock(properties, 4.0F, 20.0F).mapColor(MapColor.COLOR_PURPLE).sound(BlockSoundSets.METAL)
    ));
    public static final PendingRegistryEntry<Block> TALLOW_BLOCK = withItem(BLOCKS.registerSimpleBlock(
        "tallow_block",
        properties -> rock(properties, 2.0F, 10.0F).mapColor(MapColor.TERRACOTTA_WHITE).sound(BlockSoundSets.WOOL)
    ));
    public static final PendingRegistryEntry<Block> ARCANE_STONE = withItem(BLOCKS.registerSimpleBlock("arcane_stone", properties -> rock(properties, 4.0F, 20.0F)));
    public static final PendingRegistryEntry<Block> ARCANE_STONE_BRICKS = withItem(BLOCKS.registerSimpleBlock("arcane_stone_bricks", properties -> rock(properties, 4.0F, 20.0F)));
    public static final PendingRegistryEntry<GolemFetterBlock> GOLEM_FETTER = withItem(BLOCKS.registerBlock(
        "golem_fetter",
        GolemFetterBlock::new,
        properties -> rock(properties, 2.0F, 10.0F)
    ));
    public static final PendingRegistryEntry<Block> ANCIENT_STONE = withItem(BLOCKS.registerSimpleBlock("ancient_stone", properties -> rock(properties, 2.0F, 10.0F)));
    public static final PendingRegistryEntry<Block> ANCIENT_ROCK = withItem(BLOCKS.registerSimpleBlock("ancient_rock", properties -> rock(properties, 2.0F, 10.0F)));
    public static final PendingRegistryEntry<Block> ANCIENT_STONE_NO_SPAWN = withItem(BLOCKS.registerSimpleBlock(
        "ancient_stone_no_spawn",
        properties -> noSpawn(rock(properties, 2.0F, 10.0F))
    ));
    public static final PendingRegistryEntry<Block> CRUSTED_STONE = withItem(BLOCKS.registerSimpleBlock(
        "crusted_stone",
        properties -> rock(properties, 2.0F, 10.0F).lightLevel(state -> 4)
    ));
    public static final PendingRegistryEntry<Block> ANCIENT_STONE_PEDESTAL = withItem(BLOCKS.registerSimpleBlock(
        "ancient_stone_pedestal",
        properties -> rock(properties, 2.0F, 10.0F)
    ));

    public static final PendingRegistryEntry<FlammableBlock> GREATWOOD_PLANKS = withItem(BLOCKS.registerBlock(
        "greatwood_planks",
        properties -> new FlammableBlock(20, 5, properties),
        ModBlocks::planks
    ));
    public static final PendingRegistryEntry<FlammableBlock> SILVERWOOD_PLANKS = withItem(BLOCKS.registerBlock(
        "silverwood_planks",
        properties -> new FlammableBlock(20, 5, properties),
        ModBlocks::planks
    ));
    public static final PendingRegistryEntry<SlabBlock> GREATWOOD_SLAB = withItem(BLOCKS.registerBlock(
        "greatwood_slab",
        SlabBlock::new,
        properties -> wood(properties, 2.0F, 5.0F)
    ));
    public static final PendingRegistryEntry<SlabBlock> SILVERWOOD_SLAB = withItem(BLOCKS.registerBlock(
        "silverwood_slab",
        SlabBlock::new,
        properties -> wood(properties, 2.0F, 5.0F)
    ));
    public static final PendingRegistryEntry<SlabBlock> ARCANE_STONE_SLAB = withItem(BLOCKS.registerBlock(
        "arcane_stone_slab",
        SlabBlock::new,
        properties -> rock(properties, 2.0F, 10.0F)
    ));
    public static final PendingRegistryEntry<SlabBlock> ANCIENT_STONE_SLAB = withItem(BLOCKS.registerBlock(
        "ancient_stone_slab",
        SlabBlock::new,
        properties -> rock(properties, 2.0F, 10.0F)
    ));
    public static final PendingRegistryEntry<StairBlock> GREATWOOD_STAIRS = withItem(BLOCKS.registerBlock(
        "greatwood_stairs",
        properties -> new StairBlock(ModBlocks.GREATWOOD_PLANKS.get().defaultBlockState(), properties),
        ModBlocks::planks
    ));
    public static final PendingRegistryEntry<StairBlock> SILVERWOOD_STAIRS = withItem(BLOCKS.registerBlock(
        "silverwood_stairs",
        properties -> new StairBlock(ModBlocks.SILVERWOOD_PLANKS.get().defaultBlockState(), properties),
        ModBlocks::planks
    ));
    public static final PendingRegistryEntry<StairBlock> ARCANE_STONE_STAIRS = withItem(BLOCKS.registerBlock(
        "arcane_stone_stairs",
        properties -> new StairBlock(ModBlocks.ARCANE_STONE_BRICKS.get().defaultBlockState(), properties),
        properties -> rock(properties, 2.0F, 10.0F)
    ));
    public static final PendingRegistryEntry<StairBlock> ANCIENT_STONE_STAIRS = withItem(BLOCKS.registerBlock(
        "ancient_stone_stairs",
        properties -> new StairBlock(ModBlocks.ANCIENT_STONE.get().defaultBlockState(), properties),
        properties -> rock(properties, 2.0F, 10.0F)
    ));

    public static final PendingRegistryEntry<LootBlock> LOOT_URN = withItem(BLOCKS.registerBlock(
        "loot_urn",
        properties -> new LootBlock(LootBlock.Kind.URN, properties),
        properties -> properties.mapColor(MapColor.CLAY).strength(0.15F, 0.0F).noOcclusion()
    ));
    public static final PendingRegistryEntry<LootBlock> LOOT_CRATE = withItem(BLOCKS.registerBlock(
        "loot_crate",
        properties -> new LootBlock(LootBlock.Kind.CRATE, properties),
        properties -> wood(properties, 0.15F, 0.0F).noOcclusion()
    ));

    public static final PendingRegistryEntry<AuraNodeBlock> AURA_NODE = withItem(BLOCKS.registerBlock(
        "aura_node",
        AuraNodeBlock::new,
        properties -> airy(properties)
    ));
    public static final PendingRegistryEntry<EnergizedNodeBlock> ENERGIZED_AURA_NODE = BLOCKS.registerBlock(
        "energized_aura_node",
        EnergizedNodeBlock::new,
        properties -> airy(properties)
    );
    public static final PendingRegistryEntry<ChargedObsidianTotemBlock> CHARGED_OBSIDIAN_TOTEM = withItem(BLOCKS.registerBlock(
        "charged_obsidian_totem",
        ChargedObsidianTotemBlock::new,
        properties -> obsidian(properties)
    ));
    public static final PendingRegistryEntry<SilverwoodKnotBlock> SILVERWOOD_KNOT = BLOCKS.registerBlock(
        "silverwood_knot",
        SilverwoodKnotBlock::new,
        ModBlocks::log
    );
    public static final PendingRegistryEntry<NodeStabilizerBlock> NODE_STABILIZER = withItem(BLOCKS.registerBlock(
        "node_stabilizer",
        properties -> new NodeStabilizerBlock(false, properties),
        properties -> stoneDevice(properties)
    ));
    public static final PendingRegistryEntry<NodeStabilizerBlock> ADVANCED_NODE_STABILIZER = withItem(BLOCKS.registerBlock(
        "advanced_node_stabilizer",
        properties -> new NodeStabilizerBlock(true, properties),
        properties -> stoneDevice(properties)
    ));
    public static final PendingRegistryEntry<NodeTransducerBlock> NODE_TRANSDUCER = withItem(BLOCKS.registerBlock(
        "node_transducer",
        NodeTransducerBlock::new,
        properties -> stoneDevice(properties)
    ));
    public static final PendingRegistryEntry<WandPedestalBlock> WAND_RECHARGE_PEDESTAL = withItem(BLOCKS.registerBlock(
        "wand_recharge_pedestal",
        WandPedestalBlock::new,
        properties -> stoneDevice(properties)
    ));
    public static final PendingRegistryEntry<RechargeFocusBlock> COMPOUND_RECHARGE_FOCUS = withItem(BLOCKS.registerBlock(
        "compound_recharge_focus",
        RechargeFocusBlock::new,
        properties -> stoneDevice(properties)
    ));
    public static final PendingRegistryEntry<VisRelayBlock> VIS_RELAY = withItem(BLOCKS.registerBlock(
        "vis_relay",
        VisRelayBlock::new,
        properties -> properties
            .mapColor(MapColor.METAL)
            .requiresCorrectToolForDrops()
            .strength(3.0F, 17.0F)
            .sound(BlockSoundSets.METAL)
            .noOcclusion()
            .lightLevel(state -> state.getValue(VisRelayBlock.CONNECTED) ? 10 : 2)
    ));
    public static final PendingRegistryEntry<NodeJarBlock> NODE_JAR = BLOCKS.registerBlock(
        "node_jar",
        NodeJarBlock::new,
        properties -> properties
            .mapColor(MapColor.NONE)
            .strength(0.3F)
            .sound(BlockSoundSets.GLASS)
            .noOcclusion()
            .lightLevel(state -> 11)
    );
    public static final PendingRegistryEntry<NodeJarItem> NODE_JAR_ITEM = ModItems.ITEMS.registerItem(
        "node_jar",
        properties -> new NodeJarItem(NODE_JAR.get(), properties),
        properties -> NodeJarItem.properties(properties).useBlockDescriptionPrefix()
    );

    public static final PendingRegistryEntry<TableBlock> TABLE = withItem(BLOCKS.registerBlock("table", TableBlock::new, ModBlocks::tableProperties));
    public static final PendingRegistryEntry<ResearchTableBlock> RESEARCH_TABLE = BLOCKS.registerBlock("research_table", ResearchTableBlock::new, ModBlocks::tableProperties);
    public static final PendingRegistryEntry<ResearchTablePartBlock> RESEARCH_TABLE_PART = BLOCKS.registerBlock("research_table_part", ResearchTablePartBlock::new, ModBlocks::tableProperties);

    public static final PendingRegistryEntry<JarBlock> WARDED_JAR = withItem(BLOCKS.registerBlock("warded_jar", properties -> new JarBlock(false, properties), ModBlocks::jar));
    public static final PendingRegistryEntry<JarBlock> VOID_JAR = withItem(BLOCKS.registerBlock("void_jar", properties -> new JarBlock(true, properties), ModBlocks::jar));
    public static final PendingRegistryEntry<FilledJarItem> FILLED_JAR = ModItems.ITEMS.registerItem(
        "filled_jar",
        properties -> new FilledJarItem(WARDED_JAR.get(), properties),
        properties -> properties.stacksTo(1)
    );
    public static final PendingRegistryEntry<FilledJarItem> FILLED_VOID_JAR = ModItems.ITEMS.registerItem(
        "filled_void_jar",
        properties -> new FilledJarItem(VOID_JAR.get(), properties),
        properties -> properties.stacksTo(1)
    );
    public static final PendingRegistryEntry<TubeBlock> ESSENTIA_TUBE = tube("essentia_tube", TubeBlock.Kind.TUBE);
    public static final PendingRegistryEntry<TubeBlock> ESSENTIA_VALVE = tube("essentia_valve", TubeBlock.Kind.VALVE);
    public static final PendingRegistryEntry<TubeBlock> FILTERED_ESSENTIA_TUBE = tube("filtered_essentia_tube", TubeBlock.Kind.FILTER);
    public static final PendingRegistryEntry<TubeBlock> RESTRICTED_ESSENTIA_TUBE = tube("restricted_essentia_tube", TubeBlock.Kind.RESTRICT);
    public static final PendingRegistryEntry<TubeBlock> DIRECTIONAL_ESSENTIA_TUBE = tube("directional_essentia_tube", TubeBlock.Kind.ONEWAY);
    public static final PendingRegistryEntry<EssentiaBufferBlock> ESSENTIA_BUFFER = withItem(BLOCKS.registerBlock("essentia_buffer", EssentiaBufferBlock::new, ModBlocks::tubeProperties));
    public static final PendingRegistryEntry<CentrifugeBlock> ALCHEMICAL_CENTRIFUGE = withItem(BLOCKS.registerBlock("alchemical_centrifuge", CentrifugeBlock::new, ModBlocks::tubeProperties));
    public static final PendingRegistryEntry<EssentiaCrystallizerBlock> ESSENTIA_CRYSTALLIZER = withItem(BLOCKS.registerBlock(
        "essentia_crystallizer",
        EssentiaCrystallizerBlock::new,
        ModBlocks::tubeProperties
    ));
    public static final PendingRegistryEntry<EssentiaReservoirBlock> ESSENTIA_RESERVOIR = withItem(BLOCKS.registerBlock(
        "essentia_reservoir",
        EssentiaReservoirBlock::new,
        properties -> metal(properties, 2.0F, 17.0F).noOcclusion()
    ));

    public static final PendingRegistryEntry<CrucibleBlock> CRUCIBLE = withItem(BLOCKS.registerBlock("crucible", CrucibleBlock::new, ModBlocks::metalDevice));
    public static final PendingRegistryEntry<AlembicBlock> ALEMBIC = withItem(BLOCKS.registerBlock("alembic", AlembicBlock::new, ModBlocks::metalDevice));
    public static final PendingRegistryEntry<Block> ALCHEMICAL_CONSTRUCT = withItem(BLOCKS.registerSimpleBlock(
        "alchemical_construct",
        properties -> metal(properties, 3.0F, 17.0F)
    ));
    public static final PendingRegistryEntry<Block> ADVANCED_ALCHEMICAL_CONSTRUCT = withItem(BLOCKS.registerSimpleBlock(
        "advanced_alchemical_construct",
        properties -> metal(properties, 3.0F, 17.0F).lightLevel(state -> 11)
    ));
    public static final PendingRegistryEntry<ThaumatoriumBlock> THAUMATORIUM = BLOCKS.registerBlock(
        "thaumatorium",
        properties -> new ThaumatoriumBlock(false, properties),
        ModBlocks::metalDevice
    );
    public static final PendingRegistryEntry<ThaumatoriumBlock> THAUMATORIUM_TOP = BLOCKS.registerBlock(
        "thaumatorium_top",
        properties -> new ThaumatoriumBlock(true, properties),
        ModBlocks::metalDevice
    );
    public static final PendingRegistryEntry<MnemonicMatrixBlock> MNEMONIC_MATRIX = withItem(BLOCKS.registerBlock(
        "mnemonic_matrix",
        MnemonicMatrixBlock::new,
        ModBlocks::metalDevice
    ));
    public static final PendingRegistryEntry<AlchemicalFurnaceBlock> ALCHEMICAL_FURNACE = withItem(BLOCKS.registerBlock(
        "alchemical_furnace",
        AlchemicalFurnaceBlock::new,
        properties -> rock(properties, 3.0F, 25.0F).lightLevel(AlchemicalFurnaceBlock::lightLevel)
    ));
    public static final PendingRegistryEntry<AdvancedAlchemicalFurnaceBlock> ADVANCED_ALCHEMICAL_FURNACE = BLOCKS.registerBlock(
        "advanced_alchemical_furnace",
        AdvancedAlchemicalFurnaceBlock::new,
        properties -> metalDevice(properties).lightLevel(AdvancedAlchemicalFurnaceBlock::lightLevel)
    );
    public static final PendingRegistryEntry<FluxGasBlock> FLUX_GAS = withItem(BLOCKS.registerBlock(
        "flux_gas",
        FluxGasBlock::new,
        properties -> properties
            .mapColor(MapColor.COLOR_PURPLE)
            .replaceable()
            .noCollision()
            .noOcclusion()
            .strength(100.0F)
            .noLootTable()
            .randomTicks()
            .lightLevel(state -> state.getValue(FluxBlock.LEVEL) * 7 / 8)
            .pushReaction(PushReaction.POPPED)
            .isSuffocating((state, level, pos) -> false)
            .isViewBlocking((state, level, pos, box) -> false)
    ));
    public static final PendingRegistryEntry<FluxGooBlock> FLUX_GOO = withItem(BLOCKS.registerBlock(
        "flux_goo",
        FluxGooBlock::new,
        properties -> properties
            .mapColor(MapColor.COLOR_PURPLE)
            .replaceable()
            .noCollision()
            .noOcclusion()
            .strength(100.0F)
            .noLootTable()
            .randomTicks()
            .lightLevel(state -> state.getValue(FluxBlock.LEVEL) * 7 / 8)
            .sound(BlockSoundSets.SLIME_BLOCK)
            .pushReaction(PushReaction.POPPED)
    ));
    public static final PendingRegistryEntry<FocalManipulatorBlock> FOCAL_MANIPULATOR = withItem(BLOCKS.registerBlock(
        "focal_manipulator",
        FocalManipulatorBlock::new,
        properties -> stoneDevice(properties)
    ));
    public static final PendingRegistryEntry<HoleBlock> HOLE = BLOCKS.registerBlock(
        "hole",
        HoleBlock::new,
        properties -> properties.mapColor(MapColor.NONE).strength(-1.0F, 6000000.0F).lightLevel(state -> 10).noLootTable().noOcclusion().pushReaction(PushReaction.IMMOVEABLE)
    );
    public static final PendingRegistryEntry<WardedBlock> WARDED_BLOCK = BLOCKS.registerBlock(
        "warded_block",
        WardedBlock::new,
        properties -> properties.mapColor(MapColor.STONE).sound(BlockSoundSets.STONE).strength(-1.0F, 999.0F).noLootTable().isValidSpawn(Blocks::never).pushReaction(PushReaction.IMMOVEABLE)
    );
    public static final PendingRegistryEntry<FluxScrubberBlock> FLUX_SCRUBBER = withItem(BLOCKS.registerBlock(
        "flux_scrubber",
        FluxScrubberBlock::new,
        properties -> stoneDevice(properties)
    ));
    public static final PendingRegistryEntry<BellowsBlock> ARCANE_BELLOWS = withItem(BLOCKS.registerBlock(
        "arcane_bellows",
        BellowsBlock::new,
        properties -> wood(properties, 2.5F, 10.0F).noOcclusion()
    ));

    public static final PendingRegistryEntry<ArcaneWorkbenchBlock> ARCANE_WORKTABLE = withItem(BLOCKS.registerBlock(
        "arcane_worktable",
        ArcaneWorkbenchBlock::new,
        ModBlocks::tableProperties
    ));
    public static final PendingRegistryEntry<DeconstructionTableBlock> DECONSTRUCTION_TABLE = withItem(BLOCKS.registerBlock(
        "deconstruction_table",
        DeconstructionTableBlock::new,
        ModBlocks::tableProperties
    ));
    public static final PendingRegistryEntry<VisChargeRelayBlock> VIS_CHARGE_RELAY = withItem(BLOCKS.registerBlock(
        "vis_charge_relay",
        VisChargeRelayBlock::new,
        ModBlocks::metalDevice
    ));

    public static final PendingRegistryEntry<InfusionMatrixBlock> RUNIC_MATRIX = withItem(BLOCKS.registerBlock(
        "runic_matrix",
        InfusionMatrixBlock::new,
        properties -> stoneDevice(properties).lightLevel(state -> 10)
    ));
    public static final PendingRegistryEntry<PedestalBlock> ARCANE_PEDESTAL = withItem(BLOCKS.registerBlock(
        "arcane_pedestal",
        PedestalBlock::new,
        properties -> stoneDevice(properties)
    ));
    public static final PendingRegistryEntry<InfusionPillarBlock> INFUSION_PILLAR = BLOCKS.registerBlock(
        "infusion_pillar",
        properties -> new InfusionPillarBlock(false, properties),
        properties -> stoneDevice(properties)
    );
    public static final PendingRegistryEntry<InfusionPillarBlock> INFUSION_PILLAR_TOP = BLOCKS.registerBlock(
        "infusion_pillar_top",
        properties -> new InfusionPillarBlock(true, properties),
        properties -> stoneDevice(properties)
    );

    public static final PendingRegistryEntry<WardedGlassBlock> WARDED_GLASS = withItem(BLOCKS.registerBlock(
        "warded_glass",
        WardedGlassBlock::new,
        properties -> properties.mapColor(MapColor.NONE).strength(-1.0F, 999.0F).sound(BlockSoundSets.STONE).noOcclusion()
    ));
    public static final PendingRegistryEntry<ArcaneDoorBlock> ARCANE_DOOR = BLOCKS.registerBlock(
        "arcane_door",
        ArcaneDoorBlock::new,
        properties -> properties.mapColor(MapColor.METAL).strength(-1.0F, 999.0F).sound(BlockSoundSets.METAL).noOcclusion().pushReaction(PushReaction.IMMOVEABLE)
    );
    public static final PendingRegistryEntry<ArcaneDoorItem> ARCANE_DOOR_ITEM = ModItems.ITEMS.registerItem(
        "arcane_door",
        ArcaneDoorItem::new,
        properties -> properties.stacksTo(1).useBlockDescriptionPrefix()
    );
    public static final PendingRegistryEntry<ArcanePressurePlateBlock> ARCANE_PRESSURE_PLATE = withItem(BLOCKS.registerBlock(
        "arcane_pressure_plate",
        ArcanePressurePlateBlock::new,
        properties -> properties
            .mapColor(MapColor.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(-1.0F, 999.0F)
            .sound(BlockSoundSets.WOOD)
            .noCollision()
            .pushReaction(PushReaction.POPPED)
    ));
    public static final PendingRegistryEntry<HungryChestBlock> HUNGRY_CHEST = withItem(BLOCKS.registerBlock(
        "hungry_chest",
        HungryChestBlock::new,
        properties -> wood(properties, 2.5F, 12.5F).noOcclusion()
    ));
    public static final PendingRegistryEntry<BrainJarBlock> BRAIN_JAR = withItem(BLOCKS.registerBlock("brain_jar", BrainJarBlock::new, ModBlocks::jar));
    public static final PendingRegistryEntry<BannerBlock> BANNER = BLOCKS.registerBlock(
        "banner",
        BannerBlock::new,
        properties -> wood(properties, 2.5F, 12.5F).noCollision().noOcclusion()
    );
    public static final PendingRegistryEntry<BannerItem> BANNER_ITEM = ModItems.ITEMS.registerItem(
        "banner",
        properties -> new BannerItem(BANNER.get(), properties),
        properties -> properties.useBlockDescriptionPrefix()
    );
    public static final PendingRegistryEntry<InfernalFurnaceBlock> INFERNAL_FURNACE = BLOCKS.registerBlock(
        "infernal_furnace",
        InfernalFurnaceBlock::new,
        properties -> rock(properties, 10.0F, 500.0F).lightLevel(InfernalFurnaceBlock::lightLevel)
    );
    public static final PendingRegistryEntry<ArcaneBoreBaseBlock> ARCANE_BORE_BASE = withItem(BLOCKS.registerBlock(
        "arcane_bore_base",
        ArcaneBoreBaseBlock::new,
        properties -> wood(properties, 2.5F, 10.0F).noOcclusion()
    ));
    public static final PendingRegistryEntry<ArcaneBoreBlock> ARCANE_BORE = withItem(BLOCKS.registerBlock(
        "arcane_bore",
        ArcaneBoreBlock::new,
        properties -> wood(properties, 2.5F, 10.0F).noOcclusion().dynamicShape()
    ));
    public static final PendingRegistryEntry<ArcaneSpaBlock> ARCANE_SPA = withItem(BLOCKS.registerBlock(
        "arcane_spa",
        ArcaneSpaBlock::new,
        properties -> stoneDevice(properties)
    ));

    public static final Map<String, PendingRegistryEntry<CandleBlock>> CANDLES = candles();

    public static final PendingRegistryEntry<thaumcraft.device.NitorLightBlock> NITOR_LIGHT = BLOCKS.registerBlock(
        "nitor_light",
        thaumcraft.device.NitorLightBlock::new,
        thaumcraft.device.DeviceProperties::nitorLight
    );
    public static final PendingRegistryEntry<thaumcraft.device.ArcaneLampLightBlock> ARCANE_LAMP_LIGHT = BLOCKS.registerBlock(
        "arcane_lamp_light",
        thaumcraft.device.ArcaneLampLightBlock::new,
        thaumcraft.device.DeviceProperties::lampLight
    );
    public static final PendingRegistryEntry<thaumcraft.device.WardingAuraBlock> WARDING_AURA = BLOCKS.registerBlock(
        "warding_aura",
        thaumcraft.device.WardingAuraBlock::new,
        thaumcraft.device.DeviceProperties::wardingAura
    );
    public static final PendingRegistryEntry<thaumcraft.block.EldritchFieldBlock> STATIC_FIELD = eldritchField("static_field", 10);
    public static final PendingRegistryEntry<thaumcraft.block.EldritchFieldBlock> SAPPING_FIELD = eldritchField("sapping_field", 11);
    public static final PendingRegistryEntry<thaumcraft.block.EldritchFieldBlock> IMPASSABLE_FIELD = eldritchField("impassable_field", 12);
    public static final PendingRegistryEntry<thaumcraft.device.ArcaneLampBlock> ARCANE_LAMP = withItem(BLOCKS.registerBlock(
        "arcane_lamp",
        thaumcraft.device.ArcaneLampBlock::new,
        properties -> thaumcraft.device.DeviceProperties.metalDevice(properties).lightLevel(state -> 15)
    ));
    public static final PendingRegistryEntry<thaumcraft.device.ChargedLampBlock> LAMP_OF_GROWTH = withItem(BLOCKS.registerBlock(
        "lamp_of_growth",
        properties -> new thaumcraft.device.ChargedLampBlock(true, properties),
        properties -> thaumcraft.device.DeviceProperties.metalDevice(properties).lightLevel(state -> state.getValue(thaumcraft.device.ChargedLampBlock.LIT) ? 15 : 8)
    ));
    public static final PendingRegistryEntry<thaumcraft.device.ChargedLampBlock> LAMP_OF_FERTILITY = withItem(BLOCKS.registerBlock(
        "lamp_of_fertility",
        properties -> new thaumcraft.device.ChargedLampBlock(false, properties),
        properties -> thaumcraft.device.DeviceProperties.metalDevice(properties).lightLevel(state -> state.getValue(thaumcraft.device.ChargedLampBlock.LIT) ? 15 : 8)
    ));
    public static final PendingRegistryEntry<thaumcraft.device.ItemGrateBlock> ITEM_GRATE = withItem(BLOCKS.registerBlock(
        "item_grate",
        thaumcraft.device.ItemGrateBlock::new,
        thaumcraft.device.DeviceProperties::metalDevice
    ));
    public static final PendingRegistryEntry<thaumcraft.device.ArcaneEarBlock> ARCANE_EAR = withItem(BLOCKS.registerBlock(
        "arcane_ear",
        thaumcraft.device.ArcaneEarBlock::new,
        properties -> thaumcraft.device.DeviceProperties.woodDevice(properties, 10.0F).noOcclusion()
    ));
    public static final PendingRegistryEntry<thaumcraft.device.ArcaneLevitatorBlock> ARCANE_LEVITATOR = withItem(BLOCKS.registerBlock(
        "arcane_levitator",
        thaumcraft.device.ArcaneLevitatorBlock::new,
        properties -> thaumcraft.device.DeviceProperties.woodDevice(properties, 15.0F).noOcclusion()
    ));
    public static final PendingRegistryEntry<thaumcraft.device.CrystalClusterBlock> AIR_CRYSTAL_CLUSTER = crystalCluster("air_crystal_cluster", 0);
    public static final PendingRegistryEntry<thaumcraft.device.CrystalClusterBlock> FIRE_CRYSTAL_CLUSTER = crystalCluster("fire_crystal_cluster", 1);
    public static final PendingRegistryEntry<thaumcraft.device.CrystalClusterBlock> WATER_CRYSTAL_CLUSTER = crystalCluster("water_crystal_cluster", 2);
    public static final PendingRegistryEntry<thaumcraft.device.CrystalClusterBlock> EARTH_CRYSTAL_CLUSTER = crystalCluster("earth_crystal_cluster", 3);
    public static final PendingRegistryEntry<thaumcraft.device.CrystalClusterBlock> ORDER_CRYSTAL_CLUSTER = crystalCluster("order_crystal_cluster", 4);
    public static final PendingRegistryEntry<thaumcraft.device.CrystalClusterBlock> ENTROPY_CRYSTAL_CLUSTER = crystalCluster("entropy_crystal_cluster", 5);
    public static final PendingRegistryEntry<thaumcraft.device.CrystalClusterBlock> MIXED_CRYSTAL_CLUSTER = crystalCluster("mixed_crystal_cluster", 6);
    public static final PendingRegistryEntry<thaumcraft.device.CrystalClusterBlock> STRANGE_CRYSTALS = crystalCluster("strange_crystals", 7);
    public static final PendingRegistryEntry<thaumcraft.device.MirrorBlock> MAGIC_MIRROR = BLOCKS.registerBlock(
        "magic_mirror",
        properties -> new thaumcraft.device.MirrorBlock(false, properties),
        properties -> properties.mapColor(MapColor.NONE).noCollision().noOcclusion().strength(1.0F, 10.0F).pushReaction(PushReaction.IMMOVEABLE)
    );
    public static final PendingRegistryEntry<thaumcraft.device.MirrorBlock> ESSENTIA_MIRROR = BLOCKS.registerBlock(
        "essentia_mirror",
        properties -> new thaumcraft.device.MirrorBlock(true, properties),
        properties -> properties.mapColor(MapColor.NONE).noCollision().noOcclusion().strength(1.0F, 10.0F).pushReaction(PushReaction.IMMOVEABLE)
    );
    public static final PendingRegistryEntry<thaumcraft.device.MirrorItem> MAGIC_MIRROR_ITEM = ModItems.ITEMS.registerItem(
        "magic_mirror",
        properties -> new thaumcraft.device.MirrorItem(MAGIC_MIRROR.get(), properties),
        properties -> properties.useBlockDescriptionPrefix().rarity(net.minecraft.world.item.Rarity.UNCOMMON)
    );
    public static final PendingRegistryEntry<thaumcraft.device.MirrorItem> ESSENTIA_MIRROR_ITEM = ModItems.ITEMS.registerItem(
        "essentia_mirror",
        properties -> new thaumcraft.device.MirrorItem(ESSENTIA_MIRROR.get(), properties),
        properties -> properties.useBlockDescriptionPrefix().rarity(net.minecraft.world.item.Rarity.UNCOMMON)
    );

    private ModBlocks() {
    }

    private static Map<String, PendingRegistryEntry<CandleBlock>> candles() {
        Map<String, PendingRegistryEntry<CandleBlock>> candles = new LinkedHashMap<>();
        for (String color : CANDLE_COLORS) {
            candles.put(color, withItem(BLOCKS.registerBlock(
                color + "_tallow_candle",
                CandleBlock::new,
                properties -> properties
                    .mapColor(MapColor.WOOL)
                    .noCollision()
                    .noOcclusion()
                    .strength(0.1F)
                    .sound(BlockSoundSets.WOOL)
                    .lightLevel(state -> 14)
                    .pushReaction(PushReaction.POPPED)
            )));
        }
        return candles;
    }

    private static PendingRegistryEntry<thaumcraft.device.CrystalClusterBlock> crystalCluster(String name, int kind) {
        return withItem(BLOCKS.registerBlock(
            name,
            properties -> new thaumcraft.device.CrystalClusterBlock(kind, properties),
            thaumcraft.device.DeviceProperties::crystal
        ));
    }

    private static PendingRegistryEntry<TubeBlock> tube(String name, TubeBlock.Kind kind) {
        return withItem(BLOCKS.registerBlock(name, properties -> new TubeBlock(kind, properties), ModBlocks::tubeProperties));
    }

    private static BlockBehaviour.Properties metal(BlockBehaviour.Properties properties, float hardness, float resistance) {
        return properties.mapColor(MapColor.METAL).requiresCorrectToolForDrops().strength(hardness, resistance).sound(BlockSoundSets.METAL);
    }

    private static BlockBehaviour.Properties metalDevice(BlockBehaviour.Properties properties) {
        return metal(properties, 3.0F, 17.0F).noOcclusion();
    }

    private static BlockBehaviour.Properties tubeProperties(BlockBehaviour.Properties properties) {
        return metal(properties, 0.5F, 5.0F).noOcclusion();
    }

    private static BlockBehaviour.Properties jar(BlockBehaviour.Properties properties) {
        return properties.mapColor(MapColor.NONE).strength(0.3F).sound(BlockSoundSets.GLASS).noOcclusion().lightLevel(state -> 9)
            .isSuffocating((state, level, pos) -> false).isViewBlocking((state, level, pos, box) -> false);
    }

    private static BlockBehaviour.Properties tableProperties(BlockBehaviour.Properties properties) {
        return properties
            .mapColor(MapColor.WOOD)
            .instrument(NoteBlockInstrument.BASS)
            .strength(2.5F)
            .sound(BlockSoundSets.WOOD)
            .noOcclusion()
            .ignitedByLava();
    }

    private static PendingRegistryEntry<thaumcraft.block.EldritchFieldBlock> eldritchField(String name, int kind) {
        return BLOCKS.registerBlock(name, properties -> new thaumcraft.block.EldritchFieldBlock(kind, properties), properties -> {
            properties.noOcclusion().noLootTable().strength(kind == 12 ? -1.0F : 100.0F, kind == 12 ? Float.MAX_VALUE : 50.0F).lightLevel(state -> kind == 12 ? 0 : 8);
            if (kind != 12) {
                properties.replaceable().randomTicks();
            }
            return properties;
        });
    }

    private static <B extends Block> PendingRegistryEntry<B> withItem(PendingRegistryEntry<B> block) {
        ModItems.ITEMS.registerSimpleBlockItem(block);
        return block;
    }

    private static <B extends Block> PendingRegistryEntry<B> withItem(
        PendingRegistryEntry<B> block,
        UnaryOperator<Item.Properties> itemProperties
    ) {
        ModItems.ITEMS.registerSimpleBlockItem(block, itemProperties);
        return block;
    }

    private static PendingRegistryEntry<InfusedStoneBlock> infusedStone(String name, int color) {
        return withItem(BLOCKS.registerBlock(name, properties -> new InfusedStoneBlock(color, properties), properties -> rock(properties, 1.5F, 5.0F)));
    }

    private static BlockBehaviour.Properties rock(BlockBehaviour.Properties properties, float hardness, float resistance) {
        return properties
            .mapColor(MapColor.STONE)
            .instrument(NoteBlockInstrument.BASEDRUM)
            .requiresCorrectToolForDrops()
            .strength(hardness, resistance)
            .sound(BlockSoundSets.STONE);
    }

    private static BlockBehaviour.Properties noSpawn(BlockBehaviour.Properties properties) {
        return properties.isValidSpawn((state, level, pos, type) -> false);
    }

    private static BlockBehaviour.Properties obsidian(BlockBehaviour.Properties properties) {
        return rock(properties, 30.0F, 999.0F).mapColor(MapColor.COLOR_BLACK);
    }

    private static BlockBehaviour.Properties stoneDevice(BlockBehaviour.Properties properties) {
        return rock(properties, 3.0F, 25.0F).noOcclusion();
    }

    private static BlockBehaviour.Properties airy(BlockBehaviour.Properties properties) {
        return properties
            .mapColor(MapColor.NONE)
            .noCollision()
            .noOcclusion()
            .strength(2.0F, 200.0F)
            .sound(BlockSoundSets.WOOL)
            .lightLevel(state -> 8)
            .randomTicks()
            .pushReaction(PushReaction.IMMOVEABLE)
            .isValidSpawn((state, level, pos, type) -> false)
            .isSuffocating((state, level, pos) -> false)
            .isViewBlocking((state, level, pos, box) -> false);
    }

    private static BlockBehaviour.Properties amber(BlockBehaviour.Properties properties) {
        return rock(properties, 1.5F, 5.0F).mapColor(MapColor.COLOR_ORANGE).noOcclusion();
    }

    private static BlockBehaviour.Properties wood(BlockBehaviour.Properties properties, float hardness, float resistance) {
        return properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(hardness, resistance).sound(BlockSoundSets.WOOD);
    }

    private static BlockBehaviour.Properties planks(BlockBehaviour.Properties properties) {
        return wood(properties, 2.5F, 10.0F);
    }

    private static BlockBehaviour.Properties log(BlockBehaviour.Properties properties) {
        return properties.mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS).strength(2.5F).sound(BlockSoundSets.WOOD);
    }

    private static BlockBehaviour.Properties leaves(BlockBehaviour.Properties properties) {
        return properties
            .mapColor(MapColor.PLANT)
            .strength(0.2F)
            .randomTicks()
            .sound(BlockSoundSets.GRASS)
            .noOcclusion()
            .isSuffocating((state, level, pos) -> false)
            .isViewBlocking((state, level, pos, box) -> false)
            .pushReaction(PushReaction.POPPED)
            .isRedstoneConductor((state, level, pos) -> false);
    }

    private static BlockBehaviour.Properties plant(BlockBehaviour.Properties properties) {
        return properties
            .mapColor(MapColor.PLANT)
            .noCollision()
            .instabreak()
            .sound(BlockSoundSets.GRASS)
            .offsetType(BlockBehaviour.OffsetType.NONE)
            .pushReaction(PushReaction.POPPED);
    }

    public static void register() {
        BLOCKS.register();
    }
}
