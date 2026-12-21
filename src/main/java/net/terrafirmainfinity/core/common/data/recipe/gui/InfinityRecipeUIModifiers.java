package net.terrafirmainfinity.core.common.data.recipe.gui;

import net.terrafirmainfinity.core.api.InfinityAPI;
import net.terrafirmainfinity.core.common.data.block.ICrucibleType;

import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.gui.GTRecipeViewerWidget;
import com.gregtechceu.gtceu.api.recipe.gui.RecipeUIModifier;
import com.gregtechceu.gtceu.utils.lang.FormattingUtil;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.ItemStack;

import brachy.modularui.api.drawable.IDrawable;
import brachy.modularui.api.drawable.Text;
import brachy.modularui.integration.recipeviewer.RecipeSlotRole;
import brachy.modularui.integration.recipeviewer.RecipeViewerSlotWidget;
import brachy.modularui.integration.recipeviewer.entry.item.ItemStackList;
import brachy.modularui.widgets.TextWidget;
import brachy.modularui.widgets.layout.Flow;

import java.util.List;

public class InfinityRecipeUIModifiers {

    public static final RecipeUIModifier TEMP_CRUCIBLE_INFO = (recipe, widget) -> {
        int temp = getTempAndCreateWidget(recipe, widget);

        if (recipe.data.contains("crucible_type")) {
            String crucibleName = recipe.data.getString("crucible_type");

            Flow crucibleRow = Flow.row().coverChildrenHeight();

            ICrucibleType requiredCrucible = ICrucibleType.getByName(crucibleName);

            if (requiredCrucible != null && requiredCrucible.getMaterial() != null) {
                crucibleRow.child(createCrucibleTextWidget(requiredCrucible));
            }

            List<ItemStack> itemStack = List.of(new ItemStack(InfinityAPI.CRUCIBLES.get(requiredCrucible).get().asItem()));

            crucibleRow.child(createCrucibleSlotWidget(itemStack));

            widget.textComponents.child(crucibleRow);
        } else if (temp > 0) {
            Flow crucibleRow = Flow.row().coverChildrenHeight();

            ICrucibleType requiredCrucible = ICrucibleType.getMinRequiredType(temp);

            if (requiredCrucible != null && requiredCrucible.getMaterial() != null) {
                crucibleRow.child(createCrucibleTextWidget(requiredCrucible));
            }

            List<ItemStack> items = InfinityAPI.CRUCIBLES.entrySet().stream()
                    .filter(crucible -> crucible.getKey().getOperatingTemperature() >= temp)
                    .map(crucible -> new ItemStack(crucible.getValue().get())).toList();

            crucibleRow.child(createCrucibleSlotWidget(items));

            widget.textComponents.child(crucibleRow);
        }
    };

    private static TextWidget createCrucibleTextWidget(ICrucibleType crucibleType) {
        return new TextWidget<>(Text.lang("gui.tfinfinity.recipe.crucible.material",
                Component.translatable(crucibleType.getMaterial().value().getUnlocalizedName())
                        .getString()));
    }

    private static RecipeViewerSlotWidget createCrucibleSlotWidget(List<ItemStack> stacks) {
        return RecipeViewerSlotWidget.create(ItemStack.class)
                .recipeSlotRole(RecipeSlotRole.RENDER_ONLY)
                .value(ItemStackList.of(stacks))
                .background(IDrawable.EMPTY)
                .right(20);
    }

    private static int getTempAndCreateWidget(GTRecipe recipe, GTRecipeViewerWidget widget) {
        int temp;

        if (recipe.data.contains("ebf_temp")) {
            temp = recipe.data.getInt("ebf_temp");

            widget.textComponents.child(new TextWidget<>(
                    Text.lang("gui.gtceu.recipe.temperature", FormattingUtil.formatTemperature(temp))));

            return temp;
        }

        return 0;
    }
}
