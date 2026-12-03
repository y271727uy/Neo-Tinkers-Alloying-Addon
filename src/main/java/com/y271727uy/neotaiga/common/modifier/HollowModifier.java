package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.behavior.ProcessLootModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.combat.MeleeHitModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolAttackContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

import java.util.List;

/** Hits may remove a mob's AI while healing it; mobs killed drop nothing 90% of the time */
public class HollowModifier extends TaigaModifier implements MeleeHitModifierHook, ProcessLootModifierHook {
    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.MELEE_HIT, ModifierHooks.PROCESS_LOOT);
    }

    @Override
    public void afterMeleeHit(IToolStackView tool, ModifierEntry modifier, ToolAttackContext context, float damageDealt) {
        if (!(context.getLivingTarget() instanceof Mob target) || target.level().isClientSide || !target.isAlive()) {
            return;
        }
        if (RAND.nextFloat() <= 0.01f || (RAND.nextFloat() <= 0.03f && target.level().isNight())) {
            target.setNoAi(true);
            target.level().playSound(null, target.blockPosition(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.AMBIENT, 1.0F, 1.0F);
            if (target.getMaxHealth() < 250) {
                target.setHealth(target.getMaxHealth() * (1.8f - RAND.nextFloat() * 0.4f));
            }
        }
    }

    @Override
    public void processLoot(IToolStackView tool, ModifierEntry modifier, List<ItemStack> generatedLoot, LootContext context) {
        if (killedEntity(context) instanceof Mob && RAND.nextFloat() <= 0.9f) {
            generatedLoot.clear();
        }
    }
}
