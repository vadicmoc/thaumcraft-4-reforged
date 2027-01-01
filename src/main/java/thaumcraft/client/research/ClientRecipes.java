package thaumcraft.client.research;

import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeManager;
import org.jspecify.annotations.Nullable;

public final class ClientRecipes {
    private static @Nullable RecipeManager recipes;

    private ClientRecipes() {
    }

    public static void register() {
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
            recipes = client.level == null ? null : client.level.getRecipeManager();
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> recipes = null);
    }

    public static @Nullable RecipeHolder<?> get(Identifier id) {
        RecipeManager manager = recipes;
        return manager == null ? null : manager.byKey(ResourceKey.create(Registries.RECIPE, id)).orElse(null);
    }
}
