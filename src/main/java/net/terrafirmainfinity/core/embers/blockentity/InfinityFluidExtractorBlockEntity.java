package net.terrafirmainfinity.core.embers.blockentity;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.transfer.fluid.IFluidHandlerModifiable;
import com.gregtechceu.gtceu.api.transfer.fluid.ModifiableFluidHandlerWrapper;
import com.gregtechceu.gtceu.common.block.FluidPipeBlock;
import com.gregtechceu.gtceu.utils.GTTransferUtils;
import com.gregtechceu.gtceu.utils.GTUtil;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.neoforge.fluids.FluidStack;

import com.rekindled.embers.ConfigManager;
import com.rekindled.embers.blockentity.FluidPipeBlockEntityBase;

import java.util.function.Predicate;

public class InfinityFluidExtractorBlockEntity extends FluidPipeBlockEntityBase {

    boolean active;

    Direction lastTransfer;
    Direction lastExtraction;

    public InfinityFluidExtractorBlockEntity(BlockEntityType<?> type, BlockPos pPos, BlockState pState) {
        super(type, pPos, pState);
    }

    public InfinityFluidExtractorBlockEntity create(BlockEntityType<?> type, BlockPos pPos, BlockState pState) {
        return new InfinityFluidExtractorBlockEntity(type, pPos, pState);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, InfinityFluidExtractorBlockEntity blockEntity) {
        scheduledServerTick(level, pos, state, blockEntity);
    }

    /*
     * TODO: Adjust transfer rates, improve round robin transfer
     * Improve shuffle prevention (pushing back and forth into a single container, or just let it happen if more configuration isn't done?)
     * Maybe make it possible to toggle whether each connection is a push or pull direction?
     */
    public static void scheduledServerTick(Level level, BlockPos pos, BlockState state, InfinityFluidExtractorBlockEntity blockEntity) {
        if (!blockEntity.loaded) blockEntity.initConnections();
        boolean isActive = ConfigManager.isRedstoneControlActive(level, pos);

        if (isActive != blockEntity.active) {
            blockEntity.lastExtraction = null;
            blockEntity.lastTransfer = null;
        }

        // Push Fluids
        if (!blockEntity.tank.isEmpty()) {
            for (byte i = 0, j = (byte) GTValues.RNG.nextInt(6); i < 6; i++) {
                byte side = (byte) ((i + j) % 6);
                Direction facing = GTUtil.DIRECTIONS[side];

                if (facing == blockEntity.lastExtraction || blockEntity.getConnection(facing) == PipeConnection.DISABLED) continue;

                var adjacent = GTTransferUtils.getAdjacentFluidHandler(level, pos, facing).orElse(null);
                var adjacentModifiable = adjacent instanceof IFluidHandlerModifiable modifiable ? modifiable :
                        new ModifiableFluidHandlerWrapper(adjacent);
                var ownFluidHandler = blockEntity.tank;
                var adjacentFluidFilter = blockEntity.getAdjacentFluidFilter(level, pos, facing, IO.IN);

                if (adjacent != null && ownFluidHandler != null) {
                    int transferred = GTTransferUtils.transferFluidsFiltered(ownFluidHandler, adjacentModifiable, adjacentFluidFilter, 32);

                    if (transferred > 0) {
                        blockEntity.lastTransfer = facing;
                    }
                }
            }
        }

        // Pull Fluids
        if (isActive && blockEntity.tank.getFluidAmount() != blockEntity.tank.getCapacity()) {
            for (byte i = 0, j = (byte) GTValues.RNG.nextInt(6); i < 6; i++) {
                byte side = (byte) ((i + j) % 6);
                Direction facing = GTUtil.DIRECTIONS[side];
                if (facing == blockEntity.lastTransfer || blockEntity.getConnection(facing) == PipeConnection.DISABLED) continue;

                var adjacent = GTTransferUtils.getAdjacentFluidHandler(level, pos, facing).orElse(null);
                var adjacentModifiable = adjacent instanceof IFluidHandlerModifiable modifiable ? modifiable :
                        new ModifiableFluidHandlerWrapper(adjacent);
                var ownFluidHandler = blockEntity.tank;
                var adjacentFluidFilter = blockEntity.getAdjacentFluidFilter(level, pos, facing, IO.OUT);

                if (adjacent != null && ownFluidHandler != null && blockEntity.canExtractFromDirection(level, pos, facing)) {
                    int extracted = GTTransferUtils.transferFluidsFiltered(adjacentModifiable, ownFluidHandler, adjacentFluidFilter, 32);

                    if (extracted > 0) {
                        blockEntity.lastExtraction = facing;
                    }
                }
            }
        }

        blockEntity.active = isActive;
    }

    private boolean canExtractFromDirection(Level level, BlockPos pos, Direction facing) {
        BlockPos neighborPos = pos.relative(facing);

        if (level.getBlockState(neighborPos).getBlock() instanceof FluidPipeBlock gtFluidPipe) {
            var pipeTile = gtFluidPipe.getPipeTile(level, neighborPos);
            if (pipeTile != null) {
                return !pipeTile.isBlocked(facing);
            }
        }
        return true; // default: return true
    }

    private Predicate<FluidStack> getAdjacentFluidFilter(Level level, BlockPos pos, Direction facing, IO io) {
        BlockEntity neighborBE = level.getBlockEntity(pos.relative(facing));

        if (neighborBE instanceof MetaMachine machine) {
            return machine.getFluidCapFilter(facing.getOpposite(), io);
        }

        return fluid -> true;
    }

    @Override
    public int getCapacity() {
        return 1000;
    }
}
