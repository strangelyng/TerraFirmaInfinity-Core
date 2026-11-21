package net.terrafirmainfinity.core.api;

import net.minecraft.world.level.block.Block;
import net.terrafirmainfinity.core.common.data.block.ICrucibleType;

import java.util.HashMap;
import java.util.Map;
import java.util.function.Supplier;

public class InfinityAPI {
    // TFC Crucible Type is Block, so block supplier is not restricted to CrucibleBlock
    public static final Map<ICrucibleType, Supplier<? extends Block>> CRUCIBLES = new HashMap<>();
}
