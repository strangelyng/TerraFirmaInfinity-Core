package net.terrafirmainfinity.core.common.data.block;

import net.terrafirmainfinity.core.api.InfinityAPI;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;

import net.minecraft.core.Holder;
import net.minecraft.network.codec.ByteBufCodecs;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.neoforge.common.util.Lazy;

import com.mojang.serialization.Codec;
import io.netty.buffer.ByteBuf;
import org.jetbrains.annotations.Nullable;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;

/**
 * Based on {@link com.gregtechceu.gtceu.api.block.ICoilType}
 */
public interface ICrucibleType {

    Codec<ICrucibleType> CODEC = Codec.STRING.xmap(
            (name) -> InfinityAPI.CRUCIBLES.keySet()
                    .stream()
                    .filter(type -> type.getName().equals(name))
                    .findFirst()
                    .orElseThrow(
                            () -> new RuntimeException("ICrucibleType " + name + " not found in InfinityAPI.CRUCIBLES")),
            ICrucibleType::getName);

    StreamCodec<ByteBuf, ICrucibleType> STREAM_CODEC = ByteBufCodecs.STRING_UTF8.map(
            (name) -> InfinityAPI.CRUCIBLES.keySet()
                    .stream()
                    .filter(type -> type.getName().equals(name))
                    .findFirst()
                    .orElseThrow(
                            () -> new RuntimeException("ICrucibleType " + name + " not found in InfinityAPI.CRUCIBLES")),
            ICrucibleType::getName);

    /**
     * @return the Unique Name of the Crucible
     */
    String getName();

    /**
     * @return the maximum operating temperature of the Crucible
     */
    int getOperatingTemperature();

    /**
     * @return the tier of the Crucible
     */
    int getTier();

    /**
     * @return the {@link Material} of the Crucible if it has one, otherwise {@code null}
     */
    @Nullable
    Holder<Material> getMaterial();

    /**
     * @return the {@link ResourceLocation} defining the texture location of the crucible
     */
    ResourceLocation getTexture();

    Lazy<ICrucibleType[]> ALL_CRUCIBLES_TEMPERATURE_SORTED = Lazy.of(() -> InfinityAPI.CRUCIBLES.keySet().stream()
            .sorted(Comparator.comparingInt(ICrucibleType::getOperatingTemperature))
            .toArray(ICrucibleType[]::new));

    @Nullable
    static ICrucibleType getMinRequiredType(int requiredTemperature) {
        return Arrays.stream(ALL_CRUCIBLES_TEMPERATURE_SORTED.get())
                .filter(crucible -> crucible.getOperatingTemperature() >= requiredTemperature)
                .findFirst().orElse(null);
    }

    @Nullable
    static ICrucibleType getByName(String name) {
        return Arrays.stream(ALL_CRUCIBLES_TEMPERATURE_SORTED.get())
                .filter(crucible -> Objects.equals(crucible.getName(), name))
                .findFirst().orElse(null);
    }
}
