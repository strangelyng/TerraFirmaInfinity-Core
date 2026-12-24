package net.terrafirmainfinity.core.mixin.embers;

import com.rekindled.embers.blockentity.ItemExtractorBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(ItemExtractorBlockEntity.class)
public class ItemExtractorBlockEntityMixin {

    // Reducing Work Tick Rate for Item Transfer to 20 ticks, up from 8
    @ModifyConstant(method = "nextScheduleDelay", constant = @Constant(intValue = 8))
    private int tfinfinity$modifyWorkTickInterval(int value) {
        return 20;
    }
}
