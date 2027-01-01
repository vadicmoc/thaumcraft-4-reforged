package thaumcraft.client.platform;

import net.minecraft.client.renderer.entity.state.AvatarRenderState;
import thaumcraft.client.render.armor.ArmorModels;

public final class ArmorSkinLayers {
    private ArmorSkinLayers() {
    }

    public static void hideCoveredLayers(AvatarRenderState state) {
        if (state.isBaby) {
            return;
        }
        if (ArmorModels.hasModel(state.headEquipment)) {
            state.showHat = false;
        }
        if (ArmorModels.hasModel(state.chestEquipment)) {
            state.showJacket = false;
            state.showLeftSleeve = false;
            state.showRightSleeve = false;
        }
        if (ArmorModels.hasModel(state.legsEquipment)) {
            state.showLeftPants = false;
            state.showRightPants = false;
        }
    }
}
