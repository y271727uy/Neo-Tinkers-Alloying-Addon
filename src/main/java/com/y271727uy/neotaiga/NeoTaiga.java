package com.y271727uy.neotaiga;

import com.mojang.logging.LogUtils;
import com.y271727uy.neotaiga.common.TaigaTiers;
import com.y271727uy.neotaiga.common.registry.TaigaBlocks;
import com.y271727uy.neotaiga.common.registry.TaigaCreativeTabs;
import com.y271727uy.neotaiga.common.registry.TaigaFeatures;
import com.y271727uy.neotaiga.common.registry.TaigaFluids;
import com.y271727uy.neotaiga.common.registry.TaigaItems;
import com.y271727uy.neotaiga.common.registry.TaigaModifiers;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

/**
 * Neo TAIGA: a 1.20.1 port of TAIGA (Tinkers Alloying Addon).
 */
@Mod(NeoTaiga.MODID)
public class NeoTaiga {
    public static final String MODID = "taiga";
    public static final Logger LOGGER = LogUtils.getLogger();

    public NeoTaiga() {
        IEventBus modEventBus = FMLJavaModLoadingContext.get().getModEventBus();

        TaigaTiers.register();

        TaigaBlocks.BLOCKS.register(modEventBus);
        TaigaItems.ITEMS.register(modEventBus);
        TaigaFluids.FLUIDS.register(modEventBus);
        TaigaCreativeTabs.TABS.register(modEventBus);
        TaigaModifiers.MODIFIERS.register(modEventBus);
        TaigaFeatures.FEATURES.register(modEventBus);
    }

    public static ResourceLocation id(String path) {
        return new ResourceLocation(MODID, path);
    }
}
