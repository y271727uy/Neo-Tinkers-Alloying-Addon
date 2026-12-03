package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.storage.loot.LootContext;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.behavior.ProcessLootModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.combat.MeleeHitModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.mining.BlockBreakModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolAttackContext;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.helper.ToolDamageUtil;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

import javax.annotation.Nullable;
import java.util.List;

/** Sometimes explodes when mining or hitting; mobs sometimes drop gunpowder */
public class UnstableModifier extends TaigaModifier implements BlockBreakModifierHook, MeleeHitModifierHook, ProcessLootModifierHook {
    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.BLOCK_BREAK, ModifierHooks.MELEE_HIT, ModifierHooks.PROCESS_LOOT);
    }

    @Override
    public void afterBlockBreak(IToolStackView tool, ModifierEntry modifier, ToolHarvestContext context) {
        if (RAND.nextFloat() <= 0.03f) {
            BlockPos pos = context.getPos();
            explode(context.getWorld(), RAND.nextBoolean() ? context.getLiving() : null, pos.getX(), pos.getY(), pos.getZ());
            ToolDamageUtil.damage(tool, RAND.nextInt(10) + 2, context.getLiving(), null);
        }
    }

    @Override
    public void afterMeleeHit(IToolStackView tool, ModifierEntry modifier, ToolAttackContext context, float damageDealt) {
        LivingEntity attacker = context.getAttacker();
        LivingEntity target = context.getLivingTarget();
        if (target != null && !attacker.level().isClientSide && RAND.nextFloat() <= 0.04f) {
            BlockPos pos = target.blockPosition();
            explode(attacker.level(), RAND.nextBoolean() ? attacker : target, pos.getX(), pos.getY(), pos.getZ());
            ToolDamageUtil.damage(tool, 2 + RAND.nextInt(10), attacker, null);
        }
    }

    @Override
    public void processLoot(IToolStackView tool, ModifierEntry modifier, List<ItemStack> generatedLoot, LootContext context) {
        if (RAND.nextFloat() < 0.05f && killedEntity(context) instanceof Mob) {
            int count = RAND.nextInt(2);
            if (count > 0) {
                generatedLoot.add(new ItemStack(Items.GUNPOWDER, count));
            }
        }
    }

    private static void explode(Level level, @Nullable Entity entity, double x, double y, double z) {
        level.explode(entity, x, y, z, 1.2f + RAND.nextFloat() * 5, RAND.nextBoolean(), Level.ExplosionInteraction.TNT);
    }
}
