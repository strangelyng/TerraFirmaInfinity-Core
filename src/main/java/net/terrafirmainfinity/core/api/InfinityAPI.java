package net.terrafirmainfinity.core.api;

import net.terrafirmainfinity.core.common.data.block.DamagedCrucibleBlock;
import net.terrafirmainfinity.core.common.data.block.ICrucibleType;

import net.minecraft.world.level.block.Block;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class InfinityAPI {

    // TFC Crucible Type is Block, so block supplier is not restricted to CrucibleBlock
    public static final Map<ICrucibleType, Supplier<? extends Block>> CRUCIBLES = new HashMap<>();

    public static final Map<ICrucibleType, Supplier<? extends DamagedCrucibleBlock>> DAMAGED_CRUCIBLES = new HashMap<>();
}
