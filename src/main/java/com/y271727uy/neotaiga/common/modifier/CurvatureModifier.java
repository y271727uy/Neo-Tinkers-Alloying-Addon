package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.behavior.ProcessLootModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.combat.MeleeHitModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.mining.RemoveBlockModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolAttackContext;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

import javax.annotation.Nullable;
import java.util.List;
import java.util.Set;

/**
 * 5% of mined blocks are moved up to 10 blocks away instead of dropping, taking the miner along;
 * hits may swap places with the target; mobs drop ender pearls.
 */
public class CurvatureModifier extends TaigaModifier implements RemoveBlockModifierHook, MeleeHitModifierHook, ProcessLootModifierHook {
    private static final int TRIES = 5;
    private static final int DISTANCE = 10;
    private static final Set<BlockState> REPLACEABLE = Set.of(
        Blocks.STONE.defaultBlockState(), Blocks.NETHERRACK.defaultBlockState(), Blocks.END_STONE.defaultBlockState(),
        Blocks.AIR.defaultBlockState(), Blocks.DIRT.defaultBlockState());

    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.REMOVE_BLOCK, ModifierHooks.MELEE_HIT, ModifierHooks.PROCESS_LOOT);
    }

    /** Moving the block replaces its removal, so it never drops and cannot be duplicated */
    @Nullable
    @Override
    public Boolean removeBlock(IToolStackView tool, ModifierEntry modifier, ToolHarvestContext context) {
        BlockState mined = context.getState();
        if (RAND.nextFloat() >= 0.05f || REPLACEABLE.contains(mined) || context.getWorld().getBlockEntity(context.getPos()) != null) {
            return null;
        }
        ServerLevel level = context.getWorld();
        BlockPos pos = context.getPos();
        for (int i = 0; i < TRIES; i++) {
            BlockPos target = pos.offset(
                RAND.nextIntBetweenInclusive(-DISTANCE, DISTANCE),
                RAND.nextIntBetweenInclusive(-DISTANCE, DISTANCE),
                RAND.nextIntBetweenInclusive(-DISTANCE, DISTANCE));
            if (REPLACEABLE.contains(level.getBlockState(target))) {
                level.setBlock(pos, level.getFluidState(pos).createLegacyBlock(), Block.UPDATE_ALL);
                level.setBlock(target, mined, Block.UPDATE_ALL);
                LivingEntity living = context.getLiving();
                level.playSound(null, living.blockPosition(), SoundEvents.ENDERMAN_TELEPORT, SoundSource.AMBIENT, 1.0F, 1.0F);
                if (living instanceof Player player) {
                    player.displayClientMessage(Component.translatable("message.taiga.curvature.teleported", target.getX(), target.getY(), target.getZ()), false);
                }
                living.teleportTo(target.getX() + 0.5, target.getY() + 1, target.getZ() + 0.5);
                return false;
            }
        }
        return null;
    }

    /** 15% chance to swap places with the target */
    @Override
    public void afterMeleeHit(IToolStackView tool, ModifierEntry modifier, ToolAttackContext context, float damageDealt) {
        LivingEntity target = context.getLivingTarget();
        if (target != null && target.isAlive() && RAND.nextFloat() <= 0.15f) {
            LivingEntity attacker = context.getAttacker();
            target.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 1.0F);
            double ax = attacker.getX(), ay = attacker.getY(), az = attacker.getZ();
            attacker.teleportTo(target.getX(), target.getY(), target.getZ());
            target.teleportTo(ax, ay, az);
        }
    }

    @Override
    public void processLoot(IToolStackView tool, ModifierEntry modifier, List<ItemStack> generatedLoot, LootContext context) {
        if (killedEntity(context) instanceof Mob) {
            int count = RAND.nextInt(2);
            if (count > 0) {
                generatedLoot.add(new ItemStack(Items.ENDER_PEARL, count));
            }
        }
    }
}
