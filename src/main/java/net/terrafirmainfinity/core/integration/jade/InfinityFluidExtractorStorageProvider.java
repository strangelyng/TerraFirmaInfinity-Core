package net.terrafirmainfinity.core.integration.jade;

import net.terrafirmainfinity.core.embers.blockentity.InfinityFluidExtractorBlockEntity;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;

import org.jetbrains.annotations.Nullable;
import snownee.jade.api.Accessor;
import snownee.jade.api.fluid.JadeFluidObject;
import snownee.jade.api.view.*;

import java.util.ArrayList;
import java.util.List;

public enum InfinityFluidExtractorStorageProvider
        implements IServerExtensionProvider<CompoundTag>, IClientExtensionProvider<CompoundTag, FluidView> {

    INSTANCE;

    @Override
    public ResourceLocation getUid() {
        return InfinityJadePlugin.FLUID_EXTRACTOR_STORAGE;
    }

    @Override
    public List<ClientViewGroup<FluidView>> getClientGroups(Accessor<?> accessor, List<ViewGroup<CompoundTag>> groups) {
        return ClientViewGroup.map(groups, FluidView::readDefault, (group, clientGroup) -> {
            if (group.id != null) {
                clientGroup.title = Component.literal(group.id);
            }
        });
    }

    @Override
    public @Nullable List<ViewGroup<CompoundTag>> getGroups(Accessor<?> accessor) {
        List<ViewGroup<CompoundTag>> tanks = new ArrayList<>();
        if (!(accessor.getTarget() instanceof InfinityFluidExtractorBlockEntity extractor)) {
            return tanks;
        }

        var tank = extractor.getFluidTank();

        if (tank.getFluidAmount() > 0) {
            tanks.add(new ViewGroup<>(List.of(FluidView.writeDefault(
                    JadeFluidObject.of(tank.getFluid().getFluid(), tank.getFluidAmount()), tank.getCapacity()))));
        }
        return tanks;
    }

    @Override
    public boolean shouldRequestData(Accessor<?> accessor) {
        if (accessor.getHitResult().getType() != HitResult.Type.BLOCK) return false;

        if (!(accessor.getHitResult() instanceof BlockHitResult blockHitResult)) return false;

        BlockEntity be = accessor.getLevel().getBlockEntity(blockHitResult.getBlockPos());
        return be instanceof InfinityFluidExtractorBlockEntity;
    }
}
