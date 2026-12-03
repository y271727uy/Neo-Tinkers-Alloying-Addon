package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.behavior.ProcessLootModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

import java.util.List;

/** Killed creatures drop 1-4 extra copies of their last loot entry */
public class SlaughteringModifier extends TaigaModifier implements ProcessLootModifierHook {
    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.PROCESS_LOOT);
    }

    @Override
    public void processLoot(IToolStackView tool, ModifierEntry modifier, List<ItemStack> generatedLoot, LootContext context) {
        Entity killed = killedEntity(context);
        if (!(killed instanceof LivingEntity) || killed instanceof Player || generatedLoot.isEmpty()) {
            return;
        }
        ItemStack extra = generatedLoot.get(generatedLoot.size() - 1).copy();
        extra.setCount(RAND.nextInt(4) + 1);
        generatedLoot.add(extra);
    }
}
