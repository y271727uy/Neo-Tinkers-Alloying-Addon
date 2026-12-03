package com.y271727uy.neotaiga.common.block;

import com.y271727uy.neotaiga.common.TaigaTiers.HarvestLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.state.BlockState;

public class DilithiumOreBlock extends BasicBlock {
    public DilithiumOreBlock(Properties properties) {
        super(properties, HarvestLevel.STONE);
    }

    @Override
    public int getExpDrop(BlockState state, LevelReader level, RandomSource random, BlockPos pos, int fortune, int silkTouch) {
        if (silkTouch == 0 && random.nextBoolean()) {
            return random.nextInt(2) + fortune;
        }
        return 0;
    }
}
