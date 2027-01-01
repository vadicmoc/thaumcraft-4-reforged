package thaumcraft.client.fx;

import java.util.ArrayList;
import java.util.List;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelSubmitContext;
import net.minecraft.client.Minecraft;
import net.minecraft.resources.Identifier;
import net.minecraft.world.phys.Vec3;
import thaumcraft.Thaumcraft;
import thaumcraft.client.geom.LightningBolt;
import thaumcraft.client.geom.LightningGeometry;
import thaumcraft.client.platform.TcRenderTypes;
import thaumcraft.client.platform.VertexQuadSink;

public final class BoltRenderer {
    private static final Identifier LARGE = Thaumcraft.id("textures/misc/p_large.png");
    private static final Identifier SMALL = Thaumcraft.id("textures/misc/p_small.png");
    private static final float[][] OUTER_COLORS = {
        {0.6F, 0.3F, 0.6F}, {0.6F, 0.6F, 0.1F}, {0.1F, 0.1F, 0.6F},
        {0.1F, 1.0F, 0.1F}, {0.6F, 0.1F, 0.1F}, {0.6F, 0.2F, 0.6F}, {0.75F, 1.0F, 1.0F}
    };
    private static final float[][] INNER_COLORS = {
        {1.0F, 0.6F, 1.0F}, {1.0F, 1.0F, 0.1F}, {0.1F, 0.1F, 1.0F},
        {0.1F, 0.6F, 0.1F}, {1.0F, 0.1F, 0.1F}, {0.0F, 0.0F, 0.0F}, {0.75F, 1.0F, 1.0F}
    };
    private static final double VISIBLE_DISTANCE = 100.0;
    private static final List<LightningBolt> BOLTS = new ArrayList<>();

    private BoltRenderer() {
    }

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(BoltRenderer::tick);
        LevelRenderEvents.COLLECT_SUBMITS.register(BoltRenderer::render);
    }

    public static void add(LightningBolt bolt) {
        BOLTS.add(bolt.finalizeBolt());
    }

    private static void tick(Minecraft minecraft) {
        if (minecraft.level == null) {
            BOLTS.clear();
            return;
        }
        if (minecraft.isPaused()) return;
        BOLTS.removeIf(bolt -> {
            bolt.tick();
            return bolt.isDead();
        });
    }

    private static void render(LevelSubmitContext context) {
        if (BOLTS.isEmpty()) return;
        var cameraState = context.levelState().cameraRenderState;
        Vec3 camera = cameraState.pos;
        Vec3 look = Vec3.directionFromRotation(cameraState.xRot, cameraState.yRot);
        float partialTick = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
        var collector = context.submitNodeCollector();
        var poseStack = context.poseStack();
        for (LightningBolt bolt : List.copyOf(BOLTS)) {
            if (camera.distanceTo(new Vec3(bolt.startX(), bolt.startY(), bolt.startZ())) > VISIBLE_DISTANCE) continue;
            int type = Math.clamp(bolt.type(), 0, OUTER_COLORS.length - 1);
            boolean translucent = type == 5 || type == 6;
            submitPass(collector, poseStack, LARGE, translucent, bolt, partialTick, camera, look, OUTER_COLORS[type], 0);
            submitPass(collector, poseStack, SMALL, translucent, bolt, partialTick, camera, look, INNER_COLORS[type], 1);
        }
    }

    private static void submitPass(net.minecraft.client.renderer.SubmitNodeCollector collector,
                                   com.mojang.blaze3d.vertex.PoseStack poseStack, Identifier texture,
                                   boolean translucent, LightningBolt bolt, float partialTick, Vec3 camera,
                                   Vec3 look, float[] color, int pass) {
        collector.submitCustomGeometry(
            poseStack,
            TcRenderTypes.of(translucent ? TcRenderTypes.Kind.TRANSLUCENT : TcRenderTypes.Kind.ADDITIVE, texture),
            (pose, buffer) -> LightningGeometry.render(
                bolt, bolt.age(), partialTick,
                (float) camera.x, (float) camera.y, (float) camera.z,
                (float) look.x, (float) look.y, (float) look.z,
                color[0], color[1], color[2], pass,
                new VertexQuadSink(pose, buffer)
            )
        );
    }
}
