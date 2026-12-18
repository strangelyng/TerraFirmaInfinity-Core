package net.terrafirmainfinity.core.common.data;

import net.terrafirmainfinity.core.common.data.lang.InfinityLangHandler;
import net.terrafirmainfinity.core.common.data.tag.InfinityTagsHandler;

import com.gregtechceu.gtceu.data.GTProviderTypes;

import com.tterrag.registrate.providers.ProviderType;

import static net.terrafirmainfinity.core.InfinityCore.InfinityRegistrate;

public class InfinityCoreDatagen {

    public static void init() {
        InfinityRegistrate.addDataGenerator(ProviderType.BLOCK_TAGS, InfinityTagsHandler::initBlockTags);
        InfinityRegistrate.addDataGenerator(ProviderType.ITEM_TAGS, InfinityTagsHandler::initItemTags);
        InfinityRegistrate.addDataGenerator(ProviderType.FLUID_TAGS, InfinityTagsHandler::initFluidTags);
        InfinityRegistrate.addDataGenerator(GTProviderTypes.TAG_PREFIX_TAGS, InfinityTagsHandler::initTagPrefixTags);
        InfinityRegistrate.addDataGenerator(ProviderType.LANG, InfinityLangHandler::init);
    }
}
