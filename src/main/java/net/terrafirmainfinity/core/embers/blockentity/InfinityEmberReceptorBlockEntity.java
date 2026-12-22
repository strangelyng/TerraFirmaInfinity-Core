/*
 * This class is adapted from CosmicCore, which is licensed under LGPL-3.0,
 * and EmbersRekindled-Reignited, which is licensed under The MIT License
 * A copy of these licenses can be found here:
 * https://www.gnu.org/licenses/lgpl-3.0.en.html
 * https://opensource.org/license/mit
 */
package net.terrafirmainfinity.core.embers.blockentity;

import net.terrafirmainfinity.core.embers.IInfinityEmberStats;

import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;

import com.rekindled.embers.api.capabilities.EmbersCapabilities;
import com.rekindled.embers.api.power.IEmberCapability;
import com.rekindled.embers.blockentity.EmberReceiverBlockEntity;
import com.rekindled.embers.compat.sublevel.SubLevelCompat;
import com.rekindled.embers.util.CapabilityCompat;

public class InfinityEmberReceptorBlockEntity extends EmberReceiverBlockEntity implements IInfinityEmberStats {

    private int tier;

    @Override
    public double transfer() {
        return 250 * Math.pow(4, tier);
    }

    @Override
    public double pull() {
        return 0;
    }

    public InfinityEmberReceptorBlockEntity(BlockEntityType<?> type, BlockPos pPos, BlockState pState, int tier) {
        super(type, pPos, pState);
        capability.setEmberCapacity(250 * Math.pow(4, tier + 2));
        this.tier = tier;
    }

    public static InfinityEmberReceptorBlockEntity create(BlockEntityType<?> type, BlockPos pPos, BlockState pState, int tier) {
        return new InfinityEmberReceptorBlockEntity(type, pPos, pState, tier);
    }

    @Override
    public boolean hasRoomFor(double ember) {
        return capability.getEmber() + ember <= capability.getEmberCapacity(); // May need buffer to prevent overfilling across long distances?
    }

    public static void serverTick(Level level, BlockPos pos, BlockState state, InfinityEmberReceptorBlockEntity blockEntity) {
        blockEntity.ticksExisted++;
        Direction facing = state.getValue(BlockStateProperties.FACING);
        BlockEntity attachedTile = SubLevelCompat.findAdjacent(blockEntity, facing.getOpposite());
        if (attachedTile != null) {
            IEmberCapability cap = CapabilityCompat.getCapability(attachedTile, EmbersCapabilities.EMBER_CAPABILITY, facing).orElse(null);
            if (cap != null && cap.getEmber() < cap.getEmberCapacity() && blockEntity.capability.getEmber() > 0) {
                double added = cap.addAmount(Math.min(blockEntity.transfer(), blockEntity.capability.getEmber()), true);
                blockEntity.capability.removeAmount(added, true);
            }
        }
    }
}
