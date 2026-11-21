package net.terrafirmainfinity.core.common.machine.multiblock.multi;

import brachy.modularui.api.drawable.Text;
import brachy.modularui.value.sync.BooleanSyncValue;
import brachy.modularui.value.sync.IntSyncValue;
import brachy.modularui.value.sync.StringSyncValue;
import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MultiblockMachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.multiblock.MultiPredicate;
import com.gregtechceu.gtceu.api.multiblock.pattern.MultiblockPatternBuilder;
import com.gregtechceu.gtceu.api.multiblock.util.RelativeDirection;
import com.gregtechceu.gtceu.api.registry.registrate.entry.MachineEntry;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.simibubi.create.AllBlocks;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.Style;
import net.minecraft.world.level.block.Block;
import net.terrafirmainfinity.core.api.InfinityAPI;
import net.terrafirmainfinity.core.common.data.InfinityRecipeTypes;
import net.terrafirmainfinity.core.common.machine.multiblock.InductionFurnaceMachine;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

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
                        .where('I', blocks(GTBlocks.COIL_CUPRONICKEL.get())) // Placeholder: Induction Coil Assembly
                        .where('C', crucibles())
                        .where('#', air())
                        .build();
            })
            .workableCasingModel(GTCEu.id("block/casings/solid/machine_casing_solid_steel"),
                    GTCEu.id("block/machines/polarizer"))
            .additionalDisplay((controller, syncManager) -> {
                if (!(controller instanceof InductionFurnaceMachine machine))
                    return Collections.emptyList();
                BooleanSyncValue isFormed = syncManager.getOrCreateSyncHandler("isFormed", BooleanSyncValue.class,
                        () -> new BooleanSyncValue(controller::isFormed));
                IntSyncValue crucibleTemperature = syncManager.getOrCreateSyncHandler("crucibleTemperature", IntSyncValue.class,
                        () -> new IntSyncValue(machine::getCrucibleTemperature));
                StringSyncValue crucibleMaterial = syncManager.getOrCreateSyncHandler("crucibleMaterial", StringSyncValue.class,
                        () -> new StringSyncValue(() -> machine.getCrucibleType().getMaterial().value().getUnlocalizedName()));

                return List.of(
                        Text.lang("tfinfinity.multiblock.crucible.material",
                                Component.translatable(crucibleMaterial.getStringValue()).setStyle(Style.EMPTY.withColor(ChatFormatting.WHITE)).getString())
                                .asWidget().setEnabledIf(w -> isFormed.getBoolValue()),

                        Text.dynamic(() -> Component.translatable("tfinfinity.multiblock.crucible.max_temperature",
                                        Component.literal(
                                                        FormattingUtil.formatNumbers(crucibleTemperature.getIntValue()) + "K")
                                                .setStyle(Style.EMPTY.withColor(ChatFormatting.RED))))
                                .asWidget().setEnabledIf(w -> isFormed.getBoolValue())
                );
            })
            .register();

    public static void init() {}
}
