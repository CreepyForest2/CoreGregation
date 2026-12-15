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
import net.creepyforest.coregregation.api.recipe.CoreGregationRecipeTypes;
import net.minecraft.network.chat.Component;

import static com.gregtechceu.gtceu.api.pattern.Predicates.*;
import static com.gregtechceu.gtceu.common.data.GTBlocks.CASING_STEEL_SOLID;
import static net.creepyforest.coregregation.CoreGregation.REGISTRATE;

public class FirearmAssembler {


    public static final MachineDefinition FirearmAssembler = REGISTRATE
            .multiblock("firearm_assembler", WorkableElectricMultiblockMachine::new)
            .rotationState(RotationState.NON_Y_AXIS)
            .recipeType(CoreGregationRecipeTypes.FIREARM_PARTS_ASSEMBLING_RECIPES)
            .recipeType(CoreGregationRecipeTypes.FIREARM_ASSEMBLING_RECIPES)
            .appearanceBlock(CASING_STEEL_SOLID)
            .pattern(definition -> FactoryBlockPattern.start()
                    .aisle("SSSSSSS", "SSSSSSS", "SSSSSSS")
                    .aisle("SSSSSSS", "SBBBBBS", "SSSSSSS")
                    .aisle("SSSSSSS", "SBSGGGS", "SSSSSSS")
                    .aisle("SSSSSSS", "SCS   F", "SSSSSSS")
                    .where('C', Predicates.controller(blocks(definition.getBlock())))
                    .where(' ', any())
                    .where('G', blocks(GTBlocks.CASING_TEMPERED_GLASS.get()))
                    .where('S', blocks(GTBlocks.CASING_STEEL_SOLID.get())
                            .or(Predicates.abilities(PartAbility.IMPORT_ITEMS).setPreviewCount(1).setMinGlobalLimited(1))
                            .or(Predicates.abilities(PartAbility.EXPORT_ITEMS).setPreviewCount(1).setMinGlobalLimited(1))
                            .or(Predicates.abilities(PartAbility.MAINTENANCE).setPreviewCount(1).setMinGlobalLimited(1).setMaxGlobalLimited(1))
                            .or(Predicates.abilities(PartAbility.INPUT_ENERGY).setMaxGlobalLimited(1)))
                    .where('B', blocks(GTBlocks.CASING_STEEL_GEARBOX.get()))
                    .where('F', frames(GTMaterials.Invar))
                    .build())
            .model(GTMachineModels.createWorkableCasingMachineModel(
                    GTCEu.id("block/casings/solid/machine_casing_solid_steel"),
                    GTCEu.id("block/multiblock/blast_furnace")))
            .tooltips(Component.translatable("coregregation.firearm_assember.tooltip"),
                    Component.translatable("coregregation.one_energy_hatch_allowed"),
                    Component.translatable("gtceu.machine.available_recipe_map_2.tooltip", "Firearm Assembling", "Firearm Parts Assembling"))
            .register();



    public static void init() {}
}







