package com.y271727uy.neotaiga.common.registry;

import com.y271727uy.neotaiga.NeoTaiga;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public final class TaigaCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, NeoTaiga.MODID);

    public static final RegistryObject<CreativeModeTab> BLOCKS = TABS.register("blocks", () -> CreativeModeTab.builder()
        .title(Component.translatable("itemGroup.taiga.blocks"))
        .icon(() -> TaigaBlocks.ADAMANT_BLOCK.get().asItem().getDefaultInstance())
        .displayItems((params, output) -> {
            for (RegistryObject<Item> item : TaigaItems.ITEMS.getEntries()) {
                if (item.get() instanceof BlockItem) {
                    output.accept(item.get());
                }
            }
        })
        .build());

    public static final RegistryObject<CreativeModeTab> ITEMS = TABS.register("items", () -> CreativeModeTab.builder()
        .title(Component.translatable("itemGroup.taiga.items"))
        .icon(() -> TaigaItems.ingot("solarium").getDefaultInstance())
        .withTabsBefore(BLOCKS.getKey())
        .displayItems((params, output) -> {
            for (RegistryObject<Item> item : TaigaItems.ITEMS.getEntries()) {
                if (!(item.get() instanceof BlockItem)) {
                    output.accept(item.get());
                }
            }
            TaigaFluids.MOLTEN.values().forEach(fluid -> output.accept(fluid.asItem()));
        })
        .build());

    private TaigaCreativeTabs() {}
}
