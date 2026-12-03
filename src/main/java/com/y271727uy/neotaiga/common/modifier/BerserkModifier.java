package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.core.Direction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.player.PlayerEvent.BreakSpeed;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.build.VolatileDataModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.combat.MeleeDamageModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.interaction.GeneralInteractionModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.interaction.InteractionSource;
import slimeknights.tconstruct.library.modifiers.hook.interaction.InventoryTickModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.mining.BreakSpeedModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolAttackContext;
import slimeknights.tconstruct.library.tools.helper.ToolDamageUtil;
import slimeknights.tconstruct.library.tools.item.IModifiable;
import slimeknights.tconstruct.library.tools.nbt.IToolContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;
import slimeknights.tconstruct.library.tools.nbt.ToolDataNBT;
import slimeknights.tconstruct.library.modifiers.hook.mining.BreakSpeedContext;

/** Right click toggles a frenzy: 4x mining speed and damage, while durability drains every 8 ticks */
public class BerserkModifier extends TaigaModifier implements BreakSpeedModifierHook, MeleeDamageModifierHook, InventoryTickModifierHook,
    GeneralInteractionModifierHook, VolatileDataModifierHook {
    private static final int TICK_PER_STAT = 8;

    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.BREAK_SPEED, ModifierHooks.MELEE_DAMAGE, ModifierHooks.INVENTORY_TICK,
            ModifierHooks.GENERAL_INTERACT, ModifierHooks.VOLATILE_DATA);
    }

    @Override
    public void addVolatileData(IToolContext context, ModifierEntry modifier, ToolDataNBT volatileData) {
        if (context.getPersistentData().getBoolean(ACTIVE)) {
            volatileData.putBoolean(IModifiable.SHINY, true);
        }
    }

    @Override
    public void onBreakSpeed(IToolStackView tool, ModifierEntry modifier, BreakSpeed event, Direction sideHit, boolean isEffective, float miningSpeedModifier) {}

    @Override
    public float modifyBreakSpeed(IToolStackView tool, ModifierEntry modifier, BreakSpeedContext context, float speed) {
        return tool.getPersistentData().getBoolean(ACTIVE) ? speed * 4 : speed;
    }

    @Override
    public float getMeleeDamage(IToolStackView tool, ModifierEntry modifier, ToolAttackContext context, float baseDamage, float damage) {
        return tool.getPersistentData().getBoolean(ACTIVE) ? damage * 4 : damage;
    }

    @Override
    public void onInventoryTick(IToolStackView tool, ModifierEntry modifier, Level world, LivingEntity holder, int itemSlot, boolean isSelected, boolean isCorrectSlot, ItemStack stack) {
        if (world.isClientSide || !(holder instanceof Player player) || !tool.getPersistentData().getBoolean(ACTIVE)
            || player.tickCount % TICK_PER_STAT != 0) {
            return;
        }
        // 5% chance to lose a third of the remaining durability, otherwise lose 1
        if (RAND.nextFloat() > 0.95f) {
            ToolDamageUtil.directDamage(tool, tool.getCurrentDurability() / 3, player, stack);
        } else {
            ToolDamageUtil.damage(tool, 1, player, stack);
        }
    }

    @Override
    public InteractionResult onToolUse(IToolStackView tool, ModifierEntry modifier, Player player, InteractionHand hand, InteractionSource source) {
        if (source != InteractionSource.RIGHT_CLICK || tool.isBroken()) {
            return InteractionResult.PASS;
        }
        if (!player.level().isClientSide) {
            boolean active = tool.getPersistentData().getBoolean(ACTIVE);
            if (!active) {
                ToolDamageUtil.damage(tool, 10, player, player.getItemInHand(hand));
            }
            tool.getPersistentData().putBoolean(ACTIVE, !active);
            refresh(tool);
        }
        return InteractionResult.sidedSuccess(player.level().isClientSide);
    }
}
