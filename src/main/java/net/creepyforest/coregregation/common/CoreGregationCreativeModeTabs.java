package net.creepyforest.coregregation.common;


import net.creepyforest.coregregation.CoreGregation;
import net.creepyforest.coregregation.api.machine.multiblock.electric.*;
import net.creepyforest.coregregation.api.machine.multiblock.primitive.Bloomery;
import net.creepyforest.coregregation.api.machine.multiblock.primitive.CookingPot;
import net.creepyforest.coregregation.api.machine.multiblock.primitive.OvenMachine;
import net.creepyforest.coregregation.api.machine.multiblock.steam.*;
import net.creepyforest.coregregation.common.blocks.CoreGregationBlocks;
import net.creepyforest.coregregation.common.items.CoreGregationItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class CoreGregationCreativeModeTabs {

    public static final DeferredRegister<CreativeModeTab> CREATIVE_MODE_TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, CoreGregation.MOD_ID);





    public static final RegistryObject<CreativeModeTab> COREGREGATION_ITEMS_TAB = CREATIVE_MODE_TABS.register("coregregation_items_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(CoreGregationItems.METALLURGICAL_SILICON.get()))
                    .title(Component.translatable("creativetab.coregregation_items_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(CoreGregationItems.NETHER_PORTAL_ACTIVATOR_ITEM.get());
                        output.accept(CoreGregationItems.METALLURGICAL_SILICON.get());
                        output.accept(CoreGregationItems.FLINT_SHARD.get());
                        output.accept(CoreGregationItems.PLANT_FIBER.get());
                        output.accept(CoreGregationItems.PLANT_STRING.get());
                        output.accept(CoreGregationItems.FLINT_SAW_HEAD.get());
                        output.accept(CoreGregationItems.SMALL_BRASS_CASING_DISK.get());
                        output.accept(CoreGregationItems.MEDIUM_SIZED_BRASS_CASING_DISK.get());
                        output.accept(CoreGregationItems.BIG_CASING_BRASS_CASING_DISK.get());
                        output.accept(CoreGregationItems.HUGE_CASING_BRASS_CASING_DISK.get());
                        output.accept(CoreGregationItems.SMALL_COPPER_BULLET_DISK.get());
                        output.accept(CoreGregationItems.MEDIUM_SIZED_COPPER_BULLET_DISK.get());
                        output.accept(CoreGregationItems.BIG_COPPER_BULLET_DISK.get());
                        output.accept(CoreGregationItems.HUGE_COPPER_BULLET_DISK.get());
                        output.accept(CoreGregationItems.SMALL_STEEL_CASING_DISK.get());
                        output.accept(CoreGregationItems.MEDIUM_SIZED_STEEL_CASING_DISK.get());
                        output.accept(CoreGregationItems.BIG_STEEL_CASING_DISK.get());
                        output.accept(CoreGregationItems.HUGE_STEEL_CASING_DISK.get());
                        output.accept(CoreGregationItems.RUBBER_BELT.get());
                        output.accept(CoreGregationItems.WEAK_MICA_INSULATOR_SHEET.get());
                        output.accept(CoreGregationItems.MICA_INSULATOR_SHEET.get());
                        output.accept(CoreGregationItems.MICA_INSULATOR_FOIL.get());
                        output.accept(CoreGregationItems.SILICON_SEED_CRYSTAL.get());
                        output.accept(CoreGregationItems.PHOTOMASK_CPU.get());
                        output.accept(CoreGregationItems.PHOTOMASK_ILC.get());
                        output.accept(CoreGregationItems.PHOTOMASK_LPIC.get());
                        output.accept(CoreGregationItems.PHOTOMASK_RAM.get());
                        output.accept(CoreGregationItems.PHOTOMASK_SOC.get());
                        output.accept(CoreGregationItems.PHOTOMASK_ULPIC.get());
                        output.accept(CoreGregationItems.COMPRESSED_SEARED_BRICK.get());
                        output.accept(CoreGregationItems.FRESH_WATER.get());
                        output.accept(CoreGregationItems.DOUBLE_ANDESITE_ALLOY_SHEET.get());
                        output.accept(CoreGregationItems.STONE_BRICK.get());
                        output.accept(CoreGregationItems.COMPRESSED_SCORCHED_BRICK.get());
                        output.accept(CoreGregationItems.SOUR_CREAM_BOWL.get());
                        output.accept(CoreGregationItems.CHISEL_WITH_MORTAR.get());
                        output.accept(CoreGregationItems.CORN_FLOUR.get());
                        output.accept(CoreGregationItems.DOUBLE_DIAMOND_PLATE.get());
                        output.accept(CoreGregationItems.DOUBLE_EMERALD_PLATE.get());
                        output.accept(CoreGregationItems.MUD_BRICK.get());
                        output.accept(CoreGregationItems.SLICE_OF_BREAD.get());
                        output.accept(CoreGregationItems.TOAST.get());
                        output.accept(CoreGregationItems.CUT_BREAD.get());
                        output.accept(CoreGregationItems.BUN.get());
                        output.accept(CoreGregationItems.PIECE_OF_CHOCOLATE.get());
                        output.accept(CoreGregationItems.UNFINISHED_CAKE.get());
                    })
                    .build());
    public static final RegistryObject<CreativeModeTab> COREGREGATION_TOOLS_TAB = CREATIVE_MODE_TABS.register("coregregation_tools_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(CoreGregationItems.FLINT_HATCHET.get()))
                    .title(Component.translatable("creativetab.coregregation_tools_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(CoreGregationItems.FLINT_KNIFE.get());
                        output.accept(CoreGregationItems.FLINT_HATCHET.get());
                        output.accept(CoreGregationItems.FIRE_STARTER.get());
                        output.accept(CoreGregationItems.FLINT_SWORD.get());
                        output.accept(CoreGregationItems.FLINT_PICKAXE.get());
                        output.accept(CoreGregationItems.FLINT_AXE.get());
                        output.accept(CoreGregationItems.FLINT_SHOVEL.get());
                        output.accept(CoreGregationItems.FLINT_HOE.get());
                        output.accept(CoreGregationItems.FLINT_SAW.get());
                    })
                    .build());
    public static final RegistryObject<CreativeModeTab> COREGREGATION_BLOCKS_TAB = CREATIVE_MODE_TABS.register("coregregation_blocks_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(CoreGregationBlocks.CASING_ASSEMBLING_MECHANISM.get()))
                    .title(Component.translatable("creativetab.coregregation_blocks_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(CoreGregationBlocks.CASING_ASSEMBLING_MECHANISM.get());
                    })
                    .build());
    public static final RegistryObject<CreativeModeTab> COREGREGATION_MACHINES_TAB = CREATIVE_MODE_TABS.register("coregregation_machines_tab",
            () -> CreativeModeTab.builder().icon(() -> new ItemStack(SiliconCrucible.SiliconCrucible.getBlock()))
                    .title(Component.translatable("creativetab.coregregation_blocks_tab"))
                    .displayItems((itemDisplayParameters, output) -> {
                        output.accept(Bloomery.BLOOMERY.getBlock());
                        output.accept(CookingPot.COOKING_POT.getBlock());
                        output.accept(OvenMachine.OVEN.getBlock());
                        output.accept(SteamSucker.SteamSucker.getBlock());
                        output.accept(SteamFoundry.SteamFoundry.getBlock());
                        output.accept(SteamCrusher.SteamCrusher.getBlock());
                        output.accept(LargeSteamForgeHammer.LargeSteamForgeHammer.getBlock());
                        output.accept(SteamOreWashingPlant.SteamOreWashingPlant.getBlock());
                        output.accept(SteamMixingVessel.SteamMixingVessel.getBlock());
                        output.accept(SteamCentrifugalUnit.SteamCentrifugalUnit.getBlock());
                        output.accept(ElectricOven.ElectricOven.getBlock());
                        output.accept(ElectricCookingPot.ElectricCookingPot.getBlock());
                        output.accept(CasingProductionLine.CasingProductionLine.getBlock());
                        output.accept(FirearmAssembler.FirearmAssembler.getBlock());
                        output.accept(SiliconCrucible.SiliconCrucible.getBlock());
                        output.accept(WaferStepper.WaferStepper.getBlock());
                    })
                    .build());




    public static void register(IEventBus eventBus) {
        CREATIVE_MODE_TABS.register(eventBus);
    }
}
