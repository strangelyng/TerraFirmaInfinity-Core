package net.terrafirmainfinity.core.common.data.recipe;

import net.terrafirmainfinity.core.common.data.material.InfinityMaterials;

import com.gregtechceu.gtceu.data.recipe.CraftingComponent;

import static com.gregtechceu.gtceu.api.GTValues.*;
import static com.gregtechceu.gtceu.api.data.tag.TagPrefix.*;
import static com.gregtechceu.gtceu.common.data.GTMaterials.*;

public class InfinityCraftingComponents {

    public static CraftingComponent EMBER_CRYSTALS;
    public static CraftingComponent EMBERS_RODS;
    public static CraftingComponent EMBERS_FRAMES;

    public static void init() {
        EMBER_CRYSTALS = CraftingComponent.of("ember_crystals", gem, InfinityMaterials.Ember)
                .add(ULV, gemFlawed, InfinityMaterials.Ember)
                .add(LV, gem, InfinityMaterials.Ember)
                .add(MV, gem, InfinityMaterials.Ember)
                .add(HV, gemFlawless, InfinityMaterials.Ember)
                .add(EV, gemFlawless, InfinityMaterials.Ember);

        EMBERS_RODS = CraftingComponent.of("emitter_rods", rodLong, Bronze)
                .add(ULV, rodLong, Bronze)
                .add(LV, rodLong, WroughtIron)
                .add(MV, rodLong, Aluminium)
                .add(HV, rodLong, StainlessSteel)
                .add(EV, rodLong, Titanium);

        EMBERS_FRAMES = CraftingComponent.of("embers_frames", frameGt, Bronze)
                .add(ULV, frameGt, Bronze)
                .add(LV, frameGt, Steel)
                .add(MV, frameGt, Aluminium)
                .add(HV, frameGt, StainlessSteel)
                .add(EV, frameGt, Titanium);
    }
}
