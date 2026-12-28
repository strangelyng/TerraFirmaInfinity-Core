/*
 * This class is adapted from EmbersRekindled-Reignited,
 * which is licensed under The MIT License
 * A copy of is licenses can be found here:
 * https://opensource.org/license/mit
 */
package net.terrafirmainfinity.core.embers;

import net.terrafirmainfinity.core.common.data.InfinityBlockEntities;
import net.terrafirmainfinity.core.embers.blockentity.InfinityFluidExtractorBlockEntity;

import com.gregtechceu.gtceu.api.data.chemical.material.properties.FluidPipeProperties;
import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.api.item.tool.ToolHelper;
import com.gregtechceu.gtceu.common.block.FluidPipeBlock;
import com.gregtechceu.gtceu.common.cover.PumpCover;
import com.gregtechceu.gtceu.utils.GTUtil;
import com.gregtechceu.gtceu.utils.lang.GTCommonComponents;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundSource;
import net.minecraft.tags.TagKey;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.ItemInteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityTicker;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.block.state.properties.DirectionProperty;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.Vec3;
import net.neoforged.neoforge.fluids.FluidStack;
import net.neoforged.neoforge.fluids.capability.IFluidHandler;
import net.neoforged.neoforge.fluids.capability.templates.FluidTank;

import com.rekindled.embers.ConfigManager;
import com.rekindled.embers.api.block.IPipeConnection;
import com.rekindled.embers.block.ExtractorBlockBase;
import com.rekindled.embers.blockentity.PipeBlockEntityBase;
import com.rekindled.embers.compat.legacy.capabilities.ForgeCapabilities;
import com.rekindled.embers.datagen.EmbersBlockTags;
import com.rekindled.embers.datagen.EmbersSounds;
import com.rekindled.embers.util.CapabilityCompat;
import org.jetbrains.annotations.Nullable;

import java.util.List;

public class InfinityFluidExtractorBlock extends ExtractorBlockBase {

    private int tier;

    public static final DirectionProperty FACING = BlockStateProperties.FACING;
    public static final BooleanProperty POWERED = BlockStateProperties.POWERED;

    public InfinityFluidExtractorBlock(Properties properties, int tier) {
        super(properties);
        this.tier = tier;
        this.registerDefaultState(this.getStateDefinition().any().setValue(FACING, Direction.UP).setValue(POWERED, false));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        super.createBlockStateDefinition(builder);
        builder.add(FACING);
        builder.add(POWERED);
    }

    @Override
    public @Nullable BlockState getStateForPlacement(BlockPlaceContext context) {
        BlockState state = super.getStateForPlacement(context);
        if (state == null) return null;

        boolean redstoneSignal = ConfigManager.isRedstoneControlActive(context.getLevel(), context.getClickedPos());

        Direction facing = context.getNearestLookingDirection();
        if (context.getPlayer() != null && context.getPlayer().isSecondaryUseActive()) {
            facing = context.getClickedFace().getOpposite();
        }
        return state.setValue(FACING, facing).setValue(POWERED, redstoneSignal);
    }

    @Override
    protected InteractionResult useWithoutItem(BlockState state, Level level, BlockPos pos, Player player, BlockHitResult hit) {
        BlockEntity extractor = level.getBlockEntity(pos);
        if (extractor instanceof InfinityFluidExtractorBlockEntity extractorBE) {
            double reach = player.blockInteractionRange();
            Vec3 eyePosition = player.getEyePosition();
            Vec3 lookVector = player.getLookAngle().multiply(reach, reach, reach).add(eyePosition);

            Vec3[] hitPositions = new Vec3[6];
            BlockHitResult centerHit = getCenterShape().clip(eyePosition, lookVector, pos);

            for (int i = 0; i < 6; i++) {
                BlockHitResult partHit = null;
                if (extractorBE.connections[i] == PipeBlockEntityBase.PipeConnection.END) {
                    partHit = END_AABBS[i].clip(eyePosition, lookVector, pos);
                } else if (extractorBE.connections[i] == PipeBlockEntityBase.PipeConnection.PIPE) {
                    partHit = PIPE_AABBS[i].clip(eyePosition, lookVector, pos);
                }
                if (partHit != null) {
                    hitPositions[i] = partHit.getLocation();
                }
            }
            int closestHit = -1;
            double closestDistance = reach;
            if (centerHit != null)
                closestDistance = eyePosition.distanceTo(centerHit.getLocation());
            for (int i = 0; i < 6; i++) {
                if (hitPositions[i] != null) {
                    double dist = eyePosition.distanceTo(hitPositions[i]);
                    if (dist < closestDistance) {
                        closestDistance = dist;
                        closestHit = i;
                    }
                }
            }
            if (closestHit == -1) {
                return InteractionResult.PASS;
            } else {
                Direction direction = Direction.from3DDataValue(closestHit);
                if (!extractorBE.getConnection(direction).transfer)
                    return InteractionResult.PASS;
                BlockPos facingPos = pos.relative(direction);

                if (extractorBE.getConnection(direction) != PipeBlockEntityBase.PipeConnection.DISABLED) {
                    boolean newState = state.getValue(FACING) != direction;

                    if (newState) level.setBlockAndUpdate(pos, state.setValue(FACING, direction));

                    level.updateNeighbourForOutputSignal(pos, this);
                    level.updateNeighbourForOutputSignal(facingPos, this);
                    level.playLocalSound(pos.getX() + 0.5 + direction.getStepX() * 0.5, pos.getY() + 0.5 + direction.getStepY() * 0.5,
                            pos.getZ() + 0.5 + direction.getStepZ() * 0.5, EmbersSounds.PIPE_CONNECT.get(), SoundSource.BLOCKS, 1.0f, 1.0f,
                            false);
                    return InteractionResult.SUCCESS;
                }
            }
        }
        return InteractionResult.PASS;
    }

    @Override
    protected ItemInteractionResult useItemOn(ItemStack stack, BlockState state, Level level, BlockPos pos, Player player,
                                              InteractionHand hand, BlockHitResult hit) {
        var toolType = ToolHelper.getToolTypes(stack);
        if (toolType.contains(GTToolType.PLUNGER)) {
            if (level.getBlockEntity(pos) instanceof InfinityFluidExtractorBlockEntity extractorBE &&
                    player instanceof ServerPlayer serverPlayer) {
                boolean didEmpty = false;
                FluidTank tank = extractorBE.getFluidTank();
                FluidStack drained = tank.drain(tank.getFluidAmount(), IFluidHandler.FluidAction.SIMULATE);
                if (!drained.isEmpty()) {
                    tank.drain(tank.getFluidAmount(), IFluidHandler.FluidAction.EXECUTE);
                    didEmpty = true;
                }
                if (didEmpty) {
                    ToolHelper.playToolSound(GTToolType.PLUNGER, serverPlayer);
                    if (!serverPlayer.isCreative()) {
                        ToolHelper.damageItem(stack, serverPlayer, 1);
                    }
                    return ItemInteractionResult.SUCCESS;
                }
            }
        }
        return super.useItemOn(stack, state, level, pos, player, hand, hit);
    }

    @Override
    public @Nullable <T extends BlockEntity> BlockEntityTicker<T> getTicker(Level pLevel, BlockState pState,
                                                                            BlockEntityType<T> pBlockEntityType) {
        return pLevel.isClientSide ? null : createTickerHelper(pBlockEntityType,
                InfinityBlockEntities.INFINITY_FLUID_EXTRACTOR_BE.get(tier).get(), InfinityFluidExtractorBlockEntity::serverTick);
    }

    @Override
    public BlockEntity newBlockEntity(BlockPos pPos, BlockState pState) {
        return new InfinityFluidExtractorBlockEntity(InfinityBlockEntities.INFINITY_FLUID_EXTRACTOR_BE.get(tier).get(), pPos, pState, tier);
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
        if (state.getValue(POWERED) != ConfigManager.isRedstoneControlActive(level, pos)) {
            level.setBlock(pos, state.cycle(POWERED), Block.UPDATE_ALL);
        }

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

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag flag) {
        long transfer = tier <= 0 ? 32 : PumpCover.PUMP_SCALING.applyAsInt(tier);
        tooltip.add(Component.translatable("tooltip.tfinfinity.fluid_distributor.desc").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("tooltip.tfinfinity.fluid_distributor.help").withStyle(ChatFormatting.GRAY));
        tooltip.add(Component.translatable("tooltip.gtceu.fluid_pipe.throughput",
                GTCommonComponents.mbPerTick(transfer).withStyle(ChatFormatting.WHITE)));

        FluidPipeProperties prop = InfinityFluidExtractorBlockEntity.getPipeProperty(tier);

        tooltip.add(Component.translatable("tooltip.gtceu.fluid_pipe.max_temperature",
                GTCommonComponents.temperature(prop.getMaxFluidTemperature()).withStyle(ChatFormatting.WHITE)));

        if (!GTUtil.isShiftDown()) {
            tooltip.add(Component.translatable("common.gtceu.tooltip.hold_shift.fluid_pipe")
                    .withStyle(ChatFormatting.GRAY));
            return;
        }

        if (prop.isGasProof())
            tooltip.add(Component.translatable("tooltip.gtceu.fluid_pipe.gas_proof").withStyle(ChatFormatting.GOLD));
        else
            tooltip.add(Component.translatable("tooltip.gtceu.fluid_pipe.not_gas_proof")
                    .withStyle(ChatFormatting.DARK_RED));

        if (prop.isAcidProof())
            tooltip.add(Component.translatable("tooltip.gtceu.fluid_pipe.acid_proof").withStyle(ChatFormatting.GOLD));
        if (prop.isCryoProof())
            tooltip.add(Component.translatable("tooltip.gtceu.fluid_pipe.cryo_proof").withStyle(ChatFormatting.GOLD));
        if (prop.isPlasmaProof())
            tooltip.add(Component.translatable("tooltip.gtceu.fluid_pipe.plasma_proof").withStyle(ChatFormatting.GOLD));
    }
}
