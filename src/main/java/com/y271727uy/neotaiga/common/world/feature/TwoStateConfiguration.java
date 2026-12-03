package com.y271727uy.neotaiga.common.world.feature;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.configurations.FeatureConfiguration;

/** Config for features made of a core block wrapped in a hull, used by meteorites and end cubes */
public record TwoStateConfiguration(BlockState center, BlockState hull, int maxSize) implements FeatureConfiguration {
    public static final Codec<TwoStateConfiguration> CODEC = RecordCodecBuilder.create(instance -> instance.group(
        BlockState.CODEC.fieldOf("center").forGetter(TwoStateConfiguration::center),
        BlockState.CODEC.fieldOf("hull").forGetter(TwoStateConfiguration::hull),
        Codec.intRange(1, 64).optionalFieldOf("max_size", 5).forGetter(TwoStateConfiguration::maxSize)
    ).apply(instance, TwoStateConfiguration::new));
}
