package com.y271727uy.neotaiga.common.block;

import com.y271727uy.neotaiga.common.TaigaTiers.HarvestLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;

/** Meteorite cobble: 10% chance to turn into lava or explode instead of breaking */
public class CobbleBlock extends BasicBlock {
    public CobbleBlock(Properties properties, HarvestLevel harvestLevel) {
        super(properties, harvestLevel);
    }

    @Override
    public boolean onDestroyedByPlayer(BlockState state, Level level, BlockPos pos, Player player, boolean willHarvest, FluidState fluid) {
        if (!level.isClientSide && level.random.nextFloat() > 0.9f) {
            if (level.random.nextBoolean()) {
                level.setBlock(pos, Blocks.LAVA.defaultBlockState(), Block.UPDATE_ALL);
            } else {
                level.explode(null, pos.getX(), pos.getY() + 1 / 16f, pos.getZ(), 0.5f + level.random.nextFloat() * 1.5f, Level.ExplosionInteraction.BLOCK);
            }
            return false;
        }
        return super.onDestroyedByPlayer(state, level, pos, player, willHarvest, fluid);
    }
}
