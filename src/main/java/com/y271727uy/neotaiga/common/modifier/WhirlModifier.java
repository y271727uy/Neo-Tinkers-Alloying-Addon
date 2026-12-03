package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.tags.FluidTags;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.LiquidBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraftforge.common.util.FakePlayer;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.build.VolatileDataModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.display.DisplayNameModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.interaction.GeneralInteractionModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.interaction.InteractionSource;
import slimeknights.tconstruct.library.modifiers.hook.interaction.InventoryTickModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.helper.ToolDamageUtil;
import slimeknights.tconstruct.library.tools.item.IModifiable;
import slimeknights.tconstruct.library.tools.nbt.IToolContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;
import slimeknights.tconstruct.library.tools.nbt.ModDataNBT;
import slimeknights.tconstruct.library.tools.nbt.ToolDataNBT;

import javax.annotation.Nullable;

/** Slowly charges a radius while carried; right click drains all water within it */
public class WhirlModifier extends TaigaModifier implements InventoryTickModifierHook, GeneralInteractionModifierHook, VolatileDataModifierHook,
    DisplayNameModifierHook {
    private static final int TICK_PER_STAT = 36;
    private static final int MAX_RADIUS = 8;

    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.INVENTORY_TICK, ModifierHooks.GENERAL_INTERACT, ModifierHooks.VOLATILE_DATA, ModifierHooks.DISPLAY_NAME);
    }

    @Override
    public void addVolatileData(IToolContext context, ModifierEntry modifier, ToolDataNBT volatileData) {
        if (context.getPersistentData().getFloat(RADIUS) >= 1) {
            volatileData.putBoolean(IModifiable.SHINY, true);
        }
    }

    @Override
    public void onInventoryTick(IToolStackView tool, ModifierEntry modifier, Level world, LivingEntity holder, int itemSlot, boolean isSelected, boolean isCorrectSlot, ItemStack stack) {
        if (world.isClientSide || holder instanceof FakePlayer || holder.tickCount % TICK_PER_STAT != 0) {
            return;
        }
        ModDataNBT data = tool.getPersistentData();
        float old = data.getFloat(RADIUS);
        // the 1.16.5 radius grew without bound although only 8 could ever be used
        float radius = Math.min(old + RAND.nextFloat() * 0.5f, MAX_RADIUS);
        data.putFloat(RADIUS, radius);
        if (old < 1 && radius >= 1) {
            refresh(tool);
        }
    }

    @Override
    public InteractionResult onToolUse(IToolStackView tool, ModifierEntry modifier, Player player, InteractionHand hand, InteractionSource source) {
        if (source != InteractionSource.RIGHT_CLICK || tool.isBroken() || tool.getPersistentData().getFloat(RADIUS) < 1) {
            return InteractionResult.PASS;
        }
        Level level = player.level();
        if (!level.isClientSide) {
            ModDataNBT data = tool.getPersistentData();
            float radius = data.getFloat(RADIUS);
            int r = Math.min((int) radius, MAX_RADIUS);
            BlockPos center = player.blockPosition();
            for (BlockPos pos : BlockPos.betweenClosed(center.offset(-r, -r, -r), center.offset(r, r, r))) {
                if (pos.distSqr(center) > r * r) {
                    continue;
                }
                BlockState state = level.getBlockState(pos);
                if (state.getBlock() instanceof LiquidBlock && state.getFluidState().is(FluidTags.WATER)) {
                    level.setBlock(pos, Blocks.AIR.defaultBlockState(), Block.UPDATE_ALL);
                }
            }
            data.putFloat(RADIUS, radius - r);
            refresh(tool);
            ToolDamageUtil.damage(tool, 2 * r, player, player.getItemInHand(hand));
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public Component getDisplayName(IToolStackView tool, ModifierEntry entry, Component name, @Nullable RegistryAccess access) {
        float radius = tool.getPersistentData().getFloat(RADIUS);
        if (radius > 0) {
            return withSuffix(name, ChatFormatting.BLUE, "whirl.radius", ChatFormatting.WHITE, Math.round(radius * 100) / 100f);
        }
        return name;
    }
}
