package thaumcraft.client.render;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import thaumcraft.Thaumcraft;
import thaumcraft.registry.ModBlockEntities;
import thaumcraft.client.render.taint.EtherealBloomRenderer;

public final class WorldRenderers {
    private WorldRenderers() {
    }

    public static void register() {
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.NODE.getId(), AuraNodeBlockRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.HOLE.getId(), FocusBlockRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.WARDED.getId(), FocusBlockRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.ENERGIZED_NODE.getId(), EnergizedNodeRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.NODE_JAR.getId(), JarNodeRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.NODE_STABILIZER.getId(), NodeStabilizerRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.NODE_TRANSDUCER.getId(), NodeTransducerRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.VIS_RELAY.getId(), VisRelayRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.WAND_PEDESTAL.getId(), WandPedestalRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.RESEARCH_TABLE.getId(), ResearchTableRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.JAR.getId(), EssentiaJarRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.VOID_JAR.getId(), EssentiaJarRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.VALVE_TUBE.getId(), TubeValveRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.ONEWAY_TUBE.getId(), TubeOnewayRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.ESSENTIA_BUFFER.getId(), TubeBufferRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.FILTER_TUBE.getId(), TubeFilterRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.CENTRIFUGE.getId(), CentrifugeRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.ESSENTIA_CRYSTALLIZER.getId(), EssentiaCrystallizerRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.ESSENTIA_RESERVOIR.getId(), EssentiaReservoirRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.CRUCIBLE.getId(), CrucibleRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.ALEMBIC.getId(), AlembicRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.ADVANCED_ALCHEMICAL_FURNACE.getId(), AdvancedFurnaceRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.THAUMATORIUM.getId(), ThaumatoriumRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.BELLOWS.getId(), BellowsRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.FLUX_SCRUBBER.getId(), FluxScrubberRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.ARCANE_WORKBENCH.getId(), ArcaneWorkbenchRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.FOCAL_MANIPULATOR.getId(), FocalManipulatorRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.VIS_CHARGE_RELAY.getId(), ChargeRelayRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.DECONSTRUCTION_TABLE.getId(), DeconstructionTableRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.PEDESTAL.getId(), ArcanePedestalRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.INFUSION_PILLAR.getId(), InfusionPillarRenderer::new);
        Registry.register(BuiltInClientRegistries.BLOCK_ENTITY_RENDERER, ModBlockEntities.INFUSION_MATRIX.getId(), RunicMatrixRenderer::new);

        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("node_stabilizer"), NodeDeviceSpecialRenderers.Stabilizer.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("node_transducer"), NodeDeviceSpecialRenderers.Transducer.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("vis_relay"), NodeDeviceSpecialRenderers.Relay.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("runic_matrix"), ArcaneSpecialRenderers.RunicMatrix.Unbaked.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.SPECIAL_MODEL_RENDERER_TYPE, Thaumcraft.id("vis_charge_relay"), ArcaneSpecialRenderers.ChargeRelay.Unbaked.MAP_CODEC);
    }

}
