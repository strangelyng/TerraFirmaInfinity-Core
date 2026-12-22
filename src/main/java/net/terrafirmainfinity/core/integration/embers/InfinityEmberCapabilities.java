/*
 * This class is adapted from CosmicCore, which is licensed under LGPL-3.0
 * A copy of the license can be found here:
 * https://www.gnu.org/licenses/lgpl-3.0.en.html
 */
package net.terrafirmainfinity.core.integration.embers;

import net.terrafirmainfinity.core.common.data.InfinityBlockEntities;
import net.terrafirmainfinity.core.common.data.InfinityMachines;
import net.terrafirmainfinity.core.common.machine.part.EmberHatchPartMachine;
import net.terrafirmainfinity.core.embers.blockentity.InfinityEmberEmitterBlockEntity;
import net.terrafirmainfinity.core.embers.blockentity.InfinityEmberReceptorBlockEntity;

import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.MetaMachine;
import com.gregtechceu.gtceu.api.registry.registrate.entry.MachineEntry;

import net.neoforged.neoforge.capabilities.RegisterCapabilitiesEvent;

import com.rekindled.embers.api.capabilities.EmbersCapabilities;
import com.tterrag.registrate.util.entry.BlockEntityEntry;

public class InfinityEmberCapabilities {

    public static void register(RegisterCapabilitiesEvent event) {
        for (BlockEntityEntry<InfinityEmberEmitterBlockEntity> entry : InfinityBlockEntities.INFINITY_EMBER_EMITTER_BE.values()) {
            event.registerBlockEntity(EmbersCapabilities.EMBER_BLOCK_CAPABILITY, entry.get(), (be, dir) -> be.capability);
        }

        for (BlockEntityEntry<InfinityEmberReceptorBlockEntity> entry : InfinityBlockEntities.INFINITY_EMBER_RECEPTOR_BE.values()) {
            event.registerBlockEntity(EmbersCapabilities.EMBER_BLOCK_CAPABILITY, entry.get(), (be, dir) -> be.capability);
        }

        registerHatches(event, InfinityMachines.EMBER_IMPORT_HATCH);
        registerHatches(event, InfinityMachines.EMBER_EXPORT_HATCH);
    }

    public static void registerHatches(RegisterCapabilitiesEvent event, MachineEntry<MachineDefinition>[] definitions) {
        for (MachineEntry<MachineDefinition> definition : definitions) {
            if (definition == null) continue;
            event.registerBlock(EmbersCapabilities.EMBER_BLOCK_CAPABILITY, (level, pos, state, be, side) -> {
                if (MetaMachine.getMachine(level, pos) instanceof EmberHatchPartMachine emberHatch) {
                    return new IOGatedEmberCapability(emberHatch.emberContainer.capability,
                            emberHatch.emberContainer.getHandlerIO());
                }
                return null;
            }, definition.getBlock());
        }
    }
}
