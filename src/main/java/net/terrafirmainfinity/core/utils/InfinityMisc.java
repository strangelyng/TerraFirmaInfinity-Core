package net.terrafirmainfinity.core.utils;

import net.minecraft.core.BlockPos;
import net.minecraft.world.level.Level;

public class InfinityMisc {

    public static boolean isRedstoneControlActive(Level level, BlockPos pos, boolean inverted) {
        boolean powered = level.hasNeighborSignal(pos);
        return inverted ? !powered : powered;
    }
}
