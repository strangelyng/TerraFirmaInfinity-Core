package net.terrafirmainfinity.core.mixin.embers;

import net.neoforged.neoforge.fluids.capability.IFluidHandler.FluidAction;

import com.rekindled.embers.blockentity.FluidExtractorBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.*;
import org.spongepowered.asm.mixin.injection.invoke.arg.Args;

@Mixin(FluidExtractorBlockEntity.class)
public class FluidExtractorBlockEntityMixin {

    @Unique
    private static final int tfinfinity$workInterval = 20;

    @Unique
    private static final int tfinfinity$maxPush = 32;

    @Unique
    private static final int tfinfinity$maxDrain = 6 * tfinfinity$workInterval;

    // Reducing Work Tick Rate for Fluid Transfer to 20 ticks, up from 8
    @ModifyConstant(method = "nextScheduleDelay", constant = @Constant(intValue = 8))
    private int tfinfinity$modifyWorkTickInterval(int value) {
        return tfinfinity$workInterval;
    }

    @ModifyArgs(method = "extractAndRoute",
                at = @At(value = "INVOKE",
                         target = "Lnet/neoforged/neoforge/fluids/capability/IFluidHandler;drain(ILnet/neoforged/neoforge/fluids/capability/IFluidHandler$FluidAction;)Lnet/neoforged/neoforge/fluids/FluidStack;"))
    private void tfinfinity$modifyMaxDrain(Args args) {
        if (args.get(1) == FluidAction.SIMULATE) {
            args.set(0, tfinfinity$maxDrain);
        }
    }

    // Reducing fluid pipe transfer from 120 to 32
    @ModifyArg(method = "routeBufferedFluid",
               at = @At(value = "INVOKE",
                        target = "Lnet/neoforged/neoforge/fluids/capability/templates/FluidTank;drain(ILnet/neoforged/neoforge/fluids/capability/IFluidHandler$FluidAction;)Lnet/neoforged/neoforge/fluids/FluidStack;"),
               index = 0)
    private int tfinfinity$modifyMaxPush(int value) {
        return tfinfinity$maxPush;
    }
}
