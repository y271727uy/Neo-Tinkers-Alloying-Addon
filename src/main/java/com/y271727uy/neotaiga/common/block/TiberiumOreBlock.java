package com.y271727uy.neotaiga.common.block;

import com.y271727uy.neotaiga.common.TaigaTiers.HarvestLevel;
import com.y271727uy.neotaiga.common.util.ExplosionManager;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Explosion;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;

import javax.annotation.Nullable;

/** Unstable crystal ore: sometimes explodes when mined or caught in an explosion */
public class TiberiumOreBlock extends BasicBlock {
    public TiberiumOreBlock(Properties properties) {
        super(properties, HarvestLevel.STONE);
    }

    @Override
    public int getExpDrop(BlockState state, LevelReader level, RandomSource random, BlockPos pos, int fortune, int silkTouch) {
        if (silkTouch == 0 && random.nextBoolean()) {
            return random.nextInt(10) + fortune;
        }
        return 0;
    }

    @Override
    public void onBlockExploded(BlockState state, Level level, BlockPos pos, Explosion explosion) {
        if (!level.isClientSide && level.random.nextBoolean()) {
            ExplosionManager.addExplosion(level, pos);
        }
        super.onBlockExploded(state, level, pos, explosion);
    }

    @Override
    public void playerDestroy(Level level, Player player, BlockPos pos, BlockState state, @Nullable BlockEntity blockEntity, ItemStack tool) {
        if (!level.isClientSide && level.random.nextFloat() < 0.15f) {
            ExplosionManager.addExplosion(level, pos);
        }
        super.playerDestroy(level, player, pos, state, blockEntity, tool);
    }
}
