package thaumcraft.client.color;

import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.core.Registry;
import thaumcraft.Thaumcraft;

public final class ClientColorRegistration {
    private ClientColorRegistration() {
    }

    public static void register() {
        Registry.register(BuiltInClientRegistries.ITEM_TINT_SOURCE_TYPE, Thaumcraft.id("aspect"), AspectTint.MAP_CODEC);
        Registry.register(BuiltInClientRegistries.ITEM_TINT_SOURCE_TYPE, Thaumcraft.id("research_note"), ResearchNoteTint.MAP_CODEC);
    }
}
