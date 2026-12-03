package com.y271727uy.neotaiga.common.modifier;

import com.y271727uy.neotaiga.NeoTaiga;
import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.RandomSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import slimeknights.tconstruct.library.modifiers.Modifier;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.helper.ModifierUtil;
import slimeknights.tconstruct.library.tools.helper.ToolHarvestLogic;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;

import javax.annotation.Nullable;

/**
 * Shared helpers for TAIGA traits.
 * Persistent tool data keys mirror the "GeneralNBTData" fields of TAIGA 1.16.5.
 */
public abstract class TaigaModifier extends Modifier {
    public static final ResourceLocation KILLCOUNT = NeoTaiga.id("killcount");
    public static final ResourceLocation HEALTH = NeoTaiga.id("health");
    public static final ResourceLocation AMOUNT = NeoTaiga.id("amount");
    public static final ResourceLocation BROKEN_BLOCKS = NeoTaiga.id("brokenblocks");
    public static final ResourceLocation BONUS = NeoTaiga.id("bonus");
    public static final ResourceLocation CURSE = NeoTaiga.id("curse");
    public static final ResourceLocation NAME = NeoTaiga.id("name");
    public static final ResourceLocation RADIUS = NeoTaiga.id("radius");
    public static final ResourceLocation ACTIVE = NeoTaiga.id("active");
    public static final ResourceLocation CAPTURED = NeoTaiga.id("captured");

    protected static final RandomSource RAND = RandomSource.create();

    /**
     * Plain {@link Modifier} ignores the DISPLAY_NAME hook (only Tinkers' BasicModifier routes it),
     * so route it here the same way, otherwise traits like Souleater never show their kill count.
     */
    @Override
    public Component getDisplayName(IToolStackView tool, ModifierEntry entry, @Nullable RegistryAccess access) {
        return getHook(ModifierHooks.DISPLAY_NAME).getDisplayName(tool, entry, entry.getDisplayName(), access);
    }

    /** Checks if the given stack is a tinker tool with this modifier, for Forge events that have no tool hook */
    protected boolean has(ItemStack stack) {
        return !stack.isEmpty() && ModifierUtil.getModifierLevel(stack, getId()) > 0;
    }

    /**
     * Appends a bracketed suffix to the modifier name, like "Souleater [Killed: 3]".
     * The label is translated from {@code modifier.taiga.<label>}, for example "souleater.killed".
     */
    protected static Component withSuffix(Component name, ChatFormatting bracketColor, String label, ChatFormatting valueColor, Object value) {
        MutableComponent copy = name.copy();
        return copy.append(Component.literal(" [").withStyle(bracketColor))
            .append(Component.translatable("modifier.taiga." + label).withStyle(bracketColor))
            .append(Component.literal(": ").withStyle(bracketColor))
            .append(Component.literal(String.valueOf(value)).withStyle(valueColor))
            .append(Component.literal("]").withStyle(bracketColor));
    }

    /**
     * Rebuilds the tool so volatile data (like the enchantment glint) follows persistent data that just changed.
     * Hooks receive the live {@link ToolStack} backed by the item NBT, so this writes straight into the item.
     */
    protected static void refresh(IToolStackView tool) {
        if (tool instanceof ToolStack stack) {
            stack.rebuildStats();
        }
    }

    /** Gets the killed entity when this loot context is a mob drop rather than a block drop */
    @Nullable
    protected static Entity killedEntity(LootContext context) {
        if (context.hasParam(LootContextParams.BLOCK_STATE) || !context.hasParam(LootContextParams.DAMAGE_SOURCE)) {
            return null;
        }
        return context.getParamOrNull(LootContextParams.THIS_ENTITY);
    }

    /**
     * Breaks another block as part of this harvest, the same way Tinkers breaks area of effect blocks:
     * fires the break event, applies fortune/silk touch and other modifiers, damages the tool,
     * and marks the context as AOE so traits reacting to block breaks do not chain.
     */
    protected static boolean breakExtraBlock(IToolStackView tool, ToolHarvestContext context, BlockPos pos) {
        if (context.getPlayer() == null || tool.isBroken()) {
            return false;
        }
        BlockState state = context.getWorld().getBlockState(pos);
        if (state.isAir() || state.getDestroySpeed(context.getWorld(), pos) < 0) {
            return false;
        }
        ToolHarvestContext extra = context.forPosition(pos.immutable(), state);
        if (!extra.canHarvest()) {
            return false;
        }
        return ToolHarvestLogic.breakExtraBlock(tool, context.getPlayer().getMainHandItem(), extra);
    }
}
