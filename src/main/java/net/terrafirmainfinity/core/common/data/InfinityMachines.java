package net.terrafirmainfinity.core.common.data;

import net.terrafirmainfinity.core.InfinityCore;
import net.terrafirmainfinity.core.common.machine.part.*;
import net.terrafirmainfinity.core.utils.lang.InfinityCommonComponents;
import net.terrafirmainfinity.core.utils.lang.InfinityFormatting;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTCEuAPI;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.property.GTMachineModelProperties;
import com.gregtechceu.gtceu.api.machine.steam.SimpleSteamMachine;
import com.gregtechceu.gtceu.api.multiblock.util.RelativeDirection;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.api.registry.registrate.entry.MachineEntry;
import com.gregtechceu.gtceu.client.renderer.machine.DynamicRenderHelper;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.data.machines.GTMachineUtils;
import com.gregtechceu.gtceu.common.data.models.GTMachineModels;
import com.gregtechceu.gtceu.common.machine.multiblock.part.FluidHatchPartMachine;
import com.gregtechceu.gtceu.common.machine.storage.QuantumChestMachine;
import com.gregtechceu.gtceu.common.machine.storage.QuantumTankMachine;
import com.gregtechceu.gtceu.common.mui.GTGuiTheme;
import com.gregtechceu.gtceu.common.mui.GTSingleblockMachinePanels;
import com.gregtechceu.gtceu.utils.lang.GTCommonComponents;
import com.gregtechceu.gtceu.utils.lang.LangUtil;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.crafting.RecipeType;
import net.neoforged.neoforge.fluids.FluidType;
import net.neoforged.neoforge.registries.DeferredHolder;

import it.unimi.dsi.fastutil.Pair;

import static com.gregtechceu.gtceu.api.GTValues.*;
import static com.gregtechceu.gtceu.api.machine.property.GTMachineModelProperties.*;
import static com.gregtechceu.gtceu.common.data.machines.GTMachineUtils.*;
import static net.terrafirmainfinity.core.InfinityCore.InfinityRegistrate;
import static net.terrafirmainfinity.core.common.InfinityBlocks.MAX_EMBER_TIER;

public class InfinityMachines {

    static {
        InfinityRegistrate.creativeModeTab(() -> InfinityCreativeModeTabs.INFINITY_CORE);
    }

    // Additional Bronze Containers
    public static final MachineEntry<MachineDefinition> BISMUTH_BRONZE_CRATE = GTMachineUtils.registerCrate(InfinityRegistrate,
            GTMaterials.BismuthBronze, 54, 9, "Bismuth Bronze Crate");
    public static final MachineEntry<MachineDefinition> BLACK_BRONZE_CRATE = GTMachineUtils.registerCrate(InfinityRegistrate,
            GTMaterials.BlackBronze, 54, 9, "Black Bronze Crate");

    public static final MachineEntry<MachineDefinition> BISMUTH_BRONZE_DRUM = GTMachineUtils.registerDrum(InfinityRegistrate,
            GTMaterials.BismuthBronze, (32 * FluidType.BUCKET_VOLUME), "Bismuth Bronze Drum");
    public static final MachineEntry<MachineDefinition> BLACK_BRONZE_DRUM = GTMachineUtils.registerDrum(InfinityRegistrate,
            GTMaterials.BlackBronze, (32 * FluidType.BUCKET_VOLUME), "Black Bronze Drum");

    // ULV Quantum Containers
    public static final MachineEntry<MachineDefinition> ULV_SUPER_CHEST = InfinityRegistrate.machine("ulv_super_chest",
            (holder) -> new QuantumChestMachine(holder, GTValues.ULV, 128000L))
            .lang("Basic Super Chest")
            .rotationState(RotationState.ALL)
            .allowExtendedFacing(true)
            .tooltip(t -> {
                t.tooltip(CHEST_TOOLTIP);
                t.tooltip(Component.translatable("machine.gtceu.quantum_chest.tooltip"));
                t.tooltip(GTCommonComponents.Tooltips.itemCapacity(128000));
            })
            .model(GTMachineModels.createTieredHullMachineModel(GTCEu.id("block/machine/template/quantum/quantum_chest"))
                    .andThen(b -> b.addDynamicRenderer(DynamicRenderHelper::createQuantumChestRender)))
            .hasBER(true)
            .tier(GTValues.ULV)
            .register();

    public static final MachineEntry<MachineDefinition> ULV_SUPER_TANK = registerULVSuperTank();

    private static MachineEntry<MachineDefinition> registerULVSuperTank() {
        long maxAmount = 256 * FluidType.BUCKET_VOLUME;
        return InfinityRegistrate.machine("ulv_super_tank",
                holder -> new QuantumTankMachine(holder, GTValues.ULV, maxAmount))
                .lang("Basic Super Tank")
                .rotationState(RotationState.ALL)
                .allowExtendedFacing(true)
                .tooltip(t -> {
                    t.tooltip(TANK_TOOLTIP);
                    t.tooltip(Component.translatable("machine.gtceu.quantum_tank.tooltip"));
                    t.tooltip(GTCommonComponents.Tooltips.fluidStorageCapacity(maxAmount));
                })
                .model(GTMachineModels.createTieredHullMachineModel(GTCEu.id("block/machine/template/quantum/quantum_tank"))
                        .andThen(b -> b.addDynamicRenderer(DynamicRenderHelper::createQuantumTankRender)))
                .hasBER(true)
                .tier(GTValues.ULV)
                .onRegister(d -> QuantumTankMachine.TANK_CAPACITY.put(d, maxAmount))
                .register();
    }

    // Custom Machines
    public static final Pair<MachineEntry<MachineDefinition>, MachineEntry<MachineDefinition>> STEAM_LOOM = registerSimpleSteamMachines(
            "loom", InfinityRecipeTypes.LOOM_RECIPES);

    public static final Pair<MachineEntry<MachineDefinition>, MachineEntry<MachineDefinition>> STEAM_ROASTER = registerSimpleSteamMachines(
            "roaster", InfinityRecipeTypes.ROASTER_RECIPES);

    public static final MachineEntry<MachineDefinition>[] ROASTER = new SimpleMachineBuilder(InfinityRegistrate, "roaster",
            InfinityRecipeTypes.ROASTER_RECIPES).tankScalingFunction(hvCappedTankSizeFunction)
            .tooltipLang("Gas Collector via Ore Processing", LV, MV, HV, EV)
            .tooltipLang("Gas Collector via Ore Processing", IV, LuV, ZPM)
            .tooltipLang("Sulfide roast, anyone?").register();

    public static final MachineEntry<MachineDefinition>[] LOOM = new SimpleMachineBuilder(InfinityRegistrate, "loom",
            InfinityRecipeTypes.LOOM_RECIPES)
            .tooltipLang("Weaving Cloth from Threads", LV, MV, HV, EV)
            .tooltipLang("Weaving Cloth from Threads")
            .tooltipLang("Something something... String Theory?").register();

    // Machine Parts
    public static final MachineEntry<MachineDefinition>[] ELECTRODE_HOLDER = registerTieredMachines(InfinityRegistrate,
            "electrode_holder",
            ElectrodeHolderPartMachine::new,
            (tier, builder) -> builder
                    .lang("%s Electrode Holder".formatted(VNF[tier]))
                    .rotationState(RotationState.ALL)
                    .abilities(InfinityPartAbility.ELECTRODE_HOLDER)
                    .modelProperty(IS_FORMED, false)
                    .overlayTieredHullModel(InfinityCore.id("block/machine/part/electrode_holder"))
                    .tooltips(LangUtil.getFromMultiLang("machine.tfinfinity.electrode_holder.tooltip", 0),
                            LangUtil.getFromMultiLang("machine.tfinfinity.electrode_holder.tooltip", 1),
                            GTCommonComponents.PART_SHARING_DISABLED)
                    .register(),
            GTValues.tiersBetween(LV, GTCEuAPI.isHighTier() ? OpV : UV));

    public static final MachineEntry<MachineDefinition>[] FUEL_BUS = registerTieredMachines(InfinityRegistrate,
            "fuel_bus",
            FuelBusPartMachine::new,
            (tier, builder) -> builder
                    .lang("%s Fuel Bus".formatted(VNF[tier]))
                    .rotationState(RotationState.ALL)
                    .abilities(InfinityPartAbility.FUEL_BUS)
                    .modelProperty(IS_FORMED, false)
                    .overlayTieredHullModel(InfinityCore.id("block/machine/part/fuel_input_bus"))
                    .tooltips(Component.translatable("machine.tfinfinity.fuel_bus.tooltip"),
                            GTCommonComponents.Tooltips.itemSlots((1 + Math.min(9, tier)) * (1 + Math.min(9, tier))),
                            GTCommonComponents.PART_SHARING_DISABLED)
                    .register(),
            GTValues.tiersBetween(ULV, GTCEuAPI.isHighTier() ? OpV : UV));

    public static final MachineEntry<MachineDefinition>[] FUEL_HATCH = registerTieredMachines(InfinityRegistrate,
            "fuel_hatch",
            FuelHatchPartMachine::new,
            (tier, builder) -> builder
                    .lang("%s Fuel Hatch".formatted(VNF[tier]))
                    .rotationState(RotationState.ALL)
                    .abilities(InfinityPartAbility.FUEL_HATCH)
                    .modelProperty(IS_FORMED, false)
                    .overlayTieredHullModel(InfinityCore.id("block/machine/part/fuel_input_hatch"))
                    .tooltips(Component.translatable("machine.tfinfinity.fuel_hatch.tooltip"),
                            GTCommonComponents.Tooltips.fluidStorageCapacity(
                                    FluidHatchPartMachine.getTankCapacity(FuelHatchPartMachine.INITIAL_TANK_CAPACITY, tier)),
                            GTCommonComponents.PART_SHARING_DISABLED)
                    .register(),
            GTValues.tiersBetween(ULV, GTCEuAPI.isHighTier() ? OpV : UV));

    public static final MachineEntry<MachineDefinition>[] EMBER_IMPORT_HATCH = registerEmberHatches(IO.IN,
            GTValues.tiersBetween(ULV, MAX_EMBER_TIER),
            InfinityPartAbility.IMPORT_EMBER);
    public static final MachineEntry<MachineDefinition>[] EMBER_EXPORT_HATCH = registerEmberHatches(IO.OUT,
            GTValues.tiersBetween(ULV, MAX_EMBER_TIER),
            InfinityPartAbility.EXPORT_EMBER);

    // Helper Methods
    private static Pair<MachineEntry<MachineDefinition>, MachineEntry<MachineDefinition>> registerSimpleSteamMachines(String name,
                                                                                                                      DeferredHolder<RecipeType<?>, GTRecipeType> recipeType) {
        return registerSteamMachines(InfinityRegistrate, "steam_" + name, SimpleSteamMachine::new, (pressure, builder) -> builder
                .rotationState(RotationState.ALL).recipeType(recipeType).recipeModifier(SimpleSteamMachine::recipeModifier)
                .themeId(i -> i > 0 ? GTGuiTheme.STEEL.getId() : GTGuiTheme.BRONZE.getId()).ui(GTSingleblockMachinePanels.GENERAL_MACHINE)
                .modelProperty(GTMachineModelProperties.VENT_DIRECTION, RelativeDirection.BACK)
                .workableSteamHullModel(pressure, InfinityCore.id("block/machines/" + name)).register());
    }

    private static MachineEntry<MachineDefinition>[] registerEmberHatches(IO io, int[] tiers, PartAbility... abilities) {
        String name = io == IO.IN ? "input" : "output";
        String machineId = "ember_" + name + "_hatch";
        return registerTieredMachines(InfinityRegistrate, machineId, (holder, tier) -> new EmberHatchPartMachine(holder, tier, io),
                (tier, builder) -> {
                    String prefix = tier == GTValues.ULV ? "Steam" : VNF[tier];
                    builder.lang(prefix + ' ' + InfinityFormatting.snakecaseToTitle(machineId))
                            .rotationState(RotationState.ALL)
                            .modelProperty(IS_FORMED, false)
                            .abilities(abilities);

                    if (tier == GTValues.ULV) {
                        builder.overlaySteamHullModel(machineId);
                    } else {
                        builder.overlayTieredHullModel(machineId);
                    }
                    if (io == IO.IN) {
                        builder.tooltips(Component.translatable("machine.tfinfinity.ember_hatch.import.tooltip"),
                                InfinityCommonComponents.emberStorageCapacity(EmberHatchPartMachine.getMaxCapacity(tier)),
                                InfinityCommonComponents.maxEmberConsumption(EmberHatchPartMachine.getMaxConsumption(tier)));
                    } else {
                        builder.tooltips(Component.translatable("machine.tfinfinity.ember_hatch.export.tooltip"),
                                InfinityCommonComponents.emberStorageCapacity(EmberHatchPartMachine.getMaxCapacity(tier)));
                    }
                    return builder.register();
                }, tiers);
    }

    public static void init() {}
}
