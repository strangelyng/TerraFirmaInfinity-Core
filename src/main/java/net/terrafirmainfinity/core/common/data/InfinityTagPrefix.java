package net.terrafirmainfinity.core.common.data;

import net.terrafirmainfinity.core.common.data.item.InfinityToolTypes;
import net.terrafirmainfinity.core.common.data.material.InfinityMaterialFlags;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialIconType;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.events.ContentModificationEvent;
import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.api.registry.registrate.entry.MaterialRegistryEntry;
import com.gregtechceu.gtceu.api.registry.registrate.entry.TagPrefixEntry;
import com.gregtechceu.gtceu.common.data.GTMaterials;

import net.dries007.tfc.common.blocks.rock.Rock;
import net.dries007.tfc.common.blocks.soil.SandBlockType;
import net.dries007.tfc.util.Helpers;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;

import java.util.Locale;
import java.util.function.Predicate;
import java.util.function.Supplier;

import static com.gregtechceu.gtceu.api.data.tag.TagPrefix.Conditions.*;
import static net.terrafirmainfinity.core.InfinityCore.InfinityRegistrate;
import static net.terrafirmainfinity.core.common.data.material.InfinityMaterials.*;

public class InfinityTagPrefix {

    public static final Predicate<Material> hasElectrodeProperty = mat -> mat.hasProperty(InfinityPropertyKeys.ELECTRODE);

    /** TFC Items */
    public static final TagPrefixEntry ingotDouble = InfinityRegistrate.tagPrefix("ingot_double")
            .idPattern("%s_double_ingot")
            .defaultTagPath("double_ingots/%s")
            .unformattedTagPath("double_ingots")
            .lang("%s Double Ingot")
            .materialAmount(GTValues.M * 2)
            .materialIconType(MaterialIconType.ingotDouble)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasIngotProperty.and(
                    mat -> mat.hasFlag(InfinityMaterialFlags.GENERATE_DOUBLE_INGOT)))
            .register();

    public static final TagPrefixEntry oreSmall = InfinityRegistrate.tagPrefix("small_ore")
            .materialAmount(GTValues.M / 9)
            .materialIconType(MaterialIconType.oreSmall)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry poorRawOre = InfinityRegistrate.tagPrefix("poor_raw_ore")
            .idPattern("poor_raw_%s")
            .defaultTagPath("poor_raw_materials/%s")
            .unformattedTagPath("poor_raw_materials")
            .lang("Poor Raw %s")
            .materialIconType(InfinityMaterialIconType.poorRawOre)
            .unificationEnabled(true)
            .generateItem(true)
            .generationCondition(hasOreProperty)
            .register();

    public static final TagPrefixEntry richRawOre = InfinityRegistrate.tagPrefix("rich_raw_ore")
            .idPattern("rich_raw_%s")
            .defaultTagPath("rich_raw_materials/%s")
            .unformattedTagPath("rich_raw_materials")
            .lang("Rich Raw %s")
            .materialIconType(InfinityMaterialIconType.richRawOre)
            .unificationEnabled(true)
            .generateItem(true)
            .generationCondition(hasOreProperty)
            .register();

    /** TFC Tool Heads */
    public static final TagPrefixEntry toolHeadPickaxe = InfinityRegistrate.tagPrefix("pickaxe_head")
            .lang("%s Pickaxe Head")
            .materialAmount(GTValues.M)
            .materialIconType(MaterialIconType.toolHeadPickaxe)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasToolProperty.and(
                    mat -> mat.getProperty(PropertyKey.TOOL).hasType(GTToolType.PICKAXE)))
            .register();

    // TODO: Propick

    public static final TagPrefixEntry toolHeadAxe = InfinityRegistrate.tagPrefix("axe_head")
            .lang("%s Axe Head")
            .materialAmount(GTValues.M)
            .materialIconType(MaterialIconType.toolHeadAxe)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasToolProperty.and(
                    mat -> mat.getProperty(PropertyKey.TOOL).hasType(GTToolType.AXE)))
            .register();

    public static final TagPrefixEntry toolHeadShovel = InfinityRegistrate.tagPrefix("shovel_head")
            .lang("%s Shovel Head")
            .materialAmount(GTValues.M)
            .materialIconType(MaterialIconType.toolHeadShovel)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasToolProperty.and(
                    mat -> mat.getProperty(PropertyKey.TOOL).hasType(GTToolType.SHOVEL)))
            .register();

    public static final TagPrefixEntry toolHeadHoe = InfinityRegistrate.tagPrefix("hoe_head")
            .lang("%s Hoe Head")
            .materialAmount(GTValues.M)
            .materialIconType(MaterialIconType.toolHeadHoe)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasToolProperty.and(
                    mat -> mat.getProperty(PropertyKey.TOOL).hasType(GTToolType.HOE)))
            .register();

    public static final TagPrefixEntry toolHeadChisel = InfinityRegistrate.tagPrefix("chisel_head")
            .lang("%s Chisel Head")
            .materialAmount(GTValues.M)
            .materialIconType(InfinityMaterialIconType.toolHeadChisel)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasToolProperty.and(
                    mat -> mat.getProperty(PropertyKey.TOOL).hasType(InfinityToolTypes.CHISEL)))
            .register();

    public static final TagPrefixEntry toolHeadHammer = InfinityRegistrate.tagPrefix("hammer_head")
            .lang("%s Hammer Head")
            .materialAmount(GTValues.M)
            .materialIconType(MaterialIconType.toolHeadHammer)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasToolProperty.and(
                    mat -> mat.getProperty(PropertyKey.TOOL).hasType(GTToolType.HARD_HAMMER)))
            .register();

    public static final TagPrefixEntry toolHeadSaw = InfinityRegistrate.tagPrefix("saw_blade")
            .lang("%s Saw Blade")
            .materialAmount(GTValues.M)
            .materialIconType(MaterialIconType.toolHeadSaw)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasNoCraftingToolProperty.and(
                    mat -> mat.getProperty(PropertyKey.TOOL).hasType(GTToolType.SAW)))
            .register();

    public static final TagPrefixEntry toolHeadKnife = InfinityRegistrate.tagPrefix("knife_blade")
            .lang("%s Knife Blade")
            .materialAmount(GTValues.M)
            .materialIconType(InfinityMaterialIconType.toolHeadKnife)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasToolProperty.and(
                    mat -> mat.getProperty(PropertyKey.TOOL).hasType(GTToolType.KNIFE)))
            .register();

    public static final TagPrefixEntry toolHeadScythe = InfinityRegistrate.tagPrefix("scythe_blade")
            .lang("%s Scythe Blade")
            .materialAmount(GTValues.M * 2)
            .materialIconType(MaterialIconType.toolHeadScythe)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasToolProperty.and(
                    mat -> mat.getProperty(PropertyKey.TOOL).hasType(GTToolType.SCYTHE)))
            .register();

    // TODO: Javelin

    public static final TagPrefixEntry toolHeadSword = InfinityRegistrate.tagPrefix("sword_blade")
            .lang("%s Sword Blade")
            .materialAmount(GTValues.M * 2)
            .materialIconType(MaterialIconType.toolHeadSword)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasToolProperty.and(
                    mat -> mat.getProperty(PropertyKey.TOOL).hasType(GTToolType.SWORD)))
            .register();

    public static final TagPrefixEntry toolHeadMace = InfinityRegistrate.tagPrefix("mace_head")
            .lang("%s Mace Head")
            .materialAmount(GTValues.M * 2)
            .materialIconType(InfinityMaterialIconType.toolHeadMace)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasToolProperty.and(
                    mat -> mat.getProperty(PropertyKey.TOOL).hasType(InfinityToolTypes.MACE)))
            .register();

    // TODO: Fish Hook

    /** Missing GT Tool Heads */
    public static final TagPrefixEntry toolHeadFile = InfinityRegistrate.tagPrefix("file_head")
            .lang("%s File Head")
            .materialAmount(GTValues.M)
            .materialIconType(MaterialIconType.toolHeadFile)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasNoCraftingToolProperty.and(
                    mat -> mat.getProperty(PropertyKey.TOOL).hasType(GTToolType.FILE)))
            .register();

    public static final TagPrefixEntry toolHeadMiningHammer = InfinityRegistrate.tagPrefix("mining_hammer_head")
            .lang("%s Mining Hammer Head")
            .materialAmount(GTValues.M * 2)
            .materialIconType(InfinityMaterialIconType.toolHeadMiningHammer)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasToolProperty.and(
                    mat -> mat.getProperty(PropertyKey.TOOL).hasType(GTToolType.MINING_HAMMER)))
            .register();

    public static final TagPrefixEntry toolHeadSpade = InfinityRegistrate.tagPrefix("spade_head")
            .lang("%s Spade Head")
            .materialAmount(GTValues.M * 2)
            .materialIconType(InfinityMaterialIconType.toolHeadSpade)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasToolProperty.and(
                    mat -> mat.getProperty(PropertyKey.TOOL).hasType(GTToolType.SPADE)))
            .register();

    public static final TagPrefixEntry toolHeadButcheryKnife = InfinityRegistrate.tagPrefix("butchery_knife_blade")
            .lang("%s Butchery Knife Blade")
            .materialAmount(GTValues.M)
            .materialIconType(InfinityMaterialIconType.toolHeadButcheryKnife)
            .unificationEnabled(true)
            .enableRecycling()
            .generateItem(true)
            .generationCondition(hasToolProperty.and(
                    mat -> mat.getProperty(PropertyKey.TOOL).hasType(GTToolType.BUTCHERY_KNIFE)))
            .register();

    // Additional TFC Items

    public static final TagPrefixEntry anvil = InfinityRegistrate.tagPrefix("anvil")
            .materialAmount(GTValues.M * 14)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry bars = InfinityRegistrate.tagPrefix("bars")
            .materialAmount(GTValues.M / 4)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry bell = InfinityRegistrate.tagPrefix("bell")
            .materialAmount(GTValues.M)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry chain = InfinityRegistrate.tagPrefix("chain")
            .defaultTagPath("chains/%s")
            .unformattedTagPath("chains")
            .materialAmount(GTValues.M / 16)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry lamp = InfinityRegistrate.tagPrefix("lamp")
            .materialAmount(GTValues.M)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry lampUnfinished = InfinityRegistrate.tagPrefix("lamp_unfinished")
            .materialAmount(GTValues.M)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateItem(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry trapdoor = InfinityRegistrate.tagPrefix("trapdoor")
            .materialAmount(GTValues.M)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry grate = InfinityRegistrate.tagPrefix("grate")
            .materialAmount(GTValues.M)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry grateExposed = InfinityRegistrate.tagPrefix("exposed_grate")
            .materialAmount(GTValues.M)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry grateWeathered = InfinityRegistrate.tagPrefix("weathered_grate")
            .materialAmount(GTValues.M)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry grateOxidized = InfinityRegistrate.tagPrefix("oxidized_grate")
            .materialAmount(GTValues.M)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry blockPlated = InfinityRegistrate.tagPrefix("plated_block")
            .materialAmount(GTValues.M)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry blockPlatedExposed = InfinityRegistrate.tagPrefix("exposed_plated_block")
            .materialAmount(GTValues.M)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry blockPlatedWeathered = InfinityRegistrate.tagPrefix("weathered_plated_block")
            .materialAmount(GTValues.M)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry blockPlatedOxidized = InfinityRegistrate.tagPrefix("oxidized_plated_block")
            .materialAmount(GTValues.M)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry slabPlated = InfinityRegistrate.tagPrefix("plated_slab")
            .materialAmount(GTValues.M / 2)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry slabPlatedExposed = InfinityRegistrate.tagPrefix("exposed_plated_slab")
            .materialAmount(GTValues.M / 2)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry slabPlatedWeathered = InfinityRegistrate.tagPrefix("weathered_plated_slab")
            .materialAmount(GTValues.M / 2)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry slabPlatedOxidized = InfinityRegistrate.tagPrefix("oxidized_plated_slab")
            .materialAmount(GTValues.M / 2)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry stairsPlated = InfinityRegistrate.tagPrefix("plated_stairs")
            .materialAmount((GTValues.M * 3) / 4)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry stairsPlatedExposed = InfinityRegistrate.tagPrefix("exposed_plated_stairs")
            .materialAmount((GTValues.M * 3) / 4)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry stairsPlatedWeathered = InfinityRegistrate.tagPrefix("weathered_plated_stairs")
            .materialAmount((GTValues.M * 3) / 4)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    public static final TagPrefixEntry stairsPlatedOxidized = InfinityRegistrate.tagPrefix("oxidized_plated_stairs")
            .materialAmount((GTValues.M * 3) / 4)
            .materialIconType(InfinityMaterialIconType.empty)
            .unificationEnabled(true)
            .generateBlock(true)
            .generationCondition(mat -> false)
            .register();

    /** Embers Items */
    public static final TagPrefixEntry aspectus = InfinityRegistrate.tagPrefix("aspectus")
            .materialAmount(GTValues.M)
            .materialIconType(InfinityMaterialIconType.aspectus)
            .unificationEnabled(true)
            .generateItem(true)
            .generationCondition(mat -> mat.hasFlag(InfinityMaterialFlags.GENERATE_ASPECTUS))
            .register();

    public static void modifyGTTagPrefixes(ContentModificationEvent.TagPrefix event) {
        if (event.getId().getNamespace().startsWith("gtceu")) {
            if (event.getId().getPath().endsWith("turbine_blade")) {
                event.getBuilder().defaultTagPath("turbine_blades/%s", false)
                        .unformattedTagPath("turbine_blades", false);
            } else if (event.getId().getPath().endsWith("pipe_tiny_fluid")) {
                event.getBuilder().defaultTagPath("tiny_fluid_pipes/%s", false)
                        .unformattedTagPath("tiny_fluid_pipes", false);
            } else if (event.getId().getPath().endsWith("pipe_small_fluid")) {
                event.getBuilder().defaultTagPath("small_fluid_pipes/%s", false)
                        .unformattedTagPath("small_fluid_pipes", false);
            } else if (event.getId().getPath().endsWith("pipe_normal_fluid")) {
                event.getBuilder().defaultTagPath("normal_fluid_pipes/%s", false)
                        .unformattedTagPath("normal_fluid_pipes", false);
            } else if (event.getId().getPath().endsWith("pipe_large_fluid")) {
                event.getBuilder().defaultTagPath("large_fluid_pipes/%s", false)
                        .unformattedTagPath("large_fluid_pipes", false);
            } else if (event.getId().getPath().endsWith("pipe_huge_fluid")) {
                event.getBuilder().defaultTagPath("huge_fluid_pipes/%s", false)
                        .unformattedTagPath("huge_fluid_pipes", false);
            } else if (event.getId().getPath().endsWith("pipe_quadruple_fluid")) {
                event.getBuilder().defaultTagPath("quadruple_fluid_pipes/%s", false)
                        .unformattedTagPath("quadruple_fluid_pipes", false);
            } else if (event.getId().getPath().endsWith("pipe_nonuple_fluid")) {
                event.getBuilder().defaultTagPath("nonuple_fluid_pipes/%s", false)
                        .unformattedTagPath("nonuple_fluid_pipes", false);
            } else if (event.getId().getPath().endsWith("pipe_small_item")) {
                event.getBuilder().defaultTagPath("small_item_pipes/%s", false)
                        .unformattedTagPath("small_item_pipes", false);
            } else if (event.getId().getPath().endsWith("pipe_normal_item")) {
                event.getBuilder().defaultTagPath("normal_item_pipes/%s", false)
                        .unformattedTagPath("normal_item_pipes", false);
            } else if (event.getId().getPath().endsWith("pipe_large_item")) {
                event.getBuilder().defaultTagPath("large_item_pipes/%s", false)
                        .unformattedTagPath("large_item_pipes", false);
            } else if (event.getId().getPath().endsWith("pipe_huge_item")) {
                event.getBuilder().defaultTagPath("huge_item_pipes/%s", false)
                        .unformattedTagPath("huge_item_pipes", false);
            } else if (event.getId().getPath().endsWith("pipe_small_restrictive")) {
                event.getBuilder().defaultTagPath("small_restrictive_pipes/%s", false)
                        .unformattedTagPath("small_restrictive_pipes", false);
            } else if (event.getId().getPath().endsWith("pipe_normal_restrictive")) {
                event.getBuilder().defaultTagPath("normal_restrictive_pipes/%s", false)
                        .unformattedTagPath("normal_restrictive_pipes", false);
            } else if (event.getId().getPath().endsWith("pipe_large_restrictive")) {
                event.getBuilder().defaultTagPath("large_restrictive_pipes/%s", false)
                        .unformattedTagPath("large_restrictive_pipes", false);
            } else if (event.getId().getPath().endsWith("pipe_huge_restrictive")) {
                event.getBuilder().defaultTagPath("huge_restrictive_pipes/%s", false)
                        .unformattedTagPath("huge_restrictive_pipes", false);
            } else if (event.getId().getPath().endsWith("wire_gt_hex")) {
                event.getBuilder().defaultTagPath("hex_wires/%s", false)
                        .unformattedTagPath("hex_wires", false);
            } else if (event.getId().getPath().endsWith("wire_gt_octal")) {
                event.getBuilder().defaultTagPath("octal_wires/%s", false)
                        .unformattedTagPath("octal_wires", false);
            } else if (event.getId().getPath().endsWith("wire_gt_quadruple")) {
                event.getBuilder().defaultTagPath("quadruple_wires/%s", false)
                        .unformattedTagPath("quadruple_wires", false);
            } else if (event.getId().getPath().endsWith("wire_gt_double")) {
                event.getBuilder().defaultTagPath("double_wires/%s", false)
                        .unformattedTagPath("double_wires", false);
            } else if (event.getId().getPath().endsWith("wire_gt_single")) {
                event.getBuilder().defaultTagPath("single_wires/%s", false)
                        .unformattedTagPath("single_wires", false);
            } else if (event.getId().getPath().endsWith("cable_gt_hex")) {
                event.getBuilder().defaultTagPath("hex_cables/%s", false)
                        .unformattedTagPath("hex_cables", false);
            } else if (event.getId().getPath().endsWith("cable_gt_octal")) {
                event.getBuilder().defaultTagPath("octal_cables/%s", false)
                        .unformattedTagPath("octal_cables", false);
            } else if (event.getId().getPath().endsWith("cable_gt_quadruple")) {
                event.getBuilder().defaultTagPath("quadruple_cables/%s", false)
                        .unformattedTagPath("quadruple_cables", false);
            } else if (event.getId().getPath().endsWith("cable_gt_double")) {
                event.getBuilder().defaultTagPath("double_cables/%s", false)
                        .unformattedTagPath("double_cables", false);
            } else if (event.getId().getPath().endsWith("cable_gt_single")) {
                event.getBuilder().defaultTagPath("single_cables/%s", false)
                        .unformattedTagPath("single_cables", false);
            }
        }
    }

    public static void modifyExistingTagPrefixes() {
        TagPrefix.toolHeadBuzzSaw.value().materialAmount(GTValues.M * 2);
        TagPrefix.toolHeadScrewdriver.value().materialAmount(GTValues.M);
        TagPrefix.toolHeadWrench.value().materialAmount(GTValues.M * 2);
        TagPrefix.toolHeadWireCutter.value().materialAmount(GTValues.M * 2);

        TagPrefix.toolHeadWrench.value().secondaryMaterials().clear();
        TagPrefix.toolHeadWireCutter.value().secondaryMaterials().clear();

        TagPrefix.toolHeadBuzzSaw.value().generationCondition(TagPrefix.toolHeadBuzzSaw.value().generationCondition()
                .or(mat -> mat.hasFlag(InfinityMaterialFlags.GENERATE_BUZZSAW_BLADE)));
        TagPrefix.toolHeadChainsaw.value().generationCondition(TagPrefix.toolHeadChainsaw.value().generationCondition()
                .or(mat -> mat.hasFlag(InfinityMaterialFlags.GENERATE_CHAINSAW_HEAD)));
        TagPrefix.toolHeadDrill.value().generationCondition(
                TagPrefix.toolHeadDrill.value().generationCondition().or(mat -> mat.hasFlag(InfinityMaterialFlags.GENERATE_DRILL_HEAD)));
        TagPrefix.toolHeadScrewdriver.value().generationCondition(TagPrefix.toolHeadScrewdriver.value().generationCondition()
                .or(mat -> mat.hasFlag(InfinityMaterialFlags.GENERATE_SCREWDRIVER_HEAD)));
        TagPrefix.toolHeadWrench.value().generationCondition(
                TagPrefix.toolHeadWrench.value().generationCondition().or(mat -> mat.hasFlag(InfinityMaterialFlags.GENERATE_WRENCH_HEAD)));
        TagPrefix.toolHeadWireCutter.value().generationCondition(TagPrefix.toolHeadWireCutter.value().generationCondition()
                .or(mat -> mat.hasFlag(InfinityMaterialFlags.GENERATE_WIRE_CUTTER_HEAD)));

        modifyExistingOres();
    }

    // TFC Stone Types
    public static TagPrefixEntry oreGabbro;
    public static TagPrefixEntry oreShale;
    public static TagPrefixEntry oreClaystone;
    public static TagPrefixEntry oreLimestone;
    public static TagPrefixEntry oreConglomerate;
    public static TagPrefixEntry oreDolomite;
    public static TagPrefixEntry oreChert;
    public static TagPrefixEntry oreChalk;
    public static TagPrefixEntry oreRhyolite;
    public static TagPrefixEntry oreDacite;
    public static TagPrefixEntry oreQuartzite;
    public static TagPrefixEntry oreSlate;
    public static TagPrefixEntry orePhyllite;
    public static TagPrefixEntry oreSchist;
    public static TagPrefixEntry oreGneiss;

    // TFC Sand Types
    public static TagPrefixEntry oreSandBrown;
    public static TagPrefixEntry oreSandWhite;
    public static TagPrefixEntry oreSandBlack;
    public static TagPrefixEntry oreSandRed;
    public static TagPrefixEntry oreSandYellow;
    public static TagPrefixEntry oreSandGreen;
    public static TagPrefixEntry oreSandPink;

    public static TagPrefixEntry oreSandstoneBrown;
    public static TagPrefixEntry oreSandstoneWhite;
    public static TagPrefixEntry oreSandstoneBlack;
    public static TagPrefixEntry oreSandstoneRed;
    public static TagPrefixEntry oreSandstoneYellow;
    public static TagPrefixEntry oreSandstoneGreen;
    public static TagPrefixEntry oreSandstonePink;

    public static void modifyExistingOres() {
        // Remove Unwanted Ore TagPrefixes
        TagPrefix.ORES.remove(TagPrefix.ore.value()); // Vanilla Stone
        TagPrefix.ORES.remove(TagPrefix.oreRedGranite.value());
        TagPrefix.ORES.remove(TagPrefix.oreDeepslate.value());
        TagPrefix.ORES.remove(TagPrefix.oreSand.value());
        TagPrefix.ORES.remove(TagPrefix.oreRedSand.value());
        TagPrefix.ORES.remove(TagPrefix.oreGravel.value());
        TagPrefix.ORES.remove(TagPrefix.oreNetherrack.value());
        TagPrefix.ORES.remove(TagPrefix.oreBlackstone.value());
        TagPrefix.ORES.remove(TagPrefix.oreEndstone.value());

        convertOreToTFCRock(TagPrefix.oreGranite, Rock.GRANITE, FelsicIgneous);
        convertOreToTFCRock(TagPrefix.oreDiorite, Rock.DIORITE, IntermediateIgneous);
        convertOreToTFCRock(TagPrefix.oreAndesite, Rock.ANDESITE, IntermediateIgneous);
        convertOreToTFCRock(TagPrefix.oreMarble, Rock.MARBLE, Metamorphic);
        convertOreToTFCRock(TagPrefix.oreTuff, Rock.TUFF, GTMaterials.Tuff);
        convertOreToTFCRock(TagPrefix.oreBasalt, Rock.BASALT, MaficIgneous);
    }

    public static void createTFCOres() {
        oreGabbro = createTFCOreTagPrefix(Rock.GABBRO, MaficIgneous);
        oreShale = createTFCOreTagPrefix(Rock.SHALE, ClasticSedimentary);
        oreClaystone = createTFCOreTagPrefix(Rock.CLAYSTONE, ClasticSedimentary);
        oreLimestone = createTFCOreTagPrefix(Rock.LIMESTONE, CarbonateSedimentary);
        oreConglomerate = createTFCOreTagPrefix(Rock.CONGLOMERATE, ClasticSedimentary);
        oreDolomite = createTFCOreTagPrefix(Rock.DOLOMITE, CarbonateSedimentary);
        oreChert = createTFCOreTagPrefix(Rock.CHERT, SiliceousSedimentary);
        oreChalk = createTFCOreTagPrefix(Rock.CHALK, CarbonateSedimentary);
        oreRhyolite = createTFCOreTagPrefix(Rock.RHYOLITE, FelsicIgneous);
        oreDacite = createTFCOreTagPrefix(Rock.DACITE, IntermediateIgneous);
        oreQuartzite = createTFCOreTagPrefix(Rock.QUARTZITE, Metamorphic);
        oreSlate = createTFCOreTagPrefix(Rock.SLATE, Metamorphic);
        orePhyllite = createTFCOreTagPrefix(Rock.PHYLLITE, Metamorphic);
        oreSchist = createTFCOreTagPrefix(Rock.SCHIST, Metamorphic);
        oreGneiss = createTFCOreTagPrefix(Rock.GNEISS, Metamorphic);

        oreSandBrown = createTFCSandOreTagPrefix(SandBlockType.BROWN);
        oreSandBlack = createTFCSandOreTagPrefix(SandBlockType.BLACK);
        oreSandWhite = createTFCSandOreTagPrefix(SandBlockType.WHITE);
        oreSandRed = createTFCSandOreTagPrefix(SandBlockType.RED);
        oreSandGreen = createTFCSandOreTagPrefix(SandBlockType.GREEN);
        oreSandYellow = createTFCSandOreTagPrefix(SandBlockType.YELLOW);
        oreSandPink = createTFCSandOreTagPrefix(SandBlockType.PINK);

        oreSandstoneBrown = createTFCSandstoneOreTagPrefix(SandBlockType.BROWN);
        oreSandstoneBlack = createTFCSandstoneOreTagPrefix(SandBlockType.BLACK);
        oreSandstoneWhite = createTFCSandstoneOreTagPrefix(SandBlockType.WHITE);
        oreSandstoneRed = createTFCSandstoneOreTagPrefix(SandBlockType.RED);
        oreSandstoneGreen = createTFCSandstoneOreTagPrefix(SandBlockType.GREEN);
        oreSandstoneYellow = createTFCSandstoneOreTagPrefix(SandBlockType.YELLOW);
        oreSandstonePink = createTFCSandstoneOreTagPrefix(SandBlockType.PINK);
    }

    public static void init() {
        createTFCOres();
    }

    private static Supplier<BlockState> blockStateSupplier(ResourceLocation resLoc) {
        return () -> BuiltInRegistries.BLOCK.get(resLoc).defaultBlockState();
    }

    private static ResourceLocation getTFCRawRock(Rock rock) {
        return Helpers.identifier("rock/raw/" + rock.getSerializedName());
    }

    private static TagPrefixEntry createTFCOreTagPrefix(Rock rock, MaterialRegistryEntry material) {
        String name = rock.getSerializedName();

        String formattedName = name.substring(0, 1).toUpperCase() + name.substring(1);

        ResourceLocation resLoc = getTFCRawRock(rock);

        return InfinityRegistrate.oreTagPrefix(name, BlockTags.MINEABLE_WITH_PICKAXE)
                .lang(formattedName + " %s Ore")
                .registerOre(blockStateSupplier(resLoc), material,
                        BlockBehaviour.Properties.of()
                                .mapColor(rock.color())
                                .requiresCorrectToolForDrops()
                                .strength(rock.category().hardness(6.5f), 10F),
                        ResourceLocation.fromNamespaceAndPath(resLoc.getNamespace(), "block/" + resLoc.getPath()),
                        false, false, true)
                .generationCondition(hasOreProperty.and(mat -> !mat.hasFlag(InfinityMaterialFlags.GENERATE_SAND_ORES)))
                .register();
    }

    private static ResourceLocation getTFCSand(SandBlockType sand) {
        return Helpers.identifier("sand/" + sand.name().toLowerCase(Locale.ROOT));
    }

    // TODO: Stop these from generating if material does not have the GENERATE_SAND_ORES material flag
    private static TagPrefixEntry createTFCSandOreTagPrefix(SandBlockType sand) {
        String name = sand.name().toLowerCase(Locale.ROOT);

        String formattedName = name.substring(0, 1).toUpperCase() + name.substring(1);

        ResourceLocation resLoc = getTFCSand(sand);

        return InfinityRegistrate.oreTagPrefix(name, BlockTags.MINEABLE_WITH_SHOVEL)
                .lang(formattedName + " %s Ore")
                .registerOre(blockStateSupplier(resLoc), GTMaterials.QuartzSand,
                        BlockBehaviour.Properties.ofFullCopy(Blocks.SAND)
                                .mapColor(sand.getMaterialColor())
                                .requiresCorrectToolForDrops()
                                .strength(0.5F)
                                .sound(SoundType.SAND),
                        ResourceLocation.fromNamespaceAndPath(resLoc.getNamespace(), "block/" + resLoc.getPath()),
                        false, true, false)
                .generationCondition(mat -> mat.hasFlag(InfinityMaterialFlags.GENERATE_SAND_ORES))
                .register(); // This doesn't do anything atm
    }

    private static ResourceLocation getTFCSandstone(SandBlockType sand) {
        return Helpers.identifier("raw_sandstone/" + sand.name().toLowerCase(Locale.ROOT));
    }

    private static TagPrefixEntry createTFCSandstoneOreTagPrefix(SandBlockType sand) {
        String name = sand.name().toLowerCase(Locale.ROOT);

        String formattedName = name.substring(0, 1).toUpperCase() + name.substring(1);

        ResourceLocation resLoc = getTFCSandstone(sand);

        return InfinityRegistrate.oreTagPrefix(name + "_sandstone", BlockTags.MINEABLE_WITH_PICKAXE)
                .lang(formattedName + " Sandstone %s Ore")
                .registerOre(blockStateSupplier(resLoc), GTMaterials.Stone,
                        BlockBehaviour.Properties.of()
                                .mapColor(sand.getMaterialColor())
                                .requiresCorrectToolForDrops()
                                .strength(0.8F),
                        ResourceLocation.fromNamespaceAndPath(resLoc.getNamespace(), "block/" + resLoc.getPath()),
                        false, false, false)
                .generationCondition(mat -> mat.hasFlag(InfinityMaterialFlags.GENERATE_SAND_ORES))
                .register(); // This doesn't do anything atm
    }

    private static void convertOreToTFCRock(TagPrefixEntry tagPrefixEntry, Rock rock, MaterialRegistryEntry material) {
        TagPrefix.ORES.remove(tagPrefixEntry.value());

        ResourceLocation resLoc = getTFCRawRock(rock);

        TagPrefix.OreType tfcOreType = new TagPrefix.OreType(
                blockStateSupplier(resLoc),
                material,
                () -> BlockBehaviour.Properties.of()
                        .mapColor(rock.color())
                        .requiresCorrectToolForDrops()
                        .strength(rock.category().hardness(6.5f), 10F),
                ResourceLocation.fromNamespaceAndPath(resLoc.getNamespace(), "block/" + resLoc.getPath()),
                false, false, false);

        TagPrefix.ORES.put(tagPrefixEntry.value(), tfcOreType);
    }
}
