package thaumcraft.client.research;

import net.fabricmc.fabric.api.client.recipe.v1.sync.ClientRecipeSynchronizedEvent;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.RecipeMap;
import org.jspecify.annotations.Nullable;

public final class ClientRecipes {
    private static RecipeMap recipes = RecipeMap.create(java.util.List.of());

    private ClientRecipes() {
    }

    public static void register() {
        ClientRecipeSynchronizedEvent.EVENT.register((client, synchronizedRecipes) -> {
            recipes = RecipeMap.create(synchronizedRecipes.recipes());
        });
        ClientPlayConnectionEvents.DISCONNECT.register((handler, client) -> recipes = RecipeMap.create(java.util.List.of()));
    }

    public static @Nullable RecipeHolder<?> get(Identifier id) {
        return recipes.byKey(ResourceKey.create(Registries.RECIPE, id));
    }
}
