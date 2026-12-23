package net.creepyforest.coregregation.common.items;

import com.gregtechceu.gtceu.api.item.ComponentItem;
import com.gregtechceu.gtceu.api.item.component.FoodStats;
import com.gregtechceu.gtceu.common.data.GTItems;
import com.tterrag.registrate.util.entry.ItemEntry;
import com.tterrag.registrate.util.nullness.NonNullBiConsumer;
import net.creepyforest.coregregation.CoreGregation;
import net.creepyforest.coregregation.common.CoreGregationCreativeModeTabs;
import net.creepyforest.coregregation.common.items.special.FireStarterItem;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.*;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import static net.creepyforest.coregregation.CoreGregation.REGISTRATE;

public class CoreGregationItems {
    public static final DeferredRegister<Item> ITEMS=
            DeferredRegister.create(ForgeRegistries.ITEMS, CoreGregation.MOD_ID);



    public static ItemEntry<Item> NETHER_PORTAL_ACTIVATOR_ITEM;
    public static ItemEntry<Item> METALLURGICAL_SILICON;
    public static ItemEntry<Item> FLINT_SHARD;
    public static ItemEntry<Item> PLANT_FIBER;
    public static ItemEntry<Item> PLANT_STRING;
    public static ItemEntry<Item> FLINT_SAW_HEAD;
    public static ItemEntry<Item> SMALL_BRASS_CASING_DISK;
    public static ItemEntry<Item> MEDIUM_SIZED_BRASS_CASING_DISK;
    public static ItemEntry<Item> BIG_CASING_BRASS_CASING_DISK;
    public static ItemEntry<Item> HUGE_CASING_BRASS_CASING_DISK;
    public static ItemEntry<Item> SMALL_STEEL_CASING_DISK;
    public static ItemEntry<Item> MEDIUM_SIZED_STEEL_CASING_DISK;
    public static ItemEntry<Item> BIG_STEEL_CASING_DISK;
    public static ItemEntry<Item> HUGE_STEEL_CASING_DISK;
    public static ItemEntry<Item> SMALL_COPPER_BULLET_DISK;
    public static ItemEntry<Item> MEDIUM_SIZED_COPPER_BULLET_DISK;
    public static ItemEntry<Item> BIG_COPPER_BULLET_DISK;
    public static ItemEntry<Item> HUGE_COPPER_BULLET_DISK;
    public static ItemEntry<Item> UNFINISHED_LV_CONVEYOR_MODULE;
    public static ItemEntry<Item> UNFINISHED_LV_ROBOT_ARM;
    public static ItemEntry<Item> UNFINISHED_LV_ELECTRIC_PUMP;
    public static ItemEntry<Item> UNFINISHED_LV_ELECTRIC_PISTON;
    public static ItemEntry<Item> RUBBER_BELT;
    public static ItemEntry<Item> WEAK_MICA_INSULATOR_SHEET;
    public static ItemEntry<Item> MICA_INSULATOR_SHEET;
    public static ItemEntry<Item> MICA_INSULATOR_FOIL;

    public static ItemEntry<SwordItem> FLINT_KNIFE;
    public static ItemEntry<AxeItem> FLINT_HATCHET;
    public static ItemEntry<SwordItem> FLINT_SWORD;
    public static ItemEntry<PickaxeItem> FLINT_PICKAXE;
    public static ItemEntry<AxeItem> FLINT_AXE;
    public static ItemEntry<ShovelItem> FLINT_SHOVEL;
    public static ItemEntry<HoeItem> FLINT_HOE;
    public static ItemEntry<FireStarterItem> FIRE_STARTER;
    public static ItemEntry<SwordItem> FLINT_SAW;
    public static ItemEntry<Item> SILICON_SEED_CRYSTAL;
    public static ItemEntry<Item> PHOTOMASK_CPU;
    public static ItemEntry<Item> PHOTOMASK_ILC;
    public static ItemEntry<Item> PHOTOMASK_LPIC;
    public static ItemEntry<Item> PHOTOMASK_RAM;
    public static ItemEntry<Item> PHOTOMASK_ULPIC;
    public static ItemEntry<Item> PHOTOMASK_SOC;

    //port from kubejs
    public static ItemEntry<Item> COMPRESSED_SEARED_BRICK;
    public static ItemEntry<Item> FRESH_WATER;
    public static ItemEntry<Item> DOUBLE_ANDESITE_ALLOY_SHEET;
    public static ItemEntry<Item> STONE_BRICK;
    public static ItemEntry<Item> COMPRESSED_SCORCHED_BRICK;
    public static ItemEntry<Item> SOUR_CREAM_BOWL;
    public static ItemEntry<Item> CORN_FLOUR;
    public static  ItemEntry<Item> DISCORD;
    public static ItemEntry<Item> GITHUB;
    public static ItemEntry<Item> CHISEL_WITH_MORTAR;
    public static ItemEntry<Item> TWO_X_WROUGHT_IRON_DEMONSTRATION_IMAGE;
    public static final ItemEntry<Item> DOUBLE_DIAMOND_PLATE;
    public static final ItemEntry<Item> DOUBLE_EMERALD_PLATE;
    public static final ItemEntry<Item> MUD_BRICK;
    public static final ItemEntry<Item> UNFINISHED_BASIC_ELECTRONIC_CIRCUIT;

    public static final ItemEntry<Item> SLICE_OF_BREAD;
    public static final ItemEntry<Item> TOAST;
    public static final ItemEntry<Item> CUT_BREAD;
    public static final ItemEntry<Item> BUN;
    public static final ItemEntry<Item> PIECE_OF_CHOCOLATE;
    public static final ItemEntry<Item> UNFINISHED_CAKE;









    static {
        NETHER_PORTAL_ACTIVATOR_ITEM = REGISTRATE.item("nether_portal_activator", Item::new).lang("Nether Portal Activator").register();
        METALLURGICAL_SILICON = REGISTRATE.item("metallurgical_silicon", Item::new).lang("Metallurgical Silicon").register();
        FLINT_SHARD = REGISTRATE.item("flint_shard", Item::new).lang("Flint Shard").register();
        PLANT_FIBER = REGISTRATE.item("plant_fiber", Item::new).lang("Plant Fiber").register();
        PLANT_STRING = REGISTRATE.item("plant_string", Item::new).lang("Plant String").register();
        FLINT_SAW_HEAD = REGISTRATE.item("flint_saw_head", Item::new).lang("Flint Saw Head").register();
        SILICON_SEED_CRYSTAL = REGISTRATE.item("silicon_seed_crystal", Item::new).lang("Silicon Seed Crystal").register();

        //photomasks
        PHOTOMASK_CPU = REGISTRATE.item("photomask_cpu", properties -> new Item(properties.stacksTo(1))).lang("Photomask (CPU)").register();
        PHOTOMASK_ILC = REGISTRATE.item("photomask_ilc", properties -> new Item(properties.stacksTo(1))).lang("Photomask (ILC)").register();
        PHOTOMASK_LPIC = REGISTRATE.item("photomask_lpic", properties -> new Item(properties.stacksTo(1))).lang("Photomask (LPIC)").register();
        PHOTOMASK_RAM = REGISTRATE.item("photomask_ram", properties -> new Item(properties.stacksTo(1))).lang("Photomask (RAM)").register();
        PHOTOMASK_ULPIC = REGISTRATE.item("photomask_ulpic", properties -> new Item(properties.stacksTo(1))).lang("Photomask (ULPIC)").register();
        PHOTOMASK_SOC = REGISTRATE.item("photomask_soc", Item::new).lang("Photomask (SoC)").register();


        //kubejs
        COMPRESSED_SEARED_BRICK = REGISTRATE.item("compressed_seared_brick", Item::new).lang("Compressed Seared Brick").register();
        FRESH_WATER = REGISTRATE.item("fresh_water", Item::new).lang("Fresh Water").register();
        DOUBLE_ANDESITE_ALLOY_SHEET = REGISTRATE.item("double_andesite_alloy_sheet", Item::new).lang("Double Andesite Alloy Sheet").register();
        STONE_BRICK = REGISTRATE.item("stone_brick", Item::new).lang("Stone Brick").register();
        COMPRESSED_SCORCHED_BRICK = REGISTRATE.item("compressed_scorched_brick", Item::new).lang("Compressed Scorched Brick").register();
        SOUR_CREAM_BOWL = REGISTRATE.item("sour_cream_bowl", Item::new).lang("Sour Cream Bowl").register();
        CORN_FLOUR = REGISTRATE.item("corn_flour", Item::new).lang("Corn Flour").register();
        CHISEL_WITH_MORTAR = REGISTRATE.item("chisel_with_mortar", properties -> new Item(properties.stacksTo(1))).lang("Chisel With Mortar").register();
        DOUBLE_DIAMOND_PLATE = REGISTRATE.item("double_diamond_plate", Item::new).lang("Double Diamond Plate").register();
        DOUBLE_EMERALD_PLATE = REGISTRATE.item("double_emerald_plate", Item::new).lang("Double Emerald Plate").register();
        MUD_BRICK = REGISTRATE.item("mud_brick", Item::new).lang("Mud Brick").register();
        UNFINISHED_BASIC_ELECTRONIC_CIRCUIT = REGISTRATE.item("unfinished_basic_electronic_circuit", Item::new).lang("Unfinished Basic Electronic Circuit").register();

        SLICE_OF_BREAD = REGISTRATE.item("slice_of_bread", Item::new).properties(properties -> properties.food(new FoodProperties.Builder().nutrition(2).saturationMod(0.25f).build())).lang("Slice of Bread").register();
        TOAST = REGISTRATE.item("toast", Item::new).properties(properties -> properties.food(new FoodProperties.Builder().nutrition(1).saturationMod(0.25f).build())).lang("Toast").register();
        CUT_BREAD = REGISTRATE.item("cut_bread", Item::new).properties(properties -> properties.food(new FoodProperties.Builder().nutrition(1).saturationMod(0.5f).build())).lang("Cut Bread").register();
        BUN = REGISTRATE.item("bun", Item::new).properties(properties -> properties.food(new FoodProperties.Builder().nutrition(1).saturationMod(0.25f).build())).lang("Bun").register();
        PIECE_OF_CHOCOLATE = REGISTRATE.item("piece_of_chocolate", Item::new).properties(properties -> properties.food(new FoodProperties.Builder().nutrition(1).saturationMod(0.5f).build())).lang("Piece Of Chocoalte").register();
        UNFINISHED_CAKE = REGISTRATE.item("unfinished_cake", Item::new).properties(properties -> properties.food(new FoodProperties.Builder().nutrition(6).saturationMod(0.5f).build())).lang("Unfinished Cake").register();



        DISCORD = REGISTRATE.item("discord", Item::new).lang("Discord").register();
        GITHUB = REGISTRATE.item("github", Item::new).lang("GitHub").register();
        TWO_X_WROUGHT_IRON_DEMONSTRATION_IMAGE = REGISTRATE.item("2x_wrought_iron_demonstration_image", Item::new).lang("2x Wrought Iron Demonstration Image").register();


        //bullet related things
        SMALL_BRASS_CASING_DISK = REGISTRATE.item("small_brass_casing_disk", Item::new).lang("Small Brass Casing Disk").register();
        MEDIUM_SIZED_BRASS_CASING_DISK = REGISTRATE.item("medium_sized_brass_casing_disk", Item::new).lang("Medium Sized Brass Casing Disk").register();
        BIG_CASING_BRASS_CASING_DISK = REGISTRATE.item("big_brass_casing_disk", Item::new).lang("Big Brass Casing Disk").register();
        HUGE_CASING_BRASS_CASING_DISK = REGISTRATE.item("huge_brass_casing_disk", Item::new).lang("Huge Brass Casing Disk").register();

        SMALL_STEEL_CASING_DISK = REGISTRATE.item("small_steel_casing_disk", Item::new).lang("Small Steel Casing Disk").register();
        MEDIUM_SIZED_STEEL_CASING_DISK = REGISTRATE.item("medium_sized_steel_casing_disk", Item::new).lang("Medium Sized Steel Casing Disk").register();
        BIG_STEEL_CASING_DISK = REGISTRATE.item("big_steel_casing_disk", Item::new).lang("Big Steel Casing Disk").register();
        HUGE_STEEL_CASING_DISK = REGISTRATE.item("huge_steel_casing_disk", Item::new).lang("Huge Steel Casing Disk").register();

        SMALL_COPPER_BULLET_DISK = REGISTRATE.item("small_copper_bullet_disk", Item::new).lang("Small Copper Bullet Disk").register();
        MEDIUM_SIZED_COPPER_BULLET_DISK = REGISTRATE.item("medium_sized_copper_bullet_disk", Item::new).lang("Medium Sized Copper Bullet Disk").register();
        BIG_COPPER_BULLET_DISK = REGISTRATE.item("big_copper_bullet_disk", Item::new).lang("Big Copper Bullet Disk").register();
        HUGE_COPPER_BULLET_DISK = REGISTRATE.item("huge_copper_bullet_disk", Item::new).lang("Huge Copper Bullet Disk").register();

        //intermediate stuff
        UNFINISHED_LV_CONVEYOR_MODULE = REGISTRATE.item("unfinished_lv_conveyor_module", Item::new).lang("Unfinished LV Conveyor Module").register();
        UNFINISHED_LV_ROBOT_ARM = REGISTRATE.item("unfinished_lv_robot_arm", Item::new).lang("Unfinished LV Robot Arm").register();
        UNFINISHED_LV_ELECTRIC_PUMP = REGISTRATE.item("unfinished_lv_electric_pump", Item::new).lang("Unfinished LV Electric Pump").register();
        UNFINISHED_LV_ELECTRIC_PISTON = REGISTRATE.item("unfinished_lv_electric_piston", Item::new).lang("Unfinished LV Electric Piston").register();
        RUBBER_BELT = REGISTRATE.item("rubber_belt", Item::new).lang("Rubber Belt").register();
        WEAK_MICA_INSULATOR_SHEET = REGISTRATE.item("weak_mica_insulator_sheet", Item::new).lang("Weak Mica Insulator Sheet").register();
        MICA_INSULATOR_SHEET = REGISTRATE.item("mica_insulator_sheet", Item::new).lang("Mica Insulator Sheet").register();
        MICA_INSULATOR_FOIL = REGISTRATE.item("mica_insulator_foil", Item::new).lang("Mica Insulator Foil").register();

        //tools
        FLINT_KNIFE = REGISTRATE.item("flint_knife",properties -> new SwordItem(CoreGregationToolTiers.FLINT, 0, 0.5f, properties))
                .model((context, provider) -> provider.handheld(context::getEntry))
                .tag(ItemTags.SWORDS)
                .register();
        FLINT_HATCHET = REGISTRATE.item("flint_hatchet",properties -> new AxeItem(CoreGregationToolTiers.FLINT_HATCHET_TIER, 0, -3.15f, properties))
                .model((context, provider) -> provider.handheld(context::getEntry))
                .tag(ItemTags.AXES)
                .register();

        FLINT_SWORD = REGISTRATE.item("flint_sword",properties -> new SwordItem(CoreGregationToolTiers.FLINT, 3, -2.4f, properties))
                .model((context, provider) -> provider.handheld(context::getEntry))
                .tag(ItemTags.SWORDS)
                .register();
        FLINT_PICKAXE = REGISTRATE.item("flint_pickaxe",properties -> new PickaxeItem(CoreGregationToolTiers.FLINT, 1, -2.4f, properties))
                .model((context, provider) -> provider.handheld(context::getEntry))
                .tag(ItemTags.PICKAXES)
                .register();
        FLINT_AXE = REGISTRATE.item("flint_axe",properties -> new AxeItem(CoreGregationToolTiers.FLINT, 6, -3.15f, properties))
                .model((context, provider) -> provider.handheld(context::getEntry))
                .tag(ItemTags.AXES)
                .register();
        FLINT_SHOVEL = REGISTRATE.item("flint_shovel",properties -> new ShovelItem(CoreGregationToolTiers.FLINT, 1, -3.0f, properties))
                .model((context, provider) -> provider.handheld(context::getEntry))
                .tag(ItemTags.SHOVELS)
                .register();
        FLINT_HOE = REGISTRATE.item("flint_hoe",properties -> new HoeItem(CoreGregationToolTiers.FLINT, 3, -1.5f, properties))
                .model((context, provider) -> provider.handheld(context::getEntry))
                .tag(ItemTags.HOES)
                .register();

        FIRE_STARTER = REGISTRATE.item("fire_starter",properties -> new FireStarterItem(properties.durability(10)))
                .model((context, provider) -> provider.handheld(context::getEntry))
                .register();
        FLINT_SAW = REGISTRATE.item("flint_saw",properties -> new SwordItem(CoreGregationToolTiers.FLINT, 2, -3f, properties))
                .model((context, provider) -> provider.handheld(context::getEntry))
                .register();
    }
     public static void register(IEventBus eventBus) {
         ITEMS.register(eventBus);
     }
}

