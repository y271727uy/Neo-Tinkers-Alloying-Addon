package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.combat.MeleeHitModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.interaction.InventoryTickModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.mining.BlockBreakModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolAttackContext;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

/** Makes its owner glow, and sometimes grants night vision when mining or hitting */
public class GlimmerModifier extends TaigaModifier implements InventoryTickModifierHook, BlockBreakModifierHook, MeleeHitModifierHook {
    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.INVENTORY_TICK, ModifierHooks.BLOCK_BREAK, ModifierHooks.MELEE_HIT);
    }

    @Override
    public void onInventoryTick(IToolStackView tool, ModifierEntry modifier, Level world, LivingEntity holder, int itemSlot, boolean isSelected, boolean isCorrectSlot, ItemStack stack) {
        if (world.isClientSide || !(holder instanceof Player)) {
            return;
        }
        MobEffectInstance glowing = holder.getEffect(MobEffects.GLOWING);
        if (glowing == null || glowing.getDuration() < 20) {
            holder.addEffect(new MobEffectInstance(MobEffects.GLOWING, 100, 0, false, false));
        }
    }

    @Override
    public void afterBlockBreak(IToolStackView tool, ModifierEntry modifier, ToolHarvestContext context) {
        if (RAND.nextFloat() <= 0.05f) {
            context.getLiving().addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, RAND.nextInt(600) + 300));
        }
    }

    @Override
    public void afterMeleeHit(IToolStackView tool, ModifierEntry modifier, ToolAttackContext context, float damageDealt) {
        if (RAND.nextFloat() <= 0.05f) {
            context.getAttacker().addEffect(new MobEffectInstance(MobEffects.NIGHT_VISION, RAND.nextInt(600) + 300));
        }
    }
}
