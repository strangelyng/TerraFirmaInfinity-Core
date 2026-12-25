/*
 * This class is adapted from EmbersRekindled-Reignited,
 * which is licensed under The MIT License
 * A copy of is licenses can be found here:
 * https://opensource.org/license/mit
 */
package net.terrafirmainfinity.core.embers.render;

import com.rekindled.embers.blockentity.PipeBlockEntityBase;
import com.rekindled.embers.render.BakedPipeModel;
import net.minecraft.client.renderer.RenderType;
import net.minecraft.client.renderer.block.model.BakedQuad;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.resources.model.BakedModel;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.BlockAndTintGetter;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.BakedModelWrapper;
import net.neoforged.neoforge.client.model.data.ModelData;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class BakedInfinityPipeModel extends BakedModelWrapper<BakedModel> {

    private final BakedModel centerModel;
    private BakedModel[] connectionModel;
    private BakedModel[] endModel;
    private BakedModel[] connectionFacingModel;
    private BakedModel[] endFacingModel;

    public static final List<BakedQuad> EMPTY = new ArrayList<BakedQuad>();

    public final List<BakedQuad>[] QUAD_CACHE = new List[729];

    public BakedInfinityPipeModel(BakedModel centerModel, BakedModel[] connectionModel, BakedModel[] endModel, BakedModel[] connectionFacingModel, BakedModel[] endFacingModel) {
        super(centerModel);
        this.centerModel = centerModel;
        this.connectionModel = connectionModel;
        this.endModel = endModel;
        this.connectionFacingModel = connectionFacingModel;
        this.endFacingModel = endFacingModel;
    }

    @Override
    public ModelData getModelData(BlockAndTintGetter level, BlockPos pos, BlockState state, ModelData modelData) {
        BlockEntity blockEntity = level.getBlockEntity(pos);
        if (blockEntity instanceof PipeBlockEntityBase pipe) {
            return pipe.getModelData();
        }
        return super.getModelData(level, pos, state, modelData);
    }

    @Override
    public List<BakedQuad> getQuads(@Nullable BlockState state, @Nullable Direction side, RandomSource rand, ModelData data, RenderType renderType) {
        if (side != null)
            return EMPTY;
        int[] sides = data.get(PipeBlockEntityBase.DATA_TYPE);

        Optional<Direction> facing = state.getOptionalValue(BlockStateProperties.FACING);

        int facingIndex = facing.isPresent() ? facing.get().get3DDataValue() : -1;

        if (sides != null) {
            List<BakedQuad> quads = QUAD_CACHE[BakedPipeModel.getCacheIndex(sides)];
            if (quads != null)
                return quads;

            quads = new ArrayList<BakedQuad>();
            quads.addAll(centerModel.getQuads(state, side, rand, data, renderType));
            if (quads.isEmpty())
                return quads;

            for (int i = 0; i < sides.length; i++) {
                if (i == facingIndex) {
                    if (sides[i] == 1) {
                        quads.addAll(connectionFacingModel[i].getQuads(state, side, rand, data, renderType));
                    } else if (sides[i] == 2) {
                        quads.addAll(endFacingModel[i].getQuads(state, side, rand, data, renderType));
                    }
                } else {
                    if (sides[i] == 1) {
                        quads.addAll(connectionModel[i].getQuads(state, side, rand, data, renderType));
                    } else if (sides[i] == 2) {
                        quads.addAll(endModel[i].getQuads(state, side, rand, data, renderType));
                    }
                }
                if (!quads.isEmpty())
                    QUAD_CACHE[BakedPipeModel.getCacheIndex(sides)] = new ArrayList<BakedQuad>(quads);
            }
            return quads;
        }
        return centerModel.getQuads(state, side, rand, data, renderType);
    }

    @Override
    public boolean useAmbientOcclusion() {
        return centerModel.useAmbientOcclusion();
    }

    @Override
    public boolean isGui3d() {
        return centerModel.isGui3d();
    }

    @Override
    public boolean usesBlockLight() {
        return centerModel.usesBlockLight();
    }

    @Override
    public boolean isCustomRenderer() {
        return centerModel.isCustomRenderer();
    }

    @Override
    public ItemOverrides getOverrides() {
        return ItemOverrides.EMPTY;
    }
}
