package thaumcraft.client.platform;

import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import net.fabricmc.fabric.api.client.rendering.v1.ArmorRenderer;
import net.fabricmc.fabric.api.client.rendering.v1.ModelLayerRegistry;
import net.minecraft.client.Minecraft;
import net.minecraft.client.model.Model;
import net.minecraft.client.model.geom.EntityModelSet;
import net.minecraft.client.renderer.OrderedSubmitNodeCollector;
import net.minecraft.client.renderer.entity.EntityRenderDispatcher;
import net.minecraft.client.renderer.entity.state.HumanoidRenderState;
import net.minecraft.client.renderer.rendertype.RenderTypes;
import net.minecraft.client.renderer.texture.OverlayTexture;
import net.minecraft.client.resources.model.EquipmentClientInfo;
import net.minecraft.core.Registry;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.equipment.EquipmentAsset;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.Identifier;
import org.jspecify.annotations.Nullable;
import thaumcraft.client.render.armor.ArmorKind;
import thaumcraft.client.render.armor.TcArmorModel;
import thaumcraft.item.armor.ArmorSupport;
import thaumcraft.registry.ModItems;

public final class ArmorModels {
    private static final Map<ArmorKind, Map<EquipmentSlot, TcArmorModel>> MODELS = new EnumMap<>(ArmorKind.class);
    private static final Set<Item> MODELED = new HashSet<>();

    private ArmorModels() {
    }

    public static void register() {
        for (ArmorKind kind : ArmorKind.values()) {
            ModelLayerRegistry.registerModelLayer(kind.outer(), kind::createOuter);
            ModelLayerRegistry.registerModelLayer(kind.inner(), kind::createInner);
        }

        register(ArmorKind.FORTRESS, ModItems.FORTRESS_HELMET.get(), ModItems.FORTRESS_CHESTPLATE.get(), ModItems.FORTRESS_LEGGINGS.get());
        register(
            ArmorKind.ROBE,
            ModItems.CRIMSON_CULT_HOOD.get(),
            ModItems.CRIMSON_CULT_ROBE.get(),
            ModItems.CRIMSON_CULT_LEGGINGS.get(),
            ModItems.VOID_ROBE_HELMET.get(),
            ModItems.VOID_ROBE_CHESTPLATE.get(),
            ModItems.VOID_ROBE_LEGGINGS.get()
        );
        register(ArmorKind.KNIGHT, ModItems.CRIMSON_CULT_HELM.get(), ModItems.CRIMSON_CULT_CHESTPLATE.get(), ModItems.CRIMSON_CULT_GREAVES.get());
        register(
            ArmorKind.LEADER,
            ModItems.CRIMSON_PRAETOR_HELM.get(),
            ModItems.CRIMSON_PRAETOR_CHESTPLATE.get(),
            ModItems.CRIMSON_PRAETOR_GREAVES.get()
        );
    }

    private static void register(ArmorKind kind, Item... items) {
        MODELED.addAll(List.of(items));
        ArmorRenderer.register((poseStack, collector, stack, state, slot, light, contextModel) -> {
            if (state.isBaby) {
                return;
            }
            TcArmorModel model = get(kind, stack);
            if (model == null) {
                return;
            }
            var equippable = stack.get(DataComponents.EQUIPPABLE);
            if (equippable == null) {
                return;
            }
            ResourceKey<EquipmentAsset> asset = equippable.assetId().orElse(null);
            if (asset == null) {
                return;
            }
            EntityRenderDispatcher dispatcher = Minecraft.getInstance().getEntityRenderDispatcher();
            EquipmentClientInfo info = ((thaumcraft.client.mixin.EntityRenderDispatcherAccessor) dispatcher).thaumcraft$getEquipmentAssets().get(asset);
            EquipmentClientInfo.LayerType layerType = slot == EquipmentSlot.LEGS
                ? EquipmentClientInfo.LayerType.HUMANOID_LEGGINGS
                : EquipmentClientInfo.LayerType.HUMANOID;
            List<EquipmentClientInfo.Layer> layers = info.getLayers(layerType);
            if (layers.isEmpty()) {
                return;
            }
            // Equipment assets may contain a base layer and one or more
            // overlays. Rendering only index 0 drops robe details and other
            // layered armor textures.
            for (EquipmentClientInfo.Layer layer : layers) {
                Identifier texture = layer.getTextureLocation(layerType);
                ArmorRenderer.submitTransformCopyingModel(
                    contextModel,
                    state,
                    model,
                    state,
                    true,
                    (OrderedSubmitNodeCollector) collector,
                    poseStack,
                    RenderTypes.armorCutoutNoCull(texture),
                    light,
                    OverlayTexture.NO_OVERLAY,
                    state.outlineColor
                );
            }
        }, items);
    }

    private static @Nullable TcArmorModel get(ArmorKind kind, ItemStack stack) {
        if (MODELS.isEmpty()) {
            bake(Minecraft.getInstance().getEntityModels());
        }
        EquipmentSlot slot = ArmorSupport.slotOf(stack);
        return slot == null ? null : MODELS.get(kind).get(slot);
    }

    private static void bake(EntityModelSet models) {
        MODELS.clear();
        for (ArmorKind kind : ArmorKind.values()) {
            Map<EquipmentSlot, TcArmorModel> bySlot = new EnumMap<>(EquipmentSlot.class);
            bySlot.put(EquipmentSlot.HEAD, new TcArmorModel(models.bakeLayer(kind.inner()), kind, EquipmentSlot.HEAD));
            bySlot.put(EquipmentSlot.CHEST, new TcArmorModel(models.bakeLayer(kind.outer()), kind, EquipmentSlot.CHEST));
            bySlot.put(EquipmentSlot.LEGS, new TcArmorModel(models.bakeLayer(kind.inner()), kind, EquipmentSlot.LEGS));
            MODELS.put(kind, bySlot);
        }
    }

    public static boolean hasModel(ItemStack stack) {
        return !stack.isEmpty() && MODELED.contains(stack.getItem());
    }
}
