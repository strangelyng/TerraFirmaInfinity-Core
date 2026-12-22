/*
 * This class is adapted from CosmicCore, which is licensed under LGPL-3.0
 * A copy of the license can be found here:
 * https://www.gnu.org/licenses/lgpl-3.0.en.html
 */
package net.terrafirmainfinity.core.common.machine.trait;

import net.terrafirmainfinity.core.api.capability.recipe.EmberRecipeCapability;
import net.terrafirmainfinity.core.common.machine.part.EmberHatchPartMachine;

import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.capability.recipe.RecipeCapability;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.machine.trait.notifiable.NotifiableRecipeHandlerTrait;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.sync_system.annotations.SaveField;

import com.rekindled.embers.api.power.IEmberCapability;
import com.rekindled.embers.power.DefaultEmberCapability;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.Collections;
import java.util.List;

public class NotifiableEmberContainer extends NotifiableRecipeHandlerTrait<Double> {

    private EmberHatchPartMachine emberHatch;
    public IEmberCapability capability = new DefaultEmberCapability() {

        @Override
        public void onContentsChanged() {
            super.onContentsChanged();
        }

        @Override
        public void setEmber(double value) {
            super.setEmber(value);
            NotifiableEmberContainer.this.syncCachedState();
        }

        @Override
        public void setEmberCapacity(double value) {
            super.setEmberCapacity(value);
            NotifiableEmberContainer.this.syncCachedState();
        }

        @Override
        public double addAmount(double value, boolean doAdd) {
            double added = super.addAmount(value, doAdd);
            if (doAdd) NotifiableEmberContainer.this.syncCachedState();
            return added;
        }

        @Override
        public double removeAmount(double value, boolean doRemove) {
            double removed = super.removeAmount(value, doRemove);
            if (doRemove) NotifiableEmberContainer.this.syncCachedState();
            return removed;
        }
    };

    private final IO handlerIO;

    @SaveField
    private double maxCapacity;

    @SaveField
    private double maxConsumption;

    public NotifiableEmberContainer(MetaMachine machine, IO io, double maxCapacity, double maxConsumption) {
        super();
        this.emberHatch = (EmberHatchPartMachine) machine;
        this.capability.setEmberCapacity(maxCapacity);
        this.capability.setEmber(0.0d);
        this.handlerIO = io;
        this.maxCapacity = maxCapacity;
        this.maxConsumption = maxConsumption;
        machine.attachTrait(this);
    }

    private void syncCachedState() {
        emberHatch.cachedEmber = capability.getEmber();
        emberHatch.cachedEmberCapacity = capability.getEmberCapacity();
        if (!emberHatch.isRemote()) {
            emberHatch.getSyncDataHolder().markClientSyncFieldDirty("cachedEmber");
            emberHatch.getSyncDataHolder().markClientSyncFieldDirty("cachedEmberCapacity");
        }
        notifyListeners();
    }

    @Override
    public void onMachineLoad() {
        super.onMachineLoad();
        if (!emberHatch.isRemote()) {
            capability.setEmber(emberHatch.cachedEmber);
        }
    }

    @Override
    public IO getHandlerIO() {
        return handlerIO;
    }

    @Override
    public @NotNull List<Double> handleRecipeInner(IO io, @Nullable GTRecipe recipe, List<Double> left, boolean simulate) {
        double requested = left.stream().reduce(0.0d, Double::sum);
        double transferable = 0;
        if (io == IO.IN) {
            transferable = Math.min(maxConsumption, capability.getEmber());
            if (!simulate) capability.removeAmount(Math.min(transferable, requested), true);
        } else if (io == IO.OUT) {
            transferable = Math.max(0, maxCapacity - capability.getEmber());
            if (!simulate) capability.addAmount(Math.min(transferable, requested), true);
        }
        double remainder = transferRemainder(requested, transferable);
        return remainder <= 0 ? Collections.emptyList() : Collections.singletonList(remainder);
    }

    static double transferRemainder(double requested, double transferable) {
        return requested - Math.min(requested, Math.max(0, transferable));
    }

    @Override
    public @NotNull List<Object> getContents() {
        return List.of(capability.getEmber());
    }

    @Override
    public double getTotalContentAmount() {
        return capability.getEmber();
    }

    @Override
    public RecipeCapability<Double> getCapability() {
        return EmberRecipeCapability.CAP;
    }

    @Override
    public int getSize() {
        return 1;
    }

    public double getMaxCapacity() {
        return maxCapacity;
    }

    public double getMaxConsumption() {
        return maxConsumption;
    }
}
