package net.creepyforest.coregregation.common;



import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.common.data.GTMaterialItems;
import com.gregtechceu.gtceu.common.item.armor.GTArmorItem;
import net.creepyforest.coregregation.api.machine.multiblock.primitive.Bloomery;
import net.creepyforest.coregregation.api.machine.multiblock.primitive.CookingPot;
import net.creepyforest.coregregation.api.machine.multiblock.primitive.OvenMachine;
import net.creepyforest.coregregation.common.items.CoreGregationItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.registries.MissingMappingsEvent;

import static com.gregtechceu.gtceu.common.data.GTMaterials.Copper;

public class MissingMappings {

    //credit to the tfg team for the code

    @SubscribeEvent
    public static void remapIds(MissingMappingsEvent event) {
        event.getAllMappings(Registries.ITEM).forEach(MissingMappings::remapItems);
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
    }

    private static void remapBlockEntities(MissingMappingsEvent.Mapping<BlockEntityType<?>> mapping) {
        if (mapping.getKey().equals(new ResourceLocation("gregtech:bloomery"))) mapping.remap(Bloomery.BLOOMERY.getBlockEntityType());
        if (mapping.getKey().equals(new ResourceLocation("gregtech:oven"))) mapping.remap(OvenMachine.OVEN.getBlockEntityType());
        if (mapping.getKey().equals(new ResourceLocation("farmersdelight:pot"))) mapping.remap(CookingPot.COOKING_POT.getBlockEntityType());
    }
}


