package net.terrafirmainfinity.core.integration.kubejs;

import net.terrafirmainfinity.core.api.capability.recipe.EmberRecipeCapability;

import com.gregtechceu.gtceu.integration.kjs.recipe.components.ContentJS;

import dev.latvian.mods.kubejs.recipe.component.NumberComponent;

public class InfinityRecipeComponents {

    public static final ContentJS<Double> EMBER = ContentJS.create(NumberComponent.NON_NEGATIVE_DOUBLE, EmberRecipeCapability.CAP);
}
