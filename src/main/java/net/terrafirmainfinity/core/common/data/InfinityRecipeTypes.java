package net.terrafirmainfinity.core.common.data;

import net.terrafirmainfinity.core.common.data.recipe.gui.InfinityRecipeUIModifiers;
import net.terrafirmainfinity.core.common.ui.InfinityGuiTextures;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.capability.recipe.FluidRecipeCapability;
import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.capability.recipe.ItemRecipeCapability;
import com.gregtechceu.gtceu.api.events.ContentModificationEvent;
import com.gregtechceu.gtceu.api.machine.steam.SimpleSteamMachine;
import com.gregtechceu.gtceu.api.registry.registrate.entry.GTRecipeTypeEntry;
import com.gregtechceu.gtceu.common.data.GTSoundEntries;
import com.gregtechceu.gtceu.common.mui.GTGuiTextures;
import com.gregtechceu.gtceu.common.mui.GTMuiWidgets;
import com.gregtechceu.gtceu.common.recipe.gui.GTRecipeUIModifiers;
import com.gregtechceu.gtceu.data.recipe.builder.GTRecipeBuilder;

import net.minecraft.util.Mth;

import static com.gregtechceu.gtceu.common.data.GTRecipeTypes.*;
import static net.terrafirmainfinity.core.InfinityCore.InfinityRegistrate;

public class InfinityRecipeTypes {

    public static final GTRecipeTypeEntry ROASTER_RECIPES = InfinityRegistrate.recipeType("roaster", ELECTRIC)
            .setMaxIOSize(3, 2, 1, 2).setEUIO(IO.IN)
            .UI(builder -> builder.setProgressBar(GTGuiTextures.PROGRESS_ARROW)
                    .setMachineLayoutGridBuilder(ItemRecipeCapability.CAP, IO.IN, ((machine, layout) -> {
                        int slots = layout.getRecipeType().getMaxInputs(ItemRecipeCapability.CAP);
                        int width = 3;
                        if (machine instanceof SimpleSteamMachine) {
                            slots = 2;
                            width = 2;
                        }
                        return GTMuiWidgets.createGrid(slots, width, false, 's');
                    }))
                    .setMachineLayoutGridBuilder(ItemRecipeCapability.CAP, IO.OUT, ((machine, layout) -> {
                        int slots = layout.getRecipeType().getMaxOutputs(ItemRecipeCapability.CAP);
                        int width = 3;
                        if (machine instanceof SimpleSteamMachine) {
                            slots = 1;
                            width = 1;
                        }
                        return GTMuiWidgets.createGrid(slots, width, true, 's');
                    }))
                    .setMachineLayoutGridBuilder(FluidRecipeCapability.CAP, IO.IN, ((machine, layout) -> {
                        int slots = layout.getRecipeType().getMaxInputs(FluidRecipeCapability.CAP);
                        int width = 3;
                        if (machine instanceof SimpleSteamMachine) {
                            slots = 0;
                            width = 0;
                        }
                        return GTMuiWidgets.createGrid(slots, width, false, 's');
                    }))
                    .setMachineLayoutGridBuilder(FluidRecipeCapability.CAP, IO.OUT, ((machine, layout) -> {
                        int slots = layout.getRecipeType().getMaxOutputs(FluidRecipeCapability.CAP);
                        int width = 3;
                        if (machine instanceof SimpleSteamMachine) {
                            slots = 0;
                            width = 0;
                        }
                        return GTMuiWidgets.createGrid(slots, width, true, 's');
                    }))
                    .setItemSlotOverlay(IO.IN, 0, GTGuiTextures.FURNACE_OVERLAY_1)
                    .setFluidSlotOverlay(IO.OUT, 0, GTGuiTextures.VIAL_OVERLAY_2))
            .setIconSupplier(() -> InfinityMachines.ROASTER[GTValues.LV].asStack())
            .setSound(GTSoundEntries.FURNACE)
            .onRecipeBuild((recipeBuilder, provider) -> {
                if (recipeBuilder.data.getBoolean("disable_rotary_kiln")) return;

                GTRecipeBuilder builder = InfinityRecipeTypes.ROTARY_KILN_RECIPES.copyFrom(recipeBuilder);
                long baseEU = builder.EUt().getTotalEU();
                builder.EUt(baseEU / 2);
                builder.save(provider);

                GTRecipeBuilder copy = InfinityRecipeTypes.ELECTRIC_ROTARY_KILN_RECIPES.copyFrom(builder);
                baseEU = copy.EUt().getTotalEU();
                copy.EUt(baseEU * 4);
                copy.blastFurnaceTemp(1700);
                copy.save(provider);
            })
            .register();

    public static final GTRecipeTypeEntry ROTARY_KILN_RECIPES = InfinityRegistrate.recipeType("rotary_kiln", MULTIBLOCK)
            .setMaxIOSize(3, 2, 1, 2).setEUIO(IO.IN)
            .UI(builder -> builder.setProgressBar(GTGuiTextures.PROGRESS_ARROW))
            .setSound(GTSoundEntries.FURNACE)
            .onRecipeBuild((recipeBuilder, provider) -> {
                if (recipeBuilder.data.getBoolean("disable_electric_rotary_kiln")) return;

                GTRecipeBuilder builder = InfinityRecipeTypes.ELECTRIC_ROTARY_KILN_RECIPES.copyFrom(recipeBuilder);
                long baseEU = builder.EUt().getTotalEU();
                builder.EUt(baseEU * 4);
                builder.blastFurnaceTemp(1700);
                builder.save(provider);
            })
            .register();

    public static final GTRecipeTypeEntry ELECTRIC_ROTARY_KILN_RECIPES = InfinityRegistrate.recipeType("electric_rotary_kiln", MULTIBLOCK)
            .setMaxIOSize(3, 2, 1, 2).setEUIO(IO.IN)
            .UI(builder -> builder.setProgressBar(GTGuiTextures.PROGRESS_ARROW)
                    .addRecipeUIModifier(GTRecipeUIModifiers.TEMP_COIL_INFO))
            .setSound(GTSoundEntries.FURNACE)
            .register();

    public static final GTRecipeTypeEntry LOOM_RECIPES = InfinityRegistrate.recipeType("loom", ELECTRIC)
            .setMaxIOSize(2, 1, 0, 0).setEUIO(IO.IN)
            .setIconSupplier(() -> InfinityMachines.LOOM[GTValues.LV].asStack())
            .UI(builder -> builder.setProgressBar(GTGuiTextures.PROGRESS_ASSEMBLER))
            .setSound(GTSoundEntries.COMPRESSOR)
            .register();

    public static final GTRecipeTypeEntry ELECTROLYTIC_CELL_RECIPES = InfinityRegistrate.recipeType("electrolytic_cell", ELECTRIC)
            .lang("Advanced Electrolysis")
            .setMaxIOSize(4, 3, 4, 4).setEUIO(IO.IN)
            .prepareBuilder(recipeBuilder -> recipeBuilder.EUt(GTValues.VA[GTValues.LV]))
            .UI(builder -> builder.setProgressBar(GTGuiTextures.PROGRESS_EXTRACT)
                    .setRecipeViewerLayoutGridBuilder(ItemRecipeCapability.CAP, IO.IN, (layout) -> {
                        int slots = layout.getRecipeType().getMaxInputs(ItemRecipeCapability.CAP);
                        return GTMuiWidgets.createGrid(slots, (int) Mth.sqrt(slots), false, 's');
                    })
                    .setRecipeViewerLayoutGridBuilder(FluidRecipeCapability.CAP, IO.IN, (layout) -> {
                        int slots = layout.getRecipeType().getMaxInputs(FluidRecipeCapability.CAP);
                        return GTMuiWidgets.createGrid(slots, (int) Mth.sqrt(slots), false, 's');
                    })
                    .setItemSlotsOverlay(IO.IN, 0, 1, InfinityGuiTextures.ELECTRODE_OVERLAY_1)
                    .setItemSlotsOverlay(IO.IN, 2, 3, GTGuiTextures.CANISTER_OVERLAY)
                    .setFluidSlotOverlay(IO.IN, 0, GTGuiTextures.LIGHTNING_OVERLAY_2)
                    .setItemSlotOverlay(IO.OUT, 0, GTGuiTextures.VIAL_OVERLAY_1)
                    .setFluidSlotOverlay(IO.OUT, 0, GTGuiTextures.VIAL_OVERLAY_2))
            .setSound(GTSoundEntries.ELECTROLYZER)
            .register();

    public static final GTRecipeTypeEntry SPIRAL_SEPARATOR_RECIPES = InfinityRegistrate.recipeType("spiral_separator", MULTIBLOCK)
            .lang("Spiral Separation")
            .setMaxIOSize(1, 6, 1, 3).setEUIO(IO.IN)
            .UI(builder -> builder.setProgressBar(GTGuiTextures.PROGRESS_ARROW))
            .setSound(GTSoundEntries.BATH)
            .register();

    public static final GTRecipeTypeEntry METALLURGICAL_CONVERTER_RECIPES = InfinityRegistrate
            .recipeType("metallurgical_converter", MULTIBLOCK)
            .lang("Metallurgical Conversion")
            .setMaxIOSize(3, 2, 3, 2).setEUIO(IO.IN)
            .prepareBuilder(recipeBuilder -> recipeBuilder.EUt(GTValues.VA[GTValues.LV]))
            .UI(builder -> builder.setProgressBar(GTGuiTextures.PROGRESS_ARROW))
            .setSound(GTSoundEntries.FURNACE)
            .register();

    public static final GTRecipeTypeEntry FLASH_SMELTING_RECIPES = InfinityRegistrate.recipeType("flash_furnace", MULTIBLOCK)
            .lang("Flash Smelting")
            .setMaxIOSize(2, 0, 2, 3).setEUIO(IO.IN)
            .prepareBuilder(recipeBuilder -> recipeBuilder.EUt(GTValues.VA[GTValues.MV]))
            .UI(builder -> builder.setProgressBar(GTGuiTextures.PROGRESS_ARROW_MULTIPLE))
            .setSound(GTSoundEntries.FURNACE)
            .register();

    public static final GTRecipeTypeEntry ADVANCED_ARC_FURNACE_RECIPES = InfinityRegistrate.recipeType("advanced_arc_furnace", MULTIBLOCK)
            .lang("Advanced Arc Smelting")
            .setMaxIOSize(9, 0, 3, 3).setEUIO(IO.IN)
            .prepareBuilder(recipeBuilder -> recipeBuilder.EUt(GTValues.VA[GTValues.LV]))
            .UI(builder -> builder
                    .setItemSlotsOverlay(IO.IN, 0, 8, GTGuiTextures.FURNACE_OVERLAY_1)
                    .setFluidSlotsOverlay(IO.IN, 0, 2, GTGuiTextures.FURNACE_OVERLAY_2)
                    .setProgressBar(GTGuiTextures.PROGRESS_ARROW))
            .setSound(GTSoundEntries.ARC)
            .register();

    public static final GTRecipeTypeEntry FLUIDIZED_BR_RECIPES = InfinityRegistrate.recipeType("fluidized_br", MULTIBLOCK)
            .lang("Fluidized Bed Reactor")
            .setMaxIOSize(3, 2, 2, 3).setEUIO(IO.IN)
            .prepareBuilder(recipeBuilder -> recipeBuilder.EUt(GTValues.VA[GTValues.MV]))
            .UI(builder -> builder
                    .setItemSlotsOverlay(IO.OUT, 0, 1, GTGuiTextures.DUST_OVERLAY))
            .setSound(GTSoundEntries.CHEMICAL)
            .register();

    public static final GTRecipeTypeEntry INDUCTION_FURNACE_RECIPES = InfinityRegistrate.recipeType("induction_furnace", MULTIBLOCK)
            .lang("Induction Furnace Melting")
            .setMaxIOSize(9, 3, 3, 3).setEUIO(IO.IN)
            .UI(builder -> builder.setProgressBar(GTGuiTextures.PROGRESS_ARROW)
                    .addRecipeUIModifier(InfinityRecipeUIModifiers.TEMP_CRUCIBLE_INFO))
            .setSound(GTSoundEntries.ARC)
            .register();

    public static final GTRecipeTypeEntry LIQUID_FUEL_RECIPES = InfinityRegistrate.recipeType("liquid_fuel", MULTIBLOCK)
            .lang("Liquid Hatch Fuels")
            .setMaxIOSize(0, 0, 1, 0)
            .UI(builder -> builder.setProgressBar(GTGuiTextures.PROGRESS_BOILER_FUEL_STEEL))
            .setSound(GTSoundEntries.FURNACE)
            .setIconSupplier(() -> InfinityMachines.FUEL_HATCH[GTValues.LV].asStack())
            .register();

    // spotless:off
    /*
    public static final GTRecipeTypeEntry EMBER_TESTER_RECIPES = InfinityRegistrate.recipeType("ember_tester", MULTIBLOCK)
            .setMaxIOSize(1, 1, 0, 0)
            .setMaxSize(IO.IN, EmberRecipeCapability.CAP, 1)
            .setMaxSize(IO.OUT, EmberRecipeCapability.CAP, 1)
            .UI(builder -> builder.setProgressBar(GTGuiTextures.PROGRESS_ARROW)
            .setRecipeViewerLayoutCapabilityLayoutBuilder(EmberRecipeCapability.CAP, EmberRecipeUI.LAYOUT)
            .setCapabilityContentBuilder(EmberRecipeCapability.CAP, EmberRecipeUI.CONTENT))
            .register();
    */
    // spotless:on

    public static void modifyGTRecipeTypes(ContentModificationEvent.RecipeType event) {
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

    public static void init() {}
}
