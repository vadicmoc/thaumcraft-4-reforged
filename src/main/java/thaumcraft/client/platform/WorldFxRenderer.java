package thaumcraft.client.platform;

import java.util.ArrayList;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.WorldRenderEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.util.Mth;
import net.minecraft.world.phys.Vec3;
import thaumcraft.client.platform.TcRenderTypes;
import thaumcraft.client.platform.VertexQuadSink;

public final class WorldFxRenderer {
    private static final List<WorldFx> EFFECTS = new ArrayList<>();
    private static final Queue<WorldFx> PENDING = new ConcurrentLinkedQueue<>();
    private static boolean ticking;

    private WorldFxRenderer() {
    }

    public static void register() {
        ClientTickEvents.END_CLIENT_TICK.register(client -> tick());
        WorldRenderEvents.AFTER_ENTITIES.register(context -> render(context));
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
        if (minecraft.isPaused()) {
            return;
        }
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
        while ((fx = PENDING.poll()) != null) {
            EFFECTS.add(fx);
        }
    }

    private static void render(net.fabricmc.fabric.api.client.rendering.v1.WorldRenderContext context) {
        if (EFFECTS.isEmpty() || context.world() == null || context.consumers() == null || context.matrixStack() == null) {
            return;
        }
        Vec3 camera = context.camera().getPosition();
        float yaw = context.camera().getYRot();
        float pitch = context.camera().getXRot();
        float partialTick = context.tickCounter().getGameTimeDeltaPartialTick(false);
        var pose = context.matrixStack().last();
        for (WorldFx fx : List.copyOf(EFFECTS)) {
            RenderType renderType = TcRenderTypes.byBlend(fx.texture(), fx.blendMode(), fx.depthTest());
            var buffer = context.consumers().getBuffer(renderType);
            fx.render(new VertexQuadSink(pose, buffer), partialTick, camera, yaw, pitch);
        }
    }
}
