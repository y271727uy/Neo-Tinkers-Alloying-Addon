package com.y271727uy.neotaiga.common.world.feature;

import com.mojang.serialization.Codec;
import net.minecraft.core.BlockPos;
import net.minecraft.tags.BlockTags;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraftforge.common.Tags;

/** Buries a sphere of meteorite rock with an ore core below the surface */
public class MeteoriteFeature extends Feature<TwoStateConfiguration> {
    public MeteoriteFeature(Codec<TwoStateConfiguration> codec) {
        super(codec);
    }

    @Override
    public boolean place(FeaturePlaceContext<TwoStateConfiguration> context) {
        WorldGenLevel level = context.level();
        RandomSource rand = context.random();
        TwoStateConfiguration config = context.config();
        if (rand.nextFloat() >= 0.06f) {
            return false;
        }
        int r = rand.nextInt(config.maxSize()) + 1;
        BlockPos pos = context.origin();
        if (level.getBlockState(pos).isAir() && level.getBlockState(pos.below()).isAir()) {
            // we are in mid air, go down
            while (level.getBlockState(pos.below()).isAir() && pos.getY() >= 12) {
                pos = pos.below();
            }
        }
        BlockState ground = level.getBlockState(pos.below());
        if (!(ground.is(BlockTags.DIRT) || ground.is(Tags.Blocks.STONE) || ground.is(Tags.Blocks.SAND)
            || ground.is(Tags.Blocks.GRAVEL) || ground.is(Tags.Blocks.COBBLESTONE) || ground.is(Tags.Blocks.SANDSTONE))) {
            return false;
        }
        pos = pos.below(rand.nextInt(r * 2) + r + 1);
        int core = r > 3 ? rand.nextInt(r - 1) : 1;
        for (BlockPos p : BlockPos.betweenClosed(pos.offset(-r, -r, -r), pos.offset(r, r, r))) {
            double dist = Math.sqrt(p.distSqr(pos));
            if (dist <= core) {
                level.setBlock(p, config.center(), Block.UPDATE_CLIENTS);
            } else if (dist <= r) {
                level.setBlock(p, config.hull(), Block.UPDATE_CLIENTS);
            }
        }
        return true;
    }
}
