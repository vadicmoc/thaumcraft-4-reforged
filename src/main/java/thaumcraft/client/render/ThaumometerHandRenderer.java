package thaumcraft.client.render;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.blaze3d.vertex.VertexConsumer;
import com.mojang.math.Axis;
import java.text.DecimalFormat;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.renderer.SubmitNodeCollector;
import net.minecraft.client.renderer.entity.player.AvatarRenderer;
import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.util.ARGB;
import net.minecraft.util.Mth;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.client.renderer.state.level.FirstPersonHandsAndItemsRenderState;
import net.minecraft.client.renderer.state.level.PlayerRenderState;
import thaumcraft.Thaumcraft;
import thaumcraft.aspect.Aspect;
import thaumcraft.aspect.AspectList;
import thaumcraft.client.platform.TcRenderTypes;
import thaumcraft.client.research.ThaumometerClient;
import thaumcraft.node.NodeView;
import thaumcraft.node.NodeModifier;
import thaumcraft.registry.ModItems;
import thaumcraft.research.ScanKind;
import thaumcraft.research.ScanManager;

public final class ThaumometerHandRenderer {
    private static final DecimalFormat AMOUNT_FORMAT = new DecimalFormat("#######.##");
    private static final int NODE_TEXT_COLOR = 0xFFEEAE16;
    private static final int TEXT_COLOR = 0xFFFFFFFF;

    private ThaumometerHandRenderer() {
    }

    public static void render(PlayerRenderState playerState, FirstPersonHandsAndItemsRenderState hands, float swing, PoseStack poseStack, SubmitNodeCollector collector, int light) {
        Minecraft minecraft = Minecraft.getInstance();
        LocalPlayer player = minecraft.player;
        if (player == null) return;
        // Keep the thaumometer in its raised resting pose; vanilla equip height
        // would otherwise lower it between scans.
        AvatarRenderState avatar = playerState.avatarRenderState;

        poseStack.pushPose();
        applyEquipTransform(poseStack, swing, avatar != null && avatar.isUsingItem);

        poseStack.pushPose();
        applyGripTransform(poseStack, hands.viewXRot - hands.xBob, hands.viewYRot - hands.yBob);

        if (avatar != null) {
            poseStack.pushPose();
            poseStack.scale(5.0F, 5.0F, 5.0F);
            AvatarRenderer<?> renderer = (AvatarRenderer<?>) minecraft.getEntityRenderDispatcher().getRenderer(avatar);
            Identifier skin = avatar.skin.body().texturePath();
            for (int index = 0; index < 2; index++) {
                int side = index * 2 - 1;
                poseStack.pushPose();
                poseStack.translate(0.0F, -0.6F, 1.1F * side);
                poseStack.rotateDegrees(Axis.XP, -45 * side);
                poseStack.rotateDegrees(Axis.ZP, -90.0F);
                poseStack.rotateDegrees(Axis.ZP, 59.0F);
                poseStack.rotateDegrees(Axis.YP, -65 * side);
                renderer.submitRightHand(poseStack, collector, light, skin, avatar.showRightSleeve);
                poseStack.popPose();
            }
            poseStack.popPose();
        }

        applyModelTransform(poseStack);
        ThaumometerItemRenderer.submitModel(collector, poseStack, light);
        ThaumometerItemRenderer.beginScreen(collector, poseStack);
        renderReadout(minecraft, player, poseStack, collector);
        ThaumometerItemRenderer.endScreen(poseStack);

        poseStack.popPose();
        poseStack.popPose();
    }

    static void applyEquipTransform(PoseStack poseStack, float swing, float hidden, boolean usingItem) {
        // Keep the lens projection and the rendered thaumometer on the same
        // transform path. The equip animation is intentionally suppressed for
        // this two-handed item, so hidden is not applied to its resting pose.
        applyEquipTransform(poseStack, swing, usingItem);
    }

    static void applyEquipTransform(PoseStack poseStack, float swing, boolean usingItem) {
        float swingSqrt = Mth.sin(Mth.sqrt(swing) * Mth.PI);
        if (!usingItem) {
            poseStack.translate(-swingSqrt * 0.4F, Mth.sin(Mth.sqrt(swing) * Mth.PI * 2.0F) * 0.2F, -Mth.sin(swing * Mth.PI) * 0.2F);
        }
        // Raise the resting two-handed pose so the thaumometer stays in view between scans.
        poseStack.translate(0.7F * 0.8F, -0.45F * 0.8F, -0.9F * 0.8F);
        poseStack.rotateDegrees(Axis.YP, 45.0F);
        poseStack.rotateDegrees(Axis.YP, -Mth.sin(swing * swing * Mth.PI) * 20.0F);
        poseStack.rotateDegrees(Axis.ZP, -swingSqrt * 20.0F);
        poseStack.rotateDegrees(Axis.XP, -swingSqrt * 80.0F);
        poseStack.scale(0.4F, 0.4F, 0.4F);
        poseStack.translate(-0.5F, -0.5F, -0.5F);
    }

    static void applyGripTransform(PoseStack poseStack, float pitchBob, float yawBob) {
        poseStack.translate(1.0F, 0.75F, -1.0F);
        poseStack.rotateDegrees(Axis.YN, 135.0F);
        poseStack.rotateDegrees(Axis.XP, pitchBob * 0.1F);
        poseStack.rotateDegrees(Axis.YP, yawBob * 0.1F);
        poseStack.translate(-0.7F * 0.8F, 0.65F * 0.8F, 0.9F * 0.8F);
        poseStack.rotateDegrees(Axis.YP, 90.0F);
        poseStack.translate(0.0F, 0.0F, -0.9F * 0.8F);
        poseStack.rotateDegrees(Axis.YP, 90.0F);
    }

    static void applyModelTransform(PoseStack poseStack) {
        poseStack.rotateDegrees(Axis.ZP, 90.0F);
        poseStack.translate(0.4F, -0.4F, 0.0F);
        poseStack.scale(2.0F, 2.0F, 2.0F);
    }

    private static void renderReadout(Minecraft minecraft, LocalPlayer player, PoseStack poseStack, SubmitNodeCollector collector) {
        Level level = player.level();
        ThaumometerClient.Hit hit = ThaumometerClient.lookAt(level, player);
        if (hit == null) {
            return;
        }
        ScanManager.Target target = hit.target();
        Font font = minecraft.font;
        poseStack.translate(0.0F, 0.0F, -0.01F);
        Component text = Component.literal("?");
        AspectList aspects = null;
        boolean scanned = ScanManager.hasBeenScanned(player, target);
        if (target.kind() == ScanKind.ENTITY) {
            Entity entity = level.getEntity(hit.entityId());
            if (entity != null) {
                text = entity.getName();
            }
            if (scanned) {
                aspects = target.aspects();
            }
        } else if (target.kind() == ScanKind.OBJECT) {
            if (!target.clueStack().isEmpty()) {
                text = target.clueStack().getHoverName();
            } else if (hit.kind() == ScanManager.KIND_BLOCK) {
                text = level.getBlockState(hit.pos()).getBlock().getName();
            }
            if (scanned) {
                aspects = target.aspects();
            }
        } else if (target.kind() == ScanKind.PHENOMENON) {
            BlockPos pos = hit.pos();
            ItemStack picked = level.getBlockState(pos).getCloneItemStack(level, pos, false);
            text = picked.isEmpty() ? level.getBlockState(pos).getBlock().getName() : picked.getHoverName();
            if (scanned && level.getBlockEntity(pos) instanceof NodeView node) {
                aspects = target.aspects();
                Component nodeText = Component.translatable(node.getNodeType().getTranslationKey());
                NodeModifier modifier = node.getNodeModifier();
                if (modifier != null) {
                    nodeText = Component.empty().append(nodeText).append(", ").append(Component.translatable(modifier.getTranslationKey()));
                }
                poseStack.pushPose();
                float scale = 0.004F;
                poseStack.scale(scale, scale, scale);
                collector.submitText(poseStack, -font.width(nodeText) / 2, -40.0F, nodeText.getVisualOrderText(), false, Font.DisplayMode.NORMAL, ThaumometerItemRenderer.screenLight(0), NODE_TEXT_COLOR, 0, 0);
                poseStack.popPose();
            }
        }

        if (aspects != null) {
            int posX = 0;
            int posY = 0;
            int remaining = aspects.size();
            int baseX = Math.min(5, remaining) * 8;
            for (Aspect aspect : aspects.getAspectsSorted()) {
                poseStack.pushPose();
                poseStack.scale(0.0075F, 0.0075F, 0.0075F);
                int light = ThaumometerItemRenderer.screenLight(posX);
                drawTag(font, poseStack, collector, -baseX + posX * 16, -8 + posY * 16, aspect, aspects.getAmount(aspect), light);
                poseStack.popPose();
                if (++posX >= 5 - posY) {
                    posX = 0;
                    posY++;
                    remaining -= 5 - posY;
                    baseX = Math.min(5 - posY, remaining) * 8;
                }
            }
        }

        poseStack.pushPose();
        poseStack.translate(0.0F, -0.25F, 0.0F);
        int width = font.width(text);
        float scale = 0.005F;
        if (width > 90) {
            scale -= 2.5E-5F * (width - 90);
        }
        poseStack.scale(scale, scale, scale);
        collector.submitText(poseStack, -width / 2, 0.0F, text.getVisualOrderText(), false, Font.DisplayMode.NORMAL, ThaumometerItemRenderer.screenLight(0), TEXT_COLOR, 0, 0);
        poseStack.popPose();
    }

    private static void drawTag(Font font, PoseStack poseStack, SubmitNodeCollector collector, int x, int y, Aspect aspect, int amount, int light) {
        int color = ARGB.color(255, aspect.getColor());
        collector.submitCustomGeometry(poseStack, TcRenderTypes.additive(aspect.getImage()), (pose, buffer) -> {
            vertex(buffer, pose, x, y + 16.0F, 0.0F, 1.0F, color, light);
            vertex(buffer, pose, x + 16.0F, y + 16.0F, 1.0F, 1.0F, color, light);
            vertex(buffer, pose, x + 16.0F, y, 1.0F, 0.0F, color, light);
            vertex(buffer, pose, x, y, 0.0F, 0.0F, color, light);
        });
        if (amount > 0) {
            String label = AMOUNT_FORMAT.format(amount);
            poseStack.pushPose();
            poseStack.scale(0.5F, 0.5F, 0.5F);
            Component component = Component.literal(label);
            collector.submitText(poseStack, 32 - font.width(component) + x * 2, 32 - font.lineHeight + y * 2, component.getVisualOrderText(), false, Font.DisplayMode.NORMAL, light, TEXT_COLOR, 0, 0);
            poseStack.popPose();
        }
    }

    private static void vertex(VertexConsumer buffer, PoseStack.Pose pose, float x, float y, float u, float v, int color, int light) {
        buffer.addVertex(pose, x, y, 0.01F).setColor(color).setUv(u, v).setLight(light);
    }
}
