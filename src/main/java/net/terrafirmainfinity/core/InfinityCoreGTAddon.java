package net.terrafirmainfinity.core;

import net.terrafirmainfinity.core.common.data.InfinityMaps;
import net.terrafirmainfinity.core.common.data.recipe.InfinityCraftingComponents;
import net.terrafirmainfinity.core.common.data.recipe.InfinityRecipeHandler;
import net.terrafirmainfinity.core.common.data.recipe.InfinityToolRecipeHandler;
import net.terrafirmainfinity.core.common.data.recipe.misc.InfinityEnergyTransferRecipes;
import net.terrafirmainfinity.core.common.data.recipe.misc.InfinityFuelRecipes;
import net.terrafirmainfinity.core.common.data.recipe.misc.InfinityMachineRecipes;

import com.gregtechceu.gtceu.api.addon.GTAddon;
import com.gregtechceu.gtceu.api.addon.IGTAddon;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlags;
import com.gregtechceu.gtceu.api.registry.GTRegistries;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;

import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.resources.ResourceLocation;

import java.util.function.Consumer;

@GTAddon(InfinityCore.MOD_ID)
public class InfinityCoreGTAddon implements IGTAddon {

    @Override
    public GTRegistrate getRegistrate() {
        return InfinityCore.InfinityRegistrate;
    }

    @Override
    public void addRecipes(RecipeOutput provider) {
        InfinityCraftingComponents.init();

        InfinityRecipeHandler.testRecipes(provider);
        InfinityRecipeHandler.landslideRecipes(provider);
        InfinityMachineRecipes.init(provider);
        InfinityEnergyTransferRecipes.init(provider);
        InfinityFuelRecipes.init(provider);

        InfinityMaps.init();

        for (Material material : GTRegistries.MATERIALS) {
            if (material.hasFlag(MaterialFlags.DISABLE_MATERIAL_RECIPES)) {
                continue;
            }

            InfinityToolRecipeHandler.run(provider, material);
        }
    }

    @Override
    public void removeRecipes(Consumer<ResourceLocation> consumer) {}
}
