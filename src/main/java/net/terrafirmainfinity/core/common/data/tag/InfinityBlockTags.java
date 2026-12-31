package net.terrafirmainfinity.core.common.data.tag;

import net.terrafirmainfinity.core.common.InfinityBlocks;

import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.Tags;

import com.tterrag.registrate.providers.RegistrateTagsProvider;

public class InfinityBlockTags {

    public static void init(RegistrateTagsProvider<Block> provider) {
        provider.addTag(Tags.Blocks.HIDDEN_FROM_RECIPE_VIEWERS)
                .add(InfinityBlocks.INDUCTION_COIL_DAMAGED.getKey());
    }
}
