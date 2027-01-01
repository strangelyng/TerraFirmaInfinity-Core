package net.terrafirmainfinity.core.common.machine.multiblock;

import net.terrafirmainfinity.core.api.InfinityAPI;
import net.terrafirmainfinity.core.common.InfinityBlocks;
import net.terrafirmainfinity.core.common.data.InfinityCrucibleBlock;
import net.terrafirmainfinity.core.common.data.block.DamagedCrucibleBlock;
import net.terrafirmainfinity.core.common.data.block.ICrucibleType;

import com.gregtechceu.gtceu.api.GTValues;
import com.gregtechceu.gtceu.api.blockentity.BlockEntityCreationInfo;
import com.gregtechceu.gtceu.api.capability.recipe.FluidRecipeCapability;
import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.capability.recipe.IRecipeHandler;
import com.gregtechceu.gtceu.api.machine.TickableSubscription;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.machine.trait.recipe.RecipeLogic;
import com.gregtechceu.gtceu.api.recipe.GTRecipe;
import com.gregtechceu.gtceu.api.recipe.RecipeHelper;
import com.gregtechceu.gtceu.api.sync_system.annotations.SaveField;
import com.gregtechceu.gtceu.api.sync_system.annotations.SyncToClient;
import com.gregtechceu.gtceu.utils.lang.FormattingUtil;

import net.dries007.tfc.common.blocks.devices.CrucibleBlock;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Vec3i;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Mth;
import net.minecraft.world.level.material.Fluids;
import net.neoforged.neoforge.fluids.crafting.SizedFluidIngredient;

import brachy.modularui.api.drawable.Text;
import brachy.modularui.api.widget.IWidget;
import brachy.modularui.value.sync.BooleanSyncValue;
import brachy.modularui.value.sync.IntSyncValue;
import brachy.modularui.value.sync.PanelSyncManager;
import brachy.modularui.value.sync.StringSyncValue;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import java.util.ArrayList;
import java.util.List;

public class InductionFurnaceMachine extends WorkableElectricMultiblockMachine {

    public static final int COOLANT_CONSUMPTION_RATE = 5;
    public static final int HEAT_TIMER = 10;

    @SyncToClient
    private ICrucibleType crucibleType = InfinityCrucibleBlock.CrucibleType.FIRECLAY;

    @SaveField
    @SyncToClient
    private int operatingTemperature = 1400;

    @SaveField
    private int heatMultiplier;

    @SaveField
    private int heatRate;

    @SaveField
    private int currentTemperature;

    @SaveField
    private int targetTemperature;

    @Nullable
    protected TickableSubscription temperatureSubs;

    public InductionFurnaceMachine(BlockEntityCreationInfo info) {
        super(info, new InductionFurnaceRecipeLogic());
        this.targetTemperature = 1400;
        this.heatMultiplier = 1;
        this.heatRate = getHeatMultiplier() * 10;
    }

    @Override
    public InductionFurnaceRecipeLogic getRecipeLogic() {
        return (InductionFurnaceRecipeLogic) super.getRecipeLogic();
    }

    @Override
    public void formStructure(@NotNull String substructureName) {
        super.formStructure(substructureName);
        var cache = patternStates.get(substructureName).getCache();
        ICrucibleType crucibleType = null;
        for (var entry : cache.long2ObjectEntrySet()) {
            var state = entry.getValue().getBlockState();
            if (state.getBlock() instanceof CrucibleBlock crucible) {
                if (crucible instanceof InfinityCrucibleBlock infinityCrucible &&
                        InfinityAPI.CRUCIBLES.containsKey(infinityCrucible.crucibleType)) {
                    crucibleType = infinityCrucible.crucibleType;
                } else {
                    crucibleType = InfinityCrucibleBlock.CrucibleType.FIRECLAY;
                }
                break;
            }
        }
        if (crucibleType != null) {
            this.crucibleType = crucibleType;
            this.operatingTemperature = crucibleType.getOperatingTemperature();
            getSyncDataHolder().markClientSyncFieldDirty("crucibleType");
            getSyncDataHolder().markClientSyncFieldDirty("operatingTemperature");
        }
        updateHeatSubscription();
    }

    @Override
    public void invalidateStructure(String name) {
        super.invalidateStructure(name);
        if (currentTemperature > 600) this.currentTemperature = 600;
        updateHeatSubscription();
    }

    @Override
    public void onUnload() {
        if (temperatureSubs != null) {
            temperatureSubs.unsubscribe();
            temperatureSubs = null;
        }
        super.onUnload();
    }

    protected void updateHeatSubscription() {
        if (currentTemperature > 0) {
            temperatureSubs = subscribeServerTick(temperatureSubs, this::updateCurrentTemperature);
        } else if (temperatureSubs != null) {
            temperatureSubs.unsubscribe();
            temperatureSubs = null;
        }
    }

    protected void updateCurrentTemperature() {
        if (recipeLogic.isWorking()) {
            if (getOffsetTimer() % HEAT_TIMER == 0) {
                if (currentTemperature < getTargetTemperature()) {
                    currentTemperature = Mth.clamp(getCurrentTemperature() + getHeatRate(), 0, getTargetTemperature());
                }
            }
        } else if (currentTemperature > 0) {
            currentTemperature -= getCoolDownRate();
        }
        if (isFormed() && getOffsetTimer() % COOLANT_CONSUMPTION_RATE == 0) {
            var maxDrain = currentTemperature * heatMultiplier * COOLANT_CONSUMPTION_RATE / 160;
            // 160 is magic number from {LargeBoilerMachine}
            if (maxDrain > 0) {
                var drainWater = List.of(SizedFluidIngredient.of(Fluids.WATER, maxDrain));
                List<IRecipeHandler<?>> inputTanks = new ArrayList<>();
                inputTanks.addAll(getCapabilitiesFlat(IO.IN, FluidRecipeCapability.CAP));
                inputTanks.addAll(getCapabilitiesFlat(IO.BOTH, FluidRecipeCapability.CAP));
                for (IRecipeHandler<?> tank : inputTanks) {
                    drainWater = (List<SizedFluidIngredient>) tank.handleRecipe(IO.IN, null, drainWater, false);
                    if (drainWater.isEmpty()) {
                        break;
                    }
                }
                var drained = drainWater.isEmpty() ? maxDrain : maxDrain - drainWater.getFirst().amount();
                // Warm water gen?
                if (drained < maxDrain && getCurrentTemperature() > 600) {
                    damageCoils(3);
                    if (GTValues.RNG.nextInt(100) > 80) {
                        damageCoils(2);
                    }
                }
                if (getCurrentTemperature() > getOperatingTemperature() + 100) {
                    damageCrucible();
                }
            }
        }
        updateHeatSubscription();
    }

    protected void damageCoils(int timesToRun) {
        for (int i = 0; i < timesToRun; i++) {
            BlockPos cruciblePos = getBlockPos().relative(getFrontFacing().getOpposite(), 2).above();

            int xOffset = GTValues.RNG.nextInt(-1, 2);
            int yOffset = GTValues.RNG.nextInt(0, 2);
            int zOffset = GTValues.RNG.nextInt(-1, 2);
            Vec3i offset = new Vec3i(xOffset, yOffset, zOffset);

            BlockPos targetPos = cruciblePos.offset(offset);

            if (level.getBlockState(targetPos).getBlock().defaultBlockState().is(InfinityBlocks.INDUCTION_COIL_ASSEMBLY)) {
                level.setBlockAndUpdate(targetPos, InfinityBlocks.INDUCTION_COIL_DAMAGED.getDefaultState());
                this.level.playSound(null, targetPos, SoundEvents.NETHERITE_BLOCK_BREAK, SoundSource.BLOCKS, 1.2f, 1.0f);
            }
        }
    }

    protected void damageCrucible() {
        BlockPos cruciblePos = getBlockPos().relative(getFrontFacing().getOpposite(), 2).above();
        DamagedCrucibleBlock damagedCrucibleBlock = InfinityAPI.DAMAGED_CRUCIBLES.get(getCrucibleType()).get();

        if (level.getBlockState(cruciblePos).getBlock() instanceof CrucibleBlock) {
            level.setBlockAndUpdate(cruciblePos, damagedCrucibleBlock.defaultBlockState());
            level.playSound(null, cruciblePos, SoundEvents.ITEM_BREAK, SoundSource.BLOCKS, 1.0f, 1.0f);
        }
    }

    protected int getCoolDownRate() {
        return 1;
    }

    @Override
    public boolean onWorking() {
        boolean value = super.onWorking();
        if (currentTemperature < getTargetTemperature()) {
            currentTemperature = Math.max(1, currentTemperature);
            updateHeatSubscription();
        }
        return value;
    }

    private void setHeatMultiplier(int newHeatMultiplier) {
        this.heatMultiplier = newHeatMultiplier;
    }

    private void setHeatRate(int newHeatRate) {
        this.heatRate = newHeatRate;
    }

    private void setTargetTemperature(int newTargetTemperature) {
        this.targetTemperature = newTargetTemperature;
    }

    @Override
    public List<IWidget> getWidgetsForDisplay(PanelSyncManager syncManager) {
        List<IWidget> widgets = new ArrayList<>();
        BooleanSyncValue isFormed = syncManager.getOrCreateSyncHandler("isFormed", BooleanSyncValue.class,
                () -> new BooleanSyncValue(this::isFormed));

        // Status
        IntSyncValue currentTemperature = new IntSyncValue(this::getCurrentTemperature);
        syncManager.syncValue("currentTemperature", currentTemperature);
        IntSyncValue targetTemperature = new IntSyncValue(this::getTargetTemperature);
        syncManager.syncValue("targetTemperature", targetTemperature);

        // Crucible Info
        IntSyncValue operatingTemperature = new IntSyncValue(this::getOperatingTemperature);
        syncManager.syncValue("operatingTemperature", operatingTemperature);
        StringSyncValue crucibleMaterial = new StringSyncValue(() -> this.getCrucibleType().getMaterial().value().getUnlocalizedName());
        syncManager.syncValue("crucibleMaterial", crucibleMaterial);

        widgets.addAll(super.getWidgetsForDisplay(syncManager));

        widgets.add(Text.dynamic(() -> Component.translatable("gui.gtceu.machine.large_boiler.temperature",
                currentTemperature.getIntValue(), targetTemperature.getIntValue()).withStyle(ChatFormatting.WHITE)).asWidget()
                .setEnabledIf(w -> isFormed.getBoolValue()));

        widgets.add(Text.dynamic(() -> {
            Component material = Component.translatable(crucibleMaterial.getStringValue()).withStyle(ChatFormatting.GRAY);
            return Component.translatable("gui.tfinfinity.recipe.crucible.material", material)
                    .withStyle(ChatFormatting.GRAY);
        }).asWidget().setEnabledIf(w -> isFormed.getBoolValue()));

        widgets.add(Text.dynamic(() -> {
            Component temp = Component.literal(FormattingUtil.formatNumbers(operatingTemperature.getIntValue()) + "K")
                    .withStyle(ChatFormatting.RED);
            return Component.translatable("gui.tfinfinity.machine.induction_furnace.operating_temperature", temp)
                    .withStyle(ChatFormatting.GRAY);
        }).asWidget().setEnabledIf(w -> isFormed.getBoolValue()));

        return widgets;
    }

    public static class InductionFurnaceRecipeLogic extends RecipeLogic {

        @SaveField
        @SyncToClient
        int currentHeatMultiplier;

        @SaveField
        @SyncToClient
        int currentRecipeTemperature;

        @SaveField
        @SyncToClient
        int currentHeatRate;

        public InductionFurnaceRecipeLogic() {
            super();
            currentHeatMultiplier = 1;
        }

        @Override
        public InductionFurnaceMachine getMachine() {
            return (InductionFurnaceMachine) super.getMachine();
        }

        @Override
        protected List<Class<?>> validMachineClasses() {
            return List.of(InductionFurnaceMachine.class);
        }

        public void setCurrentHeatMultiplier(int newHeatMultiplier) {
            this.currentHeatMultiplier = newHeatMultiplier;
            getMachine().setHeatMultiplier(newHeatMultiplier);
            syncDataHolder.markClientSyncFieldDirty("currentHeatMultiplier");
        }

        public void setCurrentRecipeTemperature(int recipeTemperature) {
            this.currentRecipeTemperature = recipeTemperature;
            getMachine().setTargetTemperature(recipeTemperature);
            syncDataHolder.markClientSyncFieldDirty("currentRecipeTemperature");
        }

        private void setCurrentHeatRate(int newHeatRate) {
            this.currentHeatRate = newHeatRate;
            getMachine().setHeatRate(newHeatRate);
            syncDataHolder.markClientSyncFieldDirty("currentHeatRate");
        }

        @Override
        public void setupRecipe(GTRecipe recipe) {
            super.setupRecipe(recipe);
            if (lastRecipe != null) {
                int tier = Math.max(1, RecipeHelper.getRecipeEUtTier(recipe));
                int multiplier = (int) Math.floor((double) tier / 2.0d);
                int duration = recipe.duration;

                setCurrentHeatMultiplier(multiplier);

                if (recipe.data.contains("ebf_temp")) {
                    int temp = recipe.data.getInt("ebf_temp");
                    int heatRate = (temp / (duration / HEAT_TIMER));

                    setCurrentRecipeTemperature(temp);
                    setCurrentHeatRate(heatRate);
                } else {
                    setCurrentRecipeTemperature(1400);
                    setCurrentHeatRate(getMachine().getHeatMultiplier() * 10);
                }
            }
        }
    }

    public ICrucibleType getCrucibleType() {
        return this.crucibleType;
    }

    public int getTargetTemperature() {
        return this.targetTemperature;
    }

    public int getOperatingTemperature() {
        return this.operatingTemperature;
    }

    public int getCurrentTemperature() {
        return this.currentTemperature;
    }

    public int getHeatRate() {
        return this.heatRate;
    }

    public int getHeatMultiplier() {
        return this.heatMultiplier;
    }
}
