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

/** Every kill permanently adds flat damage, scaled by the victim's max health */
public class SoulEaterModifier extends TaigaModifier implements MeleeDamageModifierHook, MeleeHitModifierHook, DisplayNameModifierHook {
    private static final float DIVISOR = 25000f;

    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.MELEE_DAMAGE, ModifierHooks.MELEE_HIT, ModifierHooks.DISPLAY_NAME);
    }

    @Override
    public float getMeleeDamage(IToolStackView tool, ModifierEntry modifier, ToolAttackContext context, float baseDamage, float damage) {
        return damage + tool.getPersistentData().getFloat(BONUS);
    }

    /** Counts kills made with this tool */
    @Override
    public void afterMeleeHit(IToolStackView tool, ModifierEntry modifier, ToolAttackContext context, float damageDealt) {
        LivingEntity target = context.getLivingTarget();
        if (target == null || target.level().isClientSide || !target.isDeadOrDying()) {
            return;
        }
        ModDataNBT data = tool.getPersistentData();
        float health = target.getMaxHealth();
        float bonus = data.getFloat(BONUS) + Math.round(RAND.nextFloat() * health * 100) / DIVISOR;
        data.putInt(KILLCOUNT, data.getInt(KILLCOUNT) + 1);
        data.putFloat(HEALTH, health);
        data.putFloat(BONUS, Math.round(bonus * 100f) / 100f);
    }

    @Override
    public Component getDisplayName(IToolStackView tool, ModifierEntry entry, Component name, @Nullable RegistryAccess access) {
        ModDataNBT data = tool.getPersistentData();
        int kills = data.getInt(KILLCOUNT);
        if (kills > 0) {
            Component killed = withSuffix(name, ChatFormatting.WHITE, "souleater.killed", ChatFormatting.WHITE, kills);
            return withSuffix(killed, ChatFormatting.WHITE, "souleater.bonus", ChatFormatting.WHITE, data.getFloat(BONUS));
        }
        return name;
    }
}
