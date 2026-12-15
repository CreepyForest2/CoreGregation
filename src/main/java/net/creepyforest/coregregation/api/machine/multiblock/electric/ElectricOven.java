package net.creepyforest.coregregation.api.machine.multiblock.electric;

import com.gregtechceu.gtceu.GTCEu;
import com.gregtechceu.gtceu.api.data.RotationState;
import com.gregtechceu.gtceu.api.machine.MachineDefinition;
import com.gregtechceu.gtceu.api.machine.multiblock.CoilWorkableElectricMultiblockMachine;
import com.gregtechceu.gtceu.api.machine.multiblock.PartAbility;
import com.gregtechceu.gtceu.api.pattern.FactoryBlockPattern;
import com.gregtechceu.gtceu.api.pattern.Predicates;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.data.GTRecipeModifiers;
import com.gregtechceu.gtceu.common.data.models.GTMachineModels;
import net.creepyforest.coregregation.CoreGregation;
import net.creepyforest.coregregation.api.recipe.CoreGregationRecipeTypes;
import net.creepyforest.coregregation.common.blocks.CoreGregationBlocks;
import net.minecraft.network.chat.Component;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static net.creepyforest.coregregation.CoreGregation.REGISTRATE;

public class ElectricOven {
    public static final MachineDefinition ElectricOven = REGISTRATE
            .multiblock("electric_oven", CoilWorkableElectricMultiblockMachine::new)
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeType(CoreGregationRecipeTypes.ELECTRIC_OVEN_RECIPES)
            .recipeType(CoreGregationRecipeTypes.ELECTRIC_SMOKER_RECIPES)
            .recipeModifiers(GTRecipeModifiers::crackerOverclock)
            .appearanceBlock(CoreGregationBlocks.PORCELAIN_ENAMELED_STEEL_CASING)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("PPPPP", "F###F", "PPPPP")
                    .aisle("PPPPP", "#ccc#", "PPPPP")
                    .aisle("PPPPP", "#c c#", "PPPPP")
                    .aisle("PPPPP", "#ccc#", "PPPPP")
                    .aisle("PPCPP", "F###F", "PPPPP")
                    .where('C', Predicates.controller(blocks(definition.getBlock())))
                    .where(' ', any())
                    .where('c', heatingCoils())
                    .where('P', blocks(CoreGregationBlocks.PORCELAIN_ENAMELED_STEEL_CASING.get())
                            .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setPreviewCount(1).setMinGlobalLimited(1))
                            .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setPreviewCount(1).setMinGlobalLimited(1))
                            .or(Predicates.abilities(PartAbility.IMPORT_FLUIDS))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE).setPreviewCount(1).setMinGlobalLimited(1).setMaxGlobalLimited(1))
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY)))
                    .where('F', frames(GTMaterials.BlackSteel))
                    .where('#', air())
                    .build())
            .model(GTMachineModels.createWorkableCasingMachineModel(
                    CoreGregation.id("block/casings/porcelain_enameled_steel_casing"),
                    GTCEu.id("block/multiblock/blast_furnace")))
            .tooltips(Component.translatable("coregregation.electric_oven.tooltip"),
                    Component.translatable("gtceu.machine.available_recipe_map_2.tooltip", "Oven", "Smoker"),
                    Component.translatable("gtceu.machine.cracker.tooltip.1"))
            .register();



    public static void init() {}
}

