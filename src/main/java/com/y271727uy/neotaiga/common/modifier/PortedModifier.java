package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.core.BlockPos;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.combat.MeleeHitModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.interaction.GeneralInteractionModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.interaction.InteractionSource;
import slimeknights.tconstruct.library.modifiers.hook.mining.BlockBreakModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolAttackContext;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.helper.ToolDamageUtil;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

import javax.annotation.Nullable;

/** Right click (or a 0.5% chance on mining and hitting) teleports at least 10 blocks up, costing half the durability */
public class PortedModifier extends TaigaModifier implements BlockBreakModifierHook, MeleeHitModifierHook, GeneralInteractionModifierHook {
    private static final int DISTANCE = 10;

    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.BLOCK_BREAK, ModifierHooks.MELEE_HIT, ModifierHooks.GENERAL_INTERACT);
    }

    @Override
    public InteractionResult onToolUse(IToolStackView tool, ModifierEntry modifier, Player player, InteractionHand hand, InteractionSource source) {
        if (source != InteractionSource.RIGHT_CLICK || tool.isBroken()) {
            return InteractionResult.PASS;
        }
        if (!player.level().isClientSide) {
            teleport(tool, player, player.level(), player.getItemInHand(hand));
        }
        return InteractionResult.sidedSuccess(player.level().isClientSide);
    }

    @Override
    public void afterBlockBreak(IToolStackView tool, ModifierEntry modifier, ToolHarvestContext context) {
        if (RAND.nextFloat() <= 0.005f) {
            teleport(tool, context.getLiving(), context.getWorld(), null);
        }
    }

    @Override
    public void afterMeleeHit(IToolStackView tool, ModifierEntry modifier, ToolAttackContext context, float damageDealt) {
        LivingEntity attacker = context.getAttacker();
        if (!attacker.level().isClientSide && context.getLivingTarget() != null && RAND.nextFloat() <= 0.005f) {
            teleport(tool, attacker, attacker.level(), null);
        }
    }

    private static void teleport(IToolStackView tool, LivingEntity entity, Level level, @Nullable ItemStack stack) {
        int maxY = Math.min(level.getMaxBuildHeight() - 1, 128);
        BlockPos target = entity.blockPosition().above(DISTANCE);
        if (entity.blockPosition().getY() >= maxY) {
            return;
        }
        while (!level.getBlockState(target).isAir() && target.getY() <= maxY) {
            target = target.above();
        }
        if (!level.getBlockState(target).isAir()) {
            return;
        }
        level.playSound(null, entity.blockPosition(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.PLAYERS, 1.0F, 1.0F);
        entity.teleportTo(target.getX() + 0.5, target.getY(), target.getZ() + 0.5);
        ToolDamageUtil.damage(tool, tool.getCurrentDurability() / 2 + 1, entity, stack);
    }
}
