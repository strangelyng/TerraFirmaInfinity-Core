/*
 * This class is adapted from CosmicCore, which is licensed under LGPL-3.0,
 * and EmbersRekindled-Reignited, which is licensed under The MIT License
 * A copy of these licenses can be found here:
 * https://www.gnu.org/licenses/lgpl-3.0.en.html
 * https://opensource.org/license/mit
 */
package net.terrafirmainfinity.core.embers.blockentity;

import net.terrafirmainfinity.core.embers.IInfinityEmberStats;
import net.terrafirmainfinity.core.utils.InfinityMisc;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.HolderLookup;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.phys.Vec3;

import com.rekindled.embers.ConfigManager;
import com.rekindled.embers.RegistryManager;
import com.rekindled.embers.api.capabilities.EmbersCapabilities;
import com.rekindled.embers.api.power.IEmberCapability;
import com.rekindled.embers.api.power.IEmberPacketReceiver;
import com.rekindled.embers.blockentity.EmberEmitterBlockEntity;
import com.rekindled.embers.compat.sublevel.SubLevelCompat;
import com.rekindled.embers.datagen.EmbersSounds;
import com.rekindled.embers.entity.EmberPacketEntity;
import com.rekindled.embers.util.CapabilityCompat;
import com.rekindled.embers.util.Misc;

import java.util.HashSet;

public class InfinityEmberEmitterBlockEntity extends EmberEmitterBlockEntity implements IInfinityEmberStats {

    private int tier;

    @Override
    public double transfer() {
        return 250 * Math.pow(4, tier);
    }

    @Override
    public double pull() {
        return 50 * Math.pow(4, tier);
    }

    public boolean invertedControls;

    public InfinityEmberEmitterBlockEntity(BlockEntityType<?> type, BlockPos pPos, BlockState pState, int tier) {
        super(type, pPos, pState);
        capability.setEmberCapacity(250 * Math.pow(4, tier + 2));
        this.tier = tier;
        this.invertedControls = ConfigManager.REDSTONE_CONTROL_INVERTED.get();
    }

    public static InfinityEmberEmitterBlockEntity create(BlockEntityType<?> type, BlockPos pPos, BlockState pState, int tier) {
        return new InfinityEmberEmitterBlockEntity(type, pPos, pState, tier);
    }

    @Override
    public boolean canSendBurst() {
        validateRangeLimitedLink();
        if (level == null) {
            return false;
        }
        if (!InfinityMisc.isRedstoneControlActive(level, worldPosition, isInvertedControls()) || target == null || level.isClientSide) {
            return false;
        }
        BlockEntity targetTile = SubLevelCompat.findReachableLinkedTarget(
                this, target, targetSubLevelId, targetPhysicalPosition);
        if (targetTile == null) {
            if (rangeLimitedEndpoint && SubLevelCompat.isCrossSubLevelLink(this, targetSubLevelId)) {
                target = null;
                targetSubLevelId = null;
                targetTrackingPointId = null;
                targetPhysicalPosition = null;
                rangeLimitedEndpoint = false;
                setChanged();
            }
            return false;
        }
        if (!SubLevelCompat.isInSubLevel(this) && !SubLevelCompat.isInSubLevel(targetTile)) {
            if (!level.isLoaded(target)) {
                return false;
            }
            if (trajectoryChunks == null) {
                trajectoryChunks = new HashSet<>();
                Misc.calculateTrajectoryChunks(trajectoryChunks, worldPosition, target,
                        getEmittingDirection(level.getBlockState(worldPosition)
                                .getValue(BlockStateProperties.FACING)));
            }
            if (level instanceof ServerLevel serverLevel) {
                for (ChunkPos chunkPos : trajectoryChunks) {
                    if (!serverLevel.isNaturalSpawningAllowed(chunkPos)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, InfinityEmberEmitterBlockEntity blockEntity) {
        blockEntity.ticksExisted++;
        Direction facing = state.getValue(BlockStateProperties.FACING);
        BlockEntity attachedTile = SubLevelCompat.findAdjacent(blockEntity, facing.getOpposite());
        if (blockEntity.ticksExisted % 5 == 0 && attachedTile != null) {
            IEmberCapability cap = CapabilityCompat.getCapability(attachedTile, EmbersCapabilities.EMBER_CAPABILITY, facing).orElse(null);
            if (cap != null) {
                if (cap.getEmber() > 0 && blockEntity.capability.getEmber() < blockEntity.capability.getEmberCapacity()) {
                    double removed = cap.removeAmount(blockEntity.pull(), true);
                    blockEntity.capability.addAmount(removed, true);
                }
            }
        }
        if ((blockEntity.ticksExisted + blockEntity.offset) % 20 == 0 && blockEntity.canSendBurst() &&
                blockEntity.capability.getEmber() > blockEntity.pull()) {
            BlockEntity targetTile = SubLevelCompat.findReachableLinkedTarget(blockEntity, blockEntity.target, blockEntity.targetSubLevelId,
                    blockEntity.targetPhysicalPosition);
            if (targetTile instanceof IEmberPacketReceiver emberReceiver && emberReceiver.hasRoomFor(blockEntity.transfer())) {
                EmberPacketEntity packet = RegistryManager.EMBER_PACKET.get().create(blockEntity.level);
                Vec3 velocity = SubLevelCompat.toPhysicalDirection(blockEntity, getBurstVelocity(facing));
                Vec3 start = SubLevelCompat.toPhysicalPosition(blockEntity, Vec3.atCenterOf(pos));
                Vec3 destination = SubLevelCompat.currentTrackedPhysicalPosition(blockEntity, blockEntity.target,
                        blockEntity.targetSubLevelId, blockEntity.targetPhysicalPosition);
                packet.initCustom(start, destination, velocity.x, velocity.y, velocity.z,
                        Math.min(blockEntity.transfer(), blockEntity.capability.getEmber()));
                packet.pos = blockEntity.getBlockPos().immutable();
                packet.setTrackedTarget(blockEntity.target, blockEntity.targetSubLevelId);
                blockEntity.capability.removeAmount(Math.min(blockEntity.transfer(), blockEntity.capability.getEmber()), true);
                blockEntity.level.addFreshEntity(packet);
                level.playSound(null, pos, EmbersSounds.EMBER_EMIT.get(), SoundSource.BLOCKS, 1.0f, 1.0f);
            }
        }
    }

    @Override
    public void loadAdditional(CompoundTag nbt, HolderLookup.Provider registries) {
        super.loadAdditional(nbt, registries);
        invertedControls = nbt.getBoolean("invertedControls");
    }

    @Override
    public void saveAdditional(CompoundTag nbt, HolderLookup.Provider registries) {
        super.saveAdditional(nbt, registries);
        nbt.putBoolean("invertedControls", isInvertedControls());
    }

    @Override
    public CompoundTag getUpdateTag(HolderLookup.Provider registries) {
        CompoundTag nbt = super.getUpdateTag(registries);
        nbt.putBoolean("invertedControls", isInvertedControls());
        return nbt;
    }

    public void setInvertedControls(boolean invertedControls) {
        this.invertedControls = invertedControls;
    }

    public boolean isInvertedControls() {
        return invertedControls;
    }
}
