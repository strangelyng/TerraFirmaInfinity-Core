/*
 * This class is adapted from CosmicCore, which is licensed under LGPL-3.0,
 * and EmbersRekindled-Reignited, which is licensed under The MIT License
 * A copy of these licenses can be found here:
 * https://www.gnu.org/licenses/lgpl-3.0.en.html
 * https://opensource.org/license/mit
 */
package net.terrafirmainfinity.core.embers;

import net.terrafirmainfinity.core.common.data.InfinityBlockEntities;
import net.terrafirmainfinity.core.embers.blockentity.InfinityEmberEmitterBlockEntity;
import net.terrafirmainfinity.core.utils.lang.InfinityCommonComponents;

import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.api.item.tool.ToolHelper;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;

import com.rekindled.embers.block.EmberEmitterBlock;

import java.util.List;

public class InfinityEmberEmitterBlock extends EmberEmitterBlock {

    private int tier;

    public InfinityEmberEmitterBlock(Properties properties, int tier) {
        super(properties);
        this.tier = tier;
    }

    @Override
    public <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState, BlockEntityType<T> pBlockEntityType) {
        return pLevel.isClientSide ? null : createTickerHelper(pBlockEntityType,
                InfinityBlockEntities.INFINITY_EMBER_EMITTER_BE.get(tier).get(), InfinityEmberEmitterBlockEntity::serverTick);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
        return new InfinityEmberEmitterBlockEntity(InfinityBlockEntities.INFINITY_EMBER_EMITTER_BE.get(tier).get(), pPos, pState, tier);
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                                              InteractionHand hand, BlockHitResult hit) {
        var toolType = ToolHelper.getToolTypes(stack);
        if (toolType.contains(GTToolType.SCREWDRIVER)) {
            if (level.getBlockEntity(pos) instanceof InfinityEmberEmitterBlockEntity emitterBe &&
                    player instanceof ServerPlayer serverPlayer) {
                emitterBe.setInvertedControls(!emitterBe.isInvertedControls());
                ToolHelper.playToolSound(GTToolType.SCREWDRIVER, serverPlayer);
                if (!serverPlayer.isCreative()) {
                    ToolHelper.damageItem(stack, serverPlayer, 1);
                }
                return ItemInteractionResult.SUCCESS;
            }
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hit);
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        long capacity = (long) (250 * Math.pow(4, tier + 2));
        long transfer = (long) (250 * Math.pow(4, tier));
        tooltip.add(InfinityCommonComponents.emberStorageCapacity(capacity));
        tooltip.add(InfinityCommonComponents.emberTransfer(transfer));
    }
}
