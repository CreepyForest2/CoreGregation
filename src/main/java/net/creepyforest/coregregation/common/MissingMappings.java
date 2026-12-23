package net.creepyforest.coregregation.common;



import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlags;
import com.gregtechceu.gtceu.api.data.tag.TagPrefix;
import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.common.data.GTCreativeModeTabs;
import com.gregtechceu.gtceu.common.data.GTMaterialBlocks;
import com.gregtechceu.gtceu.common.data.GTMaterialItems;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import com.gregtechceu.gtceu.common.item.armor.GTArmorItem;
import net.creepyforest.coregregation.api.machine.multiblock.primitive.Bloomery;
import net.creepyforest.coregregation.api.machine.multiblock.primitive.CookingPot;
import net.creepyforest.coregregation.api.machine.multiblock.primitive.OvenMachine;
import net.creepyforest.coregregation.api.materials.CoreGregationMaterials;
import net.creepyforest.coregregation.common.items.CoreGregationItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.registries.MissingMappingsEvent;

import static com.gregtechceu.gtceu.common.data.GTMaterials.Copper;

public class MissingMappings {

    //credit to the tfg team for the code

    @SubscribeEvent
    public static void remapIds(MissingMappingsEvent event) {
        event.getAllMappings(Registries.ITEM).forEach(MissingMappings::remapItems);
        event.getAllMappings(Registries.FLUID).forEach(MissingMappings::remapFluids);
        event.getAllMappings(Registries.BLOCK).forEach(MissingMappings::remapBlocks);
        event.getAllMappings(Registries.BLOCK_ENTITY_TYPE).forEach(MissingMappings::remapBlockEntities);
    }
    @SuppressWarnings("deprecated")


    private static void remapItems(MissingMappingsEvent.Mapping<Item> mapping) {
        if (mapping.getKey().equals(new ResourceLocation("notreepunching:fire_starter"))) mapping.remap(CoreGregationItems.FIRE_STARTER.get());
        if (mapping.getKey().equals(new ResourceLocation("notreepunching:flint_axe"))) mapping.remap(CoreGregationItems.FLINT_HATCHET.get());
        if (mapping.getKey().equals(new ResourceLocation("notreepunching:flint_shard"))) mapping.remap(CoreGregationItems.FLINT_SHARD.get());

        if (mapping.getKey().equals(new ResourceLocation("kubejs:flint_axe"))) mapping.remap(CoreGregationItems.FLINT_AXE.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:flint_pickaxe"))) mapping.remap(CoreGregationItems.FLINT_PICKAXE.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:flint_shovel"))) mapping.remap(CoreGregationItems.FLINT_SHOVEL.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:flint_sword"))) mapping.remap(CoreGregationItems.FLINT_SWORD.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:flint_saw_head"))) mapping.remap(CoreGregationItems.FLINT_SAW_HEAD.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:flint_saw"))) mapping.remap(CoreGregationItems.FLINT_SAW.get());

        if (mapping.getKey().equals(new ResourceLocation("kubejs:compressed_seared_brick"))) mapping.remap(CoreGregationItems.COMPRESSED_SEARED_BRICK.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:fresh_water"))) mapping.remap(CoreGregationItems.FRESH_WATER.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:double_andesite_alloy_sheet"))) mapping.remap(CoreGregationItems.DOUBLE_ANDESITE_ALLOY_SHEET.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:stone_brick"))) mapping.remap(CoreGregationItems.STONE_BRICK.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:compressed_scorched_brick"))) mapping.remap(CoreGregationItems.COMPRESSED_SCORCHED_BRICK.get());;
        if (mapping.getKey().equals(new ResourceLocation("kubejs:sour_cream_bowl"))) mapping.remap(CoreGregationItems.SOUR_CREAM_BOWL.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:corn_flour"))) mapping.remap(CoreGregationItems.CORN_FLOUR.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:discord"))) mapping.remap(CoreGregationItems.DISCORD.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:github"))) mapping.remap(CoreGregationItems.GITHUB.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:2x_wrought_iron_demonstration_image"))) mapping.remap(CoreGregationItems.TWO_X_WROUGHT_IRON_DEMONSTRATION_IMAGE.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:double_diamond_plate"))) mapping.remap(CoreGregationItems.DOUBLE_DIAMOND_PLATE.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:double_emerald_plate"))) mapping.remap(CoreGregationItems.DOUBLE_EMERALD_PLATE.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:mud_brick"))) mapping.remap(CoreGregationItems.MUD_BRICK.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:unfinished_basic_electronic_circuit"))) mapping.remap(CoreGregationItems.UNFINISHED_BASIC_ELECTRONIC_CIRCUIT.get());

        if (mapping.getKey().equals(new ResourceLocation("simplest_copper_gear:copper_pickaxe"))) mapping.remap(GTMaterialItems.TOOL_ITEMS.get(Copper, GTToolType.PICKAXE).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("simplest_copper_gear:copper_axe"))) mapping.remap(GTMaterialItems.TOOL_ITEMS.get(Copper, GTToolType.AXE).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("simplest_copper_gear:copper_shovel"))) mapping.remap(GTMaterialItems.TOOL_ITEMS.get(Copper, GTToolType.SHOVEL).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("simplest_copper_gear:copper_sword"))) mapping.remap(GTMaterialItems.TOOL_ITEMS.get(Copper, GTToolType.SWORD).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("simplest_copper_gear:copper_hoe"))) mapping.remap(GTMaterialItems.TOOL_ITEMS.get(Copper, GTToolType.HOE).get().asItem());

        //kubejs gt materials
        if (mapping.getKey().equals(new ResourceLocation("gtceu:andesite_alloy_nugget"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.nugget, CoreGregationMaterials.AndesiteAlloy).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:andesite_alloy_rotor"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.rotor, CoreGregationMaterials.AndesiteAlloy).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:andesite_alloy_ring"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.ring, CoreGregationMaterials.AndesiteAlloy).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:small_andesite_alloy_gear"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.gearSmall, CoreGregationMaterials.AndesiteAlloy).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:andesite_alloy_dust"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.dust, CoreGregationMaterials.AndesiteAlloy).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:tiny_andesite_alloy_dust"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.dustTiny, CoreGregationMaterials.AndesiteAlloy).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:andesite_alloy_bolt"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.bolt, CoreGregationMaterials.AndesiteAlloy).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:andesite_alloy_ingot"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.ingot, CoreGregationMaterials.AndesiteAlloy).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:andesite_alloy_gear"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.gear, CoreGregationMaterials.AndesiteAlloy).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:andesite_alloy_rod"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.rod, CoreGregationMaterials.AndesiteAlloy).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:andesite_alloy_plate"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.plate, CoreGregationMaterials.AndesiteAlloy).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:andesite_alloy_screw"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.screw, CoreGregationMaterials.AndesiteAlloy).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:small_andesite_alloy_dust"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.dustSmall, CoreGregationMaterials.AndesiteAlloy).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:double_andesite_alloy_plate"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.plateDouble, CoreGregationMaterials.AndesiteAlloy).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:andesite_alloy_block"))) mapping.remap(GTMaterialBlocks.MATERIAL_BLOCKS.get(TagPrefix.block, CoreGregationMaterials.AndesiteAlloy).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:andesite_alloy_frame"))) mapping.remap(GTMaterialBlocks.MATERIAL_BLOCKS.get(TagPrefix.frameGt, CoreGregationMaterials.AndesiteAlloy).get().asItem());

        if (mapping.getKey().equals(new ResourceLocation("gtceu:industrial_iron_nugget"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.nugget, CoreGregationMaterials.IndustrialIron).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:industrial_iron_dust"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.dust, CoreGregationMaterials.IndustrialIron).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:tiny_industrial_iron_dust"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.dustTiny, CoreGregationMaterials.IndustrialIron).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:industrial_iron_bolt"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.bolt, CoreGregationMaterials.IndustrialIron).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:industrial_iron_ingot"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.ingot, CoreGregationMaterials.IndustrialIron).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:industrial_iron_rod"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.rod, CoreGregationMaterials.IndustrialIron).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:industrial_iron_plate"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.plate, CoreGregationMaterials.IndustrialIron).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:industrial_iron_screw"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.screw, CoreGregationMaterials.IndustrialIron).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:small_industrial_iron_dust"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.dustSmall, CoreGregationMaterials.IndustrialIron).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:double_industrial_iron_plate"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.plateDouble, CoreGregationMaterials.IndustrialIron).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:industrial_iron_block"))) mapping.remap(GTMaterialBlocks.MATERIAL_BLOCKS.get(TagPrefix.block, CoreGregationMaterials.IndustrialIron).get().asItem());

        if (mapping.getKey().equals(new ResourceLocation("gtceu:dark_metal_nugget"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.nugget, CoreGregationMaterials.DarkMetal).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:double_dark_metal_plate"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.plateDouble, CoreGregationMaterials.DarkMetal).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:dark_metal_dust"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.dust, CoreGregationMaterials.DarkMetal).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:tiny_dark_metal_dust"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.dustTiny, CoreGregationMaterials.DarkMetal).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:dark_metal_bolt"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.bolt, CoreGregationMaterials.DarkMetal).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:dark_metal_ingot"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.ingot, CoreGregationMaterials.DarkMetal).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:dark_metal_rod"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.rod, CoreGregationMaterials.DarkMetal).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:dark_metal_plate"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.plate, CoreGregationMaterials.DarkMetal).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:dark_metal_screw"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.screw, CoreGregationMaterials.DarkMetal).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:small_dark_metal_dust"))) mapping.remap(GTMaterialItems.MATERIAL_ITEMS.get(TagPrefix.dustSmall, CoreGregationMaterials.DarkMetal).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:dark_metal_block"))) mapping.remap(GTMaterialBlocks.MATERIAL_BLOCKS.get(TagPrefix.block, CoreGregationMaterials.DarkMetal).get().asItem());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:sulfuric_acid_solution_bucket"))) mapping.remap(CoreGregationMaterials.SulfuricAcidSolution.getFluid().getBucket());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:nitric_acid_solution_bucket"))) mapping.remap(CoreGregationMaterials.NitricAcidSolution.getFluid().getBucket());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:mortar_bucket"))) mapping.remap(CoreGregationMaterials.Mortar.getFluid().getBucket());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:nitroglycerin_bucket"))) mapping.remap(CoreGregationMaterials.Nitroglycerin.getFluid().getBucket());




        if (mapping.getKey().equals(new ResourceLocation("simplest_copper_gear:copper_helmet"))) mapping.remap(GTMaterialItems.ARMOR_ITEMS.get(Copper, ArmorItem.Type.HELMET).get());
        if (mapping.getKey().equals(new ResourceLocation("simplest_copper_gear:copper_chestplate"))) mapping.remap(GTMaterialItems.ARMOR_ITEMS.get(Copper, ArmorItem.Type.CHESTPLATE).get());
        if (mapping.getKey().equals(new ResourceLocation("simplest_copper_gear:copper_leggings"))) mapping.remap(GTMaterialItems.ARMOR_ITEMS.get(Copper, ArmorItem.Type.LEGGINGS).get());
        if (mapping.getKey().equals(new ResourceLocation("simplest_copper_gear:copper_boots"))) mapping.remap(GTMaterialItems.ARMOR_ITEMS.get(Copper, ArmorItem.Type.BOOTS).get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:slice_of_bread"))) mapping.remap(CoreGregationItems.SLICE_OF_BREAD.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:toast"))) mapping.remap(CoreGregationItems.TOAST.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:cut_bread"))) mapping.remap(CoreGregationItems.CUT_BREAD.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:bun"))) mapping.remap(CoreGregationItems.BUN.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:piece_of_chocolate"))) mapping.remap(CoreGregationItems.PIECE_OF_CHOCOLATE.get());
        if (mapping.getKey().equals(new ResourceLocation("kubejs:unfinished_cake"))) mapping.remap(CoreGregationItems.UNFINISHED_CAKE.get());


        if (mapping.getKey().equals(new ResourceLocation("gregtech:bloomery"))) mapping.remap(Bloomery.BLOOMERY.getItem());
        if (mapping.getKey().equals(new ResourceLocation("gregtech:oven"))) mapping.remap(OvenMachine.OVEN.getItem());
        if (mapping.getKey().equals(new ResourceLocation("farmersdelight:pot"))) mapping.remap(CookingPot.COOKING_POT.getItem());
    }



    private static void remapBlocks(MissingMappingsEvent.Mapping<Block> mapping) {
        if (mapping.getKey().equals(new ResourceLocation("gregtech:bloomery"))) mapping.remap(Bloomery.BLOOMERY.getBlock());
        if (mapping.getKey().equals(new ResourceLocation("gregtech:oven"))) mapping.remap(OvenMachine.OVEN.getBlock());
        if (mapping.getKey().equals(new ResourceLocation("farmersdelight:pot"))) mapping.remap(CookingPot.COOKING_POT.getBlock());



        if (mapping.getKey().equals(new ResourceLocation("gtceu:andesite_alloy_block"))) mapping.remap(GTMaterialBlocks.MATERIAL_BLOCKS.get(TagPrefix.block, CoreGregationMaterials.AndesiteAlloy).getDefaultState().getBlock());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:andesite_alloy_frame"))) mapping.remap(GTMaterialBlocks.MATERIAL_BLOCKS.get(TagPrefix.frameGt, CoreGregationMaterials.AndesiteAlloy).getDefaultState().getBlock());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:industrial_iron_block"))) mapping.remap(GTMaterialBlocks.MATERIAL_BLOCKS.get(TagPrefix.block, CoreGregationMaterials.IndustrialIron).getDefaultState().getBlock());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:dark_metal_block"))) mapping.remap(GTMaterialBlocks.MATERIAL_BLOCKS.get(TagPrefix.block, CoreGregationMaterials.DarkMetal).get());
    }



    private static void remapBlockEntities(MissingMappingsEvent.Mapping<BlockEntityType<?>> mapping) {
        if (mapping.getKey().equals(new ResourceLocation("gregtech:bloomery"))) mapping.remap(Bloomery.BLOOMERY.getBlockEntityType());
        if (mapping.getKey().equals(new ResourceLocation("gregtech:oven"))) mapping.remap(OvenMachine.OVEN.getBlockEntityType());
        if (mapping.getKey().equals(new ResourceLocation("farmersdelight:pot"))) mapping.remap(CookingPot.COOKING_POT.getBlockEntityType());
    }



    private static void remapFluids(MissingMappingsEvent.Mapping<Fluid> mapping) {
        if (mapping.getKey().equals(new ResourceLocation("gtceu:sulfuric_acid_solution"))) mapping.remap(CoreGregationMaterials.SulfuricAcidSolution.getFluid());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:nitric_acid_solution"))) mapping.remap(CoreGregationMaterials.NitricAcidSolution.getFluid());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:mortar"))) mapping.remap(CoreGregationMaterials.Mortar.getFluid());
        if (mapping.getKey().equals(new ResourceLocation("gtceu:nitroglycerin"))) mapping.remap(CoreGregationMaterials.Nitroglycerin.getFluid());
    }
}


