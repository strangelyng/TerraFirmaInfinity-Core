package net.terrafirmainfinity.core.common.data.tag;

import com.gregtechceu.gtceu.api.data.tag.TagPrefix;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;

import com.tterrag.registrate.providers.RegistrateTagsProvider;

public class InfinityTagsHandler {

    public static void initBlockTags(RegistrateTagsProvider<Block> provider) {
        InfinityBlockTags.init(provider);
    }

    public static void initItemTags(RegistrateTagsProvider<Item> provider) {
        InfinityItemTags.init(provider);
    }

    public static void initFluidTags(RegistrateTagsProvider<Fluid> provider) {
        InfinityFluidTags.init(provider);
    }

    public static void initTagPrefixTags(RegistrateTagsProvider.IntrinsicImpl<TagPrefix> provider) {
        InfinityTagPrefixTags.init(provider);
    }
}
