package net.terrafirmainfinity.core.common.machine.multiblock.multi;

import net.terrafirmainfinity.core.api.InfinityAPI;
import net.terrafirmainfinity.core.common.InfinityBlocks;
import net.terrafirmainfinity.core.common.data.InfinityRecipeTypes;
import net.terrafirmainfinity.core.common.machine.multiblock.InductionFurnaceMachine;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.multiblock.MultiPredicate;
import com.gregtechceu.gtceu.api.multiblock.pattern.MultiblockPatternBuilder;
import com.gregtechceu.gtceu.api.multiblock.util.RelativeDirection;
import com.gregtechceu.gtceu.api.registry.registrate.entry.MachineEntry;
import com.gregtechceu.gtceu.common.data.GTBlocks;

import net.minecraft.world.level.block.Block;

import com.simibubi.create.AllBlocks;

import java.util.Comparator;

import static com.gregtechceu.gtceu.api.multiblock.Predicates.*;
import static net.terrafirmainfinity.core.InfinityCore.InfinityRegistrate;

public class InductionFurnace {

    public static MultiPredicate crucibles() {
        return blocks("Crucibles",
                InfinityAPI.CRUCIBLES.entrySet().stream()
                        .sorted(Comparator.comparingInt(e -> e.getKey().getTier()))
                        .map(e -> (Block) e.getValue().get()).toList())
                .setPriority(0);
    }

    public static final MachineEntry<MultiblockMachineDefinition> INDUCTION_FURNACE = InfinityRegistrate
            .multiblock("induction_furnace", InductionFurnaceMachine::new)
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeType(InfinityRecipeTypes.INDUCTION_FURNACE_RECIPES)
            .appearanceBlock(GTBlocks.CASING_STEEL_SOLID)
            .pattern(definition -> {
                MultiPredicate casingPredicate = blocks(GTBlocks.CASING_STEEL_SOLID.get());
                MultiPredicate maintenance = autoAbilities(true, false, false)
                        .setExactLimit(1);
                MultiPredicate energyPredicate = abilities(PartAbility.INPUT_ENERGY).setGlobalMinMax(1, 2);
                return MultiblockPatternBuilder.start(RelativeDirection.FRONT, RelativeDirection.UP, RelativeDirection.RIGHT)
                        .slice(" XXX ", " G G ", " G G ", " XXX ")
                        .slice("XXXXX", "GIIIG", "GIIIG", "XXXXX")
                        .slice("XXXXX", " ICI ", " I#I ", "XXXXX")
                        .slice("XXXXX", "GIIIG", "GIIIG", "XXXXX")
                        .slice(" XSX ", " G G ", " G G ", " XXX ")
                        .where('S', controller(definition))
                        .where('X', casingPredicate
                                .and(autoAbilities(definition.getRecipeTypes()))
                                .and(maintenance)
                                .and(energyPredicate))
                        .where('G', blocks(AllBlocks.METAL_GIRDER.get()))
                        .where('I', blocks(InfinityBlocks.INDUCTION_COIL_ASSEMBLY.get()))
                        .where('C', crucibles())
                        .where('#', air())
                        .build();
            })
            .workableCasingModel(GTCEu.id("block/casings/solid/machine_casing_solid_steel"),
                    GTCEu.id("block/machines/polarizer"))
            .tooltipLang("Using Magnetic Fields to Heat Metal",
                    "Requires a steady supply of coolant (Water) to maintain coil integrity.")
            .defaultTooltip()
            .register();

    public static void init() {}
}
