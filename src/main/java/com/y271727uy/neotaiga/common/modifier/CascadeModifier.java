package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.core.BlockPos;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.mining.BlockBreakModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

/**
 * 30% chance to random-walk from the mined block, also breaking identical blocks along the way.
 * The walk length scales with remaining durability (up to 50 steps).
 */
public class CascadeModifier extends TaigaModifier implements BlockBreakModifierHook {
    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.BLOCK_BREAK);
    }

    @Override
    public void afterBlockBreak(IToolStackView tool, ModifierEntry modifier, ToolHarvestContext context) {
        if (!context.canHarvest() || context.isAOE() || RAND.nextFloat() > 0.3f) {
            return;
        }
        int maxDurability = tool.getDamage() + tool.getCurrentDurability();
        int bound = (int) Math.min(300f * tool.getCurrentDurability() / Math.max(maxDurability, 1), 50f);
        if (bound <= 0) {
            return;
        }
        BlockPos.MutableBlockPos cursor = context.getPos().mutable();
        BlockPos last = context.getPos();
        for (int a = RAND.nextInt(bound); a > 0 && !tool.isBroken(); a--) {
            int d = RAND.nextBoolean() ? 1 : -1;
            switch (RAND.nextInt(3)) {
                case 0 -> cursor.move(d, 0, 0);
                case 1 -> cursor.move(0, d, 0);
                default -> cursor.move(0, 0, d);
            }
            // each block broken this way costs durability like any other block, via Tinkers' own harvest logic
            if (context.getWorld().getBlockState(cursor) == context.getState() && breakExtraBlock(tool, context, cursor)) {
                last = cursor.immutable();
            } else {
                cursor.set(last);
            }
        }
    }
}
