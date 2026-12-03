package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.combat.MeleeHitModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.mining.BlockBreakModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolAttackContext;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.helper.ToolDamageUtil;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

/** Repairs itself at night: 5% on mining or hitting for 1-8, 10% on killing a player for up to 15 */
public class ArcaneModifier extends TaigaModifier implements BlockBreakModifierHook, MeleeHitModifierHook {
    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.BLOCK_BREAK, ModifierHooks.MELEE_HIT);
    }

    @Override
    public void afterBlockBreak(IToolStackView tool, ModifierEntry modifier, ToolHarvestContext context) {
        if (RAND.nextFloat() <= 0.05f && context.getWorld().isNight()) {
            ToolDamageUtil.repair(tool, RAND.nextInt(8) + 1);
        }
    }

    @Override
    public void afterMeleeHit(IToolStackView tool, ModifierEntry modifier, ToolAttackContext context, float damageDealt) {
        Level level = context.getAttacker().level();
        if (level.isClientSide || !level.isNight()) {
            return;
        }
        if (RAND.nextFloat() <= 0.05f) {
            ToolDamageUtil.repair(tool, RAND.nextInt(8) + 1);
        }
        LivingEntity target = context.getLivingTarget();
        if (context.getAttacker() instanceof Player && target instanceof Player && target.isDeadOrDying() && RAND.nextFloat() < 0.1f) {
            ToolDamageUtil.repair(tool, RAND.nextInt(16));
        }
    }
}
