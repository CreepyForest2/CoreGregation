    package net.creepyforest.coregregation;


    import com.gregtechceu.gtceu.api.GTCEuAPI;
    import com.gregtechceu.gtceu.api.data.chemical.material.event.MaterialEvent;
    import com.gregtechceu.gtceu.api.data.chemical.material.event.MaterialRegistryEvent;
    import com.gregtechceu.gtceu.api.data.chemical.material.event.PostMaterialEvent;
    import com.gregtechceu.gtceu.api.machine.MachineDefinition;
    import com.gregtechceu.gtceu.api.recipe.GTRecipeType;
    import com.gregtechceu.gtceu.api.registry.registrate.GTRegistrate;

    import com.mojang.logging.LogUtils;

    import net.creepyforest.coregregation.api.machine.multiblock.MultiBlockMachineInit;
    import net.creepyforest.coregregation.api.machine.part.CoreGregationPartAbility;
    import net.creepyforest.coregregation.api.materials.ores.CoreGregationOres;
    import net.creepyforest.coregregation.api.recipe.RecipeTypeModification;
    import net.creepyforest.coregregation.client.ScreenEvents;
    import net.creepyforest.coregregation.common.CoreGregationCreativeModeTabs;
    import net.creepyforest.coregregation.common.MissingMappings;
    import net.creepyforest.coregregation.common.blocks.CoreGregationBlocks;
    import net.creepyforest.coregregation.common.data.datagen.CoreGregationDataGenerators;
    import net.creepyforest.coregregation.common.data.datagen.Datagen;
    import net.creepyforest.coregregation.api.materials.CoreGregationMaterials;
    import net.creepyforest.coregregation.api.machine.singleblock.SingleBlockMachines;
    import net.creepyforest.coregregation.api.materials.MaterialModification;
    import net.creepyforest.coregregation.common.effects.CoregregationEffects;
    import net.creepyforest.coregregation.common.events.*;
    import net.creepyforest.coregregation.common.items.CoreGregationItems;
    import net.creepyforest.coregregation.api.recipe.CoreGregationRecipeTypes;
    import net.creepyforest.coregregation.common.world_preset.TerrainConfigLogic;
    import net.creepyforest.coregregation.loot.CoreGregationLootModifiers;
    import net.creepyforest.coregregation.sounds.CoreGregationSounds;
    import net.minecraft.resources.ResourceLocation;
    import net.minecraftforge.api.distmarker.Dist;
    import net.minecraftforge.common.MinecraftForge;
    import net.minecraftforge.event.server.ServerStartingEvent;
    import net.minecraftforge.eventbus.api.IEventBus;
    import net.minecraftforge.eventbus.api.SubscribeEvent;
    import net.minecraftforge.fml.common.Mod;
    import net.minecraftforge.fml.event.lifecycle.FMLClientSetupEvent;
    import net.minecraftforge.fml.event.lifecycle.FMLCommonSetupEvent;
    import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
    import org.slf4j.Logger;

    import static java.util.logging.Level.INFO;


    @Mod(CoreGregation.MOD_ID)
    public class CoreGregation {

        public static final String MOD_ID = "coregregation";
        public static final Logger LOGGER = LogUtils.getLogger();





        //hello, please take whatever piece of code u need from this mod and use it for ur own mod




        @SuppressWarnings("deprecated")

        public static final GTRegistrate REGISTRATE = GTRegistrate.create(CoreGregation.MOD_ID);

        public CoreGregation() {
            IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();



            CoreGregationCreativeModeTabs.register(modEventBus);

            TerrainConfigLogic.loadState();


            REGISTRATE.registerEventListeners(modEventBus);

            CoreGregationItems.register(modEventBus);
            CoreGregationBlocks.register(modEventBus);


            MinecraftForge.EVENT_BUS.register(NetherPortalEvent.class);
            MinecraftForge.EVENT_BUS.register(ChemicalBurnEvent.class);
            MinecraftForge.EVENT_BUS.register(FlintKnappingEvent.class);
            MinecraftForge.EVENT_BUS.register(BlockBreakingEvent.class);
            MinecraftForge.EVENT_BUS.register(KnifeInstaMineBlockBreakingEvent.class);
            MinecraftForge.EVENT_BUS.register(CampfireCreationEvent.class);
            MinecraftForge.EVENT_BUS.register(ScreenEvents.class);
            MinecraftForge.EVENT_BUS.register(MissingMappings.class);
            Datagen.init();


            CoreGregationSounds.register(modEventBus);
            CoreGregationLootModifiers.register(modEventBus);






            modEventBus.addListener(this::commonSetup);
            MinecraftForge.EVENT_BUS.register(this);
            CoregregationEffects.register(modEventBus);
            modEventBus.addGenericListener(GTRecipeType.class, this::registerRecipeTypes);
            modEventBus.addGenericListener(MachineDefinition.class, this::registerMachines);
            modEventBus.addListener(this::registerMaterials);
            modEventBus.addListener(this::modifyMaterials);
            modEventBus.addListener(this::addMaterialRegistries);

            modEventBus.register(CoreGregationDataGenerators.class);

        }


        public static void init() {
        }

        public static ResourceLocation id(String path) {
            return new ResourceLocation(MOD_ID, path);
        }



        private void commonSetup(final FMLCommonSetupEvent event) {

        }

//todo fa butoaie multiblockuri pt ca supertankurile sunt lameee

        // You can use SubscribeEvent and let the Event Bus discover methods to call
        @SubscribeEvent
        public void onServerStarting(ServerStartingEvent event) {
        }
        @SubscribeEvent
        public void registerMaterials(MaterialEvent event) {
            CoreGregationMaterials.register();
            CoreGregationOres.register();
        }


        @SubscribeEvent
        public void modifyMaterials(PostMaterialEvent event) {
            MaterialModification.modifyMaterials();
        }






        public void registerRecipeTypes(GTCEuAPI.RegisterEvent<ResourceLocation, GTRecipeType> event) {
            CoreGregationRecipeTypes.init();
            RecipeTypeModification.init();
        }

        private void registerMachines(GTCEuAPI.RegisterEvent<ResourceLocation, MachineDefinition> event) {
            CoreGregationPartAbility.init();
            SingleBlockMachines.init();
            MultiBlockMachineInit.init();
        }
        @SubscribeEvent
        public void addMaterialRegistries(MaterialRegistryEvent event) {
            GTCEuAPI.materialManager.createRegistry(CoreGregation.MOD_ID);
        }

        @SubscribeEvent
        public void addMaterials(MaterialEvent event) {
        }



        @Mod.EventBusSubscriber(modid = MOD_ID, bus = Mod.EventBusSubscriber.Bus.MOD, value = Dist.CLIENT)
        public static class ClientModEvents {
            @SubscribeEvent
            public static void onClientSetup(FMLClientSetupEvent event) {
                REGISTRATE.registerRegistrate();
            }
        }
    }