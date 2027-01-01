package thaumcraft.client.platform;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderer;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.client.renderer.state.CameraRenderState;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityRenderState;

public abstract class LegacyBlockEntityRenderer<T extends BlockEntity>
    implements BlockEntityRenderer<T, LegacyBlockEntityRenderer.State<T>> {

    public static final class State<T extends BlockEntity> extends BlockEntityRenderState {
        public T blockEntity;
        public float partialTicks;
    }

    @Override
    public State<T> createRenderState() {
        return new State<>();
    }

    @Override
    public void extractRenderState(T blockEntity, State<T> state, float partialTicks,
                                   net.minecraft.world.phys.Vec3 cameraPosition,
                                   net.minecraft.client.renderer.feature.ModelFeatureRenderer.CrumblingOverlay breakProgress) {
        BlockEntityRenderState.extractBase(blockEntity, state, breakProgress);
        state.blockEntity = blockEntity;
        state.partialTicks = partialTicks;
    }

    @Override
    public void submit(State<T> state, PoseStack poseStack, SubmitNodeCollector collector, CameraRenderState camera) {
        if (state.blockEntity != null) {
            render(state.blockEntity, state.partialTicks, poseStack, collector, state.lightCoords, OverlayTexture.NO_OVERLAY);
        }
    }

    protected abstract void render(T blockEntity, float partialTick, PoseStack poseStack,
                                   SubmitNodeCollector collector, int packedLight, int packedOverlay);
}
