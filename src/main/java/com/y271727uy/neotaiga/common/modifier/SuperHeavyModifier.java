package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.ChatFormatting;
import net.minecraft.core.Direction;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.entity.player.PlayerEvent.BreakSpeed;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.display.DisplayNameModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.interaction.InventoryTickModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.mining.BlockBreakModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.mining.BreakSpeedContext;
import slimeknights.tconstruct.library.modifiers.hook.mining.BreakSpeedModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;
import slimeknights.tconstruct.library.tools.nbt.ModDataNBT;

import javax.annotation.Nullable;

/** Every broken block makes the tool heavier and slower; the weight slowly wears off over time */
public class SuperHeavyModifier extends TaigaModifier implements BreakSpeedModifierHook, BlockBreakModifierHook, InventoryTickModifierHook, DisplayNameModifierHook {
    private static final int TICK_PER_STAT = 50;
    private static final float BLOCK_COUNT = 500f;

    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.BREAK_SPEED, ModifierHooks.BLOCK_BREAK, ModifierHooks.INVENTORY_TICK, ModifierHooks.DISPLAY_NAME);
    }

    @Override
    public void onBreakSpeed(IToolStackView tool, ModifierEntry modifier, BreakSpeed event, Direction sideHit, boolean isEffective, float miningSpeedModifier) {}

    @Override
    public float modifyBreakSpeed(IToolStackView tool, ModifierEntry modifier, BreakSpeedContext context, float speed) {
        int broken = tool.getPersistentData().getInt(BROKEN_BLOCKS);
        if (broken == 0) {
            return speed;
        }
        return Math.max(speed - broken * context.originalSpeed() / BLOCK_COUNT, 0.35f);
    }

    @Override
    public void afterBlockBreak(IToolStackView tool, ModifierEntry modifier, ToolHarvestContext context) {
        ModDataNBT data = tool.getPersistentData();
        data.putInt(BROKEN_BLOCKS, data.getInt(BROKEN_BLOCKS) + 1);
    }

    @Override
    public void onInventoryTick(IToolStackView tool, ModifierEntry modifier, Level world, LivingEntity holder, int itemSlot, boolean isSelected, boolean isCorrectSlot, ItemStack stack) {
        if (world.isClientSide || holder.tickCount % TICK_PER_STAT != 0) {
            return;
        }
        ModDataNBT data = tool.getPersistentData();
        int broken = data.getInt(BROKEN_BLOCKS);
        if (broken > 0) {
            data.putInt(BROKEN_BLOCKS, broken - 1);
        }
    }

    @Override
    public Component getDisplayName(IToolStackView tool, ModifierEntry entry, Component name, @Nullable RegistryAccess access) {
        return withSuffix(name, ChatFormatting.RED, "superheavy.broken_blocks", ChatFormatting.WHITE, tool.getPersistentData().getInt(BROKEN_BLOCKS));
    }
}
