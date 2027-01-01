package net.terrafirmainfinity.core.common.data.recipe.misc;

import net.terrafirmainfinity.core.InfinityCore;
import net.terrafirmainfinity.core.common.InfinityBlocks;
import net.terrafirmainfinity.core.common.data.InfinityMachines;
import net.terrafirmainfinity.core.common.data.material.InfinityMaterials;
import net.terrafirmainfinity.core.common.data.recipe.InfinityCraftingComponents;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.chemical.material.stack.MaterialEntry;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTMachines;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;
import com.gregtechceu.gtceu.data.recipe.CustomTags;
import com.gregtechceu.gtceu.data.recipe.GTCraftingComponents;
import com.gregtechceu.gtceu.data.recipe.VanillaRecipeHelper;
import com.gregtechceu.gtceu.data.recipe.misc.MetaTileEntityLoader;

import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Blocks;

import com.simibubi.create.AllBlocks;

import java.util.Locale;

import static net.terrafirmainfinity.core.common.InfinityBlocks.MAX_EMBER_TIER;

public class InfinityMachineRecipes {

    public static void init(RecipeOutput provider) {
        // Crates & Drums
        VanillaRecipeHelper.addShapedRecipe(provider, true, "bismuth_bronze_crate", InfinityMachines.BISMUTH_BRONZE_CRATE.asStack(),
                "RPR", "PhP", "RPR",
                'P', new MaterialEntry(TagPrefix.plate, GTMaterials.BismuthBronze),
                'R', new MaterialEntry(TagPrefix.rodLong, GTMaterials.BismuthBronze));

        VanillaRecipeHelper.addShapedRecipe(provider, true, "black_bronze_crate", InfinityMachines.BLACK_BRONZE_CRATE.asStack(),
                "RPR", "PhP", "RPR",
                'P', new MaterialEntry(TagPrefix.plate, GTMaterials.BlackBronze),
                'R', new MaterialEntry(TagPrefix.rodLong, GTMaterials.BlackBronze));

        VanillaRecipeHelper.addShapedRecipe(provider, true, "bismuth_bronze_drum", InfinityMachines.BISMUTH_BRONZE_DRUM.asStack(),
                " h ", "PRP", "PRP",
                'P', new MaterialEntry(TagPrefix.plate, GTMaterials.BismuthBronze),
                'R', new MaterialEntry(TagPrefix.rodLong, GTMaterials.BismuthBronze));

        VanillaRecipeHelper.addShapedRecipe(provider, true, "black_bronze_drum", InfinityMachines.BLACK_BRONZE_DRUM.asStack(),
                " h ", "PRP", "PRP",
                'P', new MaterialEntry(TagPrefix.plate, GTMaterials.BlackBronze),
                'R', new MaterialEntry(TagPrefix.rodLong, GTMaterials.BlackBronze));

        // Super Chests & Tanks
        VanillaRecipeHelper.addShapedRecipe(provider, true, "super_chest_ulv", InfinityMachines.ULV_SUPER_CHEST.asStack(),
                "CPC", "PFP", "CPC",
                'C', CustomTags.ULV_CIRCUITS,
                'P', new MaterialEntry(TagPrefix.plate, GTMaterials.WroughtIron),
                'F', GTMachines.BRONZE_CRATE.asStack());

        VanillaRecipeHelper.addShapedRecipe(provider, true, "super_tank_ulv", InfinityMachines.ULV_SUPER_TANK.asStack(),
                "CPC", "PHP", "CFC",
                'C', CustomTags.ULV_CIRCUITS,
                'P', new MaterialEntry(TagPrefix.plate, GTMaterials.WroughtIron),
                'F', AllBlocks.MECHANICAL_PUMP.asStack(),
                'H', InfinityBlocks.HERMETIC_CASING_ULV.asStack());

        // Machine Recipes
        MetaTileEntityLoader.registerMachineRecipe(provider, InfinityMachines.LOOM, "CPC", "EME", "WBW",
                'C', GTCraftingComponents.CIRCUIT,
                'M', GTCraftingComponents.HULL,
                'P', GTCraftingComponents.PISTON,
                'E', GTCraftingComponents.MOTOR,
                'W', GTCraftingComponents.CABLE,
                'B', GTCraftingComponents.PLATE);

        MetaTileEntityLoader.registerMachineRecipe(provider, InfinityMachines.ROASTER, "PCP", "CMC", "WEW",
                'M', GTCraftingComponents.HULL,
                'P', GTCraftingComponents.PIPE_NORMAL,
                'C', GTCraftingComponents.COIL_HEATING,
                'W', GTCraftingComponents.CABLE,
                'E', GTCraftingComponents.CIRCUIT);

        VanillaRecipeHelper.addShapedRecipe(provider, true, "steam_loom_bronze",
                InfinityMachines.STEAM_LOOM.left().asStack(), "RXR", "XMX", "GXG",
                'M', GTBlocks.BRONZE_BRICKS_HULL.asStack(),
                'X', new MaterialEntry(TagPrefix.pipeSmallFluid, GTMaterials.Bronze),
                'R', new MaterialEntry(TagPrefix.rod, GTMaterials.Bronze),
                'G', new MaterialEntry(TagPrefix.gearSmall, GTMaterials.Bronze));

        VanillaRecipeHelper.addShapedRecipe(provider, true, "steam_loom_steel",
                InfinityMachines.STEAM_LOOM.right().asStack(), "PSP", "WMW", "PPP",
                'M', InfinityMachines.STEAM_LOOM.left().asStack(),
                'S', new MaterialEntry(TagPrefix.plate, GTMaterials.Steel),
                'W', new MaterialEntry(TagPrefix.plate, GTMaterials.WroughtIron),
                'P', new MaterialEntry(TagPrefix.pipeSmallFluid, GTMaterials.TinAlloy));

        VanillaRecipeHelper.addShapedRecipe(provider, true, "steam_roaster_bronze",
                InfinityMachines.STEAM_ROASTER.left().asStack(), "XXX", "FMG", "XXX",
                'M', GTBlocks.BRONZE_HULL.asStack(),
                'X', new MaterialEntry(TagPrefix.pipeSmallFluid, GTMaterials.Bronze),
                'F', new ItemStack(Blocks.FURNACE),
                'G', new ItemStack(Blocks.GLASS));

        VanillaRecipeHelper.addShapedRecipe(provider, true, "steam_roaster_steel",
                InfinityMachines.STEAM_ROASTER.right().asStack(), "PSP", "WMW", "PPP",
                'M', InfinityMachines.STEAM_ROASTER.left().asStack(),
                'P', new MaterialEntry(TagPrefix.pipeSmallFluid, GTMaterials.TinAlloy),
                'S', new MaterialEntry(TagPrefix.plate, GTMaterials.Steel),
                'W', new MaterialEntry(TagPrefix.plate, GTMaterials.WroughtIron));

        // Multiblock Parts
        MetaTileEntityLoader.registerMachineRecipe(provider, InfinityMachines.ELECTRODE_HOLDER, " A ", "WMW",
                'M', GTCraftingComponents.HULL,
                'W', GTCraftingComponents.COIL_HEATING,
                'A', GTCraftingComponents.ROBOT_ARM);

        for (var machine : InfinityMachines.FUEL_BUS) {
            if (machine == null) continue;
            int tier = machine.getTier();
            VanillaRecipeHelper.addShapelessRecipe(provider, "fuel_bus_" + GTValues.VN[tier], machine.asStack(),
                    GTMachines.ITEM_IMPORT_BUS[tier].asStack(), new ItemStack(Items.FLINT_AND_STEEL));
        }

        for (var machine : InfinityMachines.FUEL_HATCH) {
            if (machine == null) continue;
            int tier = machine.getTier();
            VanillaRecipeHelper.addShapelessRecipe(provider, "fuel_hatch_" + GTValues.VN[tier], machine.asStack(),
                    GTMachines.FLUID_IMPORT_HATCH[tier].asStack(), new ItemStack(Items.FLINT_AND_STEEL));
        }

        // Embers Parts
        for (int i = 0; i <= MAX_EMBER_TIER; i++) {
            String tierKey = GTValues.VN[i].toLowerCase(Locale.ROOT);

            VanillaRecipeHelper.addShapedRecipe(provider, true, tierKey + "_ember_emitter",
                    InfinityBlocks.EMBER_EMITTER_BLOCKS.get(i).asStack(),
                    " C ", " D ", "PFP",
                    'D', new MaterialEntry(TagPrefix.plate, InfinityMaterials.Dawnstone),
                    'C', InfinityCraftingComponents.EMBER_CRYSTALS.get(i),
                    'F', InfinityCraftingComponents.EMBERS_FRAMES.get(i),
                    'P', new MaterialEntry(TagPrefix.plate, InfinityMaterials.Caminite));

            VanillaRecipeHelper.addShapedRecipe(provider, true, tierKey + "_ember_receptor",
                    InfinityBlocks.EMBER_RECEPTOR_BLOCKS.get(i).asStack(),
                    "R R", "PFP",
                    'R', InfinityCraftingComponents.EMBERS_RODS.get(i),
                    'F', InfinityCraftingComponents.EMBERS_FRAMES.get(i),
                    'P', new MaterialEntry(TagPrefix.plate, InfinityMaterials.Caminite));

            VanillaRecipeHelper.addShapedRecipe(provider, true, tierKey + "_fluid_distributor",
                    InfinityBlocks.FLUID_DISTRIBUTOR_BLOCKS.get(i).asStack(),
                    " R ", "hXw", " P ",
                    'R', new MaterialEntry(TagPrefix.dust, GTMaterials.Redstone),
                    'X', GTCraftingComponents.PUMP.get(i),
                    'P', new MaterialEntry(TagPrefix.plate, InfinityMaterials.Caminite));

            var emberHatchHull = i == GTValues.ULV ? GTBlocks.BRONZE_HULL.asStack() : GTCraftingComponents.HULL.get(i);

            if (i == GTValues.ULV) {
                VanillaRecipeHelper.addShapedRecipe(provider, false, "ember_import_hatch_steam",
                        InfinityMachines.EMBER_IMPORT_HATCH[i].asStack(),
                        "R", "X",
                        'X', emberHatchHull,
                        'R', InfinityBlocks.EMBER_RECEPTOR_BLOCKS.get(i).asStack());

                VanillaRecipeHelper.addShapedRecipe(provider, false, "ember_export_hatch_steam",
                        InfinityMachines.EMBER_EXPORT_HATCH[i].asStack(),
                        "X", "R",
                        'X', emberHatchHull,
                        'R', InfinityBlocks.EMBER_RECEPTOR_BLOCKS.get(i).asStack());
            }

            GTRecipeTypes.ASSEMBLER_RECIPES
                    .recipeBuilder(InfinityCore.id("ember_import_hatch_" + tierKey))
                    .inputItems(emberHatchHull)
                    .inputItems(InfinityBlocks.EMBER_RECEPTOR_BLOCKS.get(i))
                    .circuitMeta(1)
                    .outputItems(InfinityMachines.EMBER_IMPORT_HATCH[i])
                    .duration(300)
                    .EUt(GTValues.VA[i])
                    .save(provider);

            GTRecipeTypes.ASSEMBLER_RECIPES
                    .recipeBuilder(InfinityCore.id("ember_export_hatch_" + tierKey))
                    .inputItems(emberHatchHull)
                    .inputItems(InfinityBlocks.EMBER_RECEPTOR_BLOCKS.get(i))
                    .circuitMeta(2)
                    .outputItems(InfinityMachines.EMBER_EXPORT_HATCH[i])
                    .duration(300)
                    .EUt(GTValues.VA[i])
                    .save(provider);

            VanillaRecipeHelper.addShapedRecipe(provider, false, "ember_hatch_output_to_input_" + tierKey,
                    InfinityMachines.EMBER_IMPORT_HATCH[i].asStack(),
                    "d", "X",
                    'X', InfinityMachines.EMBER_EXPORT_HATCH[i]);

            VanillaRecipeHelper.addShapedRecipe(provider, false, "ember_hatch_input_to_output_" + tierKey,
                    InfinityMachines.EMBER_EXPORT_HATCH[i].asStack(),
                    "d", "X",
                    'X', InfinityMachines.EMBER_IMPORT_HATCH[i]);
        }
    }
}
