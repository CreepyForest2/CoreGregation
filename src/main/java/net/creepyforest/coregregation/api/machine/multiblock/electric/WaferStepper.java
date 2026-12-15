package net.creepyforest.coregregation.api.machine.multiblock.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.machine.multiblock.WorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTBlocks;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.data.models.GTMachineModels;
import net.creepyforest.coregregation.CoreGregation;
import net.creepyforest.coregregation.api.recipe.CoreGregationRecipeTypes;
import net.creepyforest.coregregation.common.blocks.CoreGregationBlocks;
import net.minecraft.network.chat.Component;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static com.gregtechceu.gtceu.api.pattern.Predicates.blocks;
import static com.gregtechceu.gtceu.api.pattern.Predicates.frames;
import static net.creepyforest.coregregation.CoreGregation.REGISTRATE;

public class WaferStepper {

    public static final MachineDefinition WaferStepper = REGISTRATE
            .multiblock("wafer_stepper", WorkableElectricMultiblockMachine::new)
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeType(CoreGregationRecipeTypes.WAFER_STEPPER_RECIPES)
            .appearanceBlock(CoreGregationBlocks.PORCELAIN_ENAMELED_STEEL_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("PPP", "PPP", "PPP")
                    .aisle("PgP", "GFP", "PPP")
                    .aisle("PgP", "G#P", "PPP")
                    .aisle("PPP", "PPP", "PPP")
                    .aisle("PPP", "PCP", "PPP")
                    .where('C', Predicates.controller(blocks(definition.getBlock())))
                    .where(' ', any())
                    .where('#', air())
                    .where('G', blocks(GTBlocks.CASING_TEMPERED_GLASS.get()))
                    .where('P', blocks(CoreGregationBlocks.PORCELAIN_ENAMELED_STEEL_CASING.get())
                            .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setPreviewCount(1).setMinGlobalLimited(1))
                            .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setPreviewCount(1).setMinGlobalLimited(1))
                            .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS))
                            .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE).setPreviewCount(1).setMinGlobalLimited(1).setMaxGlobalLimited(1))
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY)))
                    .where('g', blocks(GTBlocks.CASING_STEEL_GEARBOX.get()))
                    .where('F', frames(GTMaterials.BlackSteel))
                    .build())
            .model(GTMachineModels.createWorkableCasingMachineModel(
                    CoreGregation.id("block/casings/porcelain_enameled_steel_casing"),
                    CoreGregation.id("block/multiblock/pyrolyze_oven_overlay")))
            .tooltips(Component.translatable("coregregation.wafer_stepper.tooltip"),
                    Component.translatable("gtceu.machine.available_recipe_map_1.tooltip", "Wafer Stepper"))
            .register();



    public static void init() {}
}
