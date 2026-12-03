package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.mining.RemoveBlockModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

import javax.annotation.Nullable;
import java.util.List;

/** 30% chance that a common block mutates into another common block (including lava and water) instead of breaking */
public class MutateModifier extends TaigaModifier implements RemoveBlockModifierHook {
    private static final List<Block> BLOCKS = List.of(
        Blocks.STONE, Blocks.COBBLESTONE, Blocks.DIRT, Blocks.SAND, Blocks.GRASS_BLOCK, Blocks.CLAY, Blocks.NETHERRACK,
        Blocks.ICE, Blocks.SNOW_BLOCK, Blocks.BONE_BLOCK, Blocks.LAVA, Blocks.WATER, Blocks.WHEAT);

    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.REMOVE_BLOCK);
    }

    @Nullable
    @Override
    public Boolean removeBlock(IToolStackView tool, ModifierEntry modifier, ToolHarvestContext context) {
        ServerLevel level = context.getWorld();
        if (RAND.nextFloat() >= 0.7f && BLOCKS.contains(context.getState().getBlock())) {
            Block newBlock = BLOCKS.get(RAND.nextInt(BLOCKS.size()));
            level.setBlock(context.getPos(), newBlock.defaultBlockState(), Block.UPDATE_ALL);
            return false;
        }
        return null;
    }
}
