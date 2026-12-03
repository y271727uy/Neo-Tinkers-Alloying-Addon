package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.world.entity.LivingEntity;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.combat.MeleeDamageModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolAttackContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

/**
 * Bonus damage in desperate situations (tool almost broken, owner almost dead, or a fresh target);
 * otherwise deals 10% less damage. Formula kept from TAIGA 1.16.5.
 */
public class HeroicModifier extends TaigaModifier implements MeleeDamageModifierHook {
    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.MELEE_DAMAGE);
    }

    @Override
    public float getMeleeDamage(IToolStackView tool, ModifierEntry modifier, ToolAttackContext context, float baseDamage, float damage) {
        LivingEntity attacker = context.getAttacker();
        LivingEntity target = context.getLivingTarget();
        if (target == null) {
            return damage;
        }
        int durability = tool.getCurrentDurability();
        int durabilityMax = durability + tool.getDamage();
        int safeDenominator = Math.max(durabilityMax - durability - 1, 1);
        float bonus = (damage / 2) / Math.max(durability * durabilityMax / safeDenominator, 1);
        float boosted = damage + bonus;
        if (durability < 0.1f * durabilityMax || attacker.getHealth() < attacker.getMaxHealth() / 8
            || (target.getHealth() == target.getMaxHealth() && RAND.nextFloat() > 0.8f)) {
            return boosted;
        }
        return damage * 0.9f;
    }
}
