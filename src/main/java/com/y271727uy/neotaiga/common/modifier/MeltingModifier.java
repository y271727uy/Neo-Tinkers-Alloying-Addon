package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.mining.RemoveBlockModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

import javax.annotation.Nullable;

/** 2.5% of mined stone, cobblestone, netherrack or obsidian melts into lava instead of breaking */
public class MeltingModifier extends TaigaModifier implements RemoveBlockModifierHook {
    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.REMOVE_BLOCK);
    }

    @Nullable
    @Override
    public Boolean removeBlock(IToolStackView tool, ModifierEntry modifier, ToolHarvestContext context) {
        BlockState state = context.getState();
        if (RAND.nextFloat() <= 0.025f && (state.is(Blocks.STONE) || state.is(Blocks.COBBLESTONE) || state.is(Blocks.NETHERRACK) || state.is(Blocks.OBSIDIAN))) {
            context.getWorld().setBlock(context.getPos(), Blocks.LAVA.defaultBlockState(), Block.UPDATE_ALL);
            return false;
        }
        return null;
    }
}
