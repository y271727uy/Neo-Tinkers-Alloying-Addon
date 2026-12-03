package com.y271727uy.neotaiga.data;

import com.y271727uy.neotaiga.NeoTaiga;
import com.y271727uy.neotaiga.common.registry.TaigaBlocks;
import com.y271727uy.neotaiga.common.registry.TaigaFeatures;
import com.y271727uy.neotaiga.common.world.feature.TwoStateConfiguration;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistrySetBuilder;
import net.minecraft.core.registries.Registries;
import net.minecraft.data.worldgen.BootstapContext;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.GenerationStep;
import net.minecraft.world.level.levelgen.VerticalAnchor;
import net.minecraft.world.level.levelgen.feature.ConfiguredFeature;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.feature.configurations.ReplaceBlockConfiguration;
import net.minecraft.world.level.levelgen.placement.BiomeFilter;
import net.minecraft.world.level.levelgen.placement.CountPlacement;
import net.minecraft.world.level.levelgen.placement.HeightRangePlacement;
import net.minecraft.world.level.levelgen.placement.InSquarePlacement;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.minecraft.world.level.levelgen.placement.RarityFilter;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.BlockStateMatchTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;
import net.minecraft.world.level.levelgen.structure.templatesystem.TagMatchTest;
import net.minecraftforge.common.world.BiomeModifier;
import net.minecraftforge.common.world.ForgeBiomeModifiers.AddFeaturesBiomeModifier;
import net.minecraftforge.registries.ForgeRegistries;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

/**
 * Configured features, placed features and biome modifiers for TAIGA ore generation.
 * Counts, vein sizes and heights follow TAIGA 1.16.5 with its default config values.
 */
public final class TaigaWorldgen {
    private TaigaWorldgen() {}

    private record Ore(String name, Dimension dimension, Supplier<ConfiguredFeature<?, ?>> feature, List<PlacementModifier> placement) {}

    private enum Dimension { OVERWORLD, NETHER, END }

    private static final RuleTest LAVA = new BlockStateMatchTest(Blocks.LAVA.defaultBlockState());
    private static final RuleTest END_STONE = new BlockMatchTest(Blocks.END_STONE);
    private static final RuleTest NETHERRACK = new BlockMatchTest(Blocks.NETHERRACK);
    private static final RuleTest STONE = new TagMatchTest(BlockTags.STONE_ORE_REPLACEABLES);

    private static List<Ore> ores() {
        List<Ore> ores = new ArrayList<>();
        // overworld
        ores.add(new Ore("basalt_block", Dimension.OVERWORLD,
            () -> new ConfiguredFeature<>(TaigaFeatures.ORE_SWIMMING.get(), ore(LAVA, TaigaBlocks.BASALT_BLOCK.get(), 12)),
            common(12, uniform(-64, 64))));
        ores.add(new Ore("ore_eezo", Dimension.OVERWORLD,
            () -> new ConfiguredFeature<>(Feature.REPLACE_SINGLE_BLOCK, new ReplaceBlockConfiguration(Blocks.BEDROCK.defaultBlockState(), TaigaBlocks.EEZO_ORE.get().defaultBlockState())),
            common(40, HeightRangePlacement.uniform(VerticalAnchor.bottom(), VerticalAnchor.aboveBottom(10)))));
        ores.add(new Ore("ore_karmesine", Dimension.OVERWORLD,
            () -> new ConfiguredFeature<>(Feature.ORE, ore(new BlockMatchTest(Blocks.ANDESITE), TaigaBlocks.KARMESINE_ORE.get(), 12)),
            common(12, uniform(-64, 80))));
        ores.add(new Ore("ore_ovium", Dimension.OVERWORLD,
            () -> new ConfiguredFeature<>(Feature.ORE, ore(new BlockMatchTest(Blocks.DIORITE), TaigaBlocks.OVIUM_ORE.get(), 12)),
            common(12, uniform(-64, 80))));
        ores.add(new Ore("ore_jauxum", Dimension.OVERWORLD,
            () -> new ConfiguredFeature<>(Feature.ORE, ore(new BlockMatchTest(Blocks.GRANITE), TaigaBlocks.JAUXUM_ORE.get(), 12)),
            common(12, uniform(-64, 80))));
        ores.add(new Ore("ore_vibranium", Dimension.OVERWORLD,
            () -> new ConfiguredFeature<>(Feature.ORE, ore(STONE, TaigaBlocks.VIBRANIUM_ORE.get(), 4)),
            common(2, uniform(-64, 64))));
        ores.add(new Ore("ore_vibranium_2", Dimension.OVERWORLD,
            () -> new ConfiguredFeature<>(Feature.ORE, ore(STONE, TaigaBlocks.VIBRANIUM_ORE.get(), 1)),
            common(1, uniform(-64, 128))));
        ores.add(new Ore("ore_dilithium", Dimension.OVERWORLD,
            () -> new ConfiguredFeature<>(Feature.ORE, ore(STONE, TaigaBlocks.DILITHIUM_ORE.get(), 6)),
            common(12, uniform(-64, 64))));
        ores.add(new Ore("meteorite", Dimension.OVERWORLD,
            () -> new ConfiguredFeature<>(TaigaFeatures.METEORITE.get(), new TwoStateConfiguration(TaigaBlocks.DURANITE_ORE.get().defaultBlockState(), TaigaBlocks.METEORITE_BLOCK.get().defaultBlockState(), 5)),
            common(5, uniform(16, 128))));
        // nether
        ores.add(new Ore("ore_tiberium", Dimension.NETHER,
            () -> new ConfiguredFeature<>(Feature.ORE, ore(NETHERRACK, TaigaBlocks.TIBERIUM_ORE.get(), 35)),
            common(10, uniform(32, 128))));
        ores.add(new Ore("ore_prometheum", Dimension.NETHER,
            () -> new ConfiguredFeature<>(Feature.ORE, ore(NETHERRACK, TaigaBlocks.PROMETHEUM_ORE.get(), 4)),
            common(18, uniform(0, 64))));
        ores.add(new Ore("ore_valyrium", Dimension.NETHER,
            () -> new ConfiguredFeature<>(Feature.ORE, ore(NETHERRACK, TaigaBlocks.VALYRIUM_ORE.get(), 4)),
            common(10, uniform(0, 128))));
        ores.add(new Ore("ore_osram", Dimension.NETHER,
            () -> new ConfiguredFeature<>(TaigaFeatures.ORE_SWIMMING.get(), ore(LAVA, TaigaBlocks.OSRAM_ORE.get(), 1)),
            common(1, uniform(16, 128))));
        // end
        ores.add(new Ore("ore_uru", Dimension.END,
            () -> new ConfiguredFeature<>(TaigaFeatures.CUBE.get(), new TwoStateConfiguration(TaigaBlocks.URU_ORE.get().defaultBlockState(), TaigaBlocks.OBSIDIORITE_BLOCK.get().defaultBlockState(), 3)),
            common(1, uniform(0, 96))));
        ores.add(new Ore("ore_aurorium", Dimension.END,
            () -> new ConfiguredFeature<>(Feature.ORE, ore(END_STONE, TaigaBlocks.AURORIUM_ORE.get(), 4)),
            common(10, uniform(32, 80))));
        ores.add(new Ore("ore_palladium", Dimension.END,
            () -> new ConfiguredFeature<>(Feature.ORE, ore(END_STONE, TaigaBlocks.PALLADIUM_ORE.get(), 4)),
            common(10, uniform(48, 112))));
        ores.add(new Ore("ore_abyssum", Dimension.END,
            () -> new ConfiguredFeature<>(TaigaFeatures.ORE_BOTTOM.get(), ore(END_STONE, TaigaBlocks.ABYSSUM_ORE.get(), 4)),
            List.of(RarityFilter.onAverageOnceEvery(60), CountPlacement.of(4), InSquarePlacement.spread(), uniform(0, 64), BiomeFilter.biome())));
        return ores;
    }

    private static OreConfiguration ore(RuleTest target, Block block, int size) {
        return new OreConfiguration(target, block.defaultBlockState(), size);
    }

    private static HeightRangePlacement uniform(int min, int max) {
        return HeightRangePlacement.uniform(VerticalAnchor.absolute(min), VerticalAnchor.absolute(max));
    }

    private static List<PlacementModifier> common(int count, PlacementModifier height) {
        return List.of(CountPlacement.of(count), InSquarePlacement.spread(), height, BiomeFilter.biome());
    }

    private static <T> ResourceKey<T> key(ResourceKey<? extends net.minecraft.core.Registry<T>> registry, String name) {
        return ResourceKey.create(registry, NeoTaiga.id(name));
    }

    public static RegistrySetBuilder registrySet() {
        List<Ore> ores = ores();
        return new RegistrySetBuilder()
            .add(Registries.CONFIGURED_FEATURE, context -> {
                for (Ore ore : ores) {
                    context.register(key(Registries.CONFIGURED_FEATURE, ore.name()), ore.feature().get());
                }
            })
            .add(Registries.PLACED_FEATURE, context -> {
                HolderGetter<ConfiguredFeature<?, ?>> configured = context.lookup(Registries.CONFIGURED_FEATURE);
                for (Ore ore : ores) {
                    Holder<ConfiguredFeature<?, ?>> holder = configured.getOrThrow(key(Registries.CONFIGURED_FEATURE, ore.name()));
                    context.register(key(Registries.PLACED_FEATURE, ore.name()), new PlacedFeature(holder, ore.placement()));
                }
            })
            .add(ForgeRegistries.Keys.BIOME_MODIFIERS, context -> biomeModifiers(context, ores));
    }

    private static void biomeModifiers(BootstapContext<BiomeModifier> context, List<Ore> ores) {
        HolderGetter<PlacedFeature> placed = context.lookup(Registries.PLACED_FEATURE);
        HolderGetter<Biome> biomes = context.lookup(Registries.BIOME);
        for (Dimension dimension : Dimension.values()) {
            List<Holder<PlacedFeature>> features = ores.stream()
                .filter(ore -> ore.dimension() == dimension)
                .<Holder<PlacedFeature>>map(ore -> placed.getOrThrow(key(Registries.PLACED_FEATURE, ore.name())))
                .toList();
            HolderSet<Biome> biomeSet = biomes.getOrThrow(switch (dimension) {
                case OVERWORLD -> BiomeTags.IS_OVERWORLD;
                case NETHER -> BiomeTags.IS_NETHER;
                case END -> BiomeTags.IS_END;
            });
            context.register(key(ForgeRegistries.Keys.BIOME_MODIFIERS, "add_" + dimension.name().toLowerCase() + "_ores"),
                new AddFeaturesBiomeModifier(biomeSet, HolderSet.direct(features), GenerationStep.Decoration.UNDERGROUND_ORES));
        }
    }
}
