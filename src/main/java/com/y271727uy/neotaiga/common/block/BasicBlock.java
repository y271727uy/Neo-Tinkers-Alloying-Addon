package com.y271727uy.neotaiga.common.block;

import com.y271727uy.neotaiga.common.TaigaTiers.HarvestLevel;
import net.minecraft.world.level.block.Block;

/** Simple block that remembers the harvest level used to generate its tool tags */
public class BasicBlock extends Block {
    private final HarvestLevel harvestLevel;

    public BasicBlock(Properties properties, HarvestLevel harvestLevel) {
        super(properties);
        this.harvestLevel = harvestLevel;
    }

    public HarvestLevel getHarvestLevel() {
        return harvestLevel;
    }
}
