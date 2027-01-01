package net.terrafirmainfinity.core.common.machine;

import net.terrafirmainfinity.core.common.machine.multiblock.multi.*;

public class InfinityMulti {

    public static void init() {
        ElectrolyticCell.init();

        IndustrialArcFurnace.init();
        InductionFurnace.init();

        RotaryKiln.init();
        ElectricRotaryKiln.init();

        MetallurgicalConverter.init(); // NEEDS WORK
        FlashFurnace.init(); // NEEDS WORK

        // EmberTester.init();
    }
}
