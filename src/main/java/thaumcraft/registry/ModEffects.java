package thaumcraft.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.effect.MobEffect;
import thaumcraft.Thaumcraft;
import thaumcraft.effect.WarpMobEffect;

public final class ModEffects {
    public static final Holder<MobEffect> BLURRED_VISION = register("blurred_vision", WarpMobEffect.Kind.BLURRED_VISION, 8421504);
    public static final Holder<MobEffect> DEATH_GAZE = register("death_gaze", WarpMobEffect.Kind.DEATH_GAZE, 6702131);
    public static final Holder<MobEffect> VIS_EXHAUST = register("vis_exhaust", WarpMobEffect.Kind.VIS_EXHAUST, 6702199);
    public static final Holder<MobEffect> SUN_SCORNED = register("sun_scorned", WarpMobEffect.Kind.SUN_SCORNED, 16308330);
    public static final Holder<MobEffect> THAUMARHIA = register("thaumarhia", WarpMobEffect.Kind.THAUMARHIA, 6702199);
    public static final Holder<MobEffect> UNNATURAL_HUNGER = register("unnatural_hunger", WarpMobEffect.Kind.UNNATURAL_HUNGER, 4482611);
    public static final Holder<MobEffect> WARP_WARD = register("warp_ward", WarpMobEffect.Kind.WARP_WARD, 14742263);
    public static final Holder<MobEffect> TAINT_POISON = register("taint_poison", WarpMobEffect.Kind.TAINT_POISON, 6697847);
    public static final Holder<MobEffect> INFECTIOUS_VIS_EXHAUST = register("infectious_vis_exhaust", WarpMobEffect.Kind.INFECTIOUS_VIS_EXHAUST, 6706551);

    private ModEffects() {
    }

    private static Holder<MobEffect> register(String name, WarpMobEffect.Kind kind, int color) {
        var id = Thaumcraft.id(name);
        ResourceKey<MobEffect> key = ResourceKey.create(Registries.MOB_EFFECT, id);
        MobEffect effect = Registry.register(BuiltInRegistries.MOB_EFFECT, id, new WarpMobEffect(kind, color));
        return BuiltInRegistries.MOB_EFFECT.wrapAsHolder(effect);
    }

    public static void register() {
        // Entries are registered eagerly when this class is initialized.
    }
}
