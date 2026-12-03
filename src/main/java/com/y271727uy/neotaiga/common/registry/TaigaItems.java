package com.y271727uy.neotaiga.common.registry;

import com.y271727uy.neotaiga.NeoTaiga;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class TaigaItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, NeoTaiga.MODID);

    /** Every TAIGA metal that has an ingot, dust and nugget, in the same order as TAIGA 1.16.5 */
    public static final List<String> METALS = List.of(
        "tiberium", "aurorium", "prometheum", "duranite", "valyrium", "vibranium", "karmesine", "ovium", "jauxum",
        "terrax", "palladium", "uru", "osram", "abyssum", "eezo", "triberium", "fractum", "violium", "proxii",
        "tritonite", "ignitz", "imperomite", "solarium", "nihilite", "adamant", "dyonite", "nucleum", "lumix",
        "seismum", "astrium", "niob", "yrdeen", "iox", "meteorite", "basalt", "obsidiorite", "dilithium");

    public static final Map<String, RegistryObject<Item>> INGOTS = new LinkedHashMap<>();
    public static final Map<String, RegistryObject<Item>> DUSTS = new LinkedHashMap<>();
    public static final Map<String, RegistryObject<Item>> NUGGETS = new LinkedHashMap<>();

    static {
        for (String metal : METALS) {
            INGOTS.put(metal, basic(metal + "_ingot"));
            DUSTS.put(metal, basic(metal + "_dust"));
            NUGGETS.put(metal, basic(metal + "_nugget"));
        }
    }

    public static final RegistryObject<Item> DILITHIUM_CRYSTAL = basic("dilithium_crystal");
    public static final RegistryObject<Item> TIBERIUM_CRYSTAL = basic("tiberium_crystal");

    private TaigaItems() {}

    private static RegistryObject<Item> basic(String name) {
        return ITEMS.register(name, () -> new Item(new Item.Properties()));
    }

    public static Item ingot(String metal) {
        return INGOTS.get(metal).get();
    }

    public static Item dust(String metal) {
        return DUSTS.get(metal).get();
    }

    public static Item nugget(String metal) {
        return NUGGETS.get(metal).get();
    }
}
