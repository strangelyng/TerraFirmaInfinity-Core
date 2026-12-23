/*
 * This class is adapted from CosmicCore, which is licensed under LGPL-3.0,
 * and EmbersRekindled-Reignited, which is licensed under The MIT License
 * A copy of these licenses can be found here:
 * https://www.gnu.org/licenses/lgpl-3.0.en.html
 * https://opensource.org/license/mit
 */
package net.terrafirmainfinity.core.integration.jade;

import net.terrafirmainfinity.core.common.machine.part.EmberHatchPartMachine;
import net.terrafirmainfinity.core.embers.IInfinityEmberStats;
import net.terrafirmainfinity.core.embers.blockentity.InfinityEmberEmitterBlockEntity;

import com.gregtechceu.gtceu.api.machine.MetaMachine;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.Tag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;

import com.rekindled.embers.Embers;
import com.rekindled.embers.api.capabilities.EmbersCapabilities;
import com.rekindled.embers.api.power.IEmberCapability;
import snownee.jade.api.BlockAccessor;
import snownee.jade.api.IBlockComponentProvider;
import snownee.jade.api.IServerDataProvider;
import snownee.jade.api.ITooltip;
import snownee.jade.api.config.IPluginConfig;
import snownee.jade.api.ui.BoxStyle;
import snownee.jade.api.ui.IElementHelper;
import snownee.jade.api.ui.ProgressStyle;

public enum InfinityEmberProvider implements IBlockComponentProvider, IServerDataProvider<BlockAccessor> {

    INSTANCE;

    private static final String DATA = "InfinityEmberMachineData";
    private static final String EMBER = "Ember";
    private static final String EMBER_AMOUNT = "Amount";
    private static final String EMBER_CAPACITY = "Capacity";
    private static final String EMBER_VOLATILE = "Volatile";
    private static final String EMBER_TRANSFER = "Transfer";
    private static final String REDSTONE_CONTROL = "Control";

    private static final int EMBER_BAR_START = 0xFFFF7A00;
    private static final int EMBER_BAR_END = 0xFFD94A00;
    private static final int EMBER_BAR_BACKGROUND = 0xFF32170A;
    private static final int EMBER_BAR_BORDER = 0xFF6B3218;

    @Override
    public ResourceLocation getUid() {
        return InfinityJadePlugin.EMBER_DETAILS;
    }

    @Override
    public boolean shouldRequestData(BlockAccessor accessor) {
        return isInfinityEmberBlock(accessor);
    }

    @Override
    public void appendServerData(CompoundTag data, BlockAccessor accessor) {
        if (!isInfinityEmberBlock(accessor)) return;
        IEmberCapability cap = getEmber(accessor);
        if (cap == null || cap.getEmberCapacity() <= 0 && cap.getEmber() <= 0) return;
        CompoundTag embersData = new CompoundTag();
        embersData.putDouble(EMBER_AMOUNT, cap.getEmber());
        embersData.putDouble(EMBER_CAPACITY, cap.getEmberCapacity());
        embersData.putBoolean(EMBER_VOLATILE, cap.acceptsVolatile());
        if (accessor.getBlockEntity() instanceof IInfinityEmberStats stats) {
            embersData.putDouble(EMBER_TRANSFER, stats.transfer());
        }

        if (accessor.getBlockEntity() instanceof InfinityEmberEmitterBlockEntity emitterBe) {
            embersData.putBoolean(REDSTONE_CONTROL, emitterBe.isInvertedControls());
        }

        CompoundTag root = new CompoundTag();
        root.put(EMBER, embersData);
        data.put(DATA, root);
    }

    @Override
    public void appendTooltip(ITooltip tooltip, BlockAccessor accessor, IPluginConfig config) {
        CompoundTag server = accessor.getServerData();
        if (!server.contains(DATA, Tag.TAG_COMPOUND)) return;
        CompoundTag root = server.getCompound(DATA);
        if (!root.contains(EMBER, Tag.TAG_COMPOUND)) return;
        CompoundTag ember = root.getCompound(EMBER);
        double amount = ember.getDouble(EMBER_AMOUNT);
        double capacity = ember.getDouble(EMBER_CAPACITY);
        float progress = capacity > 0 ? (float) Math.max(0, Math.min(1, amount / capacity)) : 0;
        Component label = Component.translatable(Embers.MODID + ".jade.ember", format(amount), format(capacity))
                .withStyle(ChatFormatting.WHITE);

        IElementHelper elements = IElementHelper.get();
        ProgressStyle progressStyle = elements.progressStyle()
                .color(EMBER_BAR_START, EMBER_BAR_END)
                .textColor(0xFFFFFFFF);
        BoxStyle.GradientBorder boxStyle = BoxStyle.GradientBorder.DEFAULT_NESTED_BOX.clone();
        boxStyle.bgColor = EMBER_BAR_BACKGROUND;
        boxStyle.borderColor = new int[] { EMBER_BAR_BORDER, EMBER_BAR_BORDER, EMBER_BAR_BORDER, EMBER_BAR_BORDER };
        boxStyle.roundCorner = Boolean.FALSE;
        tooltip.add(elements.progress(progress, label, progressStyle, boxStyle, true));
        if (ember.getBoolean(EMBER_VOLATILE)) {
            tooltip.add(Component.translatable(Embers.MODID + ".jade.ember.volatile").withStyle(ChatFormatting.WHITE));
        }
        if (ember.contains(EMBER_TRANSFER, Tag.TAG_DOUBLE)) {
            double transfer = ember.getDouble(EMBER_TRANSFER);
            tooltip.add(Component.translatable("tfinfinity.jade.ember.transfer", format(transfer)).withStyle(ChatFormatting.GRAY));
        }
        if (ember.contains(REDSTONE_CONTROL)) {
            tooltip.add(Component
                    .translatable("tfinfinity.jade.redstone_control",
                            Component.translatable("tfinfinity.jade.redstone_control." + ember.getBoolean(REDSTONE_CONTROL)))
                    .withStyle(ChatFormatting.GRAY));
        }
    }

    private static boolean isInfinityEmberBlock(BlockAccessor accessor) {
        if (accessor.getBlockEntity() instanceof IInfinityEmberStats) {
            return true;
        }
        return MetaMachine.getMachine(accessor.getLevel(), accessor.getPosition()) instanceof EmberHatchPartMachine;
    }

    private static IEmberCapability getEmber(BlockAccessor accessor) {
        Level level = accessor.getLevel();
        BlockPos pos = accessor.getPosition();
        BlockState state = accessor.getBlockState();
        return level.getCapability(EmbersCapabilities.EMBER_BLOCK_CAPABILITY, pos, state,
                accessor.getBlockEntity(), accessor.getSide());
    }

    private static String format(double value) {
        if (!Double.isFinite(value)) {
            return "0";
        }
        if (value == Math.rint(value)) {
            return Long.toString(Math.round(value));
        }
        String formatted = String.format(java.util.Locale.ROOT, "%.2f", value);
        while (formatted.endsWith("0")) {
            formatted = formatted.substring(0, formatted.length() - 1);
        }
        if (formatted.endsWith(".")) {
            formatted = formatted.substring(0, formatted.length() - 1);
        }
        return formatted;
    }
}
