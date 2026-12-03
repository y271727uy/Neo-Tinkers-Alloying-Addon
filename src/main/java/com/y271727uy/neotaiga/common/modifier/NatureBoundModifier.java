package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.tags.BlockTags;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.behavior.RepairFactorModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.interaction.InventoryTickModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.helper.ToolDamageUtil;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

/**
 * Repairing with materials is 90% less effective, but standing on grass or leaves slowly heals the tool
 * (and standing anywhere else slowly wears it down).
 * TAIGA 1.16.5 rolled every tick; this port rolls once a second, otherwise the tool breaks within minutes.
 */
public class NatureBoundModifier extends TaigaModifier implements RepairFactorModifierHook, InventoryTickModifierHook {
    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.REPAIR_FACTOR, ModifierHooks.INVENTORY_TICK);
    }

    @Override
    public float getRepairFactor(IToolStackView tool, ModifierEntry entry, float factor) {
        return factor * 0.1f;
    }

    @Override
    public void onInventoryTick(IToolStackView tool, ModifierEntry modifier, Level world, LivingEntity holder, int itemSlot, boolean isSelected, boolean isCorrectSlot, ItemStack stack) {
        if (world.isClientSide || holder.tickCount % 20 != 0 || RAND.nextFloat() > 0.3f) {
            return;
        }
        BlockState below = world.getBlockState(holder.blockPosition().below());
        if (below.is(Blocks.GRASS_BLOCK) || below.is(BlockTags.LEAVES)) {
            ToolDamageUtil.repair(tool, RAND.nextInt(2) + 1);
        } else {
            ToolDamageUtil.damage(tool, 1, holder, stack);
        }
    }
}
