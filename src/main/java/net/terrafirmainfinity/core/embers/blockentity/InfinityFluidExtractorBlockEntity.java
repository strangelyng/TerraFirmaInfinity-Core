package net.terrafirmainfinity.core.embers.blockentity;

import com.gregtechceu.gtceu.common.block.FluidPipeBlock;
import com.gregtechceu.gtceu.utils.GTTransferUtils;
import com.rekindled.embers.ConfigManager;
import com.rekindled.embers.blockentity.FluidPipeBlockEntityBase;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;

import java.util.Optional;

public class InfinityFluidExtractorBlockEntity extends FluidPipeBlockEntityBase {

    boolean active;

    public InfinityFluidExtractorBlockEntity(BlockEntityType<?> type, BlockPos pPos, BlockState pState) {
        super(type, pPos, pState);
    }

    public InfinityFluidExtractorBlockEntity create(BlockEntityType<?> type, BlockPos pPos, BlockState pState) {
        return new InfinityFluidExtractorBlockEntity(type, pPos, pState);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, InfinityFluidExtractorBlockEntity blockEntity) {
        scheduledServerTick(level, pos, state, blockEntity);
    }

    // TODO: Adjust rates/transfer, ensure filtering works, allow in/out depending
    // TODO (maybe) allow toggling of import and export for each connection
    public static void scheduledServerTick(Level level, BlockPos pos, BlockState state, InfinityFluidExtractorBlockEntity blockEntity) {
        if (!blockEntity.loaded) blockEntity.initConnections();
        blockEntity.active = ConfigManager.isRedstoneControlActive(level, pos);

        // TRY TO PUSH FIRST TO ANYTHING THAT WHERE FILL RETURNS > 0

        if (!blockEntity.tank.isEmpty()) {
            for (Direction facing : Direction.values()) {
                if (level.getBlockState(pos.relative(facing)).getBlock() instanceof FluidPipeBlock) {
                    Optional<IFluidHandler> fluidHandler = GTTransferUtils.getAdjacentFluidHandler(level, pos, facing);

                    if (fluidHandler.isPresent()) {
                        FluidStack transferred = FluidUtil.tryFluidTransfer(fluidHandler.get(), blockEntity.tank, 32, true);
                    }
                }
            }
        }

        // TRY TO EXTRACT FROM ANYTHING WHERE DRAIN RETURNS > 0

        if (blockEntity.active && blockEntity.tank.getFluidAmount() != blockEntity.tank.getCapacity()) {
            for (Direction facing : Direction.values()) {
                if (level.getBlockState(pos.relative(facing)).getBlock() instanceof FluidPipeBlock) {
                    continue;
                }

                Optional<IFluidHandler> fluidHandler = GTTransferUtils.getAdjacentFluidHandler(level, pos, facing);

                if (fluidHandler.isPresent()) {
                    FluidStack transferred = FluidUtil.tryFluidTransfer(blockEntity.tank, fluidHandler.get(), 32, true);

                    if (!transferred.isEmpty()) break;
                }
            }
        }
    }

    @Override
    public int getCapacity() {
        return 240;
    }

}