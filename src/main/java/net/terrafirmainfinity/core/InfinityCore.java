package net.terrafirmainfinity.core;

import net.minecraft.world.level.block.state.BlockState;
import net.terrafirmainfinity.core.api.InfinityAPI;
import net.terrafirmainfinity.core.api.capability.recipe.EmberRecipeCapability;
import net.terrafirmainfinity.core.api.capability.recipe.InfinityRecipeCapabilities;
import net.terrafirmainfinity.core.api.recipe.lookup.MapEmberIngredient;
import net.terrafirmainfinity.core.api.sync_system.data_transformers.InfinityValueTransformers;
import net.terrafirmainfinity.core.client.InfinityCoreClient;
import net.terrafirmainfinity.core.common.InfinityBlocks;
import net.terrafirmainfinity.core.common.InfinityItems;
import net.terrafirmainfinity.core.common.InfinityParticles;
import net.terrafirmainfinity.core.common.data.*;
import net.terrafirmainfinity.core.common.data.InfinityCoreDatagen;
import net.terrafirmainfinity.core.common.data.material.InfinityElements;
import net.terrafirmainfinity.core.common.data.material.InfinityMaterialFlags;
import net.terrafirmainfinity.core.common.data.material.InfinityMaterialIconSet;
import net.terrafirmainfinity.core.common.data.material.InfinityMaterials;
import net.terrafirmainfinity.core.common.event.ForgeEventHandler;
import net.terrafirmainfinity.core.common.machine.InfinityMulti;
import net.terrafirmainfinity.core.common.network.packets.OreHighlightPacket;
import net.terrafirmainfinity.core.common.network.packets.OreHighlightVeinPacket;
import net.terrafirmainfinity.core.common.ui.InfinityGuiTextures;
import net.terrafirmainfinity.core.config.InfinityConfig;
import net.terrafirmainfinity.core.embers.blockentity.InfinityFluidExtractorBlockEntity;
import net.terrafirmainfinity.core.integration.create.CustomArmInteractionPoints;
import net.terrafirmainfinity.core.integration.embers.InfinityEmberCapabilities;
import net.terrafirmainfinity.core.integration.kubejs.InfinityRecipeComponents;

import com.gregtechceu.gtceu.api.addon.events.KJSRecipeKeyEvent;
import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.capability.recipe.ItemRecipeCapability;
import com.gregtechceu.gtceu.api.data.chemical.material.event.PostMaterialEvent;
import com.gregtechceu.gtceu.api.events.ContentModificationEvent;
import com.gregtechceu.gtceu.api.recipe.lookup.ingredient.MapIngredientTypeManager;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;
import com.gregtechceu.gtceu.common.mui.GTGuiTextures;
import com.gregtechceu.gtceu.common.mui.GTMuiWidgets;

import net.dries007.tfc.common.blockentities.TFCBlockEntities;
import net.dries007.tfc.common.blocks.TFCBlocks;

import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.Mth;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.fml.event.lifecycle.FMLLoadCompleteEvent;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.capabilities.Capabilities;
import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.BlockEntityTypeAddBlocksEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;
import net.neoforged.neoforge.registries.RegisterEvent;

import com.mojang.logging.LogUtils;
import com.tterrag.registrate.util.entry.BlockEntityEntry;
import org.slf4j.Logger;

@Mod(InfinityCore.MOD_ID)
public class InfinityCore {

    public static final String MOD_ID = "tfinfinity";
    public static final String NAME = "TerraFirmaInfinity";
    public static final Logger LOGGER = LogUtils.getLogger();
    public static GTRegistrate InfinityRegistrate = GTRegistrate.create(MOD_ID);

    public InfinityCore(IEventBus modBus, ModContainer modContainer) {
        InfinityCoreDatagen.init();
        modBus.register(this);
        modContainer.registerConfig(ModConfig.Type.CLIENT, InfinityConfig.CLIENT.spec());
        modContainer.registerConfig(ModConfig.Type.SERVER, InfinityConfig.SERVER.spec());
        InfinityRegistrate.registerEventListeners(modBus);

        NeoForge.EVENT_BUS.register(ForgeEventHandler.class);

        InfinityParticles.init(modBus);
        InfinityValueTransformers.init();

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
                OreHighlightPacket::handle);

        registrar.playToClient(
                OreHighlightVeinPacket.TYPE,
                OreHighlightVeinPacket.CODEC,
                OreHighlightVeinPacket::handle);
    }

    /**
     * GT Registration order: (elements -> material icon sets -> material icon types -> materials -> tag prefixes
     * -> sound entries -> blocks, fluids -> recipe capabilities, conditions, types -> tools, data components,
     * -> items -> machines -> ingredient types).
     * See {@link com.gregtechceu.gtceu.common.CommonProxy}
     */
    @SubscribeEvent
    public void onRegisterEvent(RegisterEvent event) {
        InfinityElements.init();
        InfinityMaterialIconSet.init();
        InfinityMaterialIconType.init();
        InfinityMaterialFlags.init();
        InfinityMaterials.init();
        InfinityTagPrefix.init();

        InfinityCovers.init();
        InfinityCreativeModeTabs.init();

        InfinityBlocks.init();
        InfinityItems.init();

        InfinityBlockEntities.init();

        InfinityRecipeCapabilities.init();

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
        if (event.getId().getNamespace().startsWith("gtceu")) {
            // Arc Furnace: Update IO and UI Layout
            if (event.getId().getPath().endsWith("arc_furnace")) {
                event.getBuilder().setMaxIOSize(4, 9, 1, 1);

                event.getBuilder().UI(builder -> builder
                        .setMachineLayoutGridBuilder(ItemRecipeCapability.CAP, IO.IN, ((machine, layout) -> {
                            int slots = layout.getRecipeType().getMaxInputs(ItemRecipeCapability.CAP);
                            return GTMuiWidgets.createGrid(slots, (int) Mth.sqrt(slots), false, 's');
                        }))
                        .setRecipeViewerLayoutGridBuilder(ItemRecipeCapability.CAP, IO.IN, ((layout) -> {
                            int slots = layout.getRecipeType().getMaxInputs(ItemRecipeCapability.CAP);
                            return GTMuiWidgets.createGrid(slots, (int) Mth.sqrt(slots), false, 's');
                        })));
            }

            // Canner: Update IO
            if (event.getId().getPath().endsWith("canner")) {
                event.getBuilder().setMaxIOSize(3, 2, 1, 1);
            }

            // Cracker: Update IO
            if (event.getId().getPath().endsWith("cracker")) {
                event.getBuilder().setMaxIOSize(2, 1, 2, 2);
            }

            // Electrolyzer: Update IO and UI Layout
            if (event.getId().getPath().endsWith("electrolyzer")) {
                event.getBuilder().setMaxIOSize(4, 3, 1, 3);

                event.getBuilder().UI(builder -> builder.setProgressBar(GTGuiTextures.PROGRESS_EXTRACT)
                        .setMachineLayoutGridBuilder(ItemRecipeCapability.CAP, IO.IN, ((machine, layout) -> {
                            int slots = layout.getRecipeType().getMaxInputs(ItemRecipeCapability.CAP);
                            return GTMuiWidgets.createGrid(slots, (int) Mth.sqrt(slots), false, 's');
                        }))
                        .setRecipeViewerLayoutGridBuilder(ItemRecipeCapability.CAP, IO.IN, ((layout) -> {
                            int slots = layout.getRecipeType().getMaxInputs(ItemRecipeCapability.CAP);
                            return GTMuiWidgets.createGrid(slots, (int) Mth.sqrt(slots), false, 's');
                        }))
                        .setItemSlotsOverlay(IO.IN, 0, 1, InfinityGuiTextures.ELECTRODE_OVERLAY_1)
                        .setItemSlotsOverlay(IO.IN, 2, 3, GTGuiTextures.CANISTER_OVERLAY)
                        .setFluidSlotOverlay(IO.IN, 0, GTGuiTextures.LIGHTNING_OVERLAY_2));
            }

            // Rock Breaker: Update IO
            if (event.getId().getPath().endsWith("rock_breaker")) {
                event.getBuilder().setMaxIOSize(2, 2, 0, 0);
            }

            // Welder: Update UI Layout
            if (event.getId().getPath().endsWith("welder")) {
                event.getBuilder().UI(builder -> builder
                        .setMachineLayoutGridBuilder(ItemRecipeCapability.CAP, IO.IN, ((machine, layout) -> {
                            int slots = layout.getRecipeType().getMaxInputs(ItemRecipeCapability.CAP);
                            return GTMuiWidgets.createGrid(slots, (int) Mth.sqrt(slots), false, 's');
                        }))
                        .setRecipeViewerLayoutGridBuilder(ItemRecipeCapability.CAP, IO.IN, ((layout) -> {
                            int slots = layout.getRecipeType().getMaxInputs(ItemRecipeCapability.CAP);
                            return GTMuiWidgets.createGrid(slots, (int) Mth.sqrt(slots), false, 's');
                        })));
            }
        }
    }

    @SubscribeEvent
    private void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            MapIngredientTypeManager.registerMapIngredient(Double.class, MapEmberIngredient::convertToMapIngredient);
        });
    }

    @SubscribeEvent
    public void onLoadComplete(FMLLoadCompleteEvent event) {
        InfinityAPI.CRUCIBLES.put(InfinityCrucibleBlock.CrucibleType.FIRECLAY, TFCBlocks.CRUCIBLE);
    }

    @SubscribeEvent
    public void registerCapabilities(RegisterCapabilitiesEvent event) {
        InfinityEmberCapabilities.register(event);

        for (BlockEntityEntry<InfinityFluidExtractorBlockEntity> entry : InfinityBlockEntities.INFINITY_FLUID_EXTRACTOR_BE.values()) {
            event.registerBlockEntity(Capabilities.FluidHandler.BLOCK, entry.get(), (blockEntity, side) -> {
                if (side != null) {
                    if (side == blockEntity.getFacing()) {
                        return blockEntity.getInputHandler();
                    } else if (blockEntity.isPowered()) {
                        return blockEntity.getOutputHandler();
                    } else {
                        return blockEntity.getUniversalHandler();
                    }
                }
                return null;
            });
        }
    }

    @SubscribeEvent
    public void addBlocksToBlockEntityType(BlockEntityTypeAddBlocksEvent event) {
        // Crucibles
        event.modify(
                TFCBlockEntities.CRUCIBLE.get(),
                InfinityBlocks.ALUMINA_CRUCIBLE.get());
    }

    @SubscribeEvent
    public void registerRecipeKeys(KJSRecipeKeyEvent event) {
        event.registerKey(EmberRecipeCapability.CAP, InfinityRecipeComponents.EMBER);
    }

    public static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
