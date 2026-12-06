package net.creepyforest.coregregation.api.materials;

import com.gregtechceu.gtceu.api.data.chemical.material.info.MaterialFlags;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.ArmorProperty;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.PropertyKey;
import com.gregtechceu.gtceu.api.data.chemical.material.properties.ToolProperty;
import com.gregtechceu.gtceu.api.item.tool.GTToolType;
import com.gregtechceu.gtceu.common.data.GTMaterials;



public class MaterialModification {

    public static void modifyMaterials() {
        if (GTMaterials.Copper.hasProperty(PropertyKey.TOOL)) {
            GTMaterials.Copper.removeProperty(PropertyKey.TOOL);
        }
        GTMaterials.Copper.setProperty(PropertyKey.TOOL,
                (ToolProperty.Builder.of(5, 5, 180, 1,
                                GTToolType.SWORD,
                                GTToolType.PICKAXE,
                                GTToolType.AXE,
                                GTToolType.SHOVEL,
                                GTToolType.HOE)
                        .build()));
        GTMaterials.Copper.setProperty(PropertyKey.ARMOR,
                ArmorProperty.Builder.of(10, new int[]{2, 5, 4, 1})
                        .enchantability(8)
                        .build());

        //making silicon useless (kinda)
        GTMaterials.Silicon.addFlags(MaterialFlags.GENERATE_FINE_WIRE);
        GTMaterials.Silicon.setMaterialARGB(0xC2C2C2);
        GTMaterials.Silicon.setMaterialSecondaryARGB(0x828282);
    }

    public static void init() {
    }
}
