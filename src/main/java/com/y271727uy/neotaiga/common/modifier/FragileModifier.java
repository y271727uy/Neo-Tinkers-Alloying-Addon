package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.mining.BlockBreakModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.helper.ToolDamageUtil;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

/**
 * Either randomly damages or repairs the tool, or shatters nearby stone into cobblestone, gravel
 * or mossy cobblestone.
 */
public class FragileModifier extends TaigaModifier implements BlockBreakModifierHook {
    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.BLOCK_BREAK);
    }

    @Override
    public void afterBlockBreak(IToolStackView tool, ModifierEntry modifier, ToolHarvestContext context) {
        if (context.isAOE()) {
            return;
        }
        float f = RAND.nextFloat();
        float b = 0.99F * FractureModifier.calcBonus(tool);
        ServerLevel level = context.getWorld();
        if (RAND.nextBoolean()) {
            if (context.canHarvest() && f <= b) {
                if (RAND.nextBoolean()) {
                    ToolDamageUtil.damage(tool, RAND.nextInt(3), context.getLiving(), null);
                } else {
                    ToolDamageUtil.repair(tool, RAND.nextInt(3));
                }
            }
            return;
        }
        if (!context.getState().is(Blocks.STONE) || f > b) {
            return;
        }
        BlockPos start = context.getPos();
        int x = start.getX(), y = start.getY(), z = start.getZ();
        int sx = x, sy = y, sz = z;
        for (int i = RAND.nextInt(10) + 9; i > 0; i--) {
            int d = RAND.nextBoolean() ? 1 : -1;
            switch (RAND.nextInt(3)) {
                case 0 -> x += d;
                case 1 -> y += d;
                default -> z += d;
            }
            BlockPos next = new BlockPos(x, y, z);
            if (level.getBlockState(next) == context.getState()) {
                Block block = RAND.nextBoolean() ? Blocks.COBBLESTONE : (RAND.nextFloat() <= 0.9f ? Blocks.GRAVEL : Blocks.MOSSY_COBBLESTONE);
                float roll = RAND.nextFloat();
                if (roll < 0.85f) {
                    level.setBlock(next, block.defaultBlockState(), Block.UPDATE_ALL);
                } else if (roll > 0.95f) {
                    breakExtraBlock(tool, context, next);
                }
                sx = x;
                sy = y;
                sz = z;
                if (RAND.nextBoolean() && ToolDamageUtil.damage(tool, 1, context.getLiving(), null)) {
                    return;
                }
            } else {
                x = sx;
                y = sy;
                z = sz;
            }
        }
    }
}
