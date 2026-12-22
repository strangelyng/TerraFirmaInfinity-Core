/*
 * This class is adapted from CosmicCore, which is licensed under LGPL-3.0
 * A copy of the license can be found here:
 * https://www.gnu.org/licenses/lgpl-3.0.en.html
 */
package net.terrafirmainfinity.core.api.recipe.ui;

import net.terrafirmainfinity.core.api.capability.recipe.EmberRecipeCapability;
import net.terrafirmainfinity.core.utils.lang.InfinityCommonComponents;

import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.recipe.content.Content;
import com.gregtechceu.gtceu.api.recipe.gui.CapabilityContentBuilder;
import com.gregtechceu.gtceu.api.recipe.gui.GTRecipeViewerWidget;
import com.gregtechceu.gtceu.api.recipe.gui.RecipeViewerCapabilityLayoutBuilder;

import net.minecraft.network.chat.CommonComponents;

import brachy.modularui.api.drawable.Text;
import brachy.modularui.utils.Alignment;
import brachy.modularui.widget.WidgetTree;
import brachy.modularui.widgets.TextWidget;
import brachy.modularui.widgets.layout.Flow;

public final class EmberRecipeUI {

    private EmberRecipeUI() {}

    public static final RecipeViewerCapabilityLayoutBuilder LAYOUT = (layout, widget, io) -> {
        if (layout.getRecipeType().getMaxSlots(EmberRecipeCapability.CAP, io) == 0) return;
        widget.textComponents.child(Flow.col()
                .childPadding(1).coverChildrenHeight().widthRel(1f).crossAxisAlignment(Alignment.CrossAxis.START)
                .name(GTRecipeViewerWidget.capabilityWidgetName(EmberRecipeCapability.CAP, io, 0)));
    };

    public static final CapabilityContentBuilder CONTENT = (widget, content, io, perTick, recipeType, recipe, chanceTier, recipeTier) -> {
        if (!(widget instanceof Flow flow)) return;

        var emberTickWidget = WidgetTree.findFirstWithNameNullable(flow, "ember_tick");
        var emberTotal = WidgetTree.findFirstWithNameNullable(flow, "ember_total");

        if (recipe.tickInputs.get(EmberRecipeCapability.CAP) != null) {
            if (EmberRecipeCapability.CAP.isTickSlot(0, IO.IN, recipe)) {
                double amount = recipe.getTickInputContents(EmberRecipeCapability.CAP).stream().map(Content::content)
                        .mapToDouble(EmberRecipeCapability.CAP::of).sum();
                var emberText = Text
                        .lang("gui.tfinfinity.recipe.ember_usage")
                        .append(CommonComponents.SPACE)
                        .append(InfinityCommonComponents.embersPerTick(amount));

                if (emberTickWidget != null) ((TextWidget<?>) emberTickWidget).value(emberText);
                else flow.child(emberText.asWidget().name("ember_tick"));

                var totalEmber = Text
                        .lang("gui.tfinfinity.recipe.total_ember")
                        .append(CommonComponents.SPACE)
                        .append(InfinityCommonComponents.embers(amount * recipe.duration));

                if (emberTotal != null) ((TextWidget<?>) emberTotal).value(totalEmber);
                else flow.child(totalEmber.asWidget().name("ember_total"));
            }
        } else if (recipe.tickOutputs.get(EmberRecipeCapability.CAP) != null) {
            if (EmberRecipeCapability.CAP.isTickSlot(0, IO.OUT, recipe)) {
                double amount = recipe.getTickOutputContents(EmberRecipeCapability.CAP).stream().map(Content::content)
                        .mapToDouble(EmberRecipeCapability.CAP::of).sum();
                var emberText = Text
                        .lang("gui.tfinfinity.recipe.ember_generation")
                        .append(CommonComponents.SPACE)
                        .append(InfinityCommonComponents.embersPerTick(amount));

                if (emberTickWidget != null) ((TextWidget<?>) emberTickWidget).value(emberText);
                else flow.child(emberText.asWidget().name("ember_tick"));

                var totalEmber = Text
                        .lang("gui.tfinfinity.recipe.total_ember")
                        .append(CommonComponents.SPACE)
                        .append(InfinityCommonComponents.embers(amount * recipe.duration));

                if (emberTotal != null) ((TextWidget<?>) emberTotal).value(totalEmber);
                else flow.child(totalEmber.asWidget().name("ember_total"));
            }
        } else {
            long amount = EmberRecipeCapability.CAP.of(content.content()).longValue();
            if (amount > 0) {
                var emberText = Text
                        .lang(io == IO.IN ? "gui.tfinfinity.recipe.ember_usage" : "gui.tfinfinity.recipe.ember_generation")
                        .append(CommonComponents.SPACE)
                        .append(InfinityCommonComponents.embers(amount));

                if (emberTotal != null) ((TextWidget<?>) emberTotal).value(emberText);
                else flow.child(emberText.asWidget().name("ember_total"));
            }
        }
    };
}
