package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.level.Level;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.combat.MeleeDamageModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.mining.BlockBreakModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolAttackContext;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

/** Stronger during the day, weaker at night. Mining sometimes makes you glow. */
public class BrightModifier extends TaigaModifier implements BlockBreakModifierHook, MeleeDamageModifierHook {
    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.BLOCK_BREAK, ModifierHooks.MELEE_DAMAGE);
    }

    @Override
    public void afterBlockBreak(IToolStackView tool, ModifierEntry modifier, ToolHarvestContext context) {
        if (RAND.nextFloat() >= 0.9f) {
            context.getLiving().addEffect(new MobEffectInstance(MobEffects.GLOWING, 200));
        }
    }

    /** Up to 1.5x damage during the day, up to 1.3x less at night */
    @Override
    public float getMeleeDamage(IToolStackView tool, ModifierEntry modifier, ToolAttackContext context, float baseDamage, float damage) {
        Level level = context.getAttacker().level();
        if (!level.isNight()) {
            return damage * (1 + RAND.nextFloat() / 2f);
        }
        return damage / (1 + RAND.nextFloat() / 3f);
    }
}
