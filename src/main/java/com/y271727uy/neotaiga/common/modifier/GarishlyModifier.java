package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.core.BlockPos;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.storage.loot.LootContext;
import net.minecraft.world.level.storage.loot.parameters.LootContextParams;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.behavior.ProcessLootModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.mining.BlockBreakModifierHook;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.context.ToolHarvestContext;
import slimeknights.tconstruct.library.tools.helper.ToolDamageUtil;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;

import javax.annotation.Nullable;
import java.util.List;

/** Mobs drop blaze powder, blaze rods or coal; blocks drop nothing half the time, stone sometimes drops extra */
public class GarishlyModifier extends TaigaModifier implements ProcessLootModifierHook, BlockBreakModifierHook {
    private static final Item[] MOB_DROPS = {Items.BLAZE_POWDER, Items.BLAZE_ROD, Items.COAL};

    /**
     * Durability owed for bonus stone drops. Loot is processed on a separate ToolStack, and the harvesting
     * ToolStack writes its cached damage back after the block breaks, so the cost is charged in afterBlockBreak,
     * which Tinkers calls right after the loot of the same block (always on the server thread).
     */
    @Nullable
    private BlockPos owedPos;
    private int owedDamage;

    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.PROCESS_LOOT, ModifierHooks.BLOCK_BREAK);
    }

    @Override
    public void processLoot(IToolStackView tool, ModifierEntry modifier, List<ItemStack> generatedLoot, LootContext context) {
        BlockState state = context.getParamOrNull(LootContextParams.BLOCK_STATE);
        if (state == null) {
            if (killedEntity(context) instanceof Mob) {
                int count = RAND.nextInt(3);
                if (count > 0) {
                    generatedLoot.add(new ItemStack(MOB_DROPS[RAND.nextInt(MOB_DROPS.length)], count));
                }
            }
            return;
        }
        if (RAND.nextBoolean()) {
            generatedLoot.clear();
        } else if (RAND.nextFloat() <= 0.25f && isStoneLike(state)) {
            int count = RAND.nextInt(3);
            if (count > 0) {
                generatedLoot.add(0, new ItemStack(state.getBlock().asItem(), count));
            }
            if (context.hasParam(LootContextParams.ORIGIN)) {
                owedPos = BlockPos.containing(context.getParam(LootContextParams.ORIGIN));
                owedDamage = RAND.nextInt(6) + 1;
            }
        }
    }

    @Override
    public void afterBlockBreak(IToolStackView tool, ModifierEntry modifier, ToolHarvestContext context) {
        BlockPos pos = owedPos;
        owedPos = null;
        if (context.getPos().equals(pos)) {
            ToolDamageUtil.damageAnimated(tool, owedDamage, context.getLiving(), EquipmentSlot.MAINHAND);
        }
    }

    /** Natural stone, the 1.20.1 replacement for the old Material.STONE check */
    private static boolean isStoneLike(BlockState state) {
        return state.is(net.minecraftforge.common.Tags.Blocks.STONE)
            || state.is(net.minecraft.tags.BlockTags.BASE_STONE_OVERWORLD)
            || state.is(net.minecraft.tags.BlockTags.BASE_STONE_NETHER);
    }
}
