package com.y271727uy.neotaiga.common.modifier;

import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.combat.MeleeDamageModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.mining.BlockBreakModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolAttackContext;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

/** Stronger at night, weaker during the day. Mining may blind or weaken the user. */
public class DarkModifier extends TaigaModifier implements BlockBreakModifierHook, MeleeDamageModifierHook {
    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.BLOCK_BREAK, ModifierHooks.MELEE_DAMAGE);
    }

    @Override
    public void afterBlockBreak(IToolStackView tool, ModifierEntry modifier, ToolHarvestContext context) {
        if (RAND.nextFloat() <= 0.01f || (RAND.nextFloat() <= 0.03f && context.getWorld().isNight())) {
            BlindModifier.applyEffect(context.getLiving(), RAND.nextInt(201) + 100);
        }
    }

    @Override
    public float getMeleeDamage(IToolStackView tool, ModifierEntry modifier, ToolAttackContext context, float baseDamage, float damage) {
        if (context.getAttacker().level().isNight()) {
            return damage * (1 + RAND.nextFloat() / 2f);
        }
        return damage / (1 + RAND.nextFloat() / 3f);
    }
}
