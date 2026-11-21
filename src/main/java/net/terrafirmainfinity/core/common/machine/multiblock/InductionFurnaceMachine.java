package net.terrafirmainfinity.core.common.machine.multiblock;

import com.gregtechceu.gtceu.api.blockentity.BlockEntityCreationInfo;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.sync_system.annotations.SyncToClient;
import net.dries007.tfc.common.blocks.devices.CrucibleBlock;
import net.terrafirmainfinity.core.api.InfinityAPI;
import net.terrafirmainfinity.core.common.data.InfinityCrucibleBlock;
import net.terrafirmainfinity.core.common.data.block.ICrucibleType;
import org.jetbrains.annotations.NotNull;

import java.util.Map;
import java.util.Objects;

public class InductionFurnaceMachine extends WorkableElectricMultiblockMachine {
    @SyncToClient
    private ICrucibleType crucibleType = InfinityCrucibleBlock.CrucibleType.FIRECLAY;
    @SyncToClient
    private int crucibleTemperature = 1400;

    public InductionFurnaceMachine(BlockEntityCreationInfo info) {
        super(info);
    }

    @Override
    public void formStructure(@NotNull String substructureName) {
        super.formStructure(substructureName);
        var cache = patternStates.get(substructureName).getCache();
        ICrucibleType crucibleType = null;
        for (var entry : cache.long2ObjectEntrySet()) {
            var state = entry.getValue().getBlockState();
            if (state.getBlock() instanceof CrucibleBlock crucible) {
                crucibleType = InfinityAPI.CRUCIBLES.entrySet().stream()
                        .filter(pair -> Objects.equals(crucible, pair.getValue()))
                        .map(Map.Entry::getKey)
                        .findFirst().orElse(null);

                if (crucibleType != null) {
                    this.crucibleType = crucibleType;
                    this.crucibleTemperature = crucibleType.getCrucibleTemperature();
                    getSyncDataHolder().markClientSyncFieldDirty("crucibleType");
                    getSyncDataHolder().markClientSyncFieldDirty("crucibleTemperature");
                }
            }
        }
    }

    public ICrucibleType getCrucibleType() {
        return this.crucibleType;
    }

    public int getCrucibleTemperature() {
        return this.crucibleTemperature;
    }
}
