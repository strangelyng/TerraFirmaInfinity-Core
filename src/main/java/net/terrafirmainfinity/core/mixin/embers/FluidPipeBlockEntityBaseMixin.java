package net.terrafirmainfinity.core.mixin.embers;

import com.rekindled.embers.blockentity.FluidPipeBlockEntityBase;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(FluidPipeBlockEntityBase.class)
public abstract class FluidPipeBlockEntityBaseMixin {

    // Reduce fluid pipe transfer from 120 to 32
    @ModifyArg(method = "serverTick",
               at = @At(value = "INVOKE",
                        target = "Lnet/neoforged/neoforge/fluids/capability/templates/FluidTank;drain(ILnet/neoforged/neoforge/fluids/capability/IFluidHandler$FluidAction;)Lnet/neoforged/neoforge/fluids/FluidStack;"))
    private static int tfinfinity$modifyMaxPush(int value) {
        return 32;
    }
}
