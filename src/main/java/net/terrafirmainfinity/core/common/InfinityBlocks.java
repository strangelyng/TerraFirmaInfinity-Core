package net.terrafirmainfinity.core.common;

import net.terrafirmainfinity.core.InfinityCore;
import net.terrafirmainfinity.core.api.InfinityAPI;
import net.terrafirmainfinity.core.common.data.InfinityCreativeModeTabs;
import net.terrafirmainfinity.core.common.data.InfinityCrucibleBlock;
import net.terrafirmainfinity.core.common.data.InfinityTagPrefix;
import net.terrafirmainfinity.core.common.data.block.DamagedCrucibleBlock;
import net.terrafirmainfinity.core.common.data.block.ICrucibleType;
import net.terrafirmainfinity.core.common.data.block.LateriteBlock;
import net.terrafirmainfinity.core.common.data.models.InfinityModels;
import net.terrafirmainfinity.core.embers.InfinityEmberEmitterBlock;
import net.terrafirmainfinity.core.embers.InfinityEmberReceptorBlock;
import net.terrafirmainfinity.core.embers.InfinityFluidExtractorBlock;
import net.terrafirmainfinity.core.utils.lang.InfinityFormatting;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTCEuAPI;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.block.ICoilType;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.common.block.CoilBlock;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.models.GTModels;
import com.gregtechceu.gtceu.data.recipe.CustomTags;

import net.dries007.tfc.TerraFirmaCraft;
import net.dries007.tfc.client.TFCSounds;
import net.dries007.tfc.common.TFCTags;
import net.dries007.tfc.common.blockentities.CrucibleBlockEntity;
import net.dries007.tfc.common.blockentities.TFCBlockEntities;
import net.dries007.tfc.common.blocks.ExtendedBlock;
import net.dries007.tfc.common.blocks.ExtendedProperties;
import net.dries007.tfc.common.blocks.TFCBlocks;
import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.common.blocks.soil.ConnectedGrassBlock;
import net.dries007.tfc.common.component.TFCComponents;
import net.dries007.tfc.common.items.TooltipBlockItem;
import net.dries007.tfc.util.loot.ApplyStackSizeFunction;

import net.minecraft.client.renderer.RenderType;
import net.minecraft.core.component.DataComponents;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.CopyComponentsFunction;
import net.minecraft.world.level.storage.loot.providers.number.ConstantValue;
import net.neoforged.neoforge.common.Tags;

import com.eerussianguy.beneath.common.items.BeneathItems;
import com.rekindled.embers.Embers;
import com.rekindled.embers.RegistryManager;
import com.rekindled.embers.datagen.EmbersBlockTags;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.util.entry.BlockEntry;
import com.tterrag.registrate.util.nullness.NonNullBiConsumer;
import it.unimi.dsi.fastutil.ints.Int2ObjectOpenHashMap;

import java.util.Locale;
import java.util.Map;

import static net.terrafirmainfinity.core.InfinityCore.InfinityRegistrate;

@SuppressWarnings("unused")
public class InfinityBlocks {

    static {
        InfinityRegistrate.creativeModeTab(() -> InfinityCreativeModeTabs.INFINITY_CORE);
    }

    public static final BlockEntry<Block> HERMETIC_CASING_ULV = createCasingBlock("ulv_hermetic_casing",
            "Basic Hermetic Casing",
            GTModels.createHermeticCasingModel(GTValues.VN[GTValues.ULV].toLowerCase(Locale.ROOT)));

    // Machine Casing Blocks
    public static final BlockEntry<Block> CASING_STEEL_BRICKS = createCasingBlock("hp_steam_machine_casing",
            "High Pressure Steam Machine Casing",
            InfinityCore.id("block/casings/solid/machine_casing_steel_plated_bricks"));

    public static final BlockEntry<Block> CASING_LEAD_BRICKS = createCasingBlock("dwarven_machine_casing",
            "Dwarven Machine Casing",
            InfinityCore.id("block/casings/solid/machine_casing_lead_plated_bricks"));

    public static final BlockEntry<Block> LEAD_BRICKS_HULL = createCasingBlock("lead_brick_casing",
            "Bricked Lead Casing",
            InfinityModels.createDwarvenCasingModel("bricked_lead"));

    public static final BlockEntry<Block> LEAD_HULL = createCasingBlock("lead_machine_casing",
            "Lead Machine Casing",
            InfinityModels.createDwarvenCasingModel("lead"));

    public static final BlockEntry<Block> CASING_LEAD_PIPE = createCasingBlock("lead_pipe_casing",
            "Lead Pipe Casing",
            InfinityCore.id("block/casings/pipe/machine_casing_pipe_lead"));

    public static final BlockEntry<Block> CASING_STAINLESS_STEEL_PIPE = createCasingBlock("stainless_steel_pipe_casing",
            "Stainless Steel Pipe Casing",
            InfinityCore.id("block/casings/pipe/machine_casing_pipe_stainless_steel"));

    public static final BlockEntry<Block> ELECTRODE_ASSEMBLY = createCasingBlock("electrode_assembly",
            "Electrode Assembly",
            InfinityModels.cubeColumn(
                    InfinityCore.id("block/casings/unique/electrode_assembly"),
                    GTCEu.id("block/casings/solid/machine_casing_solid_steel")));

    public static final BlockEntry<Block> INDUCTION_COIL_ASSEMBLY = createCasingBlock("induction_coil_assembly",
            "Induction Coil Assembly",
            InfinityModels.cubeColumn(
                    InfinityCore.id("block/casings/unique/induction_coil_side"),
                    InfinityCore.id("block/casings/unique/induction_coil_top")));

    public static final BlockEntry<Block> INDUCTION_COIL_DAMAGED = createCasingBlock("damaged_induction_coil_assembly",
            "Damaged Induction Coil Assembly",
            InfinityModels.cubeColumn(
                    InfinityCore.id("block/casings/unique/induction_coil_damaged"),
                    InfinityCore.id("block/casings/unique/induction_coil_top")));

    private static BlockEntry<Block> createCasingBlock(String name, String lang, ResourceLocation texture) {
        return InfinityRegistrate
                .block(name, Block::new)
                .lang(lang)
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .properties(p -> p.isValidSpawn((state, level, pos, value) -> false))
                .addLayer(() -> RenderType::cutoutMipped)
                .exBlockstate(GTModels.cubeAllModel(texture))
                .tag(CustomTags.MINEABLE_WITH_CONFIG_VALID_PICKAXE_WRENCH)
                .item(BlockItem::new)
                .build()
                .register();
    }

    private static BlockEntry<Block> createCasingBlock(String name, String lang,
                                                       NonNullBiConsumer<DataGenContext<Block, Block>, RegistrateBlockstateProvider> modelProvider) {
        return InfinityRegistrate
                .block(name, Block::new)
                .lang(lang)
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .properties(p -> p.isValidSpawn((state, level, pos, value) -> false))
                .addLayer(() -> RenderType::cutoutMipped)
                .blockstate(modelProvider)
                .tag(CustomTags.MINEABLE_WITH_CONFIG_VALID_PICKAXE_WRENCH)
                .item(BlockItem::new)
                .build()
                .register();
    }

    // Coils
    private static BlockEntry<CoilBlock> createCoilBlock(ICoilType coilType, String lang) {
        BlockEntry<CoilBlock> coilBlock = InfinityRegistrate
                .block("%s_coil_block".formatted(coilType.getName()), p -> new CoilBlock(p, coilType))
                .lang(lang)
                .initialProperties(() -> Blocks.IRON_BLOCK)
                .addLayer(() -> RenderType::cutoutMipped)
                .blockstate(GTModels.createCoilModel(coilType))
                .tag(CustomTags.MINEABLE_WITH_CONFIG_VALID_PICKAXE_WRENCH)
                .item(BlockItem::new)
                .build()
                .register();
        GTCEuAPI.HEATING_COILS.put(coilType, coilBlock);
        return coilBlock;
    }

    // Crucibles
    public static final BlockEntry<InfinityCrucibleBlock> ALUMINA_CRUCIBLE = createCrucibleBlock(
            InfinityCrucibleBlock.CrucibleType.ALUMINA, "Alumina Crucible");

    public static final BlockEntry<DamagedCrucibleBlock> DAMAGED_FIRECLAY_CRUCIBLE = createDamagedCrucibleBlock(
            InfinityCrucibleBlock.CrucibleType.FIRECLAY, "Damaged Fire Clay Crucible");

    public static final BlockEntry<DamagedCrucibleBlock> DAMAGED_ALUMINA_CRUCIBLE = createDamagedCrucibleBlock(
            InfinityCrucibleBlock.CrucibleType.ALUMINA, "Damaged Alumina Crucible");

    private static BlockEntry<InfinityCrucibleBlock> createCrucibleBlock(ICrucibleType crucibleType, String lang) {
        BlockEntry<InfinityCrucibleBlock> crucibleBlock = InfinityRegistrate
                .block("%s_crucible".formatted(crucibleType.getName()), p -> new InfinityCrucibleBlock(ExtendedProperties.of()
                        .mapColor(MapColor.METAL)
                        .strength(3)
                        .sound(SoundType.METAL)
                        .blockEntity(TFCBlockEntities.CRUCIBLE)
                        .serverTicks(CrucibleBlockEntity::serverTick),
                        crucibleType))
                .lang(lang)
                .initialProperties(TFCBlocks.CRUCIBLE::get)
                .loot((table, block) -> table.add(block, LootTable.lootTable()
                        .withPool(table.applyExplosionCondition(
                                block,
                                LootPool.lootPool()
                                        .setRolls(ConstantValue.exactly(1.0F))
                                        .add(
                                                LootItem.lootTableItem(block)
                                                        .apply(
                                                                CopyComponentsFunction
                                                                        .copyComponents(CopyComponentsFunction.Source.BLOCK_ENTITY)
                                                                        .include(DataComponents.CUSTOM_NAME)
                                                                        .include(TFCComponents.CRUCIBLE.get()))
                                                        .apply(
                                                                ApplyStackSizeFunction.simpleBuilder(ApplyStackSizeFunction::new)))))))
                .addLayer(() -> RenderType::cutoutMipped)
                .tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .tag(TFCTags.Blocks.THERMOMETER_READABLE, TFCTags.Blocks.CHARCOAL_FORGE_INVISIBLE)
                .blockstate(InfinityModels.createCrucibleModel(crucibleType))
                .item(TooltipBlockItem::new)
                .tag(TFCTags.Items.MINECART_HOLDABLE)
                .build()
                .register();
        InfinityAPI.CRUCIBLES.put(crucibleType, crucibleBlock);
        return crucibleBlock;
    }

    private static BlockEntry<DamagedCrucibleBlock> createDamagedCrucibleBlock(ICrucibleType crucibleType, String lang) {
        BlockEntry<DamagedCrucibleBlock> damagedCrucibleBlock = InfinityRegistrate
                .block("damaged_%s_crucible".formatted(crucibleType.getName()), DamagedCrucibleBlock::new)
                .lang(lang)
                .initialProperties(TFCBlocks.CRUCIBLE::get)
                .addLayer(() -> RenderType::cutoutMipped)
                .tag(BlockTags.MINEABLE_WITH_PICKAXE)
                .tag(Tags.Blocks.HIDDEN_FROM_RECIPE_VIEWERS)
                .blockstate(InfinityModels.createDamagedCrucibleModel(crucibleType))
                .item(BlockItem::new)
                .build()
                .register();
        InfinityAPI.DAMAGED_CRUCIBLES.put(crucibleType, damagedCrucibleBlock);
        return damagedCrucibleBlock;
    }

    // Embers
    public static final int MAX_EMBER_TIER = GTValues.EV;
    public static final Map<Integer, BlockEntry<InfinityEmberEmitterBlock>> EMBER_EMITTER_BLOCKS = registerEmberEmitters();
    public static final Map<Integer, BlockEntry<InfinityEmberReceptorBlock>> EMBER_RECEPTOR_BLOCKS = registerEmberReceptors();
    public static final Map<Integer, BlockEntry<InfinityFluidExtractorBlock>> FLUID_DISTRIBUTOR_BLOCKS = registerFluidDistributors();

    private static Map<Integer, BlockEntry<InfinityEmberEmitterBlock>> registerEmberEmitters() {
        Map<Integer, BlockEntry<InfinityEmberEmitterBlock>> emitters = new Int2ObjectOpenHashMap<>();
        for (int i = 0; i <= MAX_EMBER_TIER; i++) {
            final int tier = i;
            final String key = (i == 0 ? "steam" : GTValues.VN[i].toLowerCase(Locale.ROOT));
            final String tierName = (i == 0 ? "Steam" : GTValues.VN[i]);
            emitters.put(i, InfinityRegistrate.block(key + "_ember_emitter", p -> new InfinityEmberEmitterBlock(p, tier))
                    .lang(tierName + " Ember Emitter")
                    .initialProperties(RegistryManager.EMBER_EMITTER::get)
                    .exBlockstate(InfinityModels.createEmberEmitterModel(key))
                    .tag(BlockTags.MINEABLE_WITH_PICKAXE)
                    .item(BlockItem::new)
                    .build()
                    .register());
        }
        return emitters;
    }

    private static Map<Integer, BlockEntry<InfinityEmberReceptorBlock>> registerEmberReceptors() {
        Map<Integer, BlockEntry<InfinityEmberReceptorBlock>> receptors = new Int2ObjectOpenHashMap<>();
        for (int i = 0; i <= MAX_EMBER_TIER; i++) {
            final int tier = i;
            final String key = (i == 0 ? "steam" : GTValues.VN[i].toLowerCase(Locale.ROOT));
            final String tierName = (i == 0 ? "Steam" : GTValues.VN[i]);
            receptors.put(i, InfinityRegistrate.block(key + "_ember_receptor", p -> new InfinityEmberReceptorBlock(p, tier))
                    .lang(tierName + " Ember Receptor")
                    .initialProperties(RegistryManager.EMBER_RECEIVER::get)
                    .exBlockstate((ctx, prov) -> prov.directionalBlock(ctx.getEntry(),
                            prov.models()
                                    .withExistingParent("block/" + ctx.getName(),
                                            ResourceLocation.fromNamespaceAndPath(Embers.MODID, "block/ember_receiver"))
                                    .texture("0", InfinityCore.id("block/puff_tex_" + key))
                                    .texture("particle", InfinityCore.id("block/puff_tex_" + key))))
                    .tag(BlockTags.MINEABLE_WITH_PICKAXE)
                    .item(BlockItem::new)
                    .build()
                    .register());
        }
        return receptors;
    }

    private static Map<Integer, BlockEntry<InfinityFluidExtractorBlock>> registerFluidDistributors() {
        Map<Integer, BlockEntry<InfinityFluidExtractorBlock>> extractors = new Int2ObjectOpenHashMap<>();
        for (int i = 0; i <= MAX_EMBER_TIER; i++) {
            final int tier = i;
            final String key = GTValues.VN[i].toLowerCase(Locale.ROOT);
            final String tierName = (i == 0 ? "Steam" : GTValues.VN[i]);
            extractors.put(i,
                    InfinityRegistrate
                            .block(key + "_fluid_distributor", p -> new InfinityFluidExtractorBlock(p, tier))
                            .lang(tierName + " Fluid Distributor")
                            .initialProperties(RegistryManager.FLUID_EXTRACTOR::get)
                            .blockstate(InfinityModels.createFluidDistributorModel(key))
                            .tag(CustomTags.MINEABLE_WITH_CONFIG_VALID_PICKAXE_WRENCH)
                            .tag(EmbersBlockTags.FLUID_PIPE_CONNECTION)
                            .tag(EmbersBlockTags.FLUID_PIPE_CONNECTION_TOGGLEABLE)
                            .item(BlockItem::new)
                            .build()
                            .register());
        }
        return extractors;
    }

    // Laterites
    public static final BlockEntry<LateriteBlock> BAUXITE_SOIL = createLateriteDirtBlock("bauxite", MapColor.TERRACOTTA_PINK);
    public static final BlockEntry<ConnectedGrassBlock> BAUXITE_GRASS = createLateriteGrassBlock("bauxite", BAUXITE_SOIL);

    public static final BlockEntry<LateriteBlock> GARNIERITE_SOIL = createLateriteDirtBlock("garnierite", MapColor.COLOR_GREEN);
    public static final BlockEntry<ConnectedGrassBlock> GARNIERITE_GRASS = createLateriteGrassBlock("garnierite", GARNIERITE_SOIL);

    public static final BlockEntry<LateriteBlock> LIMONITE_SOIL = createLateriteDirtBlock("limonite", MapColor.TERRACOTTA_YELLOW);
    public static final BlockEntry<ConnectedGrassBlock> LIMONITE_GRASS = createLateriteGrassBlock("limonite", LIMONITE_SOIL);

    private static BlockEntry<LateriteBlock> createLateriteDirtBlock(String material, MapColor color) {
        return InfinityRegistrate
                .block("laterite/" + material,
                        p -> new LateriteBlock(BlockBehaviour.Properties.of().mapColor(color).strength(3.0F).sound(SoundType.GRAVEL),
                                () -> BuiltInRegistries.BLOCK.get(InfinityCore.id("laterite/" + material + "_grass"))))
                .lang("Laterite " + InfinityFormatting.capitalize(material))
                .blockstate((ctx, prov) -> prov.simpleBlock(ctx.get(), prov.models().cubeAll("block/" + ctx.getName(),
                        InfinityCore.id("block/" + ctx.getName()))))
                .tag(BlockTags.MINEABLE_WITH_SHOVEL, TFCTags.Blocks.CAN_LANDSLIDE,
                        TFCTags.Blocks.GRASS_PLANTABLE_ON, TFCTags.Blocks.BUSH_PLANTABLE_ON, TFCTags.Blocks.DRY_PLANT_PLANTABLE_ON,
                        TFCTags.Blocks.SPREADING_FRUIT_GROWS_ON)
                .item(BlockItem::new)
                .model((ctx, prov) -> prov.withExistingParent("item/" + ctx.getName(), InfinityCore.id("block/" + ctx.getName())))
                .build().register();
    }

    private static BlockEntry<ConnectedGrassBlock> createLateriteGrassBlock(String material, BlockEntry<? extends Block> dirtBlock) {
        return InfinityRegistrate
                .block("laterite/" + material + "_grass",
                        p -> new ConnectedGrassBlock(
                                BlockBehaviour.Properties.of().mapColor(MapColor.GRASS).randomTicks().strength(3.0F).sound(SoundType.GRASS),
                                dirtBlock, null, null))
                .lang("Laterite " + InfinityFormatting.capitalize(material) + " Grass")
                .blockstate(InfinityModels.createTFCConnectedGrassModel())
                .addLayer(() -> RenderType::cutoutMipped)
                .tag(BlockTags.MINEABLE_WITH_SHOVEL, TFCTags.Blocks.CAN_LANDSLIDE,
                        TFCTags.Blocks.GRASS_PLANTABLE_ON, TFCTags.Blocks.BUSH_PLANTABLE_ON, TFCTags.Blocks.DRY_PLANT_PLANTABLE_ON,
                        TFCTags.Blocks.SPREADING_FRUIT_GROWS_ON)
                .loot((ctx, prov) -> ctx.dropOther(prov, dirtBlock))
                .item(BlockItem::new)
                .model((ctx, prov) -> prov
                        .withExistingParent("item/" + ctx.getName(),
                                ResourceLocation.fromNamespaceAndPath(TerraFirmaCraft.MOD_ID, "item/grass_inv"))
                        .texture("block", InfinityCore.id("block/" + ctx.getName().replace("_grass", ""))))
                .build().register();
    }

    // Ore Blocks
    public static BlockEntry<ExtendedBlock> ANTHRACITE = InfinityRegistrate
            .block("anthracite",
                    p -> new ExtendedBlock(ExtendedProperties.of().mapColor(MapColor.TERRACOTTA_BLACK).strength(6.0F)
                            .sound(TFCSounds.CHARCOAL).requiresCorrectToolForDrops().flammable(5, 120)))
            .tag(BlockTags.MINEABLE_WITH_PICKAXE, Tags.Blocks.ORES)
            .loot((ctx, prov) -> ctx.dropOther(prov, BeneathItems.CURSECOAL))
            .item(BlockItem::new)
            .build().register();

    // Cobble Replacement
    public static void init() {
        reinitializeCobbleReplacements();
    }

    private static void reinitializeCobbleReplacements() {
        GTBlocks.COBBLE_BLOCKS.clear();

        GTBlocks.COBBLE_BLOCKS.put(TagPrefix.oreGranite,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.GRANITE).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(TagPrefix.oreDiorite,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.DIORITE).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(TagPrefix.oreAndesite,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.ANDESITE).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(TagPrefix.oreMarble,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.MARBLE).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(TagPrefix.oreTuff,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.TUFF).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(TagPrefix.oreBasalt,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.BASALT).get(Rock.BlockType.COBBLE).get().defaultBlockState());

        GTBlocks.COBBLE_BLOCKS.put(InfinityTagPrefix.oreGabbro,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.GABBRO).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(InfinityTagPrefix.oreShale,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.SHALE).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(InfinityTagPrefix.oreClaystone,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.CLAYSTONE).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(InfinityTagPrefix.oreLimestone,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.LIMESTONE).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(InfinityTagPrefix.oreConglomerate,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.CONGLOMERATE).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(InfinityTagPrefix.oreDolomite,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.DOLOMITE).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(InfinityTagPrefix.oreChert,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.CHERT).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(InfinityTagPrefix.oreChalk,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.CHALK).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(InfinityTagPrefix.oreRhyolite,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.RHYOLITE).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(InfinityTagPrefix.oreDacite,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.DACITE).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(InfinityTagPrefix.oreQuartzite,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.QUARTZITE).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(InfinityTagPrefix.oreSlate,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.SLATE).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(InfinityTagPrefix.orePhyllite,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.PHYLLITE).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(InfinityTagPrefix.oreSchist,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.SCHIST).get(Rock.BlockType.COBBLE).get().defaultBlockState());
        GTBlocks.COBBLE_BLOCKS.put(InfinityTagPrefix.oreGneiss,
                () -> TFCBlocks.ROCK_BLOCKS.get(Rock.GNEISS).get(Rock.BlockType.COBBLE).get().defaultBlockState());
    }
}
