package net.terrafirmainfinity.core.embers;

import net.terrafirmainfinity.core.common.data.InfinityBlockEntities;
import net.terrafirmainfinity.core.embers.blockentity.InfinityFluidExtractorBlockEntity;

import com.gregtechceu.gtceu.common.block.FluidPipeBlock;
import com.gregtechceu.gtceu.utils.GTUtil;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.TagKey;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;

import com.rekindled.embers.api.block.IPipeConnection;
import com.rekindled.embers.block.ExtractorBlockBase;
import com.rekindled.embers.blockentity.PipeBlockEntityBase;
import com.rekindled.embers.compat.legacy.capabilities.ForgeCapabilities;
import com.rekindled.embers.datagen.EmbersBlockTags;
import com.rekindled.embers.util.CapabilityCompat;
import org.jetbrains.annotations.Nullable;

public class InfinityFluidExtractorBlock extends ExtractorBlockBase {

    public InfinityFluidExtractorBlock(Properties properties) {
        super(properties);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState,
                                                                            BlockEntityType<T> pBlockEntityType) {
        return pLevel.isClientSide ? null : createTickerHelper(pBlockEntityType,
                InfinityBlockEntities.INFINITY_FLUID_EXTRACTOR_BE.get(), InfinityFluidExtractorBlockEntity::serverTick);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
        return new InfinityFluidExtractorBlockEntity(InfinityBlockEntities.INFINITY_FLUID_EXTRACTOR_BE.get(), pPos, pState);
    }

    @Override
    public TagKey<Block> getConnectionTag() {
        return EmbersBlockTags.FLUID_PIPE_CONNECTION;
    }

    @Override
    public TagKey<Block> getToggleConnectionTag() {
        return EmbersBlockTags.FLUID_PIPE_CONNECTION_TOGGLEABLE;
    }

    @Override
    public boolean connectToTile(BlockEntity blockEntity, Direction direction) {
        return blockEntity != null &&
                CapabilityCompat.getCapability(blockEntity, ForgeCapabilities.FLUID_HANDLER, direction.getOpposite()).isPresent();
    }

    @Override
    public boolean connectToTile(LevelAccessor level, BlockPos pos, BlockState state, BlockEntity blockEntity, Direction direction) {
        if (level instanceof Level actualLevel && CapabilityCompat.getFluidHandler(actualLevel, pos, direction.getOpposite()).isPresent()) {
            return true;
        }
        return connectToTile(blockEntity, direction);
    }

    @Override
    protected void neighborChanged(BlockState state, Level level, BlockPos pos, Block neighborBlock, BlockPos neighborPos,
                                   boolean isMoving) {
        Direction facing = GTUtil.getFacingToNeighbor(pos, neighborPos);
        if (facing != null) {
            updateShapeOnNeighborChange(state, facing, level.getBlockState(neighborPos), level, pos, neighborPos);
        }

        super.neighborChanged(state, level, pos, neighborBlock, neighborPos, isMoving);
    }

    @Override
    public BlockState updateShape(BlockState pState, Direction pFacing, BlockState pFacingState, LevelAccessor pLevel, BlockPos pCurrentPos,
                                  BlockPos pFacingPos) {
        return pState;
    }

    // Relocated updateShape impl to this method called in neighborChanged() so that the shape updates when wrenching GT Fluid Pipes
    public BlockState updateShapeOnNeighborChange(BlockState pState, Direction pFacing, BlockState pFacingState, LevelAccessor pLevel,
                                                  BlockPos pCurrentPos, BlockPos pFacingPos) {
        if (pState.getValue(BlockStateProperties.WATERLOGGED)) {
            pLevel.scheduleTick(pCurrentPos, Fluids.WATER, Fluids.WATER.getTickDelay(pLevel));
        }

        BlockEntity BE = pLevel.getBlockEntity(pCurrentPos);
        if (BE instanceof PipeBlockEntityBase pipe) {
            BlockEntity facingBE = pLevel.getBlockEntity(pFacingPos);
            if (!(facingBE instanceof PipeBlockEntityBase) ||
                    ((PipeBlockEntityBase) facingBE).getConnection(pFacing.getOpposite()) != PipeBlockEntityBase.PipeConnection.DISABLED) {
                boolean enabled = pipe.getConnection(pFacing) != PipeBlockEntityBase.PipeConnection.DISABLED;

                // BEGIN NEW
                if (pFacingState.getBlock() instanceof FluidPipeBlock gtFluidPipe) {
                    if (gtFluidPipe.getPipeTile(pLevel, pFacingPos).isConnected(pFacing.getOpposite())) {
                        pipe.setConnection(pFacing, PipeBlockEntityBase.PipeConnection.PIPE);
                    } else {
                        pipe.setConnection(pFacing, PipeBlockEntityBase.PipeConnection.DISABLED);
                    }
                }
                // END NEW

                if (pFacingState.is(getConnectionTag()) && enabled) {
                    if (facingBE instanceof PipeBlockEntityBase && ((PipeBlockEntityBase) facingBE).getConnection(pFacing.getOpposite()) ==
                            PipeBlockEntityBase.PipeConnection.DISABLED) {
                        pipe.setConnection(pFacing, PipeBlockEntityBase.PipeConnection.DISABLED);
                    } else {
                        pipe.setConnection(pFacing, PipeBlockEntityBase.PipeConnection.PIPE);
                    }
                } else {
                    BlockEntity blockEntity = pLevel.getBlockEntity(pFacingPos);
                    if (connected(pFacing, pFacingState)) {
                        pipe.setConnection(pFacing, PipeBlockEntityBase.PipeConnection.LEVER);
                    } else if ((connectToTile(pLevel, pFacingPos, pFacingState, blockEntity, pFacing) && enabled)) {
                        if (pFacingState.getBlock() instanceof IPipeConnection) {
                            pipe.setConnection(pFacing,
                                    ((IPipeConnection) pFacingState.getBlock()).getPipeConnection(pFacingState, pFacing.getOpposite()));
                        } else {
                            pipe.setConnection(pFacing, PipeBlockEntityBase.PipeConnection.END);
                        }
                    } else if (enabled) {
                        pipe.setConnection(pFacing, PipeBlockEntityBase.PipeConnection.NONE);
                    }
                }
            }
        }
        return pState;
    }

    @Override
    public boolean unclog(BlockEntity blockEntity, Level level, BlockPos blockPos) {
        return false;
    }
}
