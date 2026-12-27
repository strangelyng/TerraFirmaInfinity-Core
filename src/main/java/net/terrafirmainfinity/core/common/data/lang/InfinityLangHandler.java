package net.terrafirmainfinity.core.common.data.lang;

import net.terrafirmainfinity.core.integration.emi.HotSpringsDictionary;
import net.terrafirmainfinity.core.integration.emi.OreVeinDictionary;
import net.terrafirmainfinity.core.integration.emi.OreVeinInfoRecipe;
import net.terrafirmainfinity.core.integration.emi.VolcanoFissureDictionary;
import net.terrafirmainfinity.core.utils.lang.InfinityFormatting;

import com.gregtechceu.gtceu.data.lang.LangHandler;

import net.neoforged.neoforge.common.data.LanguageProvider;

import com.tterrag.registrate.providers.RegistrateLangProvider;
import org.jetbrains.annotations.NotNull;

import java.lang.reflect.Field;
import java.util.Locale;
import java.util.Map;

public class InfinityLangHandler extends LangHandler {

    public static void init(RegistrateLangProvider provider) {
        provider.add("config.jade.plugin_tfinfinity.ember_details", "Ember Details");

        // Materials
        // replaceMaterialLang(provider, "dawnstone", "Aurichalcum");
        provider.add("item.tfinfinity.electrode.tooltip.efficiency", "Electrode Efficiency: §9%d%%");
        provider.add("machine.tfinfinity.electrode_holder.tooltip.0", "Electrode Holder for Multiblocks");
        provider.add("machine.tfinfinity.electrode_holder.tooltip.1", "Do not touch while active");
        provider.add("machine.tfinfinity.fuel_hatch.tooltip", "Liquid Fuel Input for Multiblocks");
        provider.add("machine.tfinfinity.fuel_bus.tooltip", "Solid Fuel Input for Multiblocks");

        provider.add("gui.tfinfinity.machine.electrode.missing_electrode", "Missing Electrode");
        provider.add("gui.tfinfinity.machine.electrode.efficiency", "Electrode Efficiency: %s%%");
        provider.add("gui.tfinfinity.machine.electrode.electrode_durability", "Electrode Durability: %s%%");
        provider.add("gui.tfinfinity.machine.electrode.durability_usage", "Durability Consumption Rate: %s%%");

        provider.add("gui.tfinfinity.machine.fuel.burn_time", "Burn Time Remaining: %d");
        provider.add("gui.tfinfinity.machine.fuel.hatch_consumption", "Consumes %dmb/%dt");
        provider.add("gui.tfinfinity.machine.fuel.bus_consumption", "Consumes %dx fuel every %d ticks");

        provider.add("gui.tfinfinity.recipe.crucible.material", "Crucible: %s");
        provider.add("gui.tfinfinity.machine.induction_furnace.operating_temperature", "Safe Operating Temp: %s");

        provider.add("block.tfinfinity.crucible.tooltip.heat", "§cMax Operating Temperature: §f%d K");

        provider.add("common.tfinfinity.ember_capacity", "Ember Capacity: ");
        provider.add("common.tfinfinity.max_ember_consumption", "Max Ember Consumption: ");
        provider.add("common.tfinfinity.ember_transfer", "Ember Transfer: ");
        provider.add("common.tfinfinity.ember", "\uD83D\uDD25");
        provider.add("common.tfinfinity.ember_per_tick", "\uD83D\uDD25/t");
        provider.add("gui.tfinfinity.recipe.total_ember", "Total Ember:");
        provider.add("gui.tfinfinity.recipe.ember_usage", "Ember Usage:");
        provider.add("gui.tfinfinity.recipe.ember_generation", "Ember Generation:");

        provider.add("machine.tfinfinity.ember_hatch.import.tooltip", "Ember Input for Multiblocks");
        provider.add("machine.tfinfinity.ember_hatch.export.tooltip", "Ember Output for Multiblocks");

        provider.add("gui.tfinfinity.machine.ember_hatch.capacity", "%d / %d Ember");

        provider.add("tfinfinity.jade.ember.transfer", "Transfer: %d");

        provider.add("tfinfinity.jade.redstone_control", "Redstone Control: %s");
        provider.add("tfinfinity.jade.redstone_control.true", "Inverted");
        provider.add("tfinfinity.jade.redstone_control.false", "Normal");

        provider.add("tooltip.tfinfinity.fluid_distributor.desc", "Extracts and distributes fluids while it has a redstone signal.");
        provider.add("tooltip.tfinfinity.fluid_distributor.help", "R-Click to change extract direction.");

        // Items
        addToolClassLang(provider, "Chisel");
        addToolClassLang(provider, "Mace");

        replaceToolLang(provider, "chisel", "%s Chisel");
        replaceToolLang(provider, "mace", "%s Mace");

        replaceToolLang(provider, "mv_chainsaw", "%s Chainsaw (MV)");
        replaceToolLang(provider, "ev_chainsaw", "%s Chainsaw (EV)");
        replaceToolLang(provider, "mv_wrench", "%s Wrench (MV)");
        replaceToolLang(provider, "ev_wrench", "%s Wrench (EV)");
        replaceToolLang(provider, "mv_wirecutter", "%s Wire Cutter (MV)");
        replaceToolLang(provider, "ev_wirecutter", "%s Wire Cutter (EV)");
        replaceToolLang(provider, "mv_buzzsaw", "%s Buzzsaw (MV)");
        replaceToolLang(provider, "hv_buzzsaw", "%s Buzzsaw (HV)");
        replaceToolLang(provider, "ev_buzzsaw", "%s Buzzsaw (EV)");
        replaceToolLang(provider, "iv_buzzsaw", "%s Buzzsaw (IV)");
        replaceToolLang(provider, "mv_screwdriver", "%s Screwdriver (MV)");
        replaceToolLang(provider, "ev_screwdriver", "%s Screwdriver (EV)");

        // Prospecting
        provider.add("tfinfinity.toast.ore_prospector_none", "No ores found in range.");
        provider.add("tfinfinity.toast.ore_prospector_message", "Ores found within %s §6blocks in this direction: %s");

        provider.add("tfinfinity.tooltip.ore_prospector_stats", "Scan Range: %s, Cross Section: %s x %s.");
        provider.add("tfinfinity.tooltip.ore_prospector_count", "This prospector will display ore counts.");
        provider.add("tfinfinity.tooltip.ore_prospector_xray", "This prospector will display a %s x-ray view of ore blocks.");
        provider.add("tfinfinity.tooltip.ore_prospector_mode_vein", "per-vein");
        provider.add("tfinfinity.tooltip.ore_prospector_mode_block", "per-block");

        // Materials
        provider.add("fluid.gtceu.salt", "Molten Salt");

        // InfinityEmiPlugin
        provider.add("emi.category.tfinfinity.ore_vein_info", "Ore Vein Info");
        provider.add("tfinfinity.emi.ore_veins.rarity", "Rarity: %d");
        provider.add("tfinfinity.emi.ore_veins.density", "Density: %d");
        provider.add("tfinfinity.emi.ore_veins.projected", "Below Surface: %d to %d");
        provider.add("tfinfinity.emi.ore_veins.y_ranges", "Y Level: %d to %d");
        provider.add("tfinfinity.emi.ore_veins.size", "Size: %d");
        provider.add("tfinfinity.emi.ore_veins.height", "Height: %d");
        provider.add("tfinfinity.emi.ore_veins.radius", "Radius: %d");
        provider.add("tfinfinity.emi.ore_veins.near_lava", "Requires nearby Lava");
        provider.add("tfinfinity.emi.ore_veins.indicator_depth", "Indicator depth: ");
        provider.add("tfinfinity.emi.ore_veins.biomes", "Biomes:");
        provider.add("tfinfinity.emi.ore_veins.biome_any", "Any");

        provider.add("tfinfinity.ore_vein_tag.swamp", "Swamps and Lowlands");
        provider.add("tfinfinity.ore_vein_tag.montane", "Mountains");
        provider.add("tfinfinity.ore_vein_tag.river", "Rivers and Lakes");
        provider.add("tfinfinity.ore_vein_tag.volcanic", "Volcanic");
        provider.add("tfinfinity.ore_vein_tag.collisional_mountains", "Collisional Mountains");
        provider.add("tfinfinity.ore_vein_tag.beach", "Beaches and Shores");
        provider.add("tfinfinity.ore_vein_tag.atoll", "Atolls");

        provider.add("tfinfinity.ore_vein_tag.hot_springs", "Hot Springs");
        provider.add("tfinfinity.ore_vein_tag.volcanoes", "Volcanoes");

        provider.add("tfinfinity.emi.ore_veins.rainfall", "Rainfall: ");
        provider.add("tfinfinity.emi.ore_veins.rainfall_and_below", "≤ %dmm");
        provider.add("tfinfinity.emi.ore_veins.rainfall_and_above", "≥ %dmm");
        provider.add("tfinfinity.emi.ore_veins.rainfall_range", "%d - %dmm");
        provider.add("tfinfinity.emi.ore_veins.temperature", "Temperature: ");
        provider.add("tfinfinity.emi.ore_veins.temperature_and_below", "≤ %d°C");
        provider.add("tfinfinity.emi.ore_veins.temperature_and_above", "≥ %d°C");
        provider.add("tfinfinity.emi.ore_veins.temperature_range", "%d - %d°C");
        provider.add("tfinfinity.emi.ore_veins.rarity.common", "Common");
        provider.add("tfinfinity.emi.ore_veins.rarity.uncommon", "Uncommon");
        provider.add("tfinfinity.emi.ore_veins.rarity.rare", "Rare");
        provider.add("tfinfinity.emi.ore_veins.rarity.very_rare", "Very Rare");
        provider.add("tfinfinity.emi.ore_veins.rarity.tooltip", "Spawns once every %d chunks on average");
        provider.add("tfinfinity.emi.ore_veins.rock_types", "Found in rock types:");

        provider.add("tfinfinity.ore_vein.hot_springs.emi.0", "Found beneath hot springs,");
        provider.add("tfinfinity.ore_vein.hot_springs.emi.1", "active springs are denser.");

        provider.add("tfinfinity.ore_vein.volcano_fissures.emi.0", "Found beneath volcanic");
        provider.add("tfinfinity.ore_vein.volcano_fissures.emi.1", "craters.");

        for (OreVeinInfoRecipe veinInfoRecipe : OreVeinDictionary.RECIPES) {
            String veinName = veinInfoRecipe.getKey();

            provider.add("tfinfinity.ore_vein." + veinName, InfinityFormatting.snakecaseToTitle(veinName));
        }

        for (OreVeinInfoRecipe hotSpringInfoRecipe : HotSpringsDictionary.RECIPES) {
            String veinName = hotSpringInfoRecipe.getKey();

            provider.add("tfinfinity.ore_vein." + veinName, InfinityFormatting.snakecaseToTitle(veinName));
        }

        for (OreVeinInfoRecipe volcanoFissureInfoRecipe : VolcanoFissureDictionary.RECIPES) {
            String veinName = volcanoFissureInfoRecipe.getKey();

            provider.add("tfinfinity.ore_vein." + veinName, InfinityFormatting.snakecaseToTitle(veinName));
        }

        replace(provider, "tfinfinity.ore_vein.deep_lct_deposit", "Deep Li-Ce-Ta Deposit");
        replace(provider, "tfinfinity.ore_vein.deep_pge_deposit", "Deep PGE Deposit");
        replace(provider, "tfinfinity.ore_vein.epithermal_gold_silver", "Epithermal Gold-Silver");
        replace(provider, "tfinfinity.ore_vein.normal_nickel_cobalt_copper", "Normal Ni-Co-Cu");
        replace(provider, "tfinfinity.ore_vein.normal_quartz_barite", "Normal Quartz-Barite");
        replace(provider, "tfinfinity.ore_vein.normal_stibnite_electrum", "Normal Stibnite-Electrum");
        replace(provider, "tfinfinity.ore_vein.sedex_sulfide_deposit", "SEDEX Sulfide Deposit");
        replace(provider, "tfinfinity.ore_vein.tin_tungsten_fissure", "Tin-Tungsten Fissure");
        replace(provider, "tfinfinity.ore_vein.trona_borax_basin", "Trona-Borax Basin");

        replace(provider, "tfinfinity.ore_vein.normal_diatomite_karst", "Normal Diatomite (Karst)");
        replace(provider, "tfinfinity.ore_vein.normal_tropical_bauxite", "Normal Bauxite (Tropical)");
        replace(provider, "tfinfinity.ore_vein.surface_bauxite_karst", "Surface Bauxite (Karst)");
        replace(provider, "tfinfinity.ore_vein.surface_bauxite_tropical", "Surface Bauxite (Tropical)");
    }

    public static void addToolClassLang(RegistrateLangProvider provider, String toolClass) {
        provider.add("item.gtceu.tool.class." + toolClass.toLowerCase(Locale.ROOT).replace(' ', '_'), toolClass);
    }

    public static void replaceToolLang(RegistrateLangProvider provider, String id, String name) {
        replace(provider, "item.gtceu.tool." + id, name);
    }

    public static void replace(@NotNull RegistrateLangProvider provider, @NotNull String key, @NotNull String value) {
        try {
            // the regular lang mappings
            Field field = LanguageProvider.class.getDeclaredField("data");
            field.setAccessible(true);
            // noinspection unchecked
            Map<String, String> map = (Map<String, String>) field.get(provider);
            map.put(key, value);
        } catch (NoSuchFieldException | IllegalAccessException e) {
            throw new RuntimeException("Error replacing entry in datagen.", e);
        }
    }
}
