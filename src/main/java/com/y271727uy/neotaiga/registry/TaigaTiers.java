package com.y271727uy.neotaiga.registry;

import com.y271727uy.neotaiga.NeoTaiga;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.ForgeTier;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.TierSortingRegistry;

import java.util.List;

/**
 * Mining tiers. TAIGA adds three tiers above netherite: duranite, valyrium and vibranium
 * (harvest levels 5, 6 and 7 in the 1.16.5 version).
 */
public final class TaigaTiers {
    public static final TagKey<Block> NEEDS_DURANITE_TOOL = BlockTags.create(NeoTaiga.id("needs_duranite_tool"));
    public static final TagKey<Block> NEEDS_VALYRIUM_TOOL = BlockTags.create(NeoTaiga.id("needs_valyrium_tool"));
    public static final TagKey<Block> NEEDS_VIBRANIUM_TOOL = BlockTags.create(NeoTaiga.id("needs_vibranium_tool"));

    public static final Tier DURANITE = new ForgeTier(5, 2500, 10f, 5f, 15, NEEDS_DURANITE_TOOL, () -> Ingredient.EMPTY);
    public static final Tier VALYRIUM = new ForgeTier(6, 3000, 11f, 6f, 15, NEEDS_VALYRIUM_TOOL, () -> Ingredient.EMPTY);
    public static final Tier VIBRANIUM = new ForgeTier(7, 3500, 12f, 7f, 15, NEEDS_VIBRANIUM_TOOL, () -> Ingredient.EMPTY);

    private static boolean registered = false;

    private TaigaTiers() {}

    /** Registers the tiers in the tier sorting registry. Safe to call more than once. */
    public static synchronized void register() {
        if (registered) {
            return;
        }
        registered = true;
        TierSortingRegistry.registerTier(DURANITE, NeoTaiga.id("duranite"), List.of(Tiers.NETHERITE), List.of());
        TierSortingRegistry.registerTier(VALYRIUM, NeoTaiga.id("valyrium"), List.of(DURANITE), List.of());
        TierSortingRegistry.registerTier(VIBRANIUM, NeoTaiga.id("vibranium"), List.of(VALYRIUM), List.of());
    }

    /** Harvest level used by TAIGA blocks, mapped to the 1.20.1 tool tags */
    public enum HarvestLevel {
        STONE(BlockTags.NEEDS_STONE_TOOL, Tiers.STONE),
        IRON(BlockTags.NEEDS_IRON_TOOL, Tiers.IRON),
        DIAMOND(BlockTags.NEEDS_DIAMOND_TOOL, Tiers.DIAMOND),
        NETHERITE(Tags.Blocks.NEEDS_NETHERITE_TOOL, Tiers.NETHERITE),
        DURANITE(NEEDS_DURANITE_TOOL, TaigaTiers.DURANITE),
        VALYRIUM(NEEDS_VALYRIUM_TOOL, TaigaTiers.VALYRIUM),
        VIBRANIUM(NEEDS_VIBRANIUM_TOOL, TaigaTiers.VIBRANIUM);

        public final TagKey<Block> tag;
        public final Tier tier;

        HarvestLevel(TagKey<Block> tag, Tier tier) {
            this.tag = tag;
            this.tier = tier;
        }
    }
}
