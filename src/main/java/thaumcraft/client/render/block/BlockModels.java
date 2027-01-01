package thaumcraft.client.render.block;

import net.fabricmc.fabric.api.client.model.loading.v1.CustomUnbakedBlockStateModel;
import thaumcraft.Thaumcraft;
import thaumcraft.client.render.taint.TaintFibresModel;
import thaumcraft.client.render.device.WardedGlassModel;

public final class BlockModels {
    private BlockModels() {
    }

    public static void register() {
        CustomUnbakedBlockStateModel.register(Thaumcraft.id("warded"), WardedBlockModel.Unbaked.MAP_CODEC);
        CustomUnbakedBlockStateModel.register(Thaumcraft.id("taint_fibres"), TaintFibresModel.Unbaked.MAP_CODEC);
        CustomUnbakedBlockStateModel.register(Thaumcraft.id("warded_glass"), WardedGlassModel.Unbaked.MAP_CODEC);
    }
}
