package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.core.Direction;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraftforge.event.entity.player.PlayerEvent.BreakSpeed;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.mining.BreakSpeedContext;
import slimeknights.tconstruct.library.modifiers.hook.mining.BreakSpeedModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.mining.RemoveBlockModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.helper.ToolDamageUtil;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

import javax.annotation.Nullable;

/** Mines soft blocks (hardness up to 1) 30% faster; 10% of harder blocks refuse to break and hurt the tool */
public class SoftyModifier extends TaigaModifier implements BreakSpeedModifierHook, RemoveBlockModifierHook {
    private static final float CHANCE = 0.1f;
    private static final float SPEED_MULTIPLIER = 1.3f;

    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.BREAK_SPEED, ModifierHooks.REMOVE_BLOCK);
    }

    @Override
    public void onBreakSpeed(IToolStackView tool, ModifierEntry modifier, BreakSpeed event, Direction sideHit, boolean isEffective, float miningSpeedModifier) {}

    @Override
    public float modifyBreakSpeed(IToolStackView tool, ModifierEntry modifier, BreakSpeedContext context, float speed) {
        if (context.pos() != null && context.state().getDestroySpeed(context.player().level(), context.pos()) <= 1.0f) {
            return speed * SPEED_MULTIPLIER;
        }
        return speed;
    }

    /** Leaving the block in place cancels the break; the client is resynced by the vanilla break acknowledgement */
    @Nullable
    @Override
    public Boolean removeBlock(IToolStackView tool, ModifierEntry modifier, ToolHarvestContext context) {
        if (RAND.nextFloat() <= CHANCE && context.getState().getDestroySpeed(context.getWorld(), context.getPos()) >= 1.0f) {
            context.getWorld().playSound(null, context.getPos(), SoundEvents.UI_STONECUTTER_TAKE_RESULT, SoundSource.BLOCKS, 1.0F, 1.0F);
            ToolDamageUtil.damage(tool, RAND.nextInt(3) + 1, context.getLiving(), null);
            return false;
        }
        return null;
    }
}
