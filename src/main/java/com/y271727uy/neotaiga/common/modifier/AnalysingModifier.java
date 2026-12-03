package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingExperienceDropEvent;
import net.minecraftforge.event.level.BlockEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.behavior.ProcessLootModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

import java.util.List;

/**
 * Randomises dropped experience; 10% of block and mob drops are destroyed.
 * Experience has no Tinkers hook, so like Tinkers' own experience handling it uses the Forge events.
 */
public class AnalysingModifier extends TaigaModifier implements ProcessLootModifierHook {
    public AnalysingModifier() {
        MinecraftForge.EVENT_BUS.addListener(this::onExpDrop);
        MinecraftForge.EVENT_BUS.addListener(this::onBlockBreak);
    }

    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.PROCESS_LOOT);
    }

    private void onExpDrop(LivingExperienceDropEvent event) {
        Player player = event.getAttackingPlayer();
        if (player != null && has(player.getMainHandItem()) && event.getDroppedExperience() > 0) {
            event.setDroppedExperience(getUpdatedExp(event.getDroppedExperience()));
        }
    }

    private void onBlockBreak(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        if (!event.getLevel().isClientSide() && player != null && has(player.getMainHandItem()) && event.getExpToDrop() > 0) {
            event.setExpToDrop(getUpdatedExp(event.getExpToDrop()));
        }
    }

    @Override
    public void processLoot(IToolStackView tool, ModifierEntry modifier, List<ItemStack> generatedLoot, LootContext context) {
        boolean block = context.hasParam(LootContextParams.BLOCK_STATE);
        if ((block || killedEntity(context) instanceof Mob) && RAND.nextFloat() < 0.1f) {
            generatedLoot.clear();
        }
    }

    private static int getUpdatedExp(int xp) {
        float exp = RAND.nextFloat() * RAND.nextFloat() * RAND.nextFloat() * (xp + RAND.nextInt(xp) * (1 + RAND.nextFloat()));
        return Math.round(exp);
    }
}
