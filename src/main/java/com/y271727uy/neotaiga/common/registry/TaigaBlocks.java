package com.y271727uy.neotaiga.common.registry;

import com.y271727uy.neotaiga.NeoTaiga;
import com.y271727uy.neotaiga.common.TaigaTiers.HarvestLevel;
import com.y271727uy.neotaiga.common.block.BasicBlock;
import com.y271727uy.neotaiga.common.block.CobbleBlock;
import com.y271727uy.neotaiga.common.block.DilithiumOreBlock;
import com.y271727uy.neotaiga.common.block.MeteoriteRockBlock;
import com.y271727uy.neotaiga.common.block.TiberiumOreBlock;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Supplier;

import static com.y271727uy.neotaiga.common.TaigaTiers.HarvestLevel.DIAMOND;
import static com.y271727uy.neotaiga.common.TaigaTiers.HarvestLevel.DURANITE;
import static com.y271727uy.neotaiga.common.TaigaTiers.HarvestLevel.IRON;
import static com.y271727uy.neotaiga.common.TaigaTiers.HarvestLevel.NETHERITE;
import static com.y271727uy.neotaiga.common.TaigaTiers.HarvestLevel.STONE;
import static com.y271727uy.neotaiga.common.TaigaTiers.HarvestLevel.VALYRIUM;
import static com.y271727uy.neotaiga.common.TaigaTiers.HarvestLevel.VIBRANIUM;

public final class TaigaBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, NeoTaiga.MODID);

    /** Ores by metal name */
    public static final Map<String, RegistryObject<Block>> ORES = new LinkedHashMap<>();
    /** Storage blocks by metal name */
    public static final Map<String, RegistryObject<Block>> STORAGE = new LinkedHashMap<>();

    // Ores
    public static final RegistryObject<Block> TIBERIUM_ORE = ore("tiberium", () -> new TiberiumOreBlock(props(MapColor.STONE, 10f, 2f, 1)));
    public static final RegistryObject<Block> AURORIUM_ORE = ore("aurorium", 15f, 12f, DIAMOND, 2);
    public static final RegistryObject<Block> PROMETHEUM_ORE = ore("prometheum", 20f, 12f, DURANITE, 4);
    public static final RegistryObject<Block> DURANITE_ORE = ore("duranite", 25f, 1000f, DURANITE, 0);
    public static final RegistryObject<Block> VALYRIUM_ORE = ore("valyrium", 35f, 2000f, VALYRIUM, 0);
    public static final RegistryObject<Block> VIBRANIUM_ORE = ore("vibranium", 40f, 3000f, VIBRANIUM, 0);
    public static final RegistryObject<Block> KARMESINE_ORE = ore("karmesine", 10f, 10f, DIAMOND, 0);
    public static final RegistryObject<Block> OVIUM_ORE = ore("ovium", 10f, 10f, DIAMOND, 0);
    public static final RegistryObject<Block> JAUXUM_ORE = ore("jauxum", 10f, 10f, DIAMOND, 0);
    public static final RegistryObject<Block> PALLADIUM_ORE = ore("palladium", 25f, 150f, DURANITE, 4);
    public static final RegistryObject<Block> URU_ORE = ore("uru", 35f, 500f, VALYRIUM, 0);
    public static final RegistryObject<Block> OSRAM_ORE = ore("osram", 15f, 35f, DIAMOND, 0);
    public static final RegistryObject<Block> EEZO_ORE = ore("eezo", 50f, 50000f, DIAMOND, 0);
    public static final RegistryObject<Block> ABYSSUM_ORE = ore("abyssum", 15f, 35f, DIAMOND, 0);
    public static final RegistryObject<Block> DILITHIUM_ORE = ore("dilithium", () -> new DilithiumOreBlock(props(MapColor.STONE, 10f, 2f, 1)));

    // Storage blocks
    public static final RegistryObject<Block> BASALT_BLOCK = storage("basalt", MapColor.STONE, 20f, 35f, IRON, 0);
    public static final RegistryObject<Block> TIBERIUM_BLOCK = storage("tiberium", MapColor.COLOR_LIGHT_GREEN, 10f, 15f, STONE, 1);
    public static final RegistryObject<Block> AURORIUM_BLOCK = storage("aurorium", MapColor.METAL, 15f, 15f, DIAMOND, 0);
    public static final RegistryObject<Block> PROMETHEUM_BLOCK = storage("prometheum", MapColor.METAL, 20f, 15f, DURANITE, 5);
    public static final RegistryObject<Block> DURANITE_BLOCK = storage("duranite", MapColor.METAL, 20f, 800f, DURANITE, 0);
    public static final RegistryObject<Block> VALYRIUM_BLOCK = storage("valyrium", MapColor.METAL, 20f, 1500f, VALYRIUM, 0);
    public static final RegistryObject<Block> VIBRANIUM_BLOCK = storage("vibranium", MapColor.METAL, 20f, 3000f, VIBRANIUM, 0);
    public static final RegistryObject<Block> KARMESINE_BLOCK = storage("karmesine", MapColor.METAL, 10f, 12f, DIAMOND, 0);
    public static final RegistryObject<Block> OVIUM_BLOCK = storage("ovium", MapColor.METAL, 10f, 12f, DIAMOND, 0);
    public static final RegistryObject<Block> JAUXUM_BLOCK = storage("jauxum", MapColor.METAL, 10f, 12f, DIAMOND, 0);
    public static final RegistryObject<Block> PALLADIUM_BLOCK = storage("palladium", MapColor.METAL, 25f, 150f, DURANITE, 5);
    public static final RegistryObject<Block> URU_BLOCK = storage("uru", MapColor.METAL, 30f, 500f, VALYRIUM, 0);
    public static final RegistryObject<Block> OSRAM_BLOCK = storage("osram", MapColor.METAL, 15f, 12f, DIAMOND, 0);
    public static final RegistryObject<Block> ABYSSUM_BLOCK = storage("abyssum", MapColor.METAL, 15f, 35f, DIAMOND, 0);
    public static final RegistryObject<Block> EEZO_BLOCK = storage("eezo", MapColor.METAL, 20f, 1000f, DIAMOND, 0);
    public static final RegistryObject<Block> TERRAX_BLOCK = storage("terrax", MapColor.METAL, 10f, 15f, DIAMOND, 0);
    public static final RegistryObject<Block> TRIBERIUM_BLOCK = storage("triberium", MapColor.METAL, 15f, 15f, NETHERITE, 1);
    public static final RegistryObject<Block> FRACTUM_BLOCK = storage("fractum", MapColor.METAL, 15f, 25f, DIAMOND, 0);
    public static final RegistryObject<Block> VIOLIUM_BLOCK = storage("violium", MapColor.METAL, 15f, 25f, DIAMOND, 0);
    public static final RegistryObject<Block> PROXII_BLOCK = storage("proxii", MapColor.METAL, 15f, 25f, DURANITE, 0);
    public static final RegistryObject<Block> TRITONITE_BLOCK = storage("tritonite", MapColor.METAL, 15f, 25f, DIAMOND, 0);
    public static final RegistryObject<Block> IGNITZ_BLOCK = storage("ignitz", MapColor.METAL, 20f, 20f, DIAMOND, 0);
    public static final RegistryObject<Block> IMPEROMITE_BLOCK = storage("imperomite", MapColor.METAL, 20f, 25f, DURANITE, 0);
    public static final RegistryObject<Block> SOLARIUM_BLOCK = storage("solarium", MapColor.METAL, 25f, 25f, VIBRANIUM, 0);
    public static final RegistryObject<Block> NIHILITE_BLOCK = storage("nihilite", MapColor.METAL, 10f, 25f, VALYRIUM, 0);
    public static final RegistryObject<Block> ADAMANT_BLOCK = storage("adamant", MapColor.METAL, 25f, 25f, VIBRANIUM, 0);
    public static final RegistryObject<Block> DYONITE_BLOCK = storage("dyonite", MapColor.METAL, 10f, 25f, DURANITE, 0);
    public static final RegistryObject<Block> NUCLEUM_BLOCK = storage("nucleum", MapColor.METAL, 10f, 25f, VALYRIUM, 0);
    public static final RegistryObject<Block> LUMIX_BLOCK = storage("lumix", MapColor.METAL, 15f, 25f, DIAMOND, 0);
    public static final RegistryObject<Block> SEISMUM_BLOCK = storage("seismum", MapColor.METAL, 15f, 25f, DIAMOND, 0);
    public static final RegistryObject<Block> ASTRIUM_BLOCK = storage("astrium", MapColor.METAL, 15f, 25f, DIAMOND, 0);
    public static final RegistryObject<Block> NIOB_BLOCK = storage("niob", MapColor.METAL, 15f, 25f, DURANITE, 0);
    public static final RegistryObject<Block> YRDEEN_BLOCK = storage("yrdeen", MapColor.METAL, 15f, 25f, VALYRIUM, 0);
    public static final RegistryObject<Block> IOX_BLOCK = storage("iox", MapColor.METAL, 20f, 25f, DURANITE, 0);
    public static final RegistryObject<Block> DILITHIUM_BLOCK = storage("dilithium", MapColor.STONE, 18f, 18f, DIAMOND, 1);

    // Meteorites
    public static final RegistryObject<Block> METEORITE_COBBLE_BLOCK = register("meteorite_cobble_block",
        () -> new CobbleBlock(props(MapColor.STONE, 20f, 10f, 1), DIAMOND));
    public static final RegistryObject<Block> OBSIDIORITE_COBBLE_BLOCK = register("obsidiorite_cobble_block",
        () -> new CobbleBlock(props(MapColor.STONE, 25f, 20f, 1), DURANITE));
    public static final RegistryObject<Block> METEORITE_BLOCK = storage("meteorite",
        () -> new MeteoriteRockBlock(props(MapColor.STONE, 40f, 2000f, 1), DIAMOND, METEORITE_COBBLE_BLOCK));
    public static final RegistryObject<Block> OBSIDIORITE_BLOCK = storage("obsidiorite",
        () -> new MeteoriteRockBlock(props(MapColor.STONE, 50f, 4000f, 2), DURANITE, OBSIDIORITE_COBBLE_BLOCK));

    private TaigaBlocks() {}

    private static BlockBehaviour.Properties props(MapColor color, float hardness, float resistance, int light) {
        return BlockBehaviour.Properties.of()
            .mapColor(color)
            .requiresCorrectToolForDrops()
            .strength(hardness, resistance)
            .sound(SoundType.STONE)
            .lightLevel(state -> light);
    }

    private static RegistryObject<Block> ore(String metal, float hardness, float resistance, HarvestLevel level, int light) {
        return ore(metal, () -> new BasicBlock(props(MapColor.STONE, hardness, resistance, light), level));
    }

    private static RegistryObject<Block> ore(String metal, Supplier<? extends Block> block) {
        RegistryObject<Block> object = register(metal + "_ore", block);
        ORES.put(metal, object);
        return object;
    }

    private static RegistryObject<Block> storage(String metal, MapColor color, float hardness, float resistance, HarvestLevel level, int light) {
        return storage(metal, () -> new BasicBlock(props(color, hardness, resistance, light), level));
    }

    private static RegistryObject<Block> storage(String metal, Supplier<? extends Block> block) {
        RegistryObject<Block> object = register(metal + "_block", block);
        STORAGE.put(metal, object);
        return object;
    }

    private static RegistryObject<Block> register(String name, Supplier<? extends Block> block) {
        RegistryObject<Block> object = BLOCKS.register(name, block);
        TaigaItems.ITEMS.register(name, () -> new BlockItem(object.get(), new Item.Properties()));
        return object;
    }
}
