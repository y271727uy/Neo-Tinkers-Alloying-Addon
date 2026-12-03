package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.ChatFormatting;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.combat.MeleeDamageModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.combat.MeleeHitModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.display.DisplayNameModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolAttackContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;
import slimeknights.tconstruct.library.tools.nbt.ModDataNBT;

import javax.annotation.Nullable;

/** The first kill binds the tool to that kind of creature: 1-10x damage against it, 5-9x less against anything else */
public class CongenialModifier extends TaigaModifier implements MeleeDamageModifierHook, MeleeHitModifierHook, DisplayNameModifierHook {
    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.MELEE_DAMAGE, ModifierHooks.MELEE_HIT, ModifierHooks.DISPLAY_NAME);
    }

    @Override
    public float getMeleeDamage(IToolStackView tool, ModifierEntry modifier, ToolAttackContext context, float baseDamage, float damage) {
        String name = tool.getPersistentData().getString(NAME);
        if (name.isEmpty() || context.getLivingTarget() == null) {
            return damage;
        }
        if (!name.equals(context.getLivingTarget().getDisplayName().getString())) {
            return damage / (RAND.nextInt(5) + 5);
        }
        return damage * (1 + RAND.nextFloat() * 9);
    }

    /** Binds on the first kill made with this tool */
    @Override
    public void afterMeleeHit(IToolStackView tool, ModifierEntry modifier, ToolAttackContext context, float damageDealt) {
        LivingEntity target = context.getLivingTarget();
        ModDataNBT data = tool.getPersistentData();
        if (target != null && !target.level().isClientSide && target.isDeadOrDying() && data.getString(NAME).isEmpty()) {
            data.putString(NAME, target.getDisplayName().getString());
        }
    }

    @Override
    public Component getDisplayName(IToolStackView tool, ModifierEntry entry, Component name, @Nullable RegistryAccess access) {
        String bound = tool.getPersistentData().getString(NAME);
        if (bound.isEmpty()) {
            return name.copy().append(Component.literal(" [").append(Component.translatable("modifier.taiga.congenial.unbound")).append("]").withStyle(ChatFormatting.LIGHT_PURPLE));
        }
        return withSuffix(name, ChatFormatting.DARK_PURPLE, "congenial.bound", ChatFormatting.LIGHT_PURPLE, bound);
    }
}
