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
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;
import com.gregtechceu.gtceu.common.data.machines.GTMultiMachines;
import com.gregtechceu.gtceu.common.data.models.GTMachineModels;
import net.creepyforest.coregregation.CoreGregation;
import net.creepyforest.coregregation.common.blocks.CoreGregationBlocks;
import net.creepyforest.coregregation.api.recipe.CoreGregationRecipeTypes;
import net.minecraft.network.chat.Component;
import net.minecraft.world.level.block.Block;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static com.gregtechceu.gtceu.common.data.GTBlocks.CASING_STEEL_SOLID;
import static net.creepyforest.coregregation.CoreGregation.REGISTRATE;


public class CasingProductionLine {

    public static final MachineDefinition CasingProductionLine = REGISTRATE
            .multiblock("casing_production_line", WorkableElectricMultiblockMachine::new)
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeType(CoreGregationRecipeTypes.CASING_PRODUCTION_LINE_RECIPES)
            .appearanceBlock(CASING_STEEL_SOLID)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("SSSSS", "F   F", "F   F", "F   F", "SSSSS")
                    .aisle("SSSSS", " SSS ", " SGS ", " SSS ", "SSSSS")
                    .aisle("SSSSS", " SBS ", " GMG ", " SBS ", "SSSSS")
                    .aisle("SSSSS", " SBS ", " GMG ", " SBS ", "SSSSS")
                    .aisle("SSSSS", " SBS ", " GMG ", " SBS ", "SSSSS")
                    .aisle("SSSSS", " SBS ", " GMG ", " SBS ", "SSSSS")
                    .aisle("SSSSS", " SBS ", " GMG ", " SBS ", "SSSSS")
                    .aisle("SSSSS", " SCS ", " SGS ", " SSS ", "SSSSS")
                    .aisle("SSSSS", "F   F", "F   F", "F   F", "SSSSS")
                    .where('C', Predicates.controller(blocks(definition.getBlock())))
                    .where(' ', any())
                    .where('G', blocks(GTBlocks.CASING_TEMPERED_GLASS.get()))
                    .where('S', blocks(GTBlocks.CASING_STEEL_SOLID.get())
                            .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setPreviewCount(1).setMinGlobalLimited(1))
                            .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setPreviewCount(1).setMinGlobalLimited(1))
                            .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS))
                            .or(Predicates.abilities(PartAbility.EXPORT_FLUIDS))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE).setPreviewCount(1).setMinGlobalLimited(1).setMaxGlobalLimited(1))
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setMaxGlobalLimited(1)))
                    .where('B', blocks(GTBlocks.CASING_STEEL_GEARBOX.get()))
                    .where('M', blocks(CoreGregationBlocks.CASING_ASSEMBLING_MECHANISM.get()))
                    .where('F', frames(GTMaterials.Invar))
                    .build())
            .model(GTMachineModels.createWorkableCasingMachineModel(
                    GTCEu.id("block/casings/solid/machine_casing_solid_steel"),
                    CoreGregation.id("block/multiblock/pyrolyze_oven_overlay")))
            .tooltips(Component.translatable("coregregation.casing_production_line.tooltip"),
                    Component.translatable("coregregation.one_energy_hatch_allowed"),
                    Component.translatable("gtceu.machine.available_recipe_map_1.tooltip", "Casing Production Line"))
            .register();


    public static void init() {

    }
}







