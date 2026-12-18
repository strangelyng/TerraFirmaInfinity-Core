package net.terrafirmainfinity.core.mixin.gtceu;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.recipe.category.GTRecipeCategory;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Overwrite;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(GTRecipeCategory.class)
public class GTRecipeCategoryMixin {

    @Shadow
    private boolean isXEIVisible;

    /**
     * @author Strangelyng
     * @reason Make the FURNACE_RECIPES category show up.
     */
    @Overwrite
    public boolean shouldRegisterDisplays() {
        return (isXEIVisible || GTCEu.isDev());
    }
}
