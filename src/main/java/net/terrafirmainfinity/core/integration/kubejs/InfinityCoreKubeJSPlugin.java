package net.terrafirmainfinity.core.integration.kubejs;

import net.terrafirmainfinity.core.api.capability.recipe.InfinityRecipeCapabilities;
import net.terrafirmainfinity.core.common.data.*;
import net.terrafirmainfinity.core.common.data.item.InfinityToolTypes;
import net.terrafirmainfinity.core.common.data.material.InfinityElements;
import net.terrafirmainfinity.core.common.data.material.InfinityMaterialFlags;
import net.terrafirmainfinity.core.common.data.material.InfinityMaterialIconSet;
import net.terrafirmainfinity.core.common.data.material.InfinityMaterials;
import net.terrafirmainfinity.core.utils.InfinityKJSHelper;

import dev.latvian.mods.kubejs.plugin.ClassFilter;
import dev.latvian.mods.kubejs.plugin.KubeJSPlugin;
import dev.latvian.mods.kubejs.recipe.component.RecipeComponentTypeRegistry;
import dev.latvian.mods.kubejs.script.BindingRegistry;

public class InfinityCoreKubeJSPlugin implements KubeJSPlugin {

    @Override
    public void registerClasses(ClassFilter filter) {
        filter.allow("net.terrafirmainfinity.core");
    }

    @Override
    public void registerBindings(BindingRegistry bindings) {
        bindings.add("InfinityMaterials", InfinityMaterials.class);
        bindings.add("InfinityElements", InfinityElements.class);
        bindings.add("InfinityMachines", InfinityMachines.class);
        bindings.add("InfinityRecipeTypes", InfinityRecipeTypes.class);
        bindings.add("InfinityPropertyKey", InfinityPropertyKeys.class);
        bindings.add("InfinityMaterialFlags", InfinityMaterialFlags.class);
        bindings.add("InfinityMaterialIconType", InfinityMaterialIconType.class);
        bindings.add("InfinityMaterialIconSet", InfinityMaterialIconSet.class);
        bindings.add("InfinityTagPrefix", InfinityTagPrefix.class);
        bindings.add("InfinityToolType", InfinityToolTypes.class);
        bindings.add("InfinityRecipeCapability", InfinityRecipeCapabilities.class);
        bindings.add("InfinityHelpers", InfinityKJSHelper.class);
    }

    @Override
    public void registerRecipeComponents(RecipeComponentTypeRegistry registry) {
        registry.register(InfinityRecipeComponents.EMBER.type());
    }
}
