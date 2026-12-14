package net.creepyforest.coregregation.api.recipe;

import com.gregtechceu.gtceu.api.capability.recipe.IO;
import com.gregtechceu.gtceu.api.gui.GuiTextures;
import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
import com.gregtechceu.gtceu.common.data.GTRecipeTypes;
import com.gregtechceu.gtceu.common.data.GTSoundEntries;
import com.gregtechceu.gtceu.utils.FormattingUtil;
import com.lowdragmc.lowdraglib.gui.texture.ProgressTexture;
import com.lowdragmc.lowdraglib.utils.LocalizationUtils;
import net.creepyforest.coregregation.CoreGregation;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.crafting.RecipeType;


public class CoreGregationRecipeTypes {

    //gui multis
    public static GTRecipeType OVEN_RECIPES;
    public static GTRecipeType COOKING_POT_RECIPES;
    public static GTRecipeType BLOOMERY_RECIPES;

    //electric stuff
    public static GTRecipeType BRASS_PUNCHER_RECIPES;
    public static GTRecipeType CASING_PRODUCTION_LINE_RECIPES;
    public static GTRecipeType FIREARM_PARTS_ASSEMBLING_RECIPES;
    public static GTRecipeType FIREARM_ASSEMBLING_RECIPES;
    public static GTRecipeType ELECTRIC_SMOKER_RECIPES;
    public static GTRecipeType ELECTRIC_OVEN_RECIPES;
    public static GTRecipeType ELECTRIC_COOKING_POT_RECIPES;
    public static GTRecipeType SILICON_CRUCIBLE_RECIPES;
    public static GTRecipeType WAFER_STEPPER_RECIPES;




    public static void init() {
        OVEN_RECIPES = GTRecipeTypes
                .register("oven", GTRecipeTypes.MULTIBLOCK)
                .setMaxIOSize(9, 2, 1, 0);

        COOKING_POT_RECIPES = GTRecipeTypes
                .register("cooking_pot", GTRecipeTypes.MULTIBLOCK)
                .setMaxIOSize(9, 2, 1, 1);

        BLOOMERY_RECIPES = GTRecipeTypes
                .register("bloomery", GTRecipeTypes.MULTIBLOCK)
                .setSound(GTSoundEntries.FIRE)
                .setMaxIOSize(3, 3, 0, 0);

        BRASS_PUNCHER_RECIPES = GTRecipeTypes
                .register("brass_puncher", GTRecipeTypes.ELECTRIC)
                .setSound(GTSoundEntries.COMPRESSOR)
                .setMaxIOSize(4, 1, 0, 0);

        CASING_PRODUCTION_LINE_RECIPES = GTRecipeTypes
                .register("casing_production_line", GTRecipeTypes.MULTIBLOCK)
                .setSound(GTSoundEntries.ASSEMBLER)
                .setMaxIOSize(4, 1, 0, 0);


        FIREARM_PARTS_ASSEMBLING_RECIPES = GTRecipeTypes
                .register("firearm_parts_assembler", GTRecipeTypes.MULTIBLOCK)
                .setSound(GTSoundEntries.ASSEMBLER)
                .setMaxIOSize(25, 1, 0, 0).setEUIO(IO.IN);

        FIREARM_ASSEMBLING_RECIPES = GTRecipeTypes
                .register("firearm_assembler", GTRecipeTypes.MULTIBLOCK)
                .setSound(GTSoundEntries.ASSEMBLER)
                .setMaxIOSize(25, 1, 0, 0).setEUIO(IO.IN);

        ELECTRIC_SMOKER_RECIPES = GTRecipeTypes
                .register("electric_smoker", GTRecipeTypes.MULTIBLOCK)
                .setSound(GTSoundEntries.BOILER)
                .setMaxIOSize(1, 1, 0, 0).setEUIO(IO.IN);

        ELECTRIC_OVEN_RECIPES = GTRecipeTypes
                .register("electric_oven", GTRecipeTypes.MULTIBLOCK)
                .setSound(GTSoundEntries.BOILER)
                .setMaxIOSize(9, 2, 1, 0);

        ELECTRIC_COOKING_POT_RECIPES = GTRecipeTypes
                .register("electric_cooking_pot", GTRecipeTypes.MULTIBLOCK)
                .setSound(GTSoundEntries.BOILER)
                .setMaxIOSize(9, 2, 1, 1);

        SILICON_CRUCIBLE_RECIPES = GTRecipeTypes
                .register("silicon_crucible", GTRecipeTypes.MULTIBLOCK)
                .setSound(GTSoundEntries.ARC)
                .setMaxIOSize(6, 2, 3, 1)
                .addDataInfo(data -> {
                    int temp = data.getInt("ebf_temp");
                    return LocalizationUtils.format("gtceu.recipe.temperature", FormattingUtil.formatTemperature(temp));
                });

        WAFER_STEPPER_RECIPES = GTRecipeTypes
                .register("wafer_stepper", GTRecipeTypes.MULTIBLOCK)
                .setMaxIOSize(6, 2, 3, 0)
                .setSound(GTSoundEntries.ELECTROLYZER);

    }
}