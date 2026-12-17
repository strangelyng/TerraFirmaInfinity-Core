package net.terrafirmainfinity.core;

import com.gregtechceu.gtceu.api.data.chemical.material.event.PostMaterialEvent;
import com.gregtechceu.gtceu.api.events.ContentModificationEvent;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;
import com.tterrag.registrate.util.entry.RegistryEntry;
import net.dries007.tfc.common.blockentities.TFCBlockEntities;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.registries.RegisterEvent;
import net.terrafirmainfinity.core.api.InfinityAPI;
import net.terrafirmainfinity.core.client.InfinityCoreClient;
import net.terrafirmainfinity.core.common.InfinityBlocks;
import net.terrafirmainfinity.core.common.InfinityItems;
import net.terrafirmainfinity.core.common.InfinityParticles;
import net.terrafirmainfinity.core.common.data.*;
import net.terrafirmainfinity.core.common.data.material.InfinityElements;
import net.terrafirmainfinity.core.common.data.material.InfinityMaterialIconSet;
import net.terrafirmainfinity.core.common.data.material.InfinityMaterialFlags;
import net.terrafirmainfinity.core.common.data.material.InfinityMaterials;
import net.terrafirmainfinity.core.common.data.InfinityCoreDatagen;
import net.terrafirmainfinity.core.common.machine.InfinityMulti;
import net.terrafirmainfinity.core.common.network.packets.OreHighlightPacket;
import net.terrafirmainfinity.core.common.network.packets.OreHighlightVeinPacket;
import net.terrafirmainfinity.core.config.InfinityConfig;
import net.terrafirmainfinity.core.integration.create.CustomArmInteractionPoints;
import org.slf4j.Logger;

import com.mojang.logging.LogUtils;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;

@Mod(InfinityCore.MOD_ID)
public class InfinityCore {
//    private static boolean didRunRegistration = false;

    public static final String MOD_ID = "tfinfinity";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static GTRegistrate InfinityRegistrate = GTRegistrate.create(MOD_ID);

    public static RegistryEntry<CreativeModeTab, CreativeModeTab> INFINITY_CREATIVE_TAB = InfinityRegistrate.defaultCreativeTab(
            InfinityCore.MOD_ID,
            builder -> builder
                    .title(InfinityRegistrate
                            .addLang("itemGroup", InfinityCore.id("creative_tab"),
                                    "TerraFirmaInfinity (Coremod)"))
                    .icon(InfinityItems.STEAM_MOTOR::asStack)
                    .build())
            .register();

    public InfinityCore(IEventBus modBus, ModContainer modContainer) {
        InfinityCoreDatagen.init();
        modBus.register(this);
        modContainer.registerConfig(ModConfig.Type.CLIENT, InfinityConfig.CLIENT.spec());
        modContainer.registerConfig(ModConfig.Type.SERVER, InfinityConfig.SERVER.spec());
        InfinityRegistrate.registerEventListeners(modBus);

        InfinityParticles.init(modBus);

        if (FMLEnvironment.dist.isClient()) {
            InfinityCoreClient.init(modBus);
        }
    }

    @SubscribeEvent
    public void registerPackets(RegisterPayloadHandlersEvent event) {
        final PayloadRegistrar registrar = event.registrar("1");

        registrar.playToClient(
                OreHighlightPacket.TYPE,
                OreHighlightPacket.CODEC,
                OreHighlightPacket::handle
        );

        registrar.playToClient(
                OreHighlightVeinPacket.TYPE,
                OreHighlightVeinPacket.CODEC,
                OreHighlightVeinPacket::handle
        );
    }

    /**
     * GT Registration order: (elements -> material icon sets -> material icon types -> materials -> tag prefixes
     * -> sound entries -> blocks, fluids -> recipe capabilities, conditions, types -> tools, data components,
     * -> items -> machines -> ingredient types).
     * See {@link com.gregtechceu.gtceu.common.CommonProxy}
     */
    @SubscribeEvent
    public void onRegisterEvent(RegisterEvent event) {
//        if (didRunRegistration) return;
//        didRunRegistration = true;

        InfinityElements.init();
        InfinityMaterialIconSet.init();
        InfinityMaterialIconType.init();
        InfinityMaterialFlags.init();
        InfinityMaterials.init();
        InfinityTagPrefix.init();

        InfinityCovers.init();

        InfinityBlocks.init();
        InfinityItems.init();

        InfinityRecipeTypes.init();

        InfinityToolBehaviors.init();

        InfinityMulti.init();
        InfinityMachines.init();

        CustomArmInteractionPoints.init();
    }

    @SubscribeEvent
    public void modifyExistingMaterials(PostMaterialEvent event) {
        InfinityTagPrefix.modifyExistingTagPrefixes();
        InfinityMaterials.modifyMaterials();
    }

    @SubscribeEvent
    public void modifyRecipeTypes(ContentModificationEvent.RecipeType event) {
        InfinityCore.LOGGER.debug("InfinityCore.modifyRecipeTypes()");
        InfinityCore.LOGGER.debug(event.getId().toString());
    }

    @SubscribeEvent
    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {

        });
    }

    @SubscribeEvent
    public void onLoadComplete(FMLLoadCompleteEvent event) {
        InfinityAPI.CRUCIBLES.put(InfinityCrucibleBlock.CrucibleType.FIRECLAY, TFCBlocks.CRUCIBLE);
    }

    @SubscribeEvent
    public void registerCapabilities(RegisterCapabilitiesEvent event) {

    }

    @SubscribeEvent
    public void addBlocksToBlockEntityType(BlockEntityTypeAddBlocksEvent event) {
        // Crucibles
        event.modify(
                TFCBlockEntities.CRUCIBLE.get(),
                InfinityBlocks.ALUMINA_CRUCIBLE.get()
        );
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
