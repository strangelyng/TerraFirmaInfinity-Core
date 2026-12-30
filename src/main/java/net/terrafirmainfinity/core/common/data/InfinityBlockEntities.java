package net.terrafirmainfinity.core.common.data;

import net.terrafirmainfinity.core.embers.blockentity.InfinityEmberEmitterBlockEntity;
import net.terrafirmainfinity.core.embers.blockentity.InfinityEmberReceptorBlockEntity;
import net.terrafirmainfinity.core.embers.blockentity.InfinityFluidExtractorBlockEntity;

import com.gregtechceu.gtceu.api.GTValues;

import com.tterrag.registrate.util.entry.BlockEntityEntry;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;

import java.util.Locale;
import java.util.Map;

import static net.terrafirmainfinity.core.InfinityCore.InfinityRegistrate;
import static net.terrafirmainfinity.core.common.InfinityBlocks.*;

public class InfinityBlockEntities {

    public static final Map<Integer, BlockEntityEntry<InfinityEmberEmitterBlockEntity>> INFINITY_EMBER_EMITTER_BE = registerEmberEmitters();
    public static final Map<Integer, BlockEntityEntry<InfinityEmberReceptorBlockEntity>> INFINITY_EMBER_RECEPTOR_BE = registerEmberReceptors();
    public static final Map<Integer, BlockEntityEntry<InfinityFluidExtractorBlockEntity>> INFINITY_FLUID_EXTRACTOR_BE = registerFluidDistributors();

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

    private static Map<Integer, BlockEntityEntry<InfinityEmberReceptorBlockEntity>> registerEmberReceptors() {
        Map<Integer, BlockEntityEntry<InfinityEmberReceptorBlockEntity>> receptors = new Int2ObjectOpenHashMap<>();
        for (int i = 0; i <= MAX_EMBER_TIER; i++) {
            final int tier = i;
            final String key = (i == 0 ? "steam" : GTValues.VN[i].toLowerCase(Locale.ROOT));
            receptors.put(i, InfinityRegistrate.<InfinityEmberReceptorBlockEntity>blockEntity(
                    "infinity_%s_ember_receptor".formatted(key),
                    (type, pos, state) -> new InfinityEmberReceptorBlockEntity(type, pos, state, tier))
                    .validBlocks(EMBER_RECEPTOR_BLOCKS.get(i))
                    .register());
        }
        return receptors;
    }

    private static Map<Integer, BlockEntityEntry<InfinityFluidExtractorBlockEntity>> registerFluidDistributors() {
        Map<Integer, BlockEntityEntry<InfinityFluidExtractorBlockEntity>> extractors = new Int2ObjectOpenHashMap<>();
        for (int i = 0; i <= MAX_EMBER_TIER; i++) {
            final int tier = i;
            final String key = GTValues.VN[i].toLowerCase(Locale.ROOT);
            extractors.put(i, InfinityRegistrate.<InfinityFluidExtractorBlockEntity>blockEntity(
                    "%s_fluid_extractor".formatted(key),
                    (type, pos, state) -> new InfinityFluidExtractorBlockEntity(type, pos, state, tier))
                    .validBlocks(FLUID_DISTRIBUTOR_BLOCKS.get(i))
                    .register());
        }
        return extractors;
    }

    public static void init() {}
}
