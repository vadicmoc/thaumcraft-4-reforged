package thaumcraft.client.platform;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelRenderEvents;
import net.fabricmc.fabric.api.client.rendering.v1.level.LevelSubmitContext;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.rendertype.RenderType;
import thaumcraft.client.platform.SeeThroughGeometry;
import net.minecraft.world.phys.Vec3;

public final class WorldFxRenderer {
    private static final List<WorldFx> EFFECTS = new ArrayList<>();
    private static final Queue<WorldFx> PENDING = new ConcurrentLinkedQueue<>();
    private static boolean ticking;

    private WorldFxRenderer() {
    }

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> tick());
        LevelRenderEvents.COLLECT_SUBMITS.register(WorldFxRenderer::render);
    }

    public static void add(WorldFx fx) {
        if (ticking || !Minecraft.getInstance().isSameThread()) {
            PENDING.add(fx);
        } else {
            EFFECTS.add(fx);
        }
    }

    private static void tick() {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null) {
            EFFECTS.clear();
            PENDING.clear();
            return;
        }
        if (minecraft.isPaused()) return;
        drainPending();
        ticking = true;
        try {
            EFFECTS.removeIf(fx -> {
                fx.tick();
                return fx.isDead();
            });
        } finally {
            ticking = false;
        }
        drainPending();
    }

    private static void drainPending() {
        WorldFx fx;
        while ((fx = PENDING.poll()) != null) EFFECTS.add(fx);
    }

    private static void render(LevelSubmitContext context) {
        if (EFFECTS.isEmpty()) {
            return;
        }
        var cameraState = context.levelState().cameraRenderState;
        Vec3 camera = cameraState.pos;
        float yaw = cameraState.yRot;
        float pitch = cameraState.xRot;
        float partialTick = Minecraft.getInstance().getDeltaTracker().getGameTimeDeltaPartialTick(false);
        for (WorldFx fx : List.copyOf(EFFECTS)) {
            RenderType renderType = TcRenderTypes.byBlend(fx.texture(), fx.blendMode(), fx.depthTest());
            SeeThroughGeometry.submit(
                context.submitNodeCollector(),
                context.poseStack(),
                renderType,
                fx.depthTest(),
                (pose, buffer) -> fx.render(new VertexQuadSink(pose, buffer), partialTick, camera, yaw, pitch)
            );
        }
    }

}
