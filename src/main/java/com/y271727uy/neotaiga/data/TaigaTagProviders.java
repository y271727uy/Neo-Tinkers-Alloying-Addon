package com.y271727uy.neotaiga.data;

import com.y271727uy.neotaiga.NeoTaiga;
import com.y271727uy.neotaiga.common.block.BasicBlock;
import com.y271727uy.neotaiga.common.registry.TaigaBlocks;
import com.y271727uy.neotaiga.common.registry.TaigaFluids;
import com.y271727uy.neotaiga.common.registry.TaigaItems;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.FluidTagsProvider;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.common.Tags;
import net.minecraftforge.common.data.BlockTagsProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.registries.RegistryObject;
import slimeknights.mantle.registration.object.FlowingFluidObject;
import slimeknights.tconstruct.common.TinkerTags;

import javax.annotation.Nullable;
import java.util.Map;
import java.util.concurrent.CompletableFuture;

/** Block, item and fluid tags */
public final class TaigaTagProviders {
    private TaigaTagProviders() {}

    static TagKey<Block> forgeBlock(String path) {
        return BlockTags.create(new ResourceLocation("forge", path));
    }

    static TagKey<Item> forgeItem(String path) {
        return ItemTags.create(new ResourceLocation("forge", path));
    }

    public static class Blocks extends BlockTagsProvider {
        public Blocks(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup, @Nullable ExistingFileHelper helper) {
            super(output, lookup, NeoTaiga.MODID, helper);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            for (RegistryObject<Block> entry : TaigaBlocks.BLOCKS.getEntries()) {
                Block block = entry.get();
                tag(BlockTags.MINEABLE_WITH_PICKAXE).add(block);
                if (block instanceof BasicBlock basic) {
                    tag(basic.getHarvestLevel().tag).add(block);
                }
            }
            for (Map.Entry<String, RegistryObject<Block>> ore : TaigaBlocks.ORES.entrySet()) {
                tag(forgeBlock("ores/" + ore.getKey())).add(ore.getValue().get());
                tag(Tags.Blocks.ORES).addTag(forgeBlock("ores/" + ore.getKey()));
                tag(Tags.Blocks.ORE_RATES_SINGULAR).add(ore.getValue().get());
            }
            for (Map.Entry<String, RegistryObject<Block>> storage : TaigaBlocks.STORAGE.entrySet()) {
                tag(forgeBlock("storage_blocks/" + storage.getKey())).add(storage.getValue().get());
                tag(Tags.Blocks.STORAGE_BLOCKS).addTag(forgeBlock("storage_blocks/" + storage.getKey()));
            }
            tag(forgeBlock("storage_blocks/meteorite_cobble")).add(TaigaBlocks.METEORITE_COBBLE_BLOCK.get());
            tag(forgeBlock("storage_blocks/obsidiorite_cobble")).add(TaigaBlocks.OBSIDIORITE_COBBLE_BLOCK.get());
            tag(BlockTags.BEACON_BASE_BLOCKS).add(
                TaigaBlocks.STORAGE.entrySet().stream()
                    .filter(e -> !e.getKey().equals("meteorite") && !e.getKey().equals("obsidiorite") && !e.getKey().equals("basalt"))
                    .map(e -> e.getValue().get()).toArray(Block[]::new));
            // keep the tier tag chain intact for the tags we add
            tag(com.y271727uy.neotaiga.common.TaigaTiers.NEEDS_DURANITE_TOOL);
            tag(com.y271727uy.neotaiga.common.TaigaTiers.NEEDS_VALYRIUM_TOOL);
            tag(com.y271727uy.neotaiga.common.TaigaTiers.NEEDS_VIBRANIUM_TOOL);
        }
    }

    public static class Items extends ItemTagsProvider {
        public Items(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper helper) {
            super(output, lookup, blockTags, NeoTaiga.MODID, helper);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            for (String metal : TaigaItems.METALS) {
                tag(forgeItem("ingots/" + metal)).add(TaigaItems.ingot(metal));
                tag(Tags.Items.INGOTS).addTag(forgeItem("ingots/" + metal));
                tag(forgeItem("nuggets/" + metal)).add(TaigaItems.nugget(metal));
                tag(Tags.Items.NUGGETS).addTag(forgeItem("nuggets/" + metal));
                tag(forgeItem("dusts/" + metal)).add(TaigaItems.dust(metal));
                tag(Tags.Items.DUSTS).addTag(forgeItem("dusts/" + metal));
                tag(TinkerTags.Items.ANVIL_METAL).addTag(forgeItem("storage_blocks/" + metal));
            }
            tag(forgeItem("crystals/tiberium")).add(TaigaItems.TIBERIUM_CRYSTAL.get());
            tag(forgeItem("crystals/dilithium")).add(TaigaItems.DILITHIUM_CRYSTAL.get());
            tag(forgeItem("crystals")).addTag(forgeItem("crystals/tiberium")).addTag(forgeItem("crystals/dilithium"));
            tag(Tags.Items.GEMS).addTag(forgeItem("crystals/tiberium")).addTag(forgeItem("crystals/dilithium"));

            for (String metal : TaigaBlocks.ORES.keySet()) {
                copy(forgeBlock("ores/" + metal), forgeItem("ores/" + metal));
            }
            for (String metal : TaigaBlocks.STORAGE.keySet()) {
                copy(forgeBlock("storage_blocks/" + metal), forgeItem("storage_blocks/" + metal));
            }
            copy(forgeBlock("storage_blocks/meteorite_cobble"), forgeItem("storage_blocks/meteorite_cobble"));
            copy(forgeBlock("storage_blocks/obsidiorite_cobble"), forgeItem("storage_blocks/obsidiorite_cobble"));
            copy(Tags.Blocks.ORES, Tags.Items.ORES);
            copy(Tags.Blocks.STORAGE_BLOCKS, Tags.Items.STORAGE_BLOCKS);
            copy(Tags.Blocks.ORE_RATES_SINGULAR, Tags.Items.ORE_RATES_SINGULAR);
        }
    }

    public static class Fluids extends FluidTagsProvider {
        public Fluids(PackOutput output, CompletableFuture<HolderLookup.Provider> lookup, @Nullable ExistingFileHelper helper) {
            super(output, lookup, NeoTaiga.MODID, helper);
        }

        @Override
        protected void addTags(HolderLookup.Provider provider) {
            for (Map.Entry<String, FlowingFluidObject<net.minecraftforge.fluids.ForgeFlowingFluid>> entry : TaigaFluids.MOLTEN.entrySet()) {
                String metal = entry.getKey();
                FlowingFluidObject<?> fluid = entry.getValue();
                TagKey<Fluid> common = fluid.getCommonTag();
                tag(fluid.getLocalTag()).add(fluid.getStill(), fluid.getFlowing());
                tag(common).addTag(fluid.getLocalTag());
                tag(TinkerTags.Fluids.METAL_TOOLTIPS).addTag(common);
            }
        }
    }
}
