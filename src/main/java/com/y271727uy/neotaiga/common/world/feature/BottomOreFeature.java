package com.y271727uy.neotaiga.common.world.feature;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;

/** Places a single ore on the underside of an end island. Uses the first target of the ore configuration. */
public class BottomOreFeature extends Feature<OreConfiguration> {
    public BottomOreFeature(Codec<OreConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<OreConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource rand = context.random();
        OreConfiguration.TargetBlockState target = context.config().targetStates.get(0);
        BlockPos.MutableBlockPos pos = context.origin().mutable();

        if (level.getBlockState(pos).isAir()) {
            // below an island: rise until we hit its underside
            while (level.getBlockState(pos).isAir() && pos.getY() < 64) {
                pos.move(0, 1, 0);
            }
            if (target.target.test(level.getBlockState(pos), rand)) {
                return level.setBlock(pos, target.state, Block.UPDATE_CLIENTS);
            }
        } else if (target.target.test(level.getBlockState(pos), rand)) {
            // inside an island: sink until we leave it, then place on the last solid block
            while (target.target.test(level.getBlockState(pos), rand) && pos.getY() > level.getMinBuildHeight()) {
                pos.move(0, -1, 0);
            }
            if (level.getBlockState(pos).isAir() && target.target.test(level.getBlockState(pos.above()), rand)) {
                return level.setBlock(pos.above(), target.state, Block.UPDATE_CLIENTS);
            }
        }
        return false;
    }
}
