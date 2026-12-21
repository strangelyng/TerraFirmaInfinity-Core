package net.terrafirmainfinity.core.common.machine.multiblock.multi;

import net.terrafirmainfinity.core.common.machine.part.ElectrodeHolderPartMachine;

import com.gregtechceu.gtceu.api.blockentity.BlockEntityCreationInfo;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.feature.ITieredMachine;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.machine.multiblock.part.MultiblockPartMachine;
import com.gregtechceu.gtceu.api.machine.trait.recipe.RecipeLogic;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.modifier.ModifierFunction;
import com.gregtechceu.gtceu.api.recipe.modifier.RecipeModifier;
import com.gregtechceu.gtceu.common.mui.GTMultiblockTextUtil;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;

import brachy.modularui.api.drawable.Text;
import brachy.modularui.api.widget.IWidget;
import brachy.modularui.value.sync.BooleanSyncValue;
import brachy.modularui.value.sync.IntSyncValue;
import brachy.modularui.value.sync.PanelSyncManager;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class ElectrodeMachine extends WorkableElectricMultiblockMachine implements ITieredMachine {

    private final int tier;

    public ElectrodeMachine(BlockEntityCreationInfo info, int tier) {
        super(info, new ElectrodeMachineRecipeLogic());
        this.tier = tier;
    }

    @Override
    public ElectrodeMachineRecipeLogic getRecipeLogic() {
        return (ElectrodeMachineRecipeLogic) super.getRecipeLogic();
    }

    private @Nullable ElectrodeHolderPartMachine getElectrodeHolder() {
        for (MultiblockPartMachine part : getParts()) {
            if (part instanceof ElectrodeHolderPartMachine electrodeHolder) {
                return electrodeHolder;
            }
        }
        return null;
    }

    public boolean hasElectrode() {
        var electrodeHolder = getElectrodeHolder();
        return electrodeHolder != null && electrodeHolder.hasElectrode();
    }

    public int getHolderEfficiency() {
        var electrodeHolder = getElectrodeHolder();
        if (electrodeHolder != null) {
            return electrodeHolder.getHolderEfficiency();
        }
        return -1;
    }

    public int getElectrodeEfficiency() {
        var electrodeHolder = getElectrodeHolder();
        if (electrodeHolder != null && electrodeHolder.hasElectrode()) {
            return electrodeHolder.getElectrodeEfficiency();
        }
        return -1;
    }

    public int getElectrodeDurabilityPercent() {
        var electrodeHolder = getElectrodeHolder();
        if (electrodeHolder != null && electrodeHolder.hasElectrode()) {
            return electrodeHolder.getElectrodeDurabilityPercent();
        }
        return -1;
    }

    @Override
    public List<IWidget> getWidgetsForDisplay(PanelSyncManager syncManager) {
        BooleanSyncValue isFormed = syncManager.getOrCreateSyncHandler("isFormed", BooleanSyncValue.class,
                () -> new BooleanSyncValue(this::isFormed));
        BooleanSyncValue hasElectrode = new BooleanSyncValue(this::hasElectrode);
        IntSyncValue holderEfficiency = new IntSyncValue(this::getHolderEfficiency);
        IntSyncValue efficiency = new IntSyncValue(this::getElectrodeEfficiency);
        IntSyncValue electrodeDurability = new IntSyncValue(this::getElectrodeDurabilityPercent);
        syncManager.syncValue("hasElectrode", hasElectrode);
        syncManager.syncValue("holderEfficiency", holderEfficiency);
        syncManager.syncValue("efficiency", efficiency);
        syncManager.syncValue("electrodeDurability", electrodeDurability);
        var hasNoElectrodeWarning = Text.lang("gui.tfinfinity.machine.electrode.missing_electrode").withStyle(ChatFormatting.RED).asWidget()
                .setEnabledIf(w -> isFormed.getBoolValue() && !hasElectrode.getBoolValue());
        var electrodeEfficiencyDisplay = Text.dynamic(
                () -> Component.translatable("gui.tfinfinity.machine.electrode.efficiency", efficiency.getIntValue())).asWidget()
                .setEnabledIf(w -> isFormed.getBoolValue() && hasElectrode.getBoolValue());
        var electrodeDurabilityDisplay = Text.dynamic(
                () -> Component.translatable("gui.tfinfinity.machine.electrode.electrode_durability", electrodeDurability.getIntValue()))
                .asWidget()
                .setEnabledIf(w -> isFormed.getBoolValue() && hasElectrode.getBoolValue());
        var holderEfficiencyDisplay = Text.dynamic(
                () -> Component.translatable("gui.tfinfinity.machine.electrode.durability_usage", holderEfficiency.getIntValue()))
                .asWidget()
                .setEnabledIf(w -> isFormed.getBoolValue() && hasElectrode.getBoolValue() && holderEfficiency.getIntValue() < 100);
        List<IWidget> widgets = new ArrayList<>();
        widgets.add(GTMultiblockTextUtil.addEnergyTierLine(this, syncManager));
        widgets.add(GTMultiblockTextUtil.addEnergyUsageLine(this, syncManager));
        widgets.add(GTMultiblockTextUtil.addEnergyUsageExactLine(this, syncManager));
        widgets.add(GTMultiblockTextUtil.addProgressLine(this, syncManager));
        widgets.add(GTMultiblockTextUtil.addWorkingStatusLine(this, syncManager));
        widgets.add(GTMultiblockTextUtil.addRecipeTypeField(this, syncManager));
        widgets.add(hasNoElectrodeWarning);
        widgets.add(electrodeEfficiencyDisplay);
        widgets.add(electrodeDurabilityDisplay);
        widgets.add(holderEfficiencyDisplay);
        widgets.addAll(getDefinition().getAdditionalDisplay().getAdditionalWidgets(this, syncManager));
        widgets.add(GTMultiblockTextUtil.addOutputLines(this, syncManager));
        widgets.addAll(GTMultiblockTextUtil.addRecipeFailReasonLines(this, syncManager));
        return widgets;
    }

    public static class ElectrodeMachineRecipeLogic extends RecipeLogic {

        public ElectrodeMachineRecipeLogic() {
            super();
        }

        @Override
        protected void regressRecipe() {
            if (regressWhenWaiting) {
                if (progress > 2) {
                    this.progress = progress - 2;
                } else {
                    this.progress = 1;
                }
            }
        }
    }

    public static ModifierFunction recipeModifier(MetaMachine machine, GTRecipe recipe) {
        if (!(machine instanceof ElectrodeMachine electrodeMachine)) {
            return RecipeModifier.nullWrongType(ElectrodeMachine.class, machine);
        }
        var electrodeHolder = electrodeMachine.getElectrodeHolder();
        if (electrodeHolder == null)
            return ModifierFunction.cancel(Component.translatable("gui.tfinfinity.machine.electrode.missing_electrode"));
        double electrodeEfficiency = electrodeMachine.getElectrodeEfficiency() / 100.0;
        double energyMultiplier = 1 - (electrodeEfficiency - 1);
        return ModifierFunction.builder().eutMultiplier(energyMultiplier).build();
    }

    public int getTier() {
        return this.tier;
    }
}
