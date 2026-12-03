package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.core.Direction;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.mining.BlockBreakModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

/** Often breaks a line of 1-9 blocks straight into the mined face, more likely while the tool is in good shape */
public class FractureModifier extends TaigaModifier implements BlockBreakModifierHook {
    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.BLOCK_BREAK);
    }

    @Override
    public void afterBlockBreak(IToolStackView tool, ModifierEntry modifier, ToolHarvestContext context) {
        if (!context.canHarvest() || context.isAOE() || RAND.nextFloat() > 0.99f * calcBonus(tool)) {
            return;
        }
        // the player digs into the block, opposite the face that was hit
        Direction into = context.getSideHit().getOpposite();
        // each block costs durability through Tinkers' harvest logic, replacing the 0-4 lump damage of 1.16.5
        for (int i = RAND.nextInt(9) + 1; i > 0 && !tool.isBroken(); i--) {
            breakExtraBlock(tool, context, context.getPos().relative(into, i));
        }
    }

    static float calcBonus(IToolStackView tool) {
        int durability = tool.getCurrentDurability();
        int maxDurability = tool.getDamage() + durability;
        return 0.4f / Math.max(maxDurability - 50, 1) * durability + 0.55f;
    }
}
