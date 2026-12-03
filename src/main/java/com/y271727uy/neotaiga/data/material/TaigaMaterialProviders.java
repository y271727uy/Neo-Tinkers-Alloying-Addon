package com.y271727uy.neotaiga.data.material;

import com.y271727uy.neotaiga.common.registry.TaigaFluids;
import com.y271727uy.neotaiga.data.material.TaigaMaterials.Mat;
import net.minecraft.data.PackOutput;
import net.minecraftforge.common.data.ExistingFileHelper;
import slimeknights.tconstruct.library.client.data.material.AbstractMaterialRenderInfoProvider;
import slimeknights.tconstruct.library.client.data.material.AbstractMaterialSpriteProvider;
import slimeknights.tconstruct.library.client.data.spritetransformer.GreyToColorMapping;
import slimeknights.tconstruct.library.data.material.AbstractMaterialDataProvider;
import slimeknights.tconstruct.library.data.material.AbstractMaterialStatsDataProvider;
import slimeknights.tconstruct.library.data.material.AbstractMaterialTraitDataProvider;
import slimeknights.tconstruct.library.modifiers.util.LazyModifier;
import slimeknights.tconstruct.tools.stats.HandleMaterialStats;
import slimeknights.tconstruct.tools.stats.HeadMaterialStats;
import slimeknights.tconstruct.tools.stats.StatlessMaterialStats;

import javax.annotation.Nullable;

/** All the material data providers, driven by {@link TaigaMaterials} */
public final class TaigaMaterialProviders {
    private TaigaMaterialProviders() {}

    public static class Materials extends AbstractMaterialDataProvider {
        public Materials(PackOutput output) {
            super(output);
        }

        @Override
        public String getName() {
            return "TAIGA Materials";
        }

        @Override
        protected void addMaterials() {
            for (Mat mat : TaigaMaterials.ALL) {
                material(mat.id()).tier(mat.tier()).sort(mat.order()).craftable(mat.craftable());
            }
        }
    }

    public static class Stats extends AbstractMaterialStatsDataProvider {
        public Stats(PackOutput output, AbstractMaterialDataProvider materials) {
            super(output, materials);
        }

        @Override
        public String getName() {
            return "TAIGA Material Stats";
        }

        @Override
        protected void addMaterialStats() {
            for (Mat mat : TaigaMaterials.ALL) {
                addMaterialStats(mat.id(),
                    new HeadMaterialStats(mat.durability(), mat.speed(), mat.harvestTier(), mat.attack()),
                    HandleMaterialStats.multipliers().durability(mat.handleDurability()).build(),
                    StatlessMaterialStats.BINDING);
            }
        }
    }

    public static class Traits extends AbstractMaterialTraitDataProvider {
        public Traits(PackOutput output, AbstractMaterialDataProvider materials) {
            super(output, materials);
        }

        @Override
        public String getName() {
            return "TAIGA Material Traits";
        }

        @Override
        protected void addMaterialTraits() {
            for (Mat mat : TaigaMaterials.ALL) {
                if (mat.traits().isEmpty()) {
                    noTraits(mat.id());
                } else {
                    addDefaultTraits(mat.id(), mat.traits().toArray(new LazyModifier[0]));
                }
            }
        }
    }

    /** Tool part palettes, derived from the molten fluid color */
    public static class Sprites extends AbstractMaterialSpriteProvider {
        @Override
        public String getName() {
            return "TAIGA Material Sprites";
        }

        @Override
        protected void addAllMaterials() {
            for (Mat mat : TaigaMaterials.ALL) {
                int color = TaigaFluids.COLORS.get(mat.name());
                buildMaterial(mat.id()).meleeHarvest().fallbacks("metal").colorMapper(palette(color));
            }
        }

        /** Builds a 6 step grey to color palette from a single base color, from dark shadows to bright highlights */
        static GreyToColorMapping palette(int argb) {
            return GreyToColorMapping.builderFromBlack()
                .addARGB(63, scale(argb, 0.25f))
                .addARGB(102, scale(argb, 0.45f))
                .addARGB(140, scale(argb, 0.65f))
                .addARGB(178, scale(argb, 0.85f))
                .addARGB(216, argb | 0xFF000000)
                .addARGB(255, lighten(argb, 0.5f))
                .build();
        }

        private static int scale(int argb, float factor) {
            int r = (int) (((argb >> 16) & 0xFF) * factor);
            int g = (int) (((argb >> 8) & 0xFF) * factor);
            int b = (int) ((argb & 0xFF) * factor);
            return 0xFF000000 | (r << 16) | (g << 8) | b;
        }

        private static int lighten(int argb, float amount) {
            int r = (argb >> 16) & 0xFF, g = (argb >> 8) & 0xFF, b = argb & 0xFF;
            r += (int) ((255 - r) * amount);
            g += (int) ((255 - g) * amount);
            b += (int) ((255 - b) * amount);
            return 0xFF000000 | (r << 16) | (g << 8) | b;
        }
    }

    public static class RenderInfo extends AbstractMaterialRenderInfoProvider {
        public RenderInfo(PackOutput output, @Nullable AbstractMaterialSpriteProvider sprites, @Nullable ExistingFileHelper existingFileHelper) {
            super(output, sprites, existingFileHelper);
        }

        @Override
        public String getName() {
            return "TAIGA Material Render Info";
        }

        @Override
        protected void addMaterialRenderInfo() {
            for (Mat mat : TaigaMaterials.ALL) {
                buildRenderInfo(mat.id()).color(TaigaFluids.COLORS.get(mat.name()) & 0xFFFFFF).fallbacks("metal");
            }
        }
    }
}
