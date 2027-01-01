package thaumcraft.client.research;

import java.util.HashMap;
import java.util.Map;
import net.fabricmc.fabric.api.client.recipe.v1.sync.ClientRecipeSynchronizedEvent;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import org.jspecify.annotations.Nullable;

public final class ClientRecipes {
    private static Map<ResourceKey<Recipe<?>>, RecipeHolder<?>> recipes = Map.of();

    private ClientRecipes() {
    }

    public static void register() {
        ClientRecipeSynchronizedEvent.EVENT.register((client, synchronizedRecipes) -> {
            Map<ResourceKey<Recipe<?>>, RecipeHolder<?>> updated = new HashMap<>();
            for (RecipeHolder<?> holder : synchronizedRecipes.recipes()) {
                updated.put(holder.id(), holder);
            }
            recipes = Map.copyOf(updated);
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> recipes = Map.of());
    }

    public static @Nullable RecipeHolder<?> get(Identifier id) {
        return recipes.get(ResourceKey.create(Registries.RECIPE, id));
    }
}
