package net.terrafirmainfinity.core.mixin.gtceu;

import com.gregtechceu.gtceu.api.recipe.category.GTRecipeCategory;
import com.gregtechceu.gtceu.integration.recipeviewer.emi.recipe.GTRecipeEMICategory;

import dev.emi.emi.api.recipe.EmiRecipeCategory;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;

import static com.gregtechceu.gtceu.integration.recipeviewer.emi.recipe.GTRecipeEMICategory.CATEGORIES;

@Mixin(GTRecipeEMICategory.class)
public class GTRecipeEMICategoryMixin {

    /**
     * @author Strangelyng
     * @reason Make the FURNACE_RECIPES category show up.
     */
    @Overwrite
    public static EmiRecipeCategory machineCategory(GTRecipeCategory category) {
        return CATEGORIES.apply(category);
    }
}
