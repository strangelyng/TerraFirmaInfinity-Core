package net.terrafirmainfinity.core.common.data;

import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialIconType;

public class InfinityMaterialIconType {

    public static final MaterialIconType toolHeadChisel = new MaterialIconType("toolHeadChisel");
    public static final MaterialIconType toolHeadKnife = new MaterialIconType("toolHeadKnife");
    public static final MaterialIconType toolHeadMace = new MaterialIconType("toolHeadMace");

    public static final MaterialIconType toolHeadMiningHammer = new MaterialIconType("toolHeadMiningHammer");
    public static final MaterialIconType toolHeadSpade = new MaterialIconType("toolHeadSpade");
    public static final MaterialIconType toolHeadButcheryKnife = new MaterialIconType("toolHeadButcheryKnife");

    public static final MaterialIconType poorRawOre = new MaterialIconType("poorRawOre");
    public static final MaterialIconType richRawOre = new MaterialIconType("richRawOre");

    public static final MaterialIconType powder = new MaterialIconType("powder");

    public static final MaterialIconType aspectus = new MaterialIconType("aspectus");

    // Used as a placeholder for TagPrefixes that are only used for setIgnored
    public static final MaterialIconType empty = new MaterialIconType("empty");

    public static void init() {}
}
