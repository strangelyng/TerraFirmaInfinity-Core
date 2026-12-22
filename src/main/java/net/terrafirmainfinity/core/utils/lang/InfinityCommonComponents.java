package net.terrafirmainfinity.core.utils.lang;

import com.gregtechceu.gtceu.utils.lang.FormattingUtil;

import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;

public class InfinityCommonComponents {

    public static MutableComponent emberStorageCapacity(double capacityEmbers) {
        MutableComponent comp = Component.translatable("common.tfinfinity.ember_capacity").withStyle(ChatFormatting.GOLD);

        return Component.empty().append(comp).append(embers(capacityEmbers).withStyle(ChatFormatting.WHITE));
    }

    public static MutableComponent maxEmberConsumption(double capacityEmbers) {
        MutableComponent comp = Component.translatable("common.tfinfinity.max_ember_consumption").withStyle(ChatFormatting.YELLOW);

        return Component.empty().append(comp).append(embers(capacityEmbers).withStyle(ChatFormatting.WHITE));
    }

    public static MutableComponent emberTransfer(double amount) {
        MutableComponent comp = Component.translatable("common.tfinfinity.ember_transfer").withStyle(ChatFormatting.GOLD);

        return Component.empty().append(comp).append(embers(amount).withStyle(ChatFormatting.WHITE));
    }

    public static MutableComponent embers(double amount) {
        return FormattingUtil.prepend("common.tfinfinity.ember", FormattingUtil.formatNumbers(amount));
    }

    public static MutableComponent embersPerTick(double amount) {
        return FormattingUtil.prepend("common.tfinfinity.ember_per_tick", FormattingUtil.formatNumbers(amount));
    }
}
