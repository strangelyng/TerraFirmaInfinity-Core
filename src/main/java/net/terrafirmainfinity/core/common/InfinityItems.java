package net.terrafirmainfinity.core.common;

import net.terrafirmainfinity.core.common.data.InfinityCovers;
import net.terrafirmainfinity.core.common.data.InfinityCreativeModeTabs;
import net.terrafirmainfinity.core.common.item.behavior.ElectrodeBehavior;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.item.ComponentItem;
import com.gregtechceu.gtceu.api.item.component.ElectricStats;
import com.gregtechceu.gtceu.api.item.component.IMaterialPartItem;
import com.gregtechceu.gtceu.common.data.models.GTModels;
import com.gregtechceu.gtceu.common.item.behavior.CoverPlaceBehavior;
import com.gregtechceu.gtceu.common.item.behavior.TooltipBehavior;
import com.gregtechceu.gtceu.data.recipe.CustomTags;
import com.gregtechceu.gtceu.utils.lang.GTCommonComponents;

import net.minecraft.network.chat.Component;
import net.minecraft.world.item.Item;

import com.tterrag.registrate.util.entry.ItemEntry;

import static com.gregtechceu.gtceu.common.data.GTItems.*;
import static com.gregtechceu.gtceu.common.data.models.GTModels.overrideModel;
import static net.terrafirmainfinity.core.InfinityCore.InfinityRegistrate;

public class InfinityItems {

    static {
        InfinityRegistrate.creativeModeTab(() -> InfinityCreativeModeTabs.INFINITY_CORE);
    }

    // Covers
    public static ItemEntry<ComponentItem> COVER_AIR_VENT = InfinityRegistrate
            .item("air_vent_cover", ComponentItem::new)
            .transform(nameAndTooltip("Air Vent Cover",
                    "Fills attached containers with dimensional Airs as §fCover§r."))
            .onRegister(attach(new CoverPlaceBehavior(InfinityCovers.AIR_VENT)))
            .register();

    // Components
    public static ItemEntry<Item> STEAM_MOTOR = InfinityRegistrate.item("steam_motor", Item::new)
            .lang("Steam Motor")
            .tag(CustomTags.ELECTRIC_MOTORS)
            .register();

    public static ItemEntry<Item> STEAM_PISTON = InfinityRegistrate.item("steam_piston", Item::new)
            .lang("Steam Piston")
            .tag(CustomTags.ELECTRIC_PISTONS)
            .register();

    // Covers
    public static ItemEntry<ComponentItem> STEAM_CONVEYOR = InfinityRegistrate
            .item("steam_conveyor", ComponentItem::new)
            .lang("Steam Conveyor")
            .onRegister(attach(new CoverPlaceBehavior(InfinityCovers.STEAM_CONVEYOR)))
            .onRegister(attach(new TooltipBehavior(t -> {
                t.tooltip(Component.translatable("item.gtceu.conveyor_module.tooltip"));
                t.tooltip(GTCommonComponents.Tooltips.itemTransferRate(4));
            })))
            .tag(CustomTags.CONVEYOR_MODULES)
            .register();

    public static ItemEntry<ComponentItem> STEAM_PUMP = InfinityRegistrate
            .item("steam_pump", ComponentItem::new)
            .lang("Steam Pump")
            .onRegister(attach(new CoverPlaceBehavior(InfinityCovers.STEAM_PUMP)))
            .onRegister(attach(new TooltipBehavior(t -> {
                t.tooltip(Component.translatable("item.gtceu.electric_pump.tooltip"));
                t.tooltip(GTCommonComponents.Tooltips.fluidTransferRate(32));
            })))
            .tag(CustomTags.ELECTRIC_PUMPS)
            .register();

    // Batteries
    public static ItemEntry<ComponentItem> BATTERY_LV_LEAD_ACID = InfinityRegistrate
            .item("lv_lead_acid_battery", ComponentItem::new)
            .transform(nameAndTooltip("Small Lead-Acid Battery", "Reusable Battery"))
            .model(overrideModel(GTCEu.id("battery"), 8))
            .onRegister(modelPredicate(GTCEu.id("battery"), ElectricStats::getStoredPredicate))
            .onRegister(attach(ElectricStats.createRechargeableBattery(80000, GTValues.LV)))
            .tag(CustomTags.LV_BATTERIES).register();

    public static ItemEntry<ComponentItem> BATTERY_LV_NICKEL_IRON = InfinityRegistrate
            .item("lv_nickel_iron_battery", ComponentItem::new)
            .transform(nameAndTooltip("Small Nickel-Iron Battery", "Reusable Battery"))
            .model(overrideModel(GTCEu.id("battery"), 8))
            .onRegister(modelPredicate(GTCEu.id("battery"), ElectricStats::getStoredPredicate))
            .onRegister(attach(ElectricStats.createRechargeableBattery(100000, GTValues.LV)))
            .tag(CustomTags.LV_BATTERIES).register();

    public static ItemEntry<ComponentItem> BATTERY_LV_NICKEL_CADMIUM = InfinityRegistrate
            .item("lv_nickel_cadmium_battery", ComponentItem::new)
            .transform(nameAndTooltip("Small Nickel-Cadmium Battery", "Reusable Battery"))
            .model(overrideModel(GTCEu.id("battery"), 8))
            .onRegister(modelPredicate(GTCEu.id("battery"), ElectricStats::getStoredPredicate))
            .onRegister(attach(ElectricStats.createRechargeableBattery(120000, GTValues.LV)))
            .tag(CustomTags.LV_BATTERIES).register();

    // Items
    public static ItemEntry<ComponentItem> ELECTRODE = InfinityRegistrate.item("electrode", ComponentItem::new)
            .lang("%s Electrode")
            .properties(p -> p.stacksTo(1))
            .model((ctx, prov) -> GTModels.createTextureModel(ctx, prov, GTCEu.id("item/material_sets/dull/rod_long")))
            .color(() -> IMaterialPartItem::getItemStackColor)
            .onRegister(attach(new ElectrodeBehavior())).register();

    public static void init() {}
}
