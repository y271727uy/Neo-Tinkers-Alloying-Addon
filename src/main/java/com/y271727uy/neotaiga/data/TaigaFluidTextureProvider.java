package com.y271727uy.neotaiga.data;

import com.y271727uy.neotaiga.NeoTaiga;
import com.y271727uy.neotaiga.common.registry.TaigaFluids;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import slimeknights.mantle.fluid.texture.AbstractFluidTextureProvider;

/** Molten fluids reuse the generic Tinkers molten texture, tinted with the TAIGA fluid color */
public class TaigaFluidTextureProvider extends AbstractFluidTextureProvider {
    private static final ResourceLocation MOLTEN = new ResourceLocation("tconstruct", "fluid/molten/");

    public TaigaFluidTextureProvider(PackOutput output) {
        super(output, NeoTaiga.MODID);
    }

    @Override
    public void addTextures() {
        TaigaFluids.MOLTEN.forEach((metal, fluid) ->
            texture(fluid).root(MOLTEN).still().flowing().camera().color(TaigaFluids.COLORS.get(metal)));
    }

    @Override
    public String getName() {
        return "TAIGA Fluid Textures";
    }
}
