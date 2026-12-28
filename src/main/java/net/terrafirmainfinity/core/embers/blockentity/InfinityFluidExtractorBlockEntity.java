/*
 * This class is adapted from EmbersRekindled-Reignited,
 * which is licensed under The MIT License
 * A copy of is licenses can be found here:
 * https://opensource.org/license/mit
 */
package net.terrafirmainfinity.core.embers.blockentity;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.capability.IPropertyFluidFilter;
import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.cover.CoverBehavior;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.FluidPipeProperties;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.registry.registrate.entry.MaterialRegistryEntry;
import com.gregtechceu.gtceu.api.transfer.fluid.IFluidHandlerModifiable;
import com.gregtechceu.gtceu.api.transfer.fluid.ModifiableFluidHandlerWrapper;
import com.gregtechceu.gtceu.common.block.FluidPipeBlock;
import com.gregtechceu.gtceu.common.blockentity.FluidPipeBlockEntity;
import com.gregtechceu.gtceu.common.cover.FluidFilterCover;
import com.gregtechceu.gtceu.common.cover.PumpCover;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.utils.GTTransferUtils;
import com.gregtechceu.gtceu.utils.GTUtil;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.FluidUtil;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;

import com.rekindled.embers.Embers;
import com.rekindled.embers.api.tile.IExtraCapabilityInformation;
import com.rekindled.embers.blockentity.FluidPipeBlockEntityBase;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class InfinityFluidExtractorBlockEntity extends FluidPipeBlockEntityBase implements IExtraCapabilityInformation {

    private int tier;

    protected int transferRate;
    protected int capacity;

    protected FluidPipeProperties gtPipeProperty;

    private final IFluidHandler inputHandler = new SidedFluidWrapper(tank, true, false);
    private final IFluidHandler outputHandler = new SidedFluidWrapper(tank, false, true);
    private final IFluidHandler universalHandler = new SidedFluidWrapper(tank, true, true);

    public InfinityFluidExtractorBlockEntity(BlockEntityType<?> type, BlockPos pPos, BlockState pState, int tier) {
        super(type, pPos, pState);
        this.tier = tier;
        this.transferRate = tier <= 0 ? 32 : PumpCover.PUMP_SCALING.applyAsInt(tier);
        this.capacity = transferRate * 20;
        this.tank.setCapacity(capacity);
        this.gtPipeProperty = getPipeProperty(tier);
    }

    @Override
    protected void initFluidTank() {
        this.tank = new FluidTank(this.getCapacity()) {

            @Override
            protected void onContentsChanged() {
                InfinityFluidExtractorBlockEntity.super.setChanged();
            }
        };
    }

    public InfinityFluidExtractorBlockEntity create(BlockEntityType<?> type, BlockPos pPos, BlockState pState, int tier) {
        return new InfinityFluidExtractorBlockEntity(type, pPos, pState, tier);
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, InfinityFluidExtractorBlockEntity blockEntity) {
        scheduledServerTick(level, pos, state, blockEntity);
    }

    public static void scheduledServerTick(Level level, BlockPos pos, BlockState state, InfinityFluidExtractorBlockEntity blockEntity) {
        if (!blockEntity.loaded) blockEntity.initConnections();

        // Push Fluids
        if (!blockEntity.tank.isEmpty()) {
            blockEntity.distributeFluids();
        }

        // Pull Fluids
        if (blockEntity.canExtractFluid()) {
            blockEntity.tryExtractFluid();
        }
    }

    private boolean canExtractFluid() {
        return isPowered() && tank.getFluidAmount() < tank.getCapacity();
    }

    private void tryExtractFluid() {
        Direction facing = getFacing();

        if (getConnection(facing) != PipeConnection.DISABLED) {
            var adjacent = GTTransferUtils.getAdjacentFluidHandler(level, worldPosition, facing).orElse(null);
            var adjacentModifiable = adjacent instanceof IFluidHandlerModifiable modifiable ? modifiable :
                    new ModifiableFluidHandlerWrapper(adjacent);
            var ownFluidHandler = tank;
            var adjacentFluidFilter = getAdjacentFluidFilter(level, worldPosition, facing, IO.OUT);

            if (adjacent != null && ownFluidHandler != null && canExtractFromDirection(level, worldPosition, facing)) {

                int toTransfer = transferRate;

                for (int i = 0; i < adjacentModifiable.getTanks(); i++) {
                    FluidStack fluid = adjacentModifiable.getFluidInTank(i);
                    if (fluid.isEmpty() || !adjacentFluidFilter.test(fluid) || !testPipeProperties(fluid)) continue;
                    fluid = fluid.copyWithAmount(transferRate);
                    var transferred = FluidUtil.tryFluidTransfer(ownFluidHandler, adjacentModifiable, fluid, true);
                    toTransfer -= transferred.getAmount();
                    if (toTransfer <= 0) break;
                }
            }
        }
    }

    protected boolean testPipeProperties(FluidStack fluid) {
        if (gtPipeProperty instanceof IPropertyFluidFilter pipeFilter) {
            return pipeFilter.test(fluid);
        } else return true;
    }

    // Based on GT's FluidPipeBlockEntity logic
    private void distributeFluids() {
        List<FluidTransaction> fluidTransactions = new ArrayList<>();
        int amount = tank.getFluidAmount();

        FluidStack original = tank.getFluid().copy();
        double availableCapacity = 0;

        for (byte i = 0, j = (byte) GTValues.RNG.nextInt(6); i < 6; i++) {
            byte side = (byte) ((i + j) % 6);
            Direction targetDir = GTUtil.DIRECTIONS[side];

            if (getConnection(targetDir) == PipeConnection.DISABLED || targetDir == getFacing()) {
                continue;
            }

            var adjacent = GTTransferUtils.getAdjacentFluidHandler(level, worldPosition, targetDir).orElse(null);
            var adjacentModifiable = adjacent instanceof IFluidHandlerModifiable modifiable ? modifiable :
                    new ModifiableFluidHandlerWrapper(adjacent);
            var ownFluidHandler = tank;
            var adjacentFluidFilter = getAdjacentFluidFilter(level, worldPosition, targetDir, IO.IN);

            if (adjacent == null || ownFluidHandler == null) continue;

            if (!adjacentFluidFilter.test(original)) continue;

            FluidStack drainable = ownFluidHandler.drain(original, IFluidHandler.FluidAction.SIMULATE);
            if (drainable.isEmpty() || drainable.getAmount() <= 0) {
                continue;
            }

            int filled = Math.min(adjacentModifiable.fill(original, IFluidHandler.FluidAction.SIMULATE),
                    drainable.getAmount());

            if (filled > 0) {
                fluidTransactions.add(new FluidTransaction(adjacentModifiable, ownFluidHandler, filled));
                availableCapacity += filled;
            }
            original.setAmount(amount);
        }

        if (availableCapacity <= 0) {
            return;
        }

        final double maxAmount = Math.min(transferRate * 20, original.getAmount());

        for (FluidTransaction transaction : fluidTransactions) {
            if (availableCapacity > maxAmount) {
                transaction.amount = Mth.floor(transaction.amount * maxAmount / availableCapacity);
            }
            if (transaction.amount == 0) {
                if (tank.getFluidAmount() == 0) break;
                transaction.amount = 1;
            } else if (transaction.amount < 0) {
                continue;
            }

            FluidStack toInsert = original.copy();
            if (toInsert.isEmpty() || toInsert.getFluid() == Fluids.EMPTY) continue;
            toInsert.setAmount(transaction.amount);

            int inserted = transaction.target.fill(toInsert, IFluidHandler.FluidAction.EXECUTE);
            if (inserted > 0) {
                transaction.extractorTank.drain(inserted, IFluidHandler.FluidAction.EXECUTE);
            }
        }
    }

    // Handling GT Fluid Pipes
    private boolean canExtractFromDirection(Level level, BlockPos pos, Direction facing) {
        BlockPos neighborPos = pos.relative(facing);
        Block neighborBlock = level.getBlockState(neighborPos).getBlock();

        if (neighborBlock instanceof FluidPipeBlock gtFluidPipe) {
            var pipeTile = gtFluidPipe.getPipeTile(level, neighborPos);
            if (pipeTile != null) {
                return !pipeTile.isBlocked(facing);
            }
        }
        return true; // default: return true
    }

    private Predicate<FluidStack> getAdjacentFluidFilter(Level level, BlockPos pos, Direction facing, IO io) {
        if (facing != null) {
            BlockEntity neighborBE = level.getBlockEntity(pos.relative(facing));

            if (neighborBE instanceof MetaMachine machine) {
                return machine.getFluidCapFilter(facing.getOpposite(), io);
            }

            if (neighborBE instanceof FluidPipeBlockEntity pipe) {
                CoverBehavior cover = pipe.getCoverContainer().getCoverAtSide(facing.getOpposite());

                if (cover instanceof FluidFilterCover filterCover && filterCover.getFilterMode().filters(io)) {
                    return filterCover.getFluidFilter();
                }
            }
        }

        return fluid -> true;
    }

    public @Nullable Direction getFacing() {
        if (getBlockState().hasProperty(BlockStateProperties.FACING)) {
            return getBlockState().getValue(BlockStateProperties.FACING);
        } else return null;
    }

    public FluidTank getFluidTank() {
        return this.tank;
    }

    public IFluidHandler getInputHandler() {
        return inputHandler;
    }

    public IFluidHandler getOutputHandler() {
        return outputHandler;
    }

    public IFluidHandler getUniversalHandler() {
        return universalHandler;
    }

    public boolean isPowered() {
        return getBlockState().getValue(BlockStateProperties.POWERED);
    }

    @Override
    public int getCapacity() {
        return this.capacity;
    }

    public static FluidPipeProperties getPipeProperty(int tierNum) {
        // TODO: Make this a map somewhere?
        MaterialRegistryEntry material = switch (tierNum) {
            case 0 -> GTMaterials.Copper;
            case 1 -> GTMaterials.Bronze;
            case 2 -> GTMaterials.Steel;
            case 3 -> GTMaterials.StainlessSteel;
            case 4 -> GTMaterials.Titanium;
            default -> null;
        };

        if (material != null && material.hasProperty(PropertyKey.FLUID_PIPE)) {
            return material.getProperty(PropertyKey.FLUID_PIPE);
        } else {
            return null;
        }
    }

    @Override
    public void addOtherDescription(List<Component> strings, Direction facing) {
        strings.add(Component.translatable(Embers.MODID + ".tooltip.goggles.redstone_signal"));
    }

    public static class SidedFluidWrapper implements IFluidHandler {

        private final FluidTank internalTank;
        private final boolean canFill;
        private final boolean canDrain;

        public SidedFluidWrapper(FluidTank internalTank, boolean canFill, boolean canDrain) {
            this.internalTank = internalTank;
            this.canFill = canFill;
            this.canDrain = canDrain;
        }

        @Override
        public int getTanks() {
            return internalTank.getTanks();
        }

        @Override
        public FluidStack getFluidInTank(int tank) {
            return internalTank.getFluidInTank(tank);
        }

        @Override
        public int getTankCapacity(int tank) {
            return internalTank.getTankCapacity(tank);
        }

        @Override
        public boolean isFluidValid(int tank, FluidStack stack) {
            return internalTank.isFluidValid(tank, stack);
        }

        @Override
        public int fill(FluidStack resource, FluidAction action) {
            return canFill ? internalTank.fill(resource, action) : 0;
        }

        @Override
        public FluidStack drain(FluidStack resource, FluidAction action) {
            return canDrain ? internalTank.drain(resource, action) : FluidStack.EMPTY;
        }

        @Override
        public FluidStack drain(int maxDrain, FluidAction action) {
            return canDrain ? internalTank.drain(maxDrain, action) : FluidStack.EMPTY;
        }
    }

    private class FluidTransaction {

        public final IFluidHandler target;
        public final IFluidHandler extractorTank;
        public int amount;

        private FluidTransaction(IFluidHandler target, IFluidHandler extractorTank, int amount) {
            this.target = target;
            this.extractorTank = extractorTank;
            this.amount = amount;
        }
    }
}
