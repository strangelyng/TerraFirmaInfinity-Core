package net.terrafirmainfinity.core.common.data;

import net.terrafirmainfinity.core.InfinityCore;
import net.terrafirmainfinity.core.common.data.block.ICrucibleType;
import net.terrafirmainfinity.core.common.data.material.InfinityMaterials;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.common.data.GTMaterials;

import net.dries007.tfc.common.blocks.ExtendedProperties;
import net.dries007.tfc.common.blocks.devices.CrucibleBlock;
import net.dries007.tfc.util.Helpers;

import net.minecraft.core.Holder;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.TooltipFlag;

import org.jetbrains.annotations.NotNull;

import java.util.List;

public class InfinityCrucibleBlock extends CrucibleBlock {

    public ICrucibleType crucibleType;

    public InfinityCrucibleBlock(ExtendedProperties properties, ICrucibleType crucibleType) {
        super(properties);
        this.crucibleType = crucibleType;
    }

    @Override
    public void appendHoverText(ItemStack stack, Item.TooltipContext context, List<Component> tooltip, TooltipFlag tooltipFlag) {
        super.appendHoverText(stack, context, tooltip, tooltipFlag);
        tooltip.add(Component.translatable("block.tfinfinity.crucible.tooltip.heat", crucibleType.getOperatingTemperature()));
    }

    public enum CrucibleType implements StringRepresentable, ICrucibleType {

        FIRECLAY("fire_clay", 1400, GTMaterials.Fireclay, Helpers.identifier("block/devices/crucible")),
        ALUMINA("alumina", 1900, InfinityMaterials.Alumina, InfinityCore.id("block/alumina_crucible"));

        @NotNull
        private final String name;
        private final int operatingTemperature;
        @NotNull
        private final Holder<Material> material;
        @NotNull
        private final ResourceLocation texture;

        CrucibleType(String name, int operatingTemperature, Holder<Material> material, ResourceLocation texture) {
            this.name = name;
            this.operatingTemperature = operatingTemperature;
            this.material = material;
            this.texture = texture;
        }

        public int getTier() {
            return this.ordinal();
        }

        @NotNull
        public String toString() {
            return getName();
        }

        @NotNull
        public String getSerializedName() {
            return name;
        }

        @NotNull
        public String getName() {
            return this.name;
        }

        public int getOperatingTemperature() {
            return this.operatingTemperature;
        }

        @NotNull
        public Holder<Material> getMaterial() {
            return this.material;
        }

        @NotNull
        public ResourceLocation getTexture() {
            return this.texture;
        }
    }
}
