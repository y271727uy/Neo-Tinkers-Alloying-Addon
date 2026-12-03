package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.combat.MeleeHitModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.mining.BlockBreakModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolAttackContext;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

/** Small chance (higher at night) to blind or weaken the user */
public class BlindModifier extends TaigaModifier implements BlockBreakModifierHook, MeleeHitModifierHook {
    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.BLOCK_BREAK, ModifierHooks.MELEE_HIT);
    }

    @Override
    public void afterBlockBreak(IToolStackView tool, ModifierEntry modifier, ToolHarvestContext context) {
        if (RAND.nextFloat() <= 0.01f || (RAND.nextFloat() <= 0.03f && context.getWorld().isNight())) {
            applyEffect(context.getLiving(), RAND.nextInt(201) + 100);
        }
    }

    @Override
    public void afterMeleeHit(IToolStackView tool, ModifierEntry modifier, ToolAttackContext context, float damageDealt) {
        LivingEntity attacker = context.getAttacker();
        if (!attacker.level().isClientSide && (RAND.nextFloat() <= 0.01f || (RAND.nextFloat() <= 0.03f && attacker.level().isNight()))) {
            applyEffect(attacker, RAND.nextInt(401) + 200);
        }
    }

    static void applyEffect(LivingEntity entity, int duration) {
        entity.addEffect(new MobEffectInstance(RAND.nextBoolean() ? MobEffects.BLINDNESS : MobEffects.WEAKNESS, duration));
    }
}
