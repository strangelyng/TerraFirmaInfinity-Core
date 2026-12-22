package net.terrafirmainfinity.core.integration.jade;

import net.terrafirmainfinity.core.InfinityCore;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;

import snownee.jade.api.IWailaClientRegistration;
import snownee.jade.api.IWailaCommonRegistration;
import snownee.jade.api.IWailaPlugin;
import snownee.jade.api.WailaPlugin;

@WailaPlugin(InfinityCore.MOD_ID)
public class InfinityJadePlugin implements IWailaPlugin {

    public static final ResourceLocation EMBER_DETAILS = InfinityCore.id("ember_details");

    @Override
    public void register(IWailaCommonRegistration registration) {
        registration.registerBlockDataProvider(InfinityEmberProvider.INSTANCE, Block.class);
    }

    @Override
    public void registerClient(IWailaClientRegistration registration) {
        registration.registerBlockComponent(InfinityEmberProvider.INSTANCE, Block.class);
    }
}
