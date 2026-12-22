package net.terrafirmainfinity.core.mixin.ae2;

import net.neoforged.neoforge.registries.DeferredBlock;

import appeng.core.definitions.BlockDefinition;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(BlockDefinition.class)
public interface BlockDefinitionAccessor {

    @Accessor("block")
    DeferredBlock<?> tfinfinity$getDeferredBlock();
}
