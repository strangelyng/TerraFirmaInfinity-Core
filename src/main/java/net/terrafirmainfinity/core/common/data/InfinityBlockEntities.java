package net.terrafirmainfinity.core.common.data;

import net.terrafirmainfinity.core.common.InfinityBlocks;
import net.terrafirmainfinity.core.embers.blockentity.InfinityEmberEmitterBlockEntity;
import net.terrafirmainfinity.core.embers.blockentity.InfinityEmberReceptorBlockEntity;

import com.gregtechceu.gtceu.api.GTValues;

import com.tterrag.registrate.util.entry.BlockEntityEntry;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;
import net.terrafirmainfinity.core.embers.blockentity.InfinityFluidExtractorBlockEntity;

import java.util.Locale;
import java.util.Map;

import static net.terrafirmainfinity.core.InfinityCore.InfinityRegistrate;
import static net.terrafirmainfinity.core.common.InfinityBlocks.EMBER_EMITTER_BLOCKS;
import static net.terrafirmainfinity.core.common.InfinityBlocks.EMBER_RECEPTOR_BLOCKS;
import static net.terrafirmainfinity.core.common.InfinityBlocks.MAX_EMBER_TIER;

public class InfinityBlockEntities {

    public static final Map<Integer, BlockEntityEntry<InfinityEmberEmitterBlockEntity>> INFINITY_EMBER_EMITTER_BE = registerEmberEmitters();
    public static final Map<Integer, BlockEntityEntry<InfinityEmberReceptorBlockEntity>> INFINITY_EMBER_RECEPTOR_BE = registerEmberReceptors();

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

    public static final BlockEntityEntry<InfinityFluidExtractorBlockEntity> INFINITY_FLUID_EXTRACTOR_BE = InfinityRegistrate.blockEntity(
            "infinity_fluid_extractor",
            InfinityFluidExtractorBlockEntity::new).validBlocks(InfinityBlocks.FLUID_DISTRIBUTOR).register();


    public static void init() {}
}
