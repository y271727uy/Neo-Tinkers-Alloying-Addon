package com.y271727uy.neotaiga.data.lang;

import com.y271727uy.neotaiga.NeoTaiga;
import com.y271727uy.neotaiga.data.material.TaigaMaterials;
import com.y271727uy.neotaiga.registry.TaigaFluids;
import com.y271727uy.neotaiga.registry.TaigaItems;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.data.LanguageProvider;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.registries.RegistryObject;
import slimeknights.mantle.registration.object.FlowingFluidObject;

import java.util.Map;

/**
 * Chinese translations. Every block, item and fluid name is built from one name per metal, so the forms of a metal
 * cannot drift apart, and a data run fails if a new metal or item form is left untranslated.
 * Trait names and flavor texts come from the TAIGA 1.12.2 translations; descriptions follow this port's behavior,
 * so they are translated from the English ones. Subclasses supply the names of one script.
 */
public abstract class ChineseLangProvider extends LanguageProvider {
    private final Map<String, String> metals;
    /** item path suffix -> name suffix, longest first so "_cobble_block" wins over "_block" */
    private final String[][] forms;

    protected ChineseLangProvider(PackOutput output, String locale, Map<String, String> metals, String[][] forms) {
        super(output, NeoTaiga.MODID, locale);
        this.metals = metals;
        this.forms = forms;
    }

    /** Creative tabs, trait texts and value labels */
    protected abstract void addTexts();

    /** "Molten X" */
    protected abstract String molten(String metal);

    /** "X Bucket" */
    protected abstract String bucket(String fluid);

    @Override
    protected void addTranslations() {
        for (RegistryObject<Item> entry : TaigaItems.ITEMS.getEntries()) {
            Item item = entry.get();
            String name = name(entry.getId().getPath());
            if (item instanceof BlockItem blockItem) {
                add(blockItem.getBlock(), name);
            } else {
                add(item, name);
            }
        }
        for (Map.Entry<String, FlowingFluidObject<ForgeFlowingFluid>> entry : TaigaFluids.MOLTEN.entrySet()) {
            FlowingFluidObject<?> fluid = entry.getValue();
            String name = molten(metal(entry.getKey()));
            add(fluid.getType().getDescriptionId(), name);
            add(fluid.getBlock(), name);
            add(fluid.getBucket(), bucket(name));
        }
        for (TaigaMaterials.Mat mat : TaigaMaterials.ALL) {
            add("material.taiga." + mat.name(), metal(mat.name()));
        }
        addTexts();
    }

    protected void modifier(String id, String name, String flavor, String description) {
        String key = "modifier.taiga." + id;
        add(key, name);
        add(key + ".flavor", flavor);
        add(key + ".description", description);
    }

    private String metal(String metal) {
        String name = metals.get(metal);
        if (name == null) {
            throw new IllegalStateException("No " + getName() + " name for metal " + metal);
        }
        return name;
    }

    private String name(String path) {
        for (String[] form : forms) {
            if (path.endsWith(form[0])) {
                return metal(path.substring(0, path.length() - form[0].length())) + form[1];
            }
        }
        throw new IllegalStateException("No " + getName() + " name for " + path);
    }
}
