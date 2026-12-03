package com.y271727uy.neotaiga.common.modifier;

import com.y271727uy.neotaiga.common.registry.TaigaBlocks;
import net.minecraft.ChatFormatting;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import slimeknights.tconstruct.common.Sounds;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.behavior.ProcessLootModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.build.VolatileDataModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.display.DisplayNameModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.interaction.GeneralInteractionModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.interaction.InteractionSource;
import slimeknights.tconstruct.library.modifiers.hook.mining.BlockBreakModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.item.IModifiable;
import slimeknights.tconstruct.library.tools.nbt.IToolContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;
import slimeknights.tconstruct.library.tools.nbt.ModDataNBT;
import slimeknights.tconstruct.library.tools.nbt.ToolDataNBT;

import javax.annotation.Nullable;
import java.util.List;

/** Mining tiberium ore charges the tool instead of dropping crystals; right click releases an explosion */
public class TantrumModifier extends TaigaModifier implements BlockBreakModifierHook, ProcessLootModifierHook, GeneralInteractionModifierHook,
    VolatileDataModifierHook, DisplayNameModifierHook {
    private static final float MAX_CHARGES = 12f;
    private static final double MAX_POWER = 5;

    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.BLOCK_BREAK, ModifierHooks.PROCESS_LOOT, ModifierHooks.GENERAL_INTERACT,
            ModifierHooks.VOLATILE_DATA, ModifierHooks.DISPLAY_NAME);
    }

    @Override
    public void addVolatileData(IToolContext context, ModifierEntry modifier, ToolDataNBT volatileData) {
        if (context.getPersistentData().getFloat(AMOUNT) >= MAX_CHARGES) {
            volatileData.putBoolean(IModifiable.SHINY, true);
        }
    }

    @Override
    public void processLoot(IToolStackView tool, ModifierEntry modifier, List<ItemStack> generatedLoot, LootContext context) {
        BlockState state = context.getParamOrNull(LootContextParams.BLOCK_STATE);
        if (state != null && state.is(TaigaBlocks.TIBERIUM_ORE.get())) {
            generatedLoot.clear();
        }
    }

    @Override
    public void afterBlockBreak(IToolStackView tool, ModifierEntry modifier, ToolHarvestContext context) {
        if (!context.getState().is(TaigaBlocks.TIBERIUM_ORE.get())) {
            return;
        }
        ModDataNBT data = tool.getPersistentData();
        float amount = data.getFloat(AMOUNT);
        if (amount >= MAX_CHARGES) {
            return;
        }
        amount += 0.25f + (float) Math.round(RAND.nextDouble() / 4 * 100) / 100f;
        data.putFloat(AMOUNT, amount);
        if (amount >= MAX_CHARGES) {
            refresh(tool);
            if (context.getLiving() instanceof Player) {
                context.getWorld().playSound(null, context.getLiving().blockPosition(), Sounds.DISCHARGE.getSound(), SoundSource.AMBIENT, 1f, 0.8f + .2f * RAND.nextFloat());
            }
        }
    }

    @Override
    public InteractionResult onToolUse(IToolStackView tool, ModifierEntry modifier, Player player, InteractionHand hand, InteractionSource source) {
        if (source != InteractionSource.RIGHT_CLICK || tool.isBroken() || tool.getPersistentData().getFloat(AMOUNT) <= 1f) {
            return InteractionResult.PASS;
        }
        Level level = player.level();
        if (!level.isClientSide) {
            ModDataNBT data = tool.getPersistentData();
            float amount = data.getFloat(AMOUNT);
            double power = Math.min(Math.round(RAND.nextDouble() * amount * 100) / 100.0, MAX_POWER);
            level.explode(player, player.getX(), player.getY(), player.getZ(), (float) Math.pow(1.2, power), false, Level.ExplosionInteraction.BLOCK);
            data.putFloat(AMOUNT, (float) (amount - power));
            refresh(tool);
        }
        return InteractionResult.sidedSuccess(level.isClientSide);
    }

    @Override
    public Component getDisplayName(IToolStackView tool, ModifierEntry entry, Component name, @Nullable RegistryAccess access) {
        float amount = Math.round(tool.getPersistentData().getFloat(AMOUNT) * 100) / 100f;
        return withSuffix(name, ChatFormatting.RED, "tantrum.charge", ChatFormatting.RED, amount);
    }
}
