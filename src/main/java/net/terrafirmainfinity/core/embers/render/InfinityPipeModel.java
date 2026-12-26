/*
 * This class is adapted from EmbersRekindled-Reignited,
 * which is licensed under The MIT License
 * A copy of is licenses can be found here:
 * https://opensource.org/license/mit
 */
package net.terrafirmainfinity.core.embers.render;

import net.minecraft.client.renderer.block.model.BlockModel;
import net.minecraft.client.renderer.block.model.ItemOverrides;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.client.resources.model.*;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.neoforged.neoforge.client.model.geometry.IGeometryBakingContext;
import net.neoforged.neoforge.client.model.geometry.IGeometryLoader;
import net.neoforged.neoforge.client.model.geometry.IUnbakedGeometry;

import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;

import java.util.function.Function;

import static com.rekindled.embers.render.PipeModel.getRotatedModels;

public class InfinityPipeModel implements IUnbakedGeometry<InfinityPipeModel> {

    BlockModel centerModel;
    BlockModel connectionModel;
    BlockModel connectionModel2;
    BlockModel endModel;
    BlockModel endModel2;
    BlockModel connectionModelArrow;
    BlockModel connectionModelArrow2;
    BlockModel endModelArrow;
    BlockModel endModelArrow2;

    public InfinityPipeModel(BlockModel centerModel, BlockModel connectionModel, BlockModel connectionModel2, BlockModel endModel,
                             BlockModel endModel2,
                             BlockModel connectionModelArrow, BlockModel connectionModelArrow2, BlockModel endModelArrow,
                             BlockModel endModelArrow2) {
        this.centerModel = centerModel;
        this.connectionModel = connectionModel;
        this.connectionModel2 = connectionModel2;
        this.endModel = endModel;
        this.endModel2 = endModel2;
        this.connectionModelArrow = connectionModelArrow;
        this.connectionModelArrow2 = connectionModelArrow2;
        this.endModelArrow = endModelArrow;
        this.endModelArrow2 = endModelArrow2;
    }

    @Override
    public BakedModel bake(IGeometryBakingContext context, ModelBaker baker, Function<Material, TextureAtlasSprite> spriteGetter,
                           ModelState modelState, ItemOverrides overrides) {
        BakedModel[] connectionModels = getRotatedModels(context, baker, spriteGetter, connectionModel, connectionModel2);
        BakedModel[] endModels = getRotatedModels(context, baker, spriteGetter, endModel, endModel2);
        BakedModel[] connectionArrowModels = getRotatedModels(context, baker, spriteGetter, connectionModelArrow, connectionModelArrow2);
        BakedModel[] endArrowModels = getRotatedModels(context, baker, spriteGetter, endModelArrow, endModelArrow2);

        return new BakedInfinityPipeModel(centerModel.bake(baker, spriteGetter, modelState), connectionModels, endModels,
                connectionArrowModels, endArrowModels);
    }

    @Override
    public void resolveParents(Function<ResourceLocation, UnbakedModel> modelGetter, IGeometryBakingContext context) {
        centerModel.resolveParents(modelGetter);
        connectionModel.resolveParents(modelGetter);
        connectionModel2.resolveParents(modelGetter);
        endModel.resolveParents(modelGetter);
        endModel2.resolveParents(modelGetter);
        connectionModelArrow.resolveParents(modelGetter);
        connectionModelArrow2.resolveParents(modelGetter);
        endModelArrow.resolveParents(modelGetter);
        endModelArrow2.resolveParents(modelGetter);
    }

    public static final class Loader implements IGeometryLoader<InfinityPipeModel> {

        public static final Loader INSTANCE = new Loader();

        // spotless:off
        @Override
        public InfinityPipeModel read(JsonObject jsonObject, JsonDeserializationContext deserializationContext) throws JsonParseException {
            BlockModel centerModel = deserializationContext.deserialize(GsonHelper.getAsJsonObject(jsonObject, "center"), BlockModel.class);
            BlockModel connectionModel = deserializationContext.deserialize(GsonHelper.getAsJsonObject(jsonObject, "connection"), BlockModel.class);
            BlockModel connectionModel2 = deserializationContext.deserialize(GsonHelper.getAsJsonObject(jsonObject, "connection2"), BlockModel.class);
            BlockModel endModel = deserializationContext.deserialize(GsonHelper.getAsJsonObject(jsonObject, "end"), BlockModel.class);
            BlockModel endModel2 = deserializationContext.deserialize(GsonHelper.getAsJsonObject(jsonObject, "end2"), BlockModel.class);
            BlockModel connectionModelArrow = deserializationContext.deserialize(GsonHelper.getAsJsonObject(jsonObject, "connection_arrow"), BlockModel.class);
            BlockModel connectionModelArrow2 = deserializationContext.deserialize(GsonHelper.getAsJsonObject(jsonObject, "connection_arrow2"), BlockModel.class);
            BlockModel endModelArrow = deserializationContext.deserialize(GsonHelper.getAsJsonObject(jsonObject, "end_arrow"), BlockModel.class);
            BlockModel endModelArrow2 = deserializationContext.deserialize(GsonHelper.getAsJsonObject(jsonObject, "end_arrow2"), BlockModel.class);

            return new InfinityPipeModel(centerModel, connectionModel, connectionModel2, endModel, endModel2, connectionModelArrow, connectionModelArrow2, endModelArrow, endModelArrow2);
        }
        // spotless:on
    }
}
