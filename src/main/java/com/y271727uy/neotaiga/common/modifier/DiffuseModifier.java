package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.world.entity.PathfinderMob;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.level.BlockEvent;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.behavior.ProcessLootModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

import java.util.List;

/** Creatures drop nothing, 35% of block drops vanish, block experience becomes random */
public class DiffuseModifier extends TaigaModifier implements ProcessLootModifierHook {
    public DiffuseModifier() {
        MinecraftForge.EVENT_BUS.addListener(this::onBlockBreak);
    }

    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.PROCESS_LOOT);
    }

    private void onBlockBreak(BlockEvent.BreakEvent event) {
        Player player = event.getPlayer();
        if (!event.getLevel().isClientSide() && player != null && has(player.getMainHandItem())) {
            event.setExpToDrop((int) getUpdatedExp(event.getExpToDrop()));
        }
    }

    @Override
    public void processLoot(IToolStackView tool, ModifierEntry modifier, List<ItemStack> generatedLoot, LootContext context) {
        if (context.hasParam(LootContextParams.BLOCK_STATE)) {
            if (RAND.nextFloat() < 0.35f) {
                generatedLoot.clear();
            }
        } else if (killedEntity(context) instanceof PathfinderMob) {
            generatedLoot.clear();
        }
    }

    private static float getUpdatedExp(int xp) {
        float exp = RAND.nextFloat() * RAND.nextFloat() * RAND.nextFloat() * (1 + RAND.nextFloat() * xp);
        return RAND.nextFloat() <= 0.25f ? exp : 0;
    }
}
