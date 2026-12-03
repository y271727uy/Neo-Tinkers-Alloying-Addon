package com.y271727uy.neotaiga.common.world.feature;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
import net.minecraft.world.level.levelgen.structure.templatesystem.RuleTest;

/**
 * Places a single ore on the surface of a pool of the target block (lava), so it looks like it is floating.
 * Uses the first target of the ore configuration.
 */
public class SwimmingOreFeature extends Feature<OreConfiguration> {
    private static final int MAX_Y = 112;

    public SwimmingOreFeature(Codec<OreConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<OreConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource rand = context.random();
        OreConfiguration.TargetBlockState target = context.config().targetStates.get(0);
        RuleTest test = target.target;
        BlockState ore = target.state;
        BlockPos.MutableBlockPos pos = context.origin().mutable();
        int minY = level.getMinBuildHeight() + 1;

        if (test.test(level.getBlockState(pos), rand)) {
            // inside the pool: rise to its surface
            while (test.test(level.getBlockState(pos.above()), rand) && pos.getY() < MAX_Y) {
                pos.move(0, 1, 0);
            }
            return set(level, pos, ore);
        }
        if (level.getBlockState(pos).isAir()) {
            // above the pool: fall down onto it
            while (level.getBlockState(pos.below()).isAir() && pos.getY() > minY) {
                pos.move(0, -1, 0);
            }
            if (test.test(level.getBlockState(pos.below()), rand)) {
                return set(level, pos.below(), ore);
            }
            return false;
        }
        // inside solid ground: look below, then above
        BlockPos.MutableBlockPos down = pos.mutable();
        while (!test.test(level.getBlockState(down.below()), rand) && down.getY() > Math.max(minY, 12)) {
            down.move(0, -1, 0);
        }
        if (test.test(level.getBlockState(down.below()), rand)) {
            return set(level, down.below(), ore);
        }
        while (!test.test(level.getBlockState(pos.above()), rand) && pos.getY() <= MAX_Y) {
            pos.move(0, 1, 0);
        }
        pos.move(0, 1, 0);
        if (test.test(level.getBlockState(pos), rand)) {
            while (test.test(level.getBlockState(pos.above()), rand) && pos.getY() < MAX_Y) {
                pos.move(0, 1, 0);
            }
            return set(level, pos, ore);
        }
        return false;
    }

    private static boolean set(WorldGenLevel level, BlockPos pos, BlockState state) {
        return level.setBlock(pos, state, Block.UPDATE_CLIENTS);
    }
}
