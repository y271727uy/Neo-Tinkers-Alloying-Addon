package com.y271727uy.neotaiga.common.registry;

import com.y271727uy.neotaiga.NeoTaiga;
import com.y271727uy.neotaiga.common.world.feature.BottomOreFeature;
import com.y271727uy.neotaiga.common.world.feature.CubeFeature;
import com.y271727uy.neotaiga.common.world.feature.MeteoriteFeature;
import com.y271727uy.neotaiga.common.world.feature.SwimmingOreFeature;
import com.y271727uy.neotaiga.common.world.feature.TwoStateConfiguration;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

/** Custom feature types. Configured/placed features and biome modifiers are generated as data. */
public final class TaigaFeatures {
    public static final DeferredRegister<Feature<?>> FEATURES = DeferredRegister.create(ForgeRegistries.FEATURES, NeoTaiga.MODID);

    public static final RegistryObject<Feature<OreConfiguration>> ORE_SWIMMING = FEATURES.register("ore_swimming", () -> new SwimmingOreFeature(OreConfiguration.CODEC));
    public static final RegistryObject<Feature<OreConfiguration>> ORE_BOTTOM = FEATURES.register("ore_bottom", () -> new BottomOreFeature(OreConfiguration.CODEC));
    public static final RegistryObject<Feature<TwoStateConfiguration>> METEORITE = FEATURES.register("meteorite", () -> new MeteoriteFeature(TwoStateConfiguration.CODEC));
    public static final RegistryObject<Feature<TwoStateConfiguration>> CUBE = FEATURES.register("cube", () -> new CubeFeature(TwoStateConfiguration.CODEC));

    private TaigaFeatures() {}
}
