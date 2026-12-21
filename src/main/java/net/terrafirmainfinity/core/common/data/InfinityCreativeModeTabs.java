package net.terrafirmainfinity.core.common.data;

import net.terrafirmainfinity.core.InfinityCore;
import net.terrafirmainfinity.core.common.InfinityItems;

import com.gregtechceu.gtceu.api.item.IComponentItem;
import com.gregtechceu.gtceu.api.item.IGTTool;
import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;

import net.minecraft.core.NonNullList;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

import com.tterrag.registrate.util.entry.RegistryEntry;

import static net.terrafirmainfinity.core.InfinityCore.InfinityRegistrate;

public class InfinityCreativeModeTabs {

    public static RegistryEntry<CreativeModeTab, CreativeModeTab> INFINITY_CORE = InfinityRegistrate.defaultCreativeTab("creative_tab",
            builder -> builder
                    .icon(() -> InfinityItems.STEAM_MOTOR.asStack())
                    .title(InfinityRegistrate.addLang("itemGroup", InfinityCore.id("creative_tab"), InfinityCore.NAME + " Core"))
                    .build())
            .register();

    public static void init() {}

    public record RegistrateDisplayItemsGenerator(String name, GTRegistrate registrate) implements CreativeModeTab.DisplayItemsGenerator {

        @Override
        public void accept(CreativeModeTab.ItemDisplayParameters itemDisplayParameters, CreativeModeTab.Output output) {
            var tab = registrate.get(name, Registries.CREATIVE_MODE_TAB);
            for (var entry : registrate.getAll(Registries.ITEM)) {
                if (!registrate.isInCreativeTab(entry, tab)) continue;
                Item item = entry.get();
                switch (item) {
                    case IComponentItem componentItem -> {
                        NonNullList<ItemStack> list = NonNullList.create();
                        componentItem.fillItemCategory(tab.get(), list);
                        list.forEach(output::accept);
                    }
                    case IGTTool tool -> {
                        NonNullList<ItemStack> list = NonNullList.create();
                        tool.definition$fillItemCategory(tab.get(), list);
                        list.forEach(output::accept);
                    }
                    default -> output.accept(item);
                }
            }
        }
    }
}
