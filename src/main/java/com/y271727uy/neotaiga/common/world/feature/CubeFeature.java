package com.y271727uy.neotaiga.common.world.feature;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;

/** Floating cube of hull blocks with an ore core, placed in the air of the end */
public class CubeFeature extends Feature<TwoStateConfiguration> {
    public CubeFeature(Codec<TwoStateConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<TwoStateConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource rand = context.random();
        TwoStateConfiguration config = context.config();
        if (rand.nextFloat() >= 0.02f) {
            return false;
        }
        int outer = rand.nextInt(config.maxSize()) + 1;
        int inner = rand.nextInt(2);
        BlockPos pos = context.origin().below((rand.nextInt(4) + 2) * outer);
        if (pos.getY() - outer <= level.getMinBuildHeight()) {
            return false;
        }
        for (BlockPos p : BlockPos.betweenClosed(pos.offset(-inner, -inner, -inner), pos.offset(inner, inner, inner))) {
            if (level.getBlockState(p).isAir()) {
                level.setBlock(p, config.center(), Block.UPDATE_CLIENTS);
            }
        }
        for (BlockPos p : BlockPos.betweenClosed(pos.offset(-outer, -outer, -outer), pos.offset(outer, outer, outer))) {
            if (level.getBlockState(p).isAir()) {
                level.setBlock(p, config.hull(), Block.UPDATE_CLIENTS);
            }
        }
        return true;
    }
}
