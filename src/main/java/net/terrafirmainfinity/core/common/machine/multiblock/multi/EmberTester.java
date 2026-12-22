package net.terrafirmainfinity.core.common.machine.multiblock.multi;

import net.terrafirmainfinity.core.InfinityCore;
import net.terrafirmainfinity.core.common.InfinityBlocks;
import net.terrafirmainfinity.core.common.data.InfinityRecipeTypes;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.multiblock.pattern.MultiblockPatternBuilder;
import com.gregtechceu.gtceu.api.multiblock.util.RelativeDirection;
import com.gregtechceu.gtceu.api.registry.registrate.entry.MachineEntry;
import com.gregtechceu.gtceu.common.machine.multiblock.primitive.PrimitiveWorkableMachine;

import static com.gregtechceu.gtceu.api.multiblock.Predicates.*;
import static net.terrafirmainfinity.core.InfinityCore.InfinityRegistrate;
import static net.terrafirmainfinity.core.common.machine.part.InfinityPartAbility.*;

public class EmberTester {

    public static final MachineEntry<MultiblockMachineDefinition> EMBER_TESTER = InfinityRegistrate
            .multiblock("ember_tester", PrimitiveWorkableMachine::new)
            .regressWhenWaiting(false)
            .rotationState(RotationState.ALL)
            .recipeType(InfinityRecipeTypes.EMBER_TESTER_RECIPES)
            .appearanceBlock(InfinityBlocks.CASING_LEAD_BRICKS)
            .pattern(definition -> MultiblockPatternBuilder.start(RelativeDirection.FRONT, RelativeDirection.UP, RelativeDirection.LEFT)
                    .slice("S", "C", "I")
                    .where('S', controller(definition))
                    .where('C', abilities(IMPORT_EMBER).or(abilities(EXPORT_EMBER)))
                    .where('I', abilities(PartAbility.IMPORT_ITEMS).or(abilities(PartAbility.EXPORT_ITEMS)))
                    .build())
            .workableCasingModel(InfinityCore.id("block/casings/solid/machine_casing_lead_plated_bricks"),
                    GTCEu.id("block/multiblock/primitive_blast_furnace"))
            .register();

    public static void init() {}
}
