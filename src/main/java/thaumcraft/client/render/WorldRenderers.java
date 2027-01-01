package thaumcraft.client.render;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import thaumcraft.Thaumcraft;
import thaumcraft.registry.ModBlockEntities;
import thaumcraft.client.render.taint.EtherealBloomRenderer;

public final class WorldRenderers {
    private WorldRenderers() {
    }

    public static void register() {
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.NODE.get()), AuraNodeBlockRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.HOLE.get()), FocusBlockRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.WARDED.get()), FocusBlockRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.ENERGIZED_NODE.get()), EnergizedNodeRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.NODE_JAR.get()), JarNodeRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.NODE_STABILIZER.get()), NodeStabilizerRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.NODE_TRANSDUCER.get()), NodeTransducerRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.VIS_RELAY.get()), VisRelayRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.WAND_PEDESTAL.get()), WandPedestalRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.RESEARCH_TABLE.get()), ResearchTableRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.JAR.get()), EssentiaJarRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.VOID_JAR.get()), EssentiaJarRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.VALVE_TUBE.get()), TubeValveRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.ONEWAY_TUBE.get()), TubeOnewayRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.ESSENTIA_BUFFER.get()), TubeBufferRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.FILTER_TUBE.get()), TubeFilterRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.CENTRIFUGE.get()), CentrifugeRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.ESSENTIA_CRYSTALLIZER.get()), EssentiaCrystallizerRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.ESSENTIA_RESERVOIR.get()), EssentiaReservoirRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.CRUCIBLE.get()), CrucibleRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.ALEMBIC.get()), AlembicRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.ADVANCED_ALCHEMICAL_FURNACE.get()), AdvancedFurnaceRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.THAUMATORIUM.get()), ThaumatoriumRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.BELLOWS.get()), BellowsRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.FLUX_SCRUBBER.get()), FluxScrubberRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.ARCANE_WORKBENCH.get()), ArcaneWorkbenchRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.FOCAL_MANIPULATOR.get()), FocalManipulatorRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.VIS_CHARGE_RELAY.get()), ChargeRelayRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.DECONSTRUCTION_TABLE.get()), DeconstructionTableRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.PEDESTAL.get()), ArcanePedestalRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.INFUSION_PILLAR.get()), InfusionPillarRenderer::new);
        thaumcraft.client.platform.ClientRendererRegistry.blockEntity(BuiltInRegistries.BLOCK_ENTITY_TYPE.getKey(ModBlockEntities.INFUSION_MATRIX.get()), RunicMatrixRenderer::new);

        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("node_stabilizer"), NodeDeviceSpecialRenderers.Stabilizer.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("node_transducer"), NodeDeviceSpecialRenderers.Transducer.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("vis_relay"), NodeDeviceSpecialRenderers.Relay.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("runic_matrix"), ArcaneSpecialRenderers.RunicMatrix.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("vis_charge_relay"), ArcaneSpecialRenderers.ChargeRelay.Unbaked.MAP_CODEC);
    }

}
