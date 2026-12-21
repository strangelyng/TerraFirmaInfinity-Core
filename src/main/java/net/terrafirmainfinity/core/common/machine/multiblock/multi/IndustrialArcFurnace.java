package net.terrafirmainfinity.core.common.machine.multiblock.multi;

import net.terrafirmainfinity.core.common.InfinityBlocks;
import net.terrafirmainfinity.core.common.data.InfinityRecipeTypes;
import net.terrafirmainfinity.core.common.machine.part.InfinityPartAbility;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.multiblock.MultiPredicate;
import com.gregtechceu.gtceu.api.multiblock.pattern.MultiblockPatternBuilder;
import com.gregtechceu.gtceu.api.multiblock.util.RelativeDirection;
import com.gregtechceu.gtceu.api.registry.registrate.entry.MachineEntry;
import com.gregtechceu.gtceu.common.data.GTBlocks;

import static com.gregtechceu.gtceu.api.multiblock.Predicates.*;
import static net.terrafirmainfinity.core.InfinityCore.InfinityRegistrate;

public class IndustrialArcFurnace {

    public static final MachineEntry<MultiblockMachineDefinition> INDUSTRIAL_ARC_FURNACE = InfinityRegistrate
            .multiblock("industrial_arc_furnace", holder -> new ElectrodeMachine(holder, GTValues.MV))
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeType(InfinityRecipeTypes.ADVANCED_ARC_FURNACE_RECIPES)
            .recipeModifiers(ElectrodeMachine::recipeModifier)
            .appearanceBlock(GTBlocks.CASING_STEEL_SOLID)
            .pattern(definition -> MultiblockPatternBuilder.start(RelativeDirection.FRONT, RelativeDirection.UP, RelativeDirection.RIGHT)
                    .slice(" CCC ", " CCC ", " FFF ", "     ")
                    .slice("CCCCC", "C#E#C", "F#E#F", " CXC ")
                    .slice("ECCCE", "E###E", "E###E", " CMC ")
                    .slice("CCCCC", "C###C", "F###F", " CCC ")
                    .slice(" CCC ", " CSC ", " FFF ", "     ")
                    .where('S', controller(definition))
                    .where('C', blocks(GTBlocks.CASING_STEEL_SOLID.get())
                            .and(autoAbilities(definition.getRecipeTypes()))
                            .and(autoAbilities(true, false, false)))
                    .where('F', blocks(GTBlocks.FIREBOX_STEEL.get()))
                    .where('E', blocks(InfinityBlocks.ELECTRODE_ASSEMBLY.get()))
                    .where('X', abilities(InfinityPartAbility.ELECTRODE_HOLDER))
                    .where('M', abilities(PartAbility.MUFFLER))
                    .where('#', MultiPredicate.air())
                    .where(' ', MultiPredicate.any())
                    .build())
            .workableCasingModel(GTCEu.id("block/casings/solid/machine_casing_solid_steel"),
                    GTCEu.id("block/machines/arc_furnace"))
            .tooltipLang("Lightning in a Bottle",
                    "Each Electrode Holder above §bMV§r adds §f5%% energy usage efficiency.")
            .defaultTooltip()
            .register();

    public static void init() {}
}
