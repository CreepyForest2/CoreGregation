package net.creepyforest.coregregation.api.materials;

import com.gregtechceu.gtceu.api.data.chemical.material.Material;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlags;
import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialIconSet;
import com.gregtechceu.gtceu.api.fluids.FluidBuilder;
import com.gregtechceu.gtceu.api.fluids.attribute.FluidAttributes;
import com.gregtechceu.gtceu.common.data.GTElements;
import com.gregtechceu.gtceu.common.data.GTMaterials;
import net.creepyforest.coregregation.CoreGregation;

public class CoreGregationMaterials {

    public static Material Tombac;
    public static Material SmokelessPowder;
    public static Material MicaPaste;
    public static Material Asurine;
    public static Material Crimsite;
    public static Material Limestone;
    public static Material Ochrum;
    public static Material Scoria;
    public static Material Scorchia;
    public static Material Veridium;
    public static Material EnamelSlurry;
    public static Material SiliconCarbide;

    //tantalum line
    public static Material Ta2O5;  //sorry not sorry for using chemical names
    public static Material H2TaF7;
    public static Material MnF2;
    public static Material NH4F;
    public static Material Ta2O5H2O5;

    //silicon line
    public static Material HSiCl3;
    public static Material SiCl4;
    public static Material PolySi;
    public static Material MonoSi;


    //chromium line
    public static Material Na2CO3;
    public static Material Na2CrO4;
    public static Material Fe2O3;
    public static Material Na2Cr2O7;
    public static Material Cr2O3;
    public static Material NaSO4;

    //replacing with gt materials
    public static Material SkyStone;

    //various stuff
    public static Material Alumina;


   //kubejs materials port
    public static Material AndesiteAlloy;
    public static Material IndustrialIron;
    public static Material DarkMetal;

    public static Material SulfuricAcidSolution;
    public static Material NitricAcidSolution;
    public static Material Nitroglycerin;
    public static Material Mortar;





    public static void register() {
        Tombac = new Material.Builder(CoreGregation.id("tombac"))
                .ingot()
                .components(GTMaterials.Zinc, 1, GTMaterials.Copper, 4)
                .color(0xFFDF80).secondaryColor(0x840707).iconSet(MaterialIconSet.DULL)
                .flags(MaterialFlags.GENERATE_PLATE, MaterialFlags.GENERATE_GEAR, MaterialFlags.GENERATE_SMALL_GEAR, MaterialFlags.GENERATE_BOLT_SCREW, MaterialFlags.GENERATE_ROD)
                .buildAndRegister();
        SmokelessPowder = new Material.Builder(CoreGregation.id("smokeless_powder"))
                .dust()
                .color(0xC7ABA7).secondaryColor(0xDECDC8).iconSet(MaterialIconSet.DULL)
                .buildAndRegister();
        MicaPaste = new Material.Builder(CoreGregation.id("mica_paste"))
                .liquid()
                .color(0xCC8BC7).secondaryColor(0xA9DA).iconSet(MaterialIconSet.DULL)
                .buildAndRegister();
        EnamelSlurry = new Material.Builder(CoreGregation.id("enamel_slurry"))
                .liquid()
                .color(0xA5CDFA).secondaryColor(0xB4D5FA).iconSet(MaterialIconSet.DULL)
                .buildAndRegister();

        Asurine = new Material.Builder(CoreGregation.id("asurine"))
                .dust()
                .color(0x4D8FAD).secondaryColor(0x75B8CC).iconSet(MaterialIconSet.DULL)
                .buildAndRegister();
        Crimsite = new Material.Builder(CoreGregation.id("crimsite"))
                .dust()
                .color(0xA94A55).secondaryColor(0xC76B72).iconSet(MaterialIconSet.DULL)
                .buildAndRegister();
        Limestone = new Material.Builder(CoreGregation.id("limestone"))
                .dust()
                .color(0xD8D2B5).secondaryColor(0xEEE6CC).iconSet(MaterialIconSet.DULL)
                .buildAndRegister();
        Ochrum = new Material.Builder(CoreGregation.id("ochrum"))
                .dust()
                .color(0xC9A34C).secondaryColor(0xE4C574).iconSet(MaterialIconSet.DULL)
                .buildAndRegister();
        Scoria = new Material.Builder(CoreGregation.id("scoria"))
                .dust()
                .color(0x5B403A).secondaryColor(0x806057).iconSet(MaterialIconSet.DULL)
                .buildAndRegister();
        Scorchia = new Material.Builder(CoreGregation.id("scorchia"))
                .dust()
                .color(0x4C4148).secondaryColor(0x75636C).iconSet(MaterialIconSet.DULL)
                .buildAndRegister();
        Veridium = new Material.Builder(CoreGregation.id("veridium"))
                .dust()
                .color(0x568C78).secondaryColor(0x82B39A).iconSet(MaterialIconSet.DULL)
                .buildAndRegister();



        SiliconCarbide = new Material.Builder(CoreGregation.id("silicon_carbide"))
                .components(GTMaterials.Silicon, 1, GTMaterials.Carbon, 1)
                .ingot().fluid()
                .flags(MaterialFlags.GENERATE_PLATE, MaterialFlags.GENERATE_FINE_WIRE)
                .color(0x616161).secondaryColor(0x404040).iconSet(MaterialIconSet.METALLIC)
                .buildAndRegister();

        //silicon
        PolySi = new Material.Builder(CoreGregation.id("polycrystalline_silicon"))
                .components(GTMaterials.Silicon, 1)
                .ingot().blast(1800).fluid()
                .flags(MaterialFlags.GENERATE_LONG_ROD, MaterialFlags.GENERATE_PLATE, MaterialFlags.GENERATE_FINE_WIRE)
                .color(0x9C9C9C).secondaryColor(0x303030).iconSet(MaterialIconSet.METALLIC)
                .buildAndRegister();
        MonoSi = new Material.Builder(CoreGregation.id("monocrystalline_silicon"))
                .components(GTMaterials.Silicon, 1)
                .ingot().blast(3500)
                .flags(MaterialFlags.GENERATE_LONG_ROD, MaterialFlags.GENERATE_PLATE, MaterialFlags.GENERATE_FINE_WIRE)
                .color(0x525252).secondaryColor(0x303030).iconSet(MaterialIconSet.SHINY)
                .buildAndRegister();
        HSiCl3 = new Material.Builder(CoreGregation.id("trichlorosilane"))
                .components(GTMaterials.Hydrogen, 1, GTMaterials.Silicon, 1, GTMaterials.Chlorine, 3)
                .liquid()
                .color(0xCCD3FF).secondaryColor(0xAEB8D6).iconSet(MaterialIconSet.SHINY)
                .buildAndRegister();
        SiCl4 = new Material.Builder(CoreGregation.id("silicon_tetrachloride"))
                .components(GTMaterials.Silicon, 1, GTMaterials.Chlorine, 4)
                .liquid()
                .color(0xDFF2C2).secondaryColor(0xCBD9AD).iconSet(MaterialIconSet.SHINY)
                .buildAndRegister();




        //tantalum
        Ta2O5 = new Material.Builder(CoreGregation.id("tantalum_pentoxide"))
                .components(GTMaterials.Tantalum, 2, GTMaterials.Oxygen, 5)
                .dust()
                .color(0x7A8699).secondaryColor(0x4E5059).iconSet(MaterialIconSet.SHINY)
                .buildAndRegister();
        H2TaF7 = new Material.Builder(CoreGregation.id("heptafluorotantalitic_acid"))
                .components(GTMaterials.Hydrogen, 2, GTMaterials.Tantalum, 1, GTMaterials.Fluorine, 7)
                .liquid(new FluidBuilder().attribute(FluidAttributes.ACID))
                .color(0x1A458F).secondaryColor(0x0F2752).iconSet(MaterialIconSet.SHINY)
                .buildAndRegister();
        MnF2 = new Material.Builder(CoreGregation.id("manganese_ii_fluoride"))
                .components(GTMaterials.Manganese, 1, GTMaterials.Fluorine, 2)
                .dust()
                .langValue("Manganese II Fluoride")
                .color(0xE6B5E3).secondaryColor(0x856785).iconSet(MaterialIconSet.SHINY)
                .buildAndRegister();
        Ta2O5H2O5 = new Material.Builder(CoreGregation.id("hydrated_tantalum_pentoxide"))
                .components(CoreGregationMaterials.Ta2O5, 1, GTMaterials.Water, 5)
                .dust()
                .color(0xF2F0DC).secondaryColor(0xB8B6A5).iconSet(MaterialIconSet.SHINY)
                .buildAndRegister();
        NH4F = new Material.Builder(CoreGregation.id("ammonium_fluoride"))
                .components(GTMaterials.Ammonia, 3, GTMaterials.HydrofluoricAcid, 1)
                .dust()
                .color(0x6E6EBF).secondaryColor(0x61617A).iconSet(MaterialIconSet.SHINY)
                .buildAndRegister();



        //chromium
        Na2CrO4 = new Material.Builder(CoreGregation.id("sodium_chromate"))
                .components(GTMaterials.Sodium, 1, GTMaterials.Chromium, 1, GTMaterials.Oxygen, 4)
                .dust()
                .color(0xEDD728).secondaryColor(0xB5A524).iconSet(MaterialIconSet.DULL)
                .buildAndRegister();
        Fe2O3 = new Material.Builder(CoreGregation.id("iron_ii_oxide"))
                .components(GTMaterials.Iron, 2, GTMaterials.Oxygen, 3)
                .dust()
                .color(0xD13B15).secondaryColor(0x912911).iconSet(MaterialIconSet.DULL)
                .langValue("Iron II Oxide")
                .buildAndRegister();
        Na2Cr2O7 = new Material.Builder(CoreGregation.id("sodium_dichromate"))
                .components(GTMaterials.Sodium, 2, GTMaterials.Chromium, 2, GTMaterials.Oxygen, 7)
                .dust()
                .color(0xE87B2E).secondaryColor(0xB56128).iconSet(MaterialIconSet.DULL)
                .buildAndRegister();
        NaSO4 = new Material.Builder(CoreGregation.id("sodium_sulfate"))
                .components(GTMaterials.Sodium, 1, GTMaterials.Sulfur, 1, GTMaterials.Oxygen, 4)
                .dust()
                .color(0xF2D3A2).secondaryColor(0xC2A67E).iconSet(MaterialIconSet.DULL)
                .buildAndRegister();
        Cr2O3 = new Material.Builder(CoreGregation.id("chromium_iii_oxide"))
                .components(GTMaterials.Chromium, 2, GTMaterials.Oxygen, 3)
                .dust()
                .color(0x7D55ED).secondaryColor(0x5C40AD).iconSet(MaterialIconSet.DULL)
                .langValue("Chromium III Oxide")
                .buildAndRegister();

        //radnom
        Alumina = new Material.Builder(CoreGregation.id("aluminium_oxide"))
                .components(GTMaterials.Aluminium, 2, GTMaterials.Oxygen, 3)
                .dust()
                .color(0xB5E3EB).secondaryColor(0x97BEC4A).iconSet(MaterialIconSet.DULL)
                .buildAndRegister();

        SkyStone = new Material.Builder(CoreGregation.id("sky_stone"))
                .dust()
                .color(0x4A4848).secondaryColor(0x363434).iconSet(MaterialIconSet.ROUGH)
                .buildAndRegister();

        //adauga silicon steel in ev ebf kanthal



        AndesiteAlloy = new Material.Builder(CoreGregation.id("andesite_alloy"))
                .components(GTMaterials.WroughtIron, 9, GTMaterials.Andesite, 1)
                .ingot().fluid()
                .color(0xC7D2C6)
                .iconSet(MaterialIconSet.DULL)
                .flags(MaterialFlags.GENERATE_PLATE, MaterialFlags.GENERATE_ROD, MaterialFlags.GENERATE_GEAR, MaterialFlags.GENERATE_ROTOR, MaterialFlags.GENERATE_FRAME, MaterialFlags.GENERATE_BOLT_SCREW, MaterialFlags.GENERATE_SMALL_GEAR)
                .buildAndRegister();
        IndustrialIron = new Material.Builder(CoreGregation.id("industrial_iron"))
                .components(GTMaterials.Iron, 1)
                .ingot().fluid()
                .color(0x4D4848)
                .iconSet(MaterialIconSet.BRIGHT)
                .flags(MaterialFlags.GENERATE_PLATE, MaterialFlags.GENERATE_ROD, MaterialFlags.GENERATE_BOLT_SCREW)
                .buildAndRegister();
        DarkMetal = new Material.Builder(CoreGregation.id("dark_metal"))
                .ingot().fluid()
                .color(0x8C8E96)
                .iconSet(MaterialIconSet.BRIGHT)
                .flags(MaterialFlags.GENERATE_PLATE, MaterialFlags.GENERATE_ROD, MaterialFlags.GENERATE_BOLT_SCREW)
                .formula("FeC2?")
                .buildAndRegister();



        SulfuricAcidSolution = new Material.Builder(CoreGregation.id("sulfuric_acid_solution"))
                .liquid()
                .color(0xFFFFB3)
                .buildAndRegister();
        NitricAcidSolution = new Material.Builder(CoreGregation.id("nitric_acid_solution"))
                .liquid()
                .color(0xFFEB99)
                .buildAndRegister();
        Nitroglycerin = new Material.Builder(CoreGregation.id("nitroglycerin"))
                .liquid()
                .color(0x405A85)
                .formula("C3H5O9N3")
                .buildAndRegister();
        Mortar = new Material.Builder(CoreGregation.id("mortar"))
                .liquid()
                .color(0xCADDE3)
                .buildAndRegister();

    }
}
