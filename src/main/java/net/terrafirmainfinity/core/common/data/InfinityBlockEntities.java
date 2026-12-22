package net.terrafirmainfinity.core.common.data;

import net.terrafirmainfinity.core.embers.blockentity.InfinityEmberEmitterBlockEntity;

import com.gregtechceu.gtceu.api.GTValues;

import com.tterrag.registrate.util.entry.BlockEntityEntry;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;

import java.util.Locale;
import java.util.Map;

import static net.terrafirmainfinity.core.InfinityCore.InfinityRegistrate;
import static net.terrafirmainfinity.core.common.InfinityBlocks.EMBER_EMITTER_BLOCKS;
import static net.terrafirmainfinity.core.common.InfinityBlocks.MAX_EMBER_TIER;

public class InfinityBlockEntities {

    public static final Map<Integer, BlockEntityEntry<InfinityEmberEmitterBlockEntity>> INFINITY_EMBER_EMITTER_BE = registerEmberEmitters();

    private static Map<Integer, BlockEntityEntry<InfinityEmberEmitterBlockEntity>> registerEmberEmitters() {
        Map<Integer, BlockEntityEntry<InfinityEmberEmitterBlockEntity>> emitters = new Int2ObjectOpenHashMap<>();
        for (int i = 0; i <= MAX_EMBER_TIER; i++) {
            final int tier = i;
            final String key = (i == 0 ? "steam" : GTValues.VN[i].toLowerCase(Locale.ROOT));
            emitters.put(i, InfinityRegistrate.<InfinityEmberEmitterBlockEntity>blockEntity(
                    "infinity_%s_ember_emitter".formatted(key),
                    (type, pos, state) -> new InfinityEmberEmitterBlockEntity(type, pos, state, tier))
                    .validBlocks(EMBER_EMITTER_BLOCKS.get(i))
                    .register());
        }
        return emitters;
    }

    public static void init() {}
}
