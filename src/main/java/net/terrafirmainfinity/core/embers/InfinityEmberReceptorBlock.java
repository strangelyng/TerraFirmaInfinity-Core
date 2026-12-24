/*
 * This class is adapted from CosmicCore, which is licensed under LGPL-3.0,
 * and EmbersRekindled-Reignited, which is licensed under The MIT License
 * A copy of these licenses can be found here:
 * https://www.gnu.org/licenses/lgpl-3.0.en.html
 * https://opensource.org/license/mit
 */
package net.terrafirmainfinity.core.embers;

import net.terrafirmainfinity.core.common.data.InfinityBlockEntities;
import net.terrafirmainfinity.core.embers.blockentity.InfinityEmberReceptorBlockEntity;
import net.terrafirmainfinity.core.utils.lang.InfinityCommonComponents;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;

import com.rekindled.embers.block.EmberReceiverBlock;

import java.util.List;

public class InfinityEmberReceptorBlock extends EmberReceiverBlock {

    private int tier;

    public InfinityEmberReceptorBlock(Properties properties, int tier) {
        super(properties);
        this.tier = tier;
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState, BlockEntityType<T> pBlockEntityType) {
        return pLevel.isClientSide ? null : createTickerHelper(pBlockEntityType,
                InfinityBlockEntities.INFINITY_EMBER_RECEPTOR_BE.get(tier).get(), InfinityEmberReceptorBlockEntity::serverTick);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
        return new InfinityEmberReceptorBlockEntity(InfinityBlockEntities.INFINITY_EMBER_RECEPTOR_BE.get(tier).get(), pPos, pState, tier);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        long capacity = (long) (250 * Math.pow(4, tier + 2));
        long transfer = (long) (250 * Math.pow(4, tier));
        tooltip.add(InfinityCommonComponents.emberStorageCapacity(capacity));
        tooltip.add(InfinityCommonComponents.emberTransfer(transfer));
    }
}
