package thaumcraft.registry;

import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.world.item.crafting.RecipeSerializer;
import thaumcraft.Thaumcraft;
import thaumcraft.crafting.RobeArmorDyeRecipe;
import thaumcraft.crafting.VoidRobeArmorDyeRecipe;
import thaumcraft.platform.registry.RegistryEntry;

public final class ModRecipes {
    public static final RegistryEntry<RecipeSerializer<RobeArmorDyeRecipe>> ROBE_ARMOR_DYE = register("robe_armor_dye", RobeArmorDyeRecipe.SERIALIZER);
    public static final RegistryEntry<RecipeSerializer<VoidRobeArmorDyeRecipe>> VOID_ROBE_ARMOR_DYE = register("void_robe_armor_dye", VoidRobeArmorDyeRecipe.SERIALIZER);
    public static final RegistryEntry<RecipeSerializer<thaumcraft.crafting.JarLabelRecipe>> JAR_LABEL = register("jar_label", thaumcraft.crafting.JarLabelRecipe.SERIALIZER);

    private ModRecipes() {
    }

    private static <T extends RecipeSerializer<?>> RegistryEntry<T> register(String name, T serializer) {
        var id = Thaumcraft.id(name);
        return new RegistryEntry<>(id, Registry.register(BuiltInRegistries.RECIPE_SERIALIZER, id, serializer));
    }

    public static void register() {
        net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization.synchronizeRecipeSerializer(ROBE_ARMOR_DYE.get());
        net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization.synchronizeRecipeSerializer(VOID_ROBE_ARMOR_DYE.get());
        net.fabricmc.fabric.api.recipe.v1.sync.RecipeSynchronization.synchronizeRecipeSerializer(JAR_LABEL.get());
    }
}
