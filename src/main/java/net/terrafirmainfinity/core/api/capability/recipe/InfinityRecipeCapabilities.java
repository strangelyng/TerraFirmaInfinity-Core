package net.terrafirmainfinity.core.api.capability.recipe;

import com.gregtechceu.gtceu.api.capability.recipe.RecipeCapability;
import com.gregtechceu.gtceu.api.registry.GTRegistries;

import com.tterrag.registrate.util.entry.RegistryEntry;

import static net.terrafirmainfinity.core.InfinityCore.InfinityRegistrate;

public class InfinityRecipeCapabilities {

    public static final RegistryEntry<RecipeCapability<?>, EmberRecipeCapability> EMBER = register(EmberRecipeCapability.CAP, "Ember");

    public static void init() {}

    private static <T extends RecipeCapability<?>> RegistryEntry<RecipeCapability<?>, T> register(T cap, String name) {
        return InfinityRegistrate.generic(cap.id.getPath(), GTRegistries.Keys.RECIPE_CAPABILITY, () -> cap)
                .lang(v -> v.getId().toLanguageKey("recipe_capability"), name)
                .register();
    }
}
