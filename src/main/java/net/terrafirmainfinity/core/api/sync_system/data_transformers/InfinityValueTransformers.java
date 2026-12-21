package net.terrafirmainfinity.core.api.sync_system.data_transformers;

import net.terrafirmainfinity.core.common.data.block.ICrucibleType;

import static com.gregtechceu.gtceu.api.sync_system.data_transformers.ValueTransformers.registerCodecTransformer;

public final class InfinityValueTransformers {

    static {
        registerCodecTransformer(ICrucibleType.class, ICrucibleType.CODEC, ICrucibleType.STREAM_CODEC);
    }

    public static void init() {}
}
