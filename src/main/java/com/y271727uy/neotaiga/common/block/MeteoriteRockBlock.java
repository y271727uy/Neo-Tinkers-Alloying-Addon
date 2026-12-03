package com.y271727uy.neotaiga.common.block;

import com.y271727uy.neotaiga.common.TaigaTiers.HarvestLevel;
import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.material.FluidState;

import java.util.function.Supplier;

/** Meteorite rock: 75% of the time it crumbles into its cobble variant instead of breaking */
public class MeteoriteRockBlock extends BasicBlock {
    private final Supplier<? extends Block> cobble;

    public MeteoriteRockBlock(Properties properties, HarvestLevel harvestLevel, Supplier<? extends Block> cobble) {
        super(properties, harvestLevel);
        this.cobble = cobble;
    }

    public Block getCobble() {
        return cobble.get();
    }

    /** Runs for vanilla and Tinkers harvesting alike; returning false means nothing drops and the block was not removed */
    @Override
    public boolean onDestroyedByPlayer(BlockState state, Level level, BlockPos pos, Player player, boolean willHarvest, FluidState fluid) {
        // the client only predicts the removal, the server result is synced back
        if (!level.isClientSide && level.random.nextFloat() > 0.25f) {
            level.setBlock(pos, getCobble().defaultBlockState(), Block.UPDATE_ALL);
            return false;
        }
        return super.onDestroyedByPlayer(state, level, pos, player, willHarvest, fluid);
    }
}
