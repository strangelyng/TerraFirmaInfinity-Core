/*
 * This class is adapted from CosmicCore, which is licensed under LGPL-3.0
 * A copy of the license can be found here:
 * https://www.gnu.org/licenses/lgpl-3.0.en.html
 */
package net.terrafirmainfinity.core.common.machine.part;

import net.terrafirmainfinity.core.common.data.InfinityMachines;
import net.terrafirmainfinity.core.common.machine.trait.NotifiableEmberContainer;

import com.gregtechceu.gtceu.api.blockentity.BlockEntityCreationInfo;
import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.feature.IMuiMachine;
import com.gregtechceu.gtceu.api.machine.mui.MachineUIPanel;
import com.gregtechceu.gtceu.api.machine.multiblock.part.TieredIOPartMachine;
import com.gregtechceu.gtceu.api.sync_system.annotations.SaveField;
import com.gregtechceu.gtceu.api.sync_system.annotations.SyncToClient;
import com.gregtechceu.gtceu.common.machine.trait.ProgrammableCircuitSlotTrait;
import com.gregtechceu.gtceu.utils.ExtendedUseOnContext;
import com.gregtechceu.gtceu.utils.lang.GTCommonComponents;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.level.block.state.BlockState;

import brachy.modularui.api.drawable.Text;
import brachy.modularui.factory.PosGuiData;
import brachy.modularui.screen.UISettings;
import brachy.modularui.utils.Alignment;
import brachy.modularui.value.sync.PanelSyncManager;
import brachy.modularui.widget.ParentWidget;
import brachy.modularui.widgets.TextWidget;
import brachy.modularui.widgets.layout.Flow;

public class EmberHatchPartMachine extends TieredIOPartMachine implements IMuiMachine {

    @SyncToClient
    @SaveField
    public double cachedEmber = 0;

    @SyncToClient
    @SaveField
    public double cachedEmberCapacity = 0;

    @SaveField
    public final NotifiableEmberContainer emberContainer;

    @SaveField
    protected final ProgrammableCircuitSlotTrait circuitSlot;

    public EmberHatchPartMachine(BlockEntityCreationInfo info, int tier, IO io) {
        super(info, tier, io);
        this.emberContainer = new NotifiableEmberContainer(this, io, getMaxCapacity(tier), getMaxConsumption(tier));
        this.circuitSlot = attachTrait(new ProgrammableCircuitSlotTrait());
        circuitSlot.setEnabled(io == IO.IN);
        this.cachedEmberCapacity = getMaxCapacity(tier);
    }

    @Override
    protected InteractionResult onScrewdriverClick(ExtendedUseOnContext context) {
        InteractionResult superResult = super.onScrewdriverClick(context);
        if (superResult != InteractionResult.PASS) return superResult;
        if (context.getPlayer().isShiftKeyDown()) {
            if (swapIO()) {
                return InteractionResult.sidedSuccess(getLevel().isClientSide);
            }
        }
        return InteractionResult.PASS;
    }

    public boolean swapIO() {
        BlockPos blockPos = getBlockPos();
        MachineDefinition newDefinition = null;
        if (io == IO.IN) {
            newDefinition = InfinityMachines.EMBER_EXPORT_HATCH[this.getTier()].value();
        } else if (io == IO.OUT) {
            newDefinition = InfinityMachines.EMBER_IMPORT_HATCH[this.getTier()].value();
        }
        if (newDefinition == null) return false;
        BlockState newBlockState = newDefinition.getBlock().defaultBlockState();
        getLevel().setBlockAndUpdate(blockPos, newBlockState);
        if (getLevel().getBlockEntity(blockPos) instanceof EmberHatchPartMachine newMachine) {
            newMachine.setFrontFacing(this.getFrontFacing());
            newMachine.setUpwardsFacing(this.getUpwardsFacing());
            newMachine.setPaintingColor(this.getPaintingColor());
            newMachine.emberContainer.capability.setEmber(this.cachedEmber);
        }
        return true;
    }

    @Override
    public void buildMainUI(ParentWidget<?> mainWidget, PosGuiData guiData, PanelSyncManager syncManager, UISettings settings) {
        mainWidget.child(
                Flow.col()
                        .width(MachineUIPanel.DEFAULT_CONTENT_WIDTH).height(MachineUIPanel.DEFAULT_CONTENT_HEIGHT)
                        .mainAxisAlignment(Alignment.MainAxis.CENTER).childPadding(4)
                        .child(new TextWidget<>(Text.dynamic(
                                () -> Component.translatable("gui.tfinfinity.machine.ember_hatch.capacity",
                                        GTCommonComponents.formattedNumber(cachedEmber),
                                        GTCommonComponents.formattedNumber(cachedEmberCapacity))))));
    }

    public static double getMaxCapacity(int tier) {
        return 1000 * Math.pow(4, tier);
    }

    public static double getMaxConsumption(int tier) {
        return getMaxCapacity(tier);
    }
}
