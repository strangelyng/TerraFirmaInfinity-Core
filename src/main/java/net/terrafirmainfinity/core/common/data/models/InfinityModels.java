package net.terrafirmainfinity.core.common.data.models;

import net.terrafirmainfinity.core.InfinityCore;
import net.terrafirmainfinity.core.common.data.InfinityCrucibleBlock;
import net.terrafirmainfinity.core.common.data.block.DamagedCrucibleBlock;
import net.terrafirmainfinity.core.common.data.block.ICrucibleType;
import net.terrafirmainfinity.core.embers.InfinityFluidExtractorBlock;
import net.terrafirmainfinity.core.embers.render.InfinityPipeModelBuilder;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.registry.registrate.builder.MachineBuilder;
import com.gregtechceu.gtceu.api.registry.registrate.provider.GTBlockstateProvider;

import net.dries007.tfc.TerraFirmaCraft;
import net.dries007.tfc.common.blocks.soil.ConnectedGrassBlock;

import net.minecraft.core.Direction;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.neoforged.neoforge.client.model.generators.BlockModelProvider;
import net.neoforged.neoforge.client.model.generators.ConfiguredModel;
import net.neoforged.neoforge.client.model.generators.ModelFile;
import net.neoforged.neoforge.client.model.generators.MultiPartBlockStateBuilder;

import com.rekindled.embers.Embers;
import com.rekindled.embers.block.EmberEmitterBlock;
import com.tterrag.registrate.providers.DataGenContext;
import com.tterrag.registrate.providers.RegistrateBlockstateProvider;
import com.tterrag.registrate.util.nullness.NonNullBiConsumer;

import static com.gregtechceu.gtceu.api.machine.property.GTMachineModelProperties.IS_ACTIVE;
import static com.gregtechceu.gtceu.api.machine.property.GTMachineModelProperties.IS_FORMED;
import static com.gregtechceu.gtceu.common.data.models.GTMachineModels.tieredHullTextures;

public class InfinityModels {

    public static NonNullBiConsumer<DataGenContext<Block, Block>, RegistrateBlockstateProvider> cubeColumn(ResourceLocation side,
                                                                                                           ResourceLocation top) {
        return (ctx, prov) -> {
            prov.simpleBlock(ctx.getEntry(), prov.models().cubeColumn(ctx.getName(),
                    side,
                    top));
        };
    }

    public static NonNullBiConsumer<DataGenContext<Block, Block>, RegistrateBlockstateProvider> createDwarvenCasingModel(String material) {
        return (ctx, prov) -> {
            prov.simpleBlock(ctx.getEntry(), prov.models().cubeBottomTop(ctx.getName(),
                    InfinityCore.id("block/casings/dwarven/%s/side".formatted(material)),
                    InfinityCore.id("block/casings/dwarven/%s/bottom".formatted(material)),
                    InfinityCore.id("block/casings/dwarven/%s/top".formatted(material))));
        };
    }

    public static MachineBuilder.ModelInitializer createElectrodeHolderModel() {
        return (ctx, prov, builder) -> {
            BlockModelProvider models = prov.models();
            var unformedModel = models.nested()
                    .parent(models.getExistingFile(InfinityCore.id("block/machine/template/electrode_holder/block")));
            tieredHullTextures(unformedModel, builder.getOwner().getTier());
            var formedModel = models.nested()
                    .parent(models.getExistingFile(GTCEu.id("block/cube/tinted/bottom_top")));
            tieredHullTextures(formedModel, builder.getOwner().getTier());

            builder.part(unformedModel)
                    .condition(IS_FORMED, false)
                    .end();
            builder.part(formedModel)
                    .condition(IS_FORMED, true)
                    .end();
            builder.part(InfinityCore.id("block/machine/template/electrode_holder/overlay"))
                    .condition(IS_FORMED, true)
                    .end();
            builder.part(InfinityCore.id("block/machine/template/electrode_holder/active"))
                    .condition(IS_ACTIVE, true)
                    .end();

            builder.addReplaceableTextures("bottom", "top", "side");
        };
    }

    public static NonNullBiConsumer<DataGenContext<Block, InfinityCrucibleBlock>, RegistrateBlockstateProvider> createCrucibleModel(ICrucibleType crucibleType) {
        return (ctx, prov) -> {
            String name = ctx.getName();
            Block block = ctx.getEntry();

            ResourceLocation textureLocation = crucibleType.getTexture();

            ResourceLocation sideTexture = ResourceLocation.fromNamespaceAndPath(textureLocation.getNamespace(),
                    textureLocation.getPath() + "/side");
            ResourceLocation topTexture = ResourceLocation.fromNamespaceAndPath(textureLocation.getNamespace(),
                    textureLocation.getPath() + "/top");

            ModelFile base = prov.models()
                    .withExistingParent("block/" + name, ResourceLocation.fromNamespaceAndPath(TerraFirmaCraft.MOD_ID, "block/crucible"))
                    .texture("side", sideTexture)
                    .texture("top", topTexture)
                    .texture("particle", sideTexture);
            ModelFile connection = prov.models()
                    .getExistingFile(ResourceLocation.fromNamespaceAndPath(TerraFirmaCraft.MOD_ID, "block/crucible_connection"));

            MultiPartBlockStateBuilder builder = prov.getMultipartBuilder(block);

            builder.part().modelFile(base).addModel();
            builder.part().modelFile(connection).rotationY(270).addModel().condition(BlockStateProperties.NORTH, true);
            builder.part().modelFile(connection).rotationY(0).addModel().condition(BlockStateProperties.EAST, true);
            builder.part().modelFile(connection).rotationY(90).addModel().condition(BlockStateProperties.SOUTH, true);
            builder.part().modelFile(connection).rotationY(180).addModel().condition(BlockStateProperties.WEST, true);
        };
    }

    public static NonNullBiConsumer<DataGenContext<Block, DamagedCrucibleBlock>, RegistrateBlockstateProvider> createDamagedCrucibleModel(ICrucibleType crucibleType) {
        return (ctx, prov) -> {
            String name = ctx.getName();
            Block block = ctx.getEntry();

            ResourceLocation textureLocation = crucibleType.getTexture();

            ResourceLocation sideTexture = ResourceLocation.fromNamespaceAndPath(textureLocation.getNamespace(),
                    textureLocation.getPath() + "/side");
            ResourceLocation topTexture = ResourceLocation.fromNamespaceAndPath(textureLocation.getNamespace(),
                    textureLocation.getPath() + "/top");

            ModelFile base = prov.models()
                    .withExistingParent("block/" + name,
                            ResourceLocation.fromNamespaceAndPath(InfinityCore.MOD_ID, "block/crucible_damaged"))
                    .texture("side", sideTexture)
                    .texture("top", topTexture)
                    .texture("particle", sideTexture);

            prov.simpleBlock(block, base);
        };
    }

    public static NonNullBiConsumer<DataGenContext<Block, ? extends Block>, GTBlockstateProvider> createEmberEmitterModel(String tierKey) {
        return (ctx, prov) -> {
            String name = ctx.getName();
            Block block = ctx.getEntry();

            ModelFile model = prov.models()
                    .withExistingParent("block/" + name,
                            ResourceLocation.fromNamespaceAndPath(Embers.MODID, "block/ember_emitter"))
                    .texture("0", InfinityCore.id("block/puff_plating_" + tierKey))
                    .texture("1", InfinityCore.id("block/puff_tex_" + tierKey))
                    .texture("particle", InfinityCore.id("block/puff_tex_" + tierKey));

            ModelFile pipeEnd = prov.models().getExistingFile(ResourceLocation.fromNamespaceAndPath(Embers.MODID, "block/fluid_pipe_end"));
            ModelFile pipeEnd2 = prov.models()
                    .getExistingFile(ResourceLocation.fromNamespaceAndPath(Embers.MODID, "block/fluid_pipe_end_2"));

            MultiPartBlockStateBuilder builder = prov.getMultipartBuilder(block);

            builder.part().modelFile(model)
                    .addModel().condition(BlockStateProperties.FACING, Direction.UP);
            builder.part().modelFile(model).rotationX(180)
                    .addModel().condition(BlockStateProperties.FACING, Direction.DOWN);
            builder.part().modelFile(model).rotationX(90)
                    .addModel().condition(BlockStateProperties.FACING, Direction.NORTH);
            builder.part().modelFile(model).rotationX(90).rotationY(180)
                    .addModel().condition(BlockStateProperties.FACING, Direction.SOUTH);
            builder.part().modelFile(model).rotationX(90).rotationY(90)
                    .addModel().condition(BlockStateProperties.FACING, Direction.EAST);
            builder.part().modelFile(model).rotationX(90).rotationY(270)
                    .addModel().condition(BlockStateProperties.FACING, Direction.WEST);

            builder.part().modelFile(pipeEnd)
                    .addModel()
                    .condition(BlockStateProperties.FACING, Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST)
                    .condition(EmberEmitterBlock.DIRECTIONS[0], true);

            builder.part().modelFile(pipeEnd2).rotationX(180)
                    .addModel()
                    .condition(BlockStateProperties.FACING, Direction.NORTH, Direction.SOUTH, Direction.EAST, Direction.WEST)
                    .condition(EmberEmitterBlock.DIRECTIONS[1], true);

            // Pair
            builder.part().modelFile(pipeEnd).rotationX(90).rotationY(180)
                    .addModel()
                    .condition(BlockStateProperties.FACING, Direction.EAST, Direction.WEST)
                    .condition(EmberEmitterBlock.DIRECTIONS[2], true);

            builder.part().modelFile(pipeEnd).rotationX(90).rotationY(180)
                    .addModel()
                    .condition(BlockStateProperties.FACING, Direction.UP, Direction.DOWN).condition(EmberEmitterBlock.DIRECTIONS[0], true);
            // End Pair

            // Pair
            builder.part().modelFile(pipeEnd2).rotationX(90)
                    .addModel()
                    .condition(BlockStateProperties.FACING, Direction.EAST, Direction.WEST)
                    .condition(EmberEmitterBlock.DIRECTIONS[3], true);

            builder.part().modelFile(pipeEnd2).rotationX(90)
                    .addModel()
                    .condition(BlockStateProperties.FACING, Direction.UP, Direction.DOWN).condition(EmberEmitterBlock.DIRECTIONS[1], true);
            // End Pair

            builder.part().modelFile(pipeEnd).rotationX(90).rotationY(90)
                    .addModel()
                    .condition(BlockStateProperties.FACING, Direction.UP, Direction.DOWN, Direction.NORTH, Direction.SOUTH)
                    .condition(EmberEmitterBlock.DIRECTIONS[2], true);

            builder.part().modelFile(pipeEnd2).rotationX(90).rotationY(270)
                    .addModel()
                    .condition(BlockStateProperties.FACING, Direction.UP, Direction.DOWN, Direction.NORTH, Direction.SOUTH)
                    .condition(EmberEmitterBlock.DIRECTIONS[3], true);
        };
    }

    public static NonNullBiConsumer<DataGenContext<Block, InfinityFluidExtractorBlock>, RegistrateBlockstateProvider> createFluidDistributorModel(String tierKey) {
        return (ctx, prov) -> {
            String name = ctx.getName();
            Block block = ctx.getEntry();
            BlockModelProvider models = prov.models();

            // spotless:off
            ResourceLocation fluidPipeEnd = ResourceLocation.fromNamespaceAndPath(Embers.MODID, "block/fluid_pipe_end");
            ResourceLocation fluidPipeConnection = ResourceLocation.fromNamespaceAndPath(Embers.MODID, "block/fluid_pipe_connection");
            ResourceLocation fluidPipeEnd2 = ResourceLocation.fromNamespaceAndPath(Embers.MODID, "block/fluid_pipe_end_2");
            ResourceLocation fluidPipeConnection2 = ResourceLocation.fromNamespaceAndPath(Embers.MODID, "block/fluid_pipe_connection_2");
            ResourceLocation fluidExtractorCenter = ResourceLocation.fromNamespaceAndPath(Embers.MODID, "block/fluid_extractor_center");

            ModelFile fluidPipeEndModel = models.getExistingFile(fluidPipeEnd);
            ModelFile fluidPipeConnectionModel = models.getExistingFile(fluidPipeConnection);
            ModelFile fluidPipeEndModel2 = models.getExistingFile(fluidPipeEnd2);
            ModelFile fluidPipeConnectionModel2 = models.getExistingFile(fluidPipeConnection2);

            ModelFile fluidExtractorCenterModel = models.withExistingParent("block/" + name + "_center", fluidExtractorCenter)
                    .texture("particle", InfinityCore.id("block/fluid_pipe_tex_" + tierKey))
                    .texture("pipe", InfinityCore.id("block/fluid_pipe_tex_" + tierKey));

            ResourceLocation arrowTex = InfinityCore.id("block/fluid_pipe_tex_arrow");
            ResourceLocation arrowTexOn = InfinityCore.id("block/fluid_pipe_tex_arrow_on");

            ModelFile fluidPipeEndArrowModel = models.withExistingParent("block/pipe_end_arrow", fluidPipeEnd).texture("pipe", arrowTex);
            ModelFile fluidPipeConnectionArrowModel = models.withExistingParent("block/pipe_connection_arrow", fluidPipeConnection).texture("pipe", arrowTex);
            ModelFile fluidPipeEndArrowModel2 = models.withExistingParent("block/pipe_end_2_arrow", fluidPipeEnd2).texture("pipe", arrowTex);
            ModelFile fluidPipeConnectionArrowModel2 = models .withExistingParent("block/pipe_connection_2_arrow", fluidPipeConnection2).texture("pipe", arrowTex);

            ModelFile fluidPipeEndArrowModelOn = models.withExistingParent("block/pipe_end_arrow_on", fluidPipeEnd).texture("pipe", arrowTexOn);
            ModelFile fluidPipeConnectionArrowModelOn = models.withExistingParent("block/pipe_connection_arrow_on", fluidPipeConnection).texture("pipe", arrowTexOn);
            ModelFile fluidPipeEndArrowModel2On = models.withExistingParent("block/pipe_end_2_arrow_on", fluidPipeEnd2).texture("pipe", arrowTexOn);
            ModelFile fluidPipeConnectionArrowModel2On = models .withExistingParent("block/pipe_connection_2_arrow_on", fluidPipeConnection2).texture("pipe", arrowTexOn);
            // spotless:on

            ModelFile fluidExtractorModel = models.withExistingParent("block/" + name,
                    ResourceLocation.withDefaultNamespace("block/block"))
                    .customLoader(InfinityPipeModelBuilder::begin)
                    .parts(models.nested().parent(fluidExtractorCenterModel),
                            models.nested().parent(fluidPipeConnectionModel),
                            models.nested().parent(fluidPipeConnectionModel2),
                            models.nested().parent(fluidPipeEndModel),
                            models.nested().parent(fluidPipeEndModel2),
                            models.nested().parent(fluidPipeConnectionArrowModel),
                            models.nested().parent(fluidPipeConnectionArrowModel2),
                            models.nested().parent(fluidPipeEndArrowModel),
                            models.nested().parent(fluidPipeEndArrowModel2))
                    .end();

            ModelFile fluidExtractorModelOn = models.withExistingParent("block/" + name + "_on",
                    ResourceLocation.withDefaultNamespace("block/block"))
                    .customLoader(InfinityPipeModelBuilder::begin)
                    .parts(models.nested().parent(fluidExtractorCenterModel),
                            models.nested().parent(fluidPipeConnectionModel),
                            models.nested().parent(fluidPipeConnectionModel2),
                            models.nested().parent(fluidPipeEndModel),
                            models.nested().parent(fluidPipeEndModel2),
                            models.nested().parent(fluidPipeConnectionArrowModelOn),
                            models.nested().parent(fluidPipeConnectionArrowModel2On),
                            models.nested().parent(fluidPipeEndArrowModelOn),
                            models.nested().parent(fluidPipeEndArrowModel2On))
                    .end();

            prov.getVariantBuilder(block)
                    .forAllStatesExcept(state -> {
                        Boolean powered = state.getValue(BlockStateProperties.POWERED);

                        return ConfiguredModel.builder()
                                .modelFile(models
                                        .getExistingFile(InfinityCore.id("block/" + name + (powered ? "_on" : ""))))
                                .build();
                    }, BlockStateProperties.FACING, BlockStateProperties.WATERLOGGED);
        };
    }

    public static NonNullBiConsumer<DataGenContext<Block, ConnectedGrassBlock>, RegistrateBlockstateProvider> createTFCConnectedGrassModel() {
        return (ctx, prov) -> {
            String name = ctx.getName();
            Block block = ctx.getEntry();
            ModelFile modelBottom = prov.models()
                    .withExistingParent("block/" + name + "/bottom",
                            ResourceLocation.fromNamespaceAndPath(TerraFirmaCraft.MOD_ID, "block/grass_bottom"))
                    .texture("texture", InfinityCore.id("block/" + name.replace("_grass", "")));
            ModelFile modelSide = prov.models()
                    .withExistingParent("block/" + name + "/side",
                            ResourceLocation.fromNamespaceAndPath(TerraFirmaCraft.MOD_ID, "block/grass_side"))
                    .texture("texture", InfinityCore.id("block/" + name.replace("_grass", "")));
            ModelFile modelTop = prov.models()
                    .withExistingParent("block/" + name + "/top",
                            ResourceLocation.fromNamespaceAndPath(TerraFirmaCraft.MOD_ID, "block/grass_top"))
                    .texture("texture", InfinityCore.id("block/" + name.replace("_grass", "")));
            ModelFile modelSnowySide = prov.models()
                    .withExistingParent("block/" + name + "/snowy_side",
                            ResourceLocation.fromNamespaceAndPath(TerraFirmaCraft.MOD_ID, "block/grass_snowy_side"))
                    .texture("texture", InfinityCore.id("block/" + name.replace("_grass", "")));
            ModelFile modelSnowyTop = prov.models()
                    .withExistingParent("block/" + name + "/snowy_top",
                            ResourceLocation.fromNamespaceAndPath(TerraFirmaCraft.MOD_ID, "block/grass_snowy_top"))
                    .texture("texture", InfinityCore.id("block/" + name.replace("_grass", "")));

            MultiPartBlockStateBuilder builder = prov.getMultipartBuilder(block);

            builder.part().modelFile(modelBottom).rotationX(90).addModel();
            builder.part().modelFile(modelTop).rotationX(270).rotationY(90).nextModel()
                    .modelFile(modelTop).rotationX(270).nextModel()
                    .modelFile(modelTop).rotationX(270).rotationY(180).nextModel()
                    .modelFile(modelTop).rotationX(270).rotationY(270)
                    .addModel().condition(BlockStateProperties.SNOWY, false);
            builder.part().modelFile(modelSnowyTop).rotationX(270).rotationY(90).nextModel()
                    .modelFile(modelSnowyTop).rotationX(270).nextModel()
                    .modelFile(modelSnowyTop).rotationX(270).rotationY(180).nextModel()
                    .modelFile(modelSnowyTop).rotationX(270).rotationY(270)
                    .addModel().condition(BlockStateProperties.SNOWY, true);
            builder.part().modelFile(modelTop).addModel().condition(BlockStateProperties.NORTH, true).condition(BlockStateProperties.SNOWY,
                    false);
            builder.part().modelFile(modelTop).rotationY(90).addModel().condition(BlockStateProperties.EAST, true)
                    .condition(BlockStateProperties.SNOWY, false);
            builder.part().modelFile(modelTop).rotationY(180).addModel().condition(BlockStateProperties.SOUTH, true)
                    .condition(BlockStateProperties.SNOWY, false);
            builder.part().modelFile(modelTop).rotationY(270).addModel().condition(BlockStateProperties.WEST, true)
                    .condition(BlockStateProperties.SNOWY, false);
            builder.part().modelFile(modelSnowyTop).addModel().condition(BlockStateProperties.NORTH, true)
                    .condition(BlockStateProperties.SNOWY, true);
            builder.part().modelFile(modelSnowyTop).rotationY(90).addModel().condition(BlockStateProperties.EAST, true)
                    .condition(BlockStateProperties.SNOWY, true);
            builder.part().modelFile(modelSnowyTop).rotationY(180).addModel().condition(BlockStateProperties.SOUTH, true)
                    .condition(BlockStateProperties.SNOWY, true);
            builder.part().modelFile(modelSnowyTop).rotationY(270).addModel().condition(BlockStateProperties.WEST, true)
                    .condition(BlockStateProperties.SNOWY, true);
            builder.part().modelFile(modelSide).addModel().condition(BlockStateProperties.NORTH, false)
                    .condition(BlockStateProperties.SNOWY, false);
            builder.part().modelFile(modelSide).rotationY(90).addModel().condition(BlockStateProperties.EAST, false)
                    .condition(BlockStateProperties.SNOWY, false);
            builder.part().modelFile(modelSide).rotationY(180).addModel().condition(BlockStateProperties.SOUTH, false)
                    .condition(BlockStateProperties.SNOWY, false);
            builder.part().modelFile(modelSide).rotationY(270).addModel().condition(BlockStateProperties.WEST, false)
                    .condition(BlockStateProperties.SNOWY, false);
            builder.part().modelFile(modelSnowySide).addModel().condition(BlockStateProperties.NORTH, false)
                    .condition(BlockStateProperties.SNOWY, true);
            builder.part().modelFile(modelSnowySide).rotationY(90).addModel().condition(BlockStateProperties.EAST, false)
                    .condition(BlockStateProperties.SNOWY, true);
            builder.part().modelFile(modelSnowySide).rotationY(180).addModel().condition(BlockStateProperties.SOUTH, false)
                    .condition(BlockStateProperties.SNOWY, true);
            builder.part().modelFile(modelSnowySide).rotationY(270).addModel().condition(BlockStateProperties.WEST, false)
                    .condition(BlockStateProperties.SNOWY, true);
        };
    }
}
