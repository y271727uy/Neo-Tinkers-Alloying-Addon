package com.y271727uy.neotaiga.data;

import com.y271727uy.neotaiga.common.block.MeteoriteRockBlock;
import com.y271727uy.neotaiga.common.registry.TaigaBlocks;
import com.y271727uy.neotaiga.common.registry.TaigaItems;
import net.minecraft.data.PackOutput;
import net.minecraft.data.loot.BlockLootSubProvider;
import net.minecraft.data.loot.LootTableProvider;
import net.minecraft.world.flag.FeatureFlags;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.storage.loot.parameters.LootContextParamSets;
import net.minecraftforge.registries.RegistryObject;

import java.util.List;
import java.util.Set;

/** Block loot tables */
public class TaigaLootProvider extends LootTableProvider {
    public TaigaLootProvider(PackOutput output) {
        super(output, Set.of(), List.of(new SubProviderEntry(BlockLoot::new, LootContextParamSets.BLOCK)));
    }

    private static class BlockLoot extends BlockLootSubProvider {
        BlockLoot() {
            super(Set.of(), FeatureFlags.REGISTRY.allFlags());
        }

        @Override
        protected void generate() {
            for (RegistryObject<Block> entry : TaigaBlocks.BLOCKS.getEntries()) {
                Block block = entry.get();
                if (block instanceof MeteoriteRockBlock rock) {
                    // as in TAIGA 1.16.5, meteorite rock always drops its cobble, even with silk touch
                    dropOther(block, rock.getCobble());
                } else if (block == TaigaBlocks.TIBERIUM_ORE.get()) {
                    add(block, b -> createOreDrop(b, TaigaItems.TIBERIUM_CRYSTAL.get()));
                } else if (block == TaigaBlocks.DILITHIUM_ORE.get()) {
                    add(block, b -> createOreDrop(b, TaigaItems.DILITHIUM_CRYSTAL.get()));
                } else if (!(block instanceof net.minecraft.world.level.block.LiquidBlock)) {
                    dropSelf(block);
                }
            }
        }

        @Override
        protected Iterable<Block> getKnownBlocks() {
            return TaigaBlocks.BLOCKS.getEntries().stream().map(RegistryObject::get)
                .filter(b -> !(b instanceof net.minecraft.world.level.block.LiquidBlock))
                .toList();
        }
    }
}
