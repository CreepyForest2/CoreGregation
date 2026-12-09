package net.creepyforest.coregregation.api.recipe;

import com.gregtechceu.gtceu.common.data.GTRecipeTypes;

public class RecipeTypeModification {

    public static void init() {
        GTRecipeTypes.BLAST_RECIPES.setMaxIOSize(6, 6, 1, 0);
    }
}
