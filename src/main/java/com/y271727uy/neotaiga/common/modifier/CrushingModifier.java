package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.behavior.ProcessLootModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

import java.util.List;

/** Stone gets crushed: drops sand, gravel or cobblestone instead (sometimes stays stone) */
public class CrushingModifier extends TaigaModifier implements ProcessLootModifierHook {
    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.PROCESS_LOOT);
    }

    @Override
    public void processLoot(IToolStackView tool, ModifierEntry modifier, List<ItemStack> generatedLoot, LootContext context) {
        BlockState state = context.getParamOrNull(LootContextParams.BLOCK_STATE);
        if (state == null || !state.is(Blocks.STONE)) {
            return;
        }
        generatedLoot.clear();
        float f = RAND.nextFloat();
        if (f < 0.3f) {
            generatedLoot.add(new ItemStack(Blocks.SAND));
        } else if (f < 0.6f) {
            generatedLoot.add(new ItemStack(Blocks.GRAVEL));
        } else if (f <= 0.9f) {
            generatedLoot.add(new ItemStack(Blocks.COBBLESTONE));
        } else {
            generatedLoot.add(new ItemStack(Blocks.STONE));
        }
    }
}
