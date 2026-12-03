package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.ChatFormatting;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.display.DisplayNameModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.interaction.InventoryTickModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;
import slimeknights.tconstruct.library.tools.nbt.ModDataNBT;

import javax.annotation.Nullable;

/** Carrying the tool slowly builds up a curse that randomly hurts its owner, more often as the curse grows */
public class CursedModifier extends TaigaModifier implements InventoryTickModifierHook, DisplayNameModifierHook {
    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.INVENTORY_TICK, ModifierHooks.DISPLAY_NAME);
    }

    @Override
    public void onInventoryTick(IToolStackView tool, ModifierEntry modifier, Level world, LivingEntity holder, int itemSlot, boolean isSelected, boolean isCorrectSlot, ItemStack stack) {
        if (world.isClientSide) {
            return;
        }
        ModDataNBT data = tool.getPersistentData();
        int curse = data.getInt(CURSE);
        if (RAND.nextInt((60000 + curse) / (curse + 1)) == 1) {
            data.putInt(CURSE, curse + (isSelected ? 10 : 1));
            holder.hurt(holder.damageSources().magic(), RAND.nextFloat() * holder.getHealth() / 2);
        }
    }

    @Override
    public Component getDisplayName(IToolStackView tool, ModifierEntry entry, Component name, @Nullable RegistryAccess access) {
        int curse = tool.getPersistentData().getInt(CURSE);
        if (curse != 0) {
            return withSuffix(name, ChatFormatting.DARK_PURPLE, "cursed.curse", ChatFormatting.WHITE, curse);
        }
        return name;
    }
}
