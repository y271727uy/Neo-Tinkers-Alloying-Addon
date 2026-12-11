package com.y271727uy.neotaiga.data;

import com.y271727uy.neotaiga.NeoTaiga;
import com.y271727uy.neotaiga.data.fluid.TaigaFluidEffectProvider;
import com.y271727uy.neotaiga.data.fluid.TaigaFluidTextureProvider;
import com.y271727uy.neotaiga.data.lang.SimplifiedChineseLangProvider;
import com.y271727uy.neotaiga.data.lang.TaigaLangProvider;
import com.y271727uy.neotaiga.data.lang.TraditionalChineseLangProvider;
import com.y271727uy.neotaiga.data.material.TaigaMaterialProviders;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.DatapackBuiltinEntriesProvider;
import net.minecraftforge.common.data.ExistingFileHelper;
import net.minecraftforge.data.event.GatherDataEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import slimeknights.tconstruct.fluids.data.FluidBlockstateModelProvider;
import slimeknights.tconstruct.fluids.data.FluidBucketModelProvider;
import slimeknights.tconstruct.library.client.data.material.MaterialPartTextureGenerator;
import slimeknights.tconstruct.tools.data.sprite.TinkerPartSpriteProvider;

import java.util.Set;
import java.util.concurrent.CompletableFuture;

/** Entry point for {@code runData}; output goes to src/generated/resources */
@Mod.EventBusSubscriber(modid = NeoTaiga.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public final class TaigaDataGen {
    private TaigaDataGen() {}

    @SubscribeEvent
    public static void gatherData(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper helper = event.getExistingFileHelper();
        boolean server = event.includeServer();
        boolean client = event.includeClient();

        // worldgen first, its lookup feeds the tag providers
        DatapackBuiltinEntriesProvider worldgen = new DatapackBuiltinEntriesProvider(output, event.getLookupProvider(),
            TaigaWorldgen.registrySet(), Set.of(NeoTaiga.MODID));
        generator.addProvider(server, worldgen);
        CompletableFuture<HolderLookup.Provider> lookup = worldgen.getRegistryProvider();

        // materials
        TaigaMaterialProviders.Materials materials = new TaigaMaterialProviders.Materials(output);
        generator.addProvider(server, materials);
        generator.addProvider(server, new TaigaMaterialProviders.Stats(output, materials));
        generator.addProvider(server, new TaigaMaterialProviders.Traits(output, materials));

        // recipes, loot, tags
        generator.addProvider(server, new TaigaRecipeProvider(output));
        generator.addProvider(server, new TaigaLootProvider(output));
        TaigaTagProviders.Blocks blockTags = new TaigaTagProviders.Blocks(output, lookup, helper);
        generator.addProvider(server, blockTags);
        generator.addProvider(server, new TaigaTagProviders.Items(output, lookup, blockTags.contentsGetter(), helper));
        generator.addProvider(server, new TaigaTagProviders.Fluids(output, lookup, helper));
        generator.addProvider(server, new TaigaFluidEffectProvider(output));

        // client assets
        TaigaMaterialProviders.Sprites sprites = new TaigaMaterialProviders.Sprites();
        generator.addProvider(client, new TaigaMaterialProviders.RenderInfo(output, sprites, helper));
        generator.addProvider(client, new MaterialPartTextureGenerator(output, helper, new TinkerPartSpriteProvider(), sprites));
        generator.addProvider(client, new TaigaFluidTextureProvider(output));
        generator.addProvider(client, new FluidBucketModelProvider(output, NeoTaiga.MODID));
        generator.addProvider(client, new FluidBlockstateModelProvider(output, NeoTaiga.MODID));
        generator.addProvider(client, new TaigaLangProvider(output));
        generator.addProvider(client, new SimplifiedChineseLangProvider(output));
        generator.addProvider(client, new TraditionalChineseLangProvider(output));
    }
}
