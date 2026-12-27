package net.terrafirmainfinity.core.common.event;

import net.terrafirmainfinity.core.common.InfinityItems;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.data.recipe.GTCraftingComponents;
import com.gregtechceu.gtceu.data.recipe.event.CraftingComponentModificationEvent;

import net.neoforged.bus.api.SubscribeEvent;

public class ForgeEventHandler {

    @SubscribeEvent
    public static void modifyCraftingComponents(CraftingComponentModificationEvent event) {
        GTCraftingComponents.MOTOR.add(GTValues.ULV, InfinityItems.STEAM_MOTOR.asStack());
        GTCraftingComponents.PISTON.add(GTValues.ULV, InfinityItems.STEAM_PISTON.asStack());
        GTCraftingComponents.CONVEYOR.add(GTValues.ULV, InfinityItems.STEAM_CONVEYOR.asStack());
        GTCraftingComponents.PUMP.add(GTValues.ULV, InfinityItems.STEAM_PUMP.asStack());
    }
}
