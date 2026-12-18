package net.terrafirmainfinity.core.common.machine.multiblock.multi;

import net.terrafirmainfinity.core.common.machine.part.FuelPartMachine;

import com.gregtechceu.gtceu.api.machine.feature.IMachineFeature;

public interface IFueledMultiblock extends IMachineFeature {

    FuelPartMachine<?> getFuelInput();
}
