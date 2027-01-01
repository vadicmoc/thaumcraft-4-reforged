package thaumcraft.registry;

import java.util.function.Supplier;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.fabricmc.fabric.api.object.builder.v1.block.entity.FabricBlockEntityTypeBuilder;
import thaumcraft.Thaumcraft;
import thaumcraft.platform.registry.FabricDeferredRegister;
import thaumcraft.alchemy.AdvancedAlchemicalFurnaceBlockEntity;
import thaumcraft.alchemy.AdvancedAlchemicalFurnaceNozzleBlockEntity;
import thaumcraft.alchemy.AlchemicalFurnaceBlockEntity;
import thaumcraft.alchemy.AlembicBlockEntity;
import thaumcraft.alchemy.BellowsBlockEntity;
import thaumcraft.alchemy.CrucibleBlockEntity;
import thaumcraft.alchemy.FluxScrubberBlockEntity;
import thaumcraft.alchemy.MnemonicMatrixBlockEntity;
import thaumcraft.alchemy.ThaumatoriumBlockEntity;
import thaumcraft.alchemy.ThaumatoriumTopBlockEntity;
import thaumcraft.arcane.ArcaneWorkbenchBlockEntity;
import thaumcraft.arcane.DeconstructionTableBlockEntity;
import thaumcraft.arcane.VisChargeRelayBlockEntity;
import thaumcraft.arcane.FocalManipulatorBlockEntity;
import thaumcraft.blockentity.HoleBlockEntity;
import thaumcraft.blockentity.EtherealBloomBlockEntity;
import thaumcraft.blockentity.ManaPodBlockEntity;
import thaumcraft.blockentity.NodeJarBlockEntity;
import thaumcraft.blockentity.ResearchTableBlockEntity;
import thaumcraft.blockentity.WandPedestalBlockEntity;
import thaumcraft.blockentity.WardedBlockEntity;
import thaumcraft.blockentity.WardingStoneBlockEntity;
import thaumcraft.device.BannerBlockEntity;
import thaumcraft.device.BrainJarBlockEntity;
import thaumcraft.device.HungryChestBlockEntity;
import thaumcraft.device.OwnedBlockEntity;
import thaumcraft.device.ArcaneBoreBaseBlockEntity;
import thaumcraft.device.ArcaneBoreBlockEntity;
import thaumcraft.device.ArcaneSpaBlockEntity;
import thaumcraft.device.InfernalFurnaceBlockEntity;
import thaumcraft.device.InfernalFurnaceNozzleBlockEntity;
import thaumcraft.essentia.CentrifugeBlockEntity;
import thaumcraft.essentia.EssentiaBufferBlockEntity;
import thaumcraft.essentia.EssentiaCrystallizerBlockEntity;
import thaumcraft.essentia.EssentiaReservoirBlockEntity;
import thaumcraft.essentia.FilterTubeBlockEntity;
import thaumcraft.essentia.JarBlockEntity;
import thaumcraft.essentia.OnewayTubeBlockEntity;
import thaumcraft.essentia.RestrictTubeBlockEntity;
import thaumcraft.essentia.TubeBlockEntity;
import thaumcraft.essentia.ValveTubeBlockEntity;
import thaumcraft.essentia.VoidJarBlockEntity;
import thaumcraft.infusion.InfusionMatrixBlockEntity;
import thaumcraft.infusion.InfusionPillarBlockEntity;
import thaumcraft.infusion.PedestalBlockEntity;
import thaumcraft.node.EnergizedNodeBlockEntity;
import thaumcraft.node.NodeBlockEntity;
import thaumcraft.node.NodeStabilizerBlockEntity;
import thaumcraft.node.NodeTransducerBlockEntity;
import thaumcraft.vis.VisRelayBlockEntity;

public final class ModBlockEntities {
    public static final FabricDeferredRegister<BlockEntityType<?>> BLOCK_ENTITIES = FabricDeferredRegister.create(BuiltInRegistries.BLOCK_ENTITY_TYPE, Thaumcraft.MODID);

    public static final Supplier<BlockEntityType<ManaPodBlockEntity>> MANA_POD = BLOCK_ENTITIES.register(
        "mana_pod",
        () -> FabricBlockEntityTypeBuilder.create(ManaPodBlockEntity::new, ModBlocks.MANA_POD.get()).build()
    );
    public static final Supplier<BlockEntityType<WardingStoneBlockEntity>> WARDING_STONE = BLOCK_ENTITIES.register(
        "warding_stone",
        () -> FabricBlockEntityTypeBuilder.create(WardingStoneBlockEntity::new, ModBlocks.WARDING_PAVING_STONE.get()).build()
    );
    public static final Supplier<BlockEntityType<NodeBlockEntity>> NODE = BLOCK_ENTITIES.register(
        "node",
        () -> FabricBlockEntityTypeBuilder.create(NodeBlockEntity::new, ModBlocks.AURA_NODE.get(), ModBlocks.CHARGED_OBSIDIAN_TOTEM.get(), ModBlocks.SILVERWOOD_KNOT.get()).build()
    );
    public static final Supplier<BlockEntityType<EnergizedNodeBlockEntity>> ENERGIZED_NODE = BLOCK_ENTITIES.register(
        "energized_node",
        () -> FabricBlockEntityTypeBuilder.create(EnergizedNodeBlockEntity::new, ModBlocks.ENERGIZED_AURA_NODE.get()).build()
    );
    public static final Supplier<BlockEntityType<NodeStabilizerBlockEntity>> NODE_STABILIZER = BLOCK_ENTITIES.register(
        "node_stabilizer",
        () -> FabricBlockEntityTypeBuilder.create(NodeStabilizerBlockEntity::new, ModBlocks.NODE_STABILIZER.get(), ModBlocks.ADVANCED_NODE_STABILIZER.get()).build()
    );
    public static final Supplier<BlockEntityType<NodeTransducerBlockEntity>> NODE_TRANSDUCER = BLOCK_ENTITIES.register(
        "node_transducer",
        () -> FabricBlockEntityTypeBuilder.create(NodeTransducerBlockEntity::new, ModBlocks.NODE_TRANSDUCER.get()).build()
    );
    public static final Supplier<BlockEntityType<VisRelayBlockEntity>> VIS_RELAY = BLOCK_ENTITIES.register(
        "vis_relay",
        () -> FabricBlockEntityTypeBuilder.create(VisRelayBlockEntity::new, ModBlocks.VIS_RELAY.get()).build()
    );
    public static final Supplier<BlockEntityType<WandPedestalBlockEntity>> WAND_PEDESTAL = BLOCK_ENTITIES.register(
        "wand_pedestal",
        () -> FabricBlockEntityTypeBuilder.create(WandPedestalBlockEntity::new, ModBlocks.WAND_RECHARGE_PEDESTAL.get()).build()
    );
    public static final Supplier<BlockEntityType<NodeJarBlockEntity>> NODE_JAR = BLOCK_ENTITIES.register(
        "node_jar",
        () -> FabricBlockEntityTypeBuilder.create(NodeJarBlockEntity::new, ModBlocks.NODE_JAR.get()).build()
    );
    public static final Supplier<BlockEntityType<ResearchTableBlockEntity>> RESEARCH_TABLE = BLOCK_ENTITIES.register(
        "research_table",
        () -> FabricBlockEntityTypeBuilder.create(ResearchTableBlockEntity::new, ModBlocks.RESEARCH_TABLE.get()).build()
    );

    public static final Supplier<BlockEntityType<JarBlockEntity>> JAR = BLOCK_ENTITIES.register(
        "jar",
        () -> FabricBlockEntityTypeBuilder.create(JarBlockEntity::new, ModBlocks.WARDED_JAR.get()).build()
    );
    public static final Supplier<BlockEntityType<VoidJarBlockEntity>> VOID_JAR = BLOCK_ENTITIES.register(
        "void_jar",
        () -> FabricBlockEntityTypeBuilder.create(VoidJarBlockEntity::new, ModBlocks.VOID_JAR.get()).build()
    );
    public static final Supplier<BlockEntityType<TubeBlockEntity>> TUBE = BLOCK_ENTITIES.register(
        "essentia_tube",
        () -> FabricBlockEntityTypeBuilder.create(TubeBlockEntity::new, ModBlocks.ESSENTIA_TUBE.get()).build()
    );
    public static final Supplier<BlockEntityType<ValveTubeBlockEntity>> VALVE_TUBE = BLOCK_ENTITIES.register(
        "essentia_valve",
        () -> FabricBlockEntityTypeBuilder.create(ValveTubeBlockEntity::new, ModBlocks.ESSENTIA_VALVE.get()).build()
    );
    public static final Supplier<BlockEntityType<FilterTubeBlockEntity>> FILTER_TUBE = BLOCK_ENTITIES.register(
        "filtered_essentia_tube",
        () -> FabricBlockEntityTypeBuilder.create(FilterTubeBlockEntity::new, ModBlocks.FILTERED_ESSENTIA_TUBE.get()).build()
    );
    public static final Supplier<BlockEntityType<RestrictTubeBlockEntity>> RESTRICT_TUBE = BLOCK_ENTITIES.register(
        "restricted_essentia_tube",
        () -> FabricBlockEntityTypeBuilder.create(RestrictTubeBlockEntity::new, ModBlocks.RESTRICTED_ESSENTIA_TUBE.get()).build()
    );
    public static final Supplier<BlockEntityType<OnewayTubeBlockEntity>> ONEWAY_TUBE = BLOCK_ENTITIES.register(
        "directional_essentia_tube",
        () -> FabricBlockEntityTypeBuilder.create(OnewayTubeBlockEntity::new, ModBlocks.DIRECTIONAL_ESSENTIA_TUBE.get()).build()
    );
    public static final Supplier<BlockEntityType<EssentiaBufferBlockEntity>> ESSENTIA_BUFFER = BLOCK_ENTITIES.register(
        "essentia_buffer",
        () -> FabricBlockEntityTypeBuilder.create(EssentiaBufferBlockEntity::new, ModBlocks.ESSENTIA_BUFFER.get()).build()
    );
    public static final Supplier<BlockEntityType<CentrifugeBlockEntity>> CENTRIFUGE = BLOCK_ENTITIES.register(
        "alchemical_centrifuge",
        () -> FabricBlockEntityTypeBuilder.create(CentrifugeBlockEntity::new, ModBlocks.ALCHEMICAL_CENTRIFUGE.get()).build()
    );
    public static final Supplier<BlockEntityType<EssentiaCrystallizerBlockEntity>> ESSENTIA_CRYSTALLIZER = BLOCK_ENTITIES.register(
        "essentia_crystallizer",
        () -> FabricBlockEntityTypeBuilder.create(EssentiaCrystallizerBlockEntity::new, ModBlocks.ESSENTIA_CRYSTALLIZER.get()).build()
    );
    public static final Supplier<BlockEntityType<EssentiaReservoirBlockEntity>> ESSENTIA_RESERVOIR = BLOCK_ENTITIES.register(
        "essentia_reservoir",
        () -> FabricBlockEntityTypeBuilder.create(EssentiaReservoirBlockEntity::new, ModBlocks.ESSENTIA_RESERVOIR.get()).build()
    );
    public static final Supplier<BlockEntityType<CrucibleBlockEntity>> CRUCIBLE = BLOCK_ENTITIES.register(
        "crucible",
        () -> FabricBlockEntityTypeBuilder.create(CrucibleBlockEntity::new, ModBlocks.CRUCIBLE.get()).build()
    );
    public static final Supplier<BlockEntityType<AlembicBlockEntity>> ALEMBIC = BLOCK_ENTITIES.register(
        "alembic",
        () -> FabricBlockEntityTypeBuilder.create(AlembicBlockEntity::new, ModBlocks.ALEMBIC.get()).build()
    );
    public static final Supplier<BlockEntityType<AlchemicalFurnaceBlockEntity>> ALCHEMICAL_FURNACE = BLOCK_ENTITIES.register(
        "alchemical_furnace",
        () -> FabricBlockEntityTypeBuilder.create(AlchemicalFurnaceBlockEntity::new, ModBlocks.ALCHEMICAL_FURNACE.get()).build()
    );
    public static final Supplier<BlockEntityType<AdvancedAlchemicalFurnaceBlockEntity>> ADVANCED_ALCHEMICAL_FURNACE = BLOCK_ENTITIES.register(
        "advanced_alchemical_furnace",
        () -> FabricBlockEntityTypeBuilder.create(AdvancedAlchemicalFurnaceBlockEntity::new, ModBlocks.ADVANCED_ALCHEMICAL_FURNACE.get()).build()
    );
    public static final Supplier<BlockEntityType<AdvancedAlchemicalFurnaceNozzleBlockEntity>> ADVANCED_ALCHEMICAL_FURNACE_NOZZLE = BLOCK_ENTITIES.register(
        "advanced_alchemical_furnace_nozzle",
        () -> FabricBlockEntityTypeBuilder.create(AdvancedAlchemicalFurnaceNozzleBlockEntity::new, ModBlocks.ADVANCED_ALCHEMICAL_FURNACE.get()).build()
    );
    public static final Supplier<BlockEntityType<ThaumatoriumBlockEntity>> THAUMATORIUM = BLOCK_ENTITIES.register(
        "thaumatorium",
        () -> FabricBlockEntityTypeBuilder.create(ThaumatoriumBlockEntity::new, ModBlocks.THAUMATORIUM.get()).build()
    );
    public static final Supplier<BlockEntityType<ThaumatoriumTopBlockEntity>> THAUMATORIUM_TOP = BLOCK_ENTITIES.register(
        "thaumatorium_top",
        () -> FabricBlockEntityTypeBuilder.create(ThaumatoriumTopBlockEntity::new, ModBlocks.THAUMATORIUM_TOP.get()).build()
    );
    public static final Supplier<BlockEntityType<MnemonicMatrixBlockEntity>> MNEMONIC_MATRIX = BLOCK_ENTITIES.register(
        "mnemonic_matrix",
        () -> FabricBlockEntityTypeBuilder.create(MnemonicMatrixBlockEntity::new, ModBlocks.MNEMONIC_MATRIX.get()).build()
    );
    public static final Supplier<BlockEntityType<FluxScrubberBlockEntity>> FLUX_SCRUBBER = BLOCK_ENTITIES.register(
        "flux_scrubber",
        () -> FabricBlockEntityTypeBuilder.create(FluxScrubberBlockEntity::new, ModBlocks.FLUX_SCRUBBER.get()).build()
    );
    public static final Supplier<BlockEntityType<FocalManipulatorBlockEntity>> FOCAL_MANIPULATOR = BLOCK_ENTITIES.register(
        "focal_manipulator",
        () -> FabricBlockEntityTypeBuilder.create(FocalManipulatorBlockEntity::new, ModBlocks.FOCAL_MANIPULATOR.get()).build()
    );
    public static final Supplier<BlockEntityType<HoleBlockEntity>> HOLE = BLOCK_ENTITIES.register(
        "hole",
        () -> FabricBlockEntityTypeBuilder.create(HoleBlockEntity::new, ModBlocks.HOLE.get()).build()
    );
    public static final Supplier<BlockEntityType<WardedBlockEntity>> WARDED = BLOCK_ENTITIES.register(
        "warded_block",
        () -> FabricBlockEntityTypeBuilder.create(WardedBlockEntity::new, ModBlocks.WARDED_BLOCK.get()).build()
    );
    public static final Supplier<BlockEntityType<BellowsBlockEntity>> BELLOWS = BLOCK_ENTITIES.register(
        "arcane_bellows",
        () -> FabricBlockEntityTypeBuilder.create(BellowsBlockEntity::new, ModBlocks.ARCANE_BELLOWS.get()).build()
    );
    public static final Supplier<BlockEntityType<ArcaneWorkbenchBlockEntity>> ARCANE_WORKBENCH = BLOCK_ENTITIES.register(
        "arcane_workbench",
        () -> FabricBlockEntityTypeBuilder.create(ArcaneWorkbenchBlockEntity::new, ModBlocks.ARCANE_WORKTABLE.get()).build()
    );
    public static final Supplier<BlockEntityType<VisChargeRelayBlockEntity>> VIS_CHARGE_RELAY = BLOCK_ENTITIES.register(
        "vis_charge_relay",
        () -> FabricBlockEntityTypeBuilder.create(VisChargeRelayBlockEntity::new, ModBlocks.VIS_CHARGE_RELAY.get()).build()
    );
    public static final Supplier<BlockEntityType<DeconstructionTableBlockEntity>> DECONSTRUCTION_TABLE = BLOCK_ENTITIES.register(
        "deconstruction_table",
        () -> FabricBlockEntityTypeBuilder.create(DeconstructionTableBlockEntity::new, ModBlocks.DECONSTRUCTION_TABLE.get()).build()
    );
    public static final Supplier<BlockEntityType<InfusionMatrixBlockEntity>> INFUSION_MATRIX = BLOCK_ENTITIES.register(
        "infusion_matrix",
        () -> FabricBlockEntityTypeBuilder.create(InfusionMatrixBlockEntity::new, ModBlocks.RUNIC_MATRIX.get()).build()
    );
    public static final Supplier<BlockEntityType<PedestalBlockEntity>> PEDESTAL = BLOCK_ENTITIES.register(
        "arcane_pedestal",
        () -> FabricBlockEntityTypeBuilder.create(PedestalBlockEntity::new, ModBlocks.ARCANE_PEDESTAL.get()).build()
    );
    public static final Supplier<BlockEntityType<InfusionPillarBlockEntity>> INFUSION_PILLAR = BLOCK_ENTITIES.register(
        "infusion_pillar",
        () -> FabricBlockEntityTypeBuilder.create(InfusionPillarBlockEntity::new, ModBlocks.INFUSION_PILLAR.get()).build()
    );
    public static final Supplier<BlockEntityType<thaumcraft.device.MirrorBlockEntity>> MAGIC_MIRROR = BLOCK_ENTITIES.register(
        "magic_mirror",
        () -> FabricBlockEntityTypeBuilder.create(thaumcraft.device.MirrorBlockEntity::new, ModBlocks.MAGIC_MIRROR.get()).build()
    );
    public static final Supplier<BlockEntityType<thaumcraft.device.EssentiaMirrorBlockEntity>> ESSENTIA_MIRROR = BLOCK_ENTITIES.register(
        "essentia_mirror",
        () -> FabricBlockEntityTypeBuilder.create(thaumcraft.device.EssentiaMirrorBlockEntity::new, ModBlocks.ESSENTIA_MIRROR.get()).build()
    );

    public static final Supplier<BlockEntityType<thaumcraft.device.NitorLightBlockEntity>> NITOR_LIGHT = BLOCK_ENTITIES.register(
        "nitor_light",
        () -> FabricBlockEntityTypeBuilder.create(thaumcraft.device.NitorLightBlockEntity::new, ModBlocks.NITOR_LIGHT.get()).build()
    );
    public static final Supplier<BlockEntityType<thaumcraft.device.WardingAuraBlockEntity>> WARDING_AURA = BLOCK_ENTITIES.register(
        "warding_aura",
        () -> FabricBlockEntityTypeBuilder.create(thaumcraft.device.WardingAuraBlockEntity::new, ModBlocks.WARDING_AURA.get()).build()
    );
    public static final Supplier<BlockEntityType<thaumcraft.device.ArcaneLampBlockEntity>> ARCANE_LAMP = BLOCK_ENTITIES.register(
        "arcane_lamp",
        () -> FabricBlockEntityTypeBuilder.create(thaumcraft.device.ArcaneLampBlockEntity::new, ModBlocks.ARCANE_LAMP.get()).build()
    );
    public static final Supplier<BlockEntityType<thaumcraft.device.LampOfGrowthBlockEntity>> LAMP_OF_GROWTH = BLOCK_ENTITIES.register(
        "lamp_of_growth",
        () -> FabricBlockEntityTypeBuilder.create(thaumcraft.device.LampOfGrowthBlockEntity::new, ModBlocks.LAMP_OF_GROWTH.get()).build()
    );
    public static final Supplier<BlockEntityType<thaumcraft.device.LampOfFertilityBlockEntity>> LAMP_OF_FERTILITY = BLOCK_ENTITIES.register(
        "lamp_of_fertility",
        () -> FabricBlockEntityTypeBuilder.create(thaumcraft.device.LampOfFertilityBlockEntity::new, ModBlocks.LAMP_OF_FERTILITY.get()).build()
    );
    public static final Supplier<BlockEntityType<thaumcraft.device.ItemGrateBlockEntity>> ITEM_GRATE = BLOCK_ENTITIES.register(
        "item_grate",
        () -> FabricBlockEntityTypeBuilder.create(thaumcraft.device.ItemGrateBlockEntity::new, ModBlocks.ITEM_GRATE.get()).build()
    );
    public static final Supplier<BlockEntityType<thaumcraft.device.ArcaneEarBlockEntity>> ARCANE_EAR = BLOCK_ENTITIES.register(
        "arcane_ear",
        () -> FabricBlockEntityTypeBuilder.create(thaumcraft.device.ArcaneEarBlockEntity::new, ModBlocks.ARCANE_EAR.get()).build()
    );
    public static final Supplier<BlockEntityType<thaumcraft.device.ArcaneLevitatorBlockEntity>> ARCANE_LEVITATOR = BLOCK_ENTITIES.register(
        "arcane_levitator",
        () -> FabricBlockEntityTypeBuilder.create(thaumcraft.device.ArcaneLevitatorBlockEntity::new, ModBlocks.ARCANE_LEVITATOR.get()).build()
    );
    public static final Supplier<BlockEntityType<thaumcraft.device.CrystalClusterBlockEntity>> CRYSTAL_CLUSTER = BLOCK_ENTITIES.register(
        "crystal_cluster",
        () -> FabricBlockEntityTypeBuilder.create(thaumcraft.device.CrystalClusterBlockEntity::new, ModBlocks.AIR_CRYSTAL_CLUSTER.get(), ModBlocks.FIRE_CRYSTAL_CLUSTER.get(), ModBlocks.WATER_CRYSTAL_CLUSTER.get(), ModBlocks.EARTH_CRYSTAL_CLUSTER.get(), ModBlocks.ORDER_CRYSTAL_CLUSTER.get(), ModBlocks.ENTROPY_CRYSTAL_CLUSTER.get(), ModBlocks.MIXED_CRYSTAL_CLUSTER.get(), ModBlocks.STRANGE_CRYSTALS.get()).build()
    );
    public static final Supplier<BlockEntityType<OwnedBlockEntity>> OWNED = BLOCK_ENTITIES.register(
        "owned",
        () -> FabricBlockEntityTypeBuilder.create(OwnedBlockEntity::new, ModBlocks.WARDED_GLASS.get(), ModBlocks.ARCANE_DOOR.get(), ModBlocks.ARCANE_PRESSURE_PLATE.get()).build()
    );
    public static final Supplier<BlockEntityType<HungryChestBlockEntity>> HUNGRY_CHEST = BLOCK_ENTITIES.register(
        "hungry_chest",
        () -> FabricBlockEntityTypeBuilder.create(HungryChestBlockEntity::new, ModBlocks.HUNGRY_CHEST.get()).build()
    );
    public static final Supplier<BlockEntityType<BrainJarBlockEntity>> BRAIN_JAR = BLOCK_ENTITIES.register(
        "brain_jar",
        () -> FabricBlockEntityTypeBuilder.create(BrainJarBlockEntity::new, ModBlocks.BRAIN_JAR.get()).build()
    );
    public static final Supplier<BlockEntityType<BannerBlockEntity>> BANNER = BLOCK_ENTITIES.register(
        "banner",
        () -> FabricBlockEntityTypeBuilder.create(BannerBlockEntity::new, ModBlocks.BANNER.get()).build()
    );
    public static final Supplier<BlockEntityType<InfernalFurnaceBlockEntity>> INFERNAL_FURNACE = BLOCK_ENTITIES.register(
        "infernal_furnace",
        () -> FabricBlockEntityTypeBuilder.create(InfernalFurnaceBlockEntity::new, ModBlocks.INFERNAL_FURNACE.get()).build()
    );
    public static final Supplier<BlockEntityType<InfernalFurnaceNozzleBlockEntity>> INFERNAL_FURNACE_NOZZLE = BLOCK_ENTITIES.register(
        "infernal_furnace_nozzle",
        () -> FabricBlockEntityTypeBuilder.create(InfernalFurnaceNozzleBlockEntity::new, ModBlocks.INFERNAL_FURNACE.get()).build()
    );
    public static final Supplier<BlockEntityType<ArcaneBoreBaseBlockEntity>> ARCANE_BORE_BASE = BLOCK_ENTITIES.register(
        "arcane_bore_base",
        () -> FabricBlockEntityTypeBuilder.create(ArcaneBoreBaseBlockEntity::new, ModBlocks.ARCANE_BORE_BASE.get()).build()
    );
    public static final Supplier<BlockEntityType<ArcaneBoreBlockEntity>> ARCANE_BORE = BLOCK_ENTITIES.register(
        "arcane_bore",
        () -> FabricBlockEntityTypeBuilder.create(ArcaneBoreBlockEntity::new, ModBlocks.ARCANE_BORE.get()).build()
    );
    public static final Supplier<BlockEntityType<ArcaneSpaBlockEntity>> ARCANE_SPA = BLOCK_ENTITIES.register(
        "arcane_spa",
        () -> FabricBlockEntityTypeBuilder.create(ArcaneSpaBlockEntity::new, ModBlocks.ARCANE_SPA.get()).build()
    );
    public static final Supplier<BlockEntityType<EtherealBloomBlockEntity>> ETHEREAL_BLOOM = BLOCK_ENTITIES.register(
        "ethereal_bloom",
        () -> FabricBlockEntityTypeBuilder.create(EtherealBloomBlockEntity::new, ModBlocks.ETHEREAL_BLOOM.get()).build()
    );

    private ModBlockEntities() {
    }

    public static void register() {
        BLOCK_ENTITIES.register();
    }
}
