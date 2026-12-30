package net.terrafirmainfinity.core.integration.jade;

import net.terrafirmainfinity.core.InfinityCore;
import net.terrafirmainfinity.core.embers.blockentity.InfinityFluidExtractorBlockEntity;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin(InfinityCore.MOD_ID)
public class InfinityJadePlugin implements IWailaPlugin {

    public static final ResourceLocation EMBER_DETAILS = InfinityCore.id("ember_details");
    public static final ResourceLocation FLUID_EXTRACTOR_STORAGE = InfinityCore.id("fluid_extractor_storage");

    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(InfinityEmberProvider.INSTANCE, Block.class);
        registration.registerFluidStorage(InfinityFluidExtractorStorageProvider.INSTANCE, InfinityFluidExtractorBlockEntity.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(InfinityEmberProvider.INSTANCE, Block.class);
        registration.registerFluidStorageClient(InfinityFluidExtractorStorageProvider.INSTANCE);
    }
}
