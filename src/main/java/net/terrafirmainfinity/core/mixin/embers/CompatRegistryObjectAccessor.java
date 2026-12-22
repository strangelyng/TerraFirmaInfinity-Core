package net.terrafirmainfinity.core.mixin.embers;

import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.registries.DeferredHolder;

import com.rekindled.embers.util.CompatRegistryObject;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(CompatRegistryObject.class)
public interface CompatRegistryObjectAccessor {

    @Accessor("holder")
    DeferredHolder<Item, ?> tfinfinity$getItemHolder();

    @Accessor("holder")
    DeferredHolder<Block, ?> tfinfinity$getBlockHolder();
}
