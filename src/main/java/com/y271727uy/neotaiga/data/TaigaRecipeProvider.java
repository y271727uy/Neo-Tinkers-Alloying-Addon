package com.y271727uy.neotaiga.data;

import com.y271727uy.neotaiga.NeoTaiga;
import com.y271727uy.neotaiga.common.registry.TaigaBlocks;
import com.y271727uy.neotaiga.common.registry.TaigaFluids;
import com.y271727uy.neotaiga.common.registry.TaigaItems;
import com.y271727uy.neotaiga.data.material.TaigaMaterials;
import com.y271727uy.neotaiga.data.material.TaigaMaterials.Mat;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.FinishedRecipe;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.ShapedRecipeBuilder;
import net.minecraft.data.recipes.ShapelessRecipeBuilder;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.registries.RegistryObject;
import slimeknights.mantle.registration.object.FluidObject;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraftforge.common.crafting.conditions.IConditionBuilder;
import slimeknights.tconstruct.fluids.TinkerFluids;
import slimeknights.tconstruct.library.data.recipe.IMaterialRecipeHelper;
import slimeknights.tconstruct.library.data.recipe.ISmelteryRecipeHelper;
import slimeknights.tconstruct.library.data.recipe.SmelteryRecipeBuilder;
import slimeknights.tconstruct.library.recipe.FluidValues;
import slimeknights.tconstruct.library.recipe.alloying.AlloyRecipeBuilder;
import slimeknights.tconstruct.library.recipe.casting.ItemCastingRecipeBuilder;
import slimeknights.tconstruct.library.recipe.melting.MeltingRecipeBuilder;
import slimeknights.tconstruct.smeltery.TinkerSmeltery;

import java.util.function.Consumer;

import static com.y271727uy.neotaiga.common.registry.TaigaFluids.*;

/** Crafting, smeltery, alloy and material recipes */
public class TaigaRecipeProvider extends RecipeProvider implements IConditionBuilder, ISmelteryRecipeHelper, IMaterialRecipeHelper {
    /** Crystals are worth less than a gem in TAIGA */
    private static final int CRYSTAL = 72;
    /** TAIGA 1.16.5 alloy amounts were in "units"; one unit is one ingot */
    private static final int U = FluidValues.INGOT;

    public TaigaRecipeProvider(PackOutput output) {
        super(output);
    }

    @Override
    public String getModId() {
        return NeoTaiga.MODID;
    }

    @Override
    protected void buildRecipes(Consumer<FinishedRecipe> consumer) {
        addCrafting(consumer);
        addSmeltery(consumer);
        addMaterials(consumer);
        addAlloys(consumer);
    }

    private void addCrafting(Consumer<FinishedRecipe> consumer) {
        for (String metal : TaigaItems.METALS) {
            Item ingot = TaigaItems.ingot(metal);
            Item nugget = TaigaItems.nugget(metal);
            RegistryObject<?> block = TaigaBlocks.STORAGE.get(metal);
            if (block != null) {
                packing(consumer, (ItemLike) block.get(), ingot, "block_ingot/");
            }
            packing(consumer, ingot, nugget, "ingot_nugget/");
        }
    }

    private void packing(Consumer<FinishedRecipe> consumer, ItemLike large, ItemLike small, String folder) {
        String largeName = id(large).getPath();
        String smallName = id(small).getPath();
        ShapedRecipeBuilder.shaped(RecipeCategory.MISC, large)
            .pattern("###").pattern("###").pattern("###")
            .define('#', small)
            .unlockedBy("has_item", has(small))
            .save(consumer, location(folder + largeName + "_from_" + smallName));
        ShapelessRecipeBuilder.shapeless(RecipeCategory.MISC, small, 9)
            .requires(large)
            .unlockedBy("has_item", has(large))
            .save(consumer, location(folder + smallName + "_from_" + largeName));
    }

    private void addSmeltery(Consumer<FinishedRecipe> consumer) {
        String melting = "smeltery/melting/metal";
        String casting = "smeltery/casting/metal";
        for (String metal : TaigaItems.METALS) {
            SmelteryRecipeBuilder builder = SmelteryRecipeBuilder.fluid(consumer, location(metal), MOLTEN.get(metal))
                .meltingFolder(melting).castingFolder(casting)
                .metal().dust();
            if (TaigaBlocks.ORES.containsKey(metal)) {
                builder.singularOre(2);
            }
        }

        // crystals
        crystal(consumer, TIBERIUM, TaigaItems.TIBERIUM_CRYSTAL.get(), "tiberium");
        crystal(consumer, DILITHIUM, TaigaItems.DILITHIUM_CRYSTAL.get(), "dilithium");

        // meteorite rocks and their cobble
        rockMelting(consumer, METEORITE, TaigaBlocks.METEORITE_COBBLE_BLOCK.get(), "meteorite/cobble");
        rockMelting(consumer, OBSIDIORITE, TaigaBlocks.OBSIDIORITE_COBBLE_BLOCK.get(), "obsidiorite/cobble");
    }

    private void crystal(Consumer<FinishedRecipe> consumer, FluidObject<?> fluid, Item crystal, String name) {
        ItemCastingRecipeBuilder.tableRecipe(crystal)
            .setFluidAndTime(fluid, CRYSTAL)
            .setCast(TinkerSmeltery.gemCast.getMultiUseTag(), false)
            .save(consumer, location("smeltery/casting/crystal/" + name + "_gold_cast"));
        ItemCastingRecipeBuilder.tableRecipe(crystal)
            .setFluidAndTime(fluid, CRYSTAL)
            .setCast(TinkerSmeltery.gemCast.getSingleUseTag(), true)
            .save(consumer, location("smeltery/casting/crystal/" + name + "_sand_cast"));
        MeltingRecipeBuilder.melting(Ingredient.of(crystal), fluid, CRYSTAL, 0.75f)
            .save(consumer, location("smeltery/melting/crystal/" + name));
    }

    private void rockMelting(Consumer<FinishedRecipe> consumer, FluidObject<?> fluid, ItemLike block, String name) {
        MeltingRecipeBuilder.melting(Ingredient.of(block), fluid, FluidValues.INGOT * 2, 1.5f)
            .save(consumer, location("smeltery/melting/" + name));
    }

    private void addMaterials(Consumer<FinishedRecipe> consumer) {
        String folder = "tools/materials/";
        for (Mat mat : TaigaMaterials.ALL) {
            metalMaterialRecipe(consumer, mat.id(), folder, mat.name(), false);
            materialMeltingCasting(consumer, mat.id(), MOLTEN.get(mat.name()), folder);
        }
    }

    private void addAlloys(Consumer<FinishedRecipe> consumer) {
        Fluid obsidian = TinkerFluids.moltenObsidian.get();
        Fluid debris = TinkerFluids.moltenDebris.get();
        Fluid cobalt = TinkerFluids.moltenCobalt.get();
        Fluid magma = TinkerFluids.magma.get();

        alloy(TERRAX, 2).addInput(KARMESINE.get(), U).addInput(OVIUM.get(), U).addInput(JAUXUM.get(), U).save(consumer, alloyId("terrax"));
        alloy(TRIBERIUM, 1).addInput(TIBERIUM.get(), 5 * U).addInput(BASALT.get(), U).save(consumer, alloyId("triberium"));
        alloy(TRIBERIUM, 1).addInput(TIBERIUM.get(), 5 * U).addInput(DILITHIUM.get(), 2 * U).save(consumer, alloyId("triberium_from_dilithium"));
        alloy(FRACTUM, 2).addInput(TIBERIUM.get(), 3 * U).addInput(obsidian, 3 * U).addInput(ABYSSUM.get(), U).save(consumer, alloyId("fractum"));
        alloy(VIOLIUM, 2).addInput(AURORIUM.get(), 3 * U).addInput(debris, 2 * U).save(consumer, alloyId("violium"));
        alloy(PROXII, 3).addInput(PROMETHEUM.get(), 3 * U).addInput(PALLADIUM.get(), 3 * U).addInput(EEZO.get(), U).save(consumer, alloyId("proxii"));
        alloy(TRITONITE, 2).addInput(cobalt, 3 * U).addInput(TERRAX.get(), 2 * U).save(consumer, alloyId("tritonite"));
        alloy(IGNITZ, 2).addInput(debris, 2 * U).addInput(TERRAX.get(), 2 * U).addInput(OSRAM.get(), U).save(consumer, alloyId("ignitz"));
        alloy(IMPEROMITE, 2).addInput(DURANITE.get(), 3 * U).addInput(PROMETHEUM.get(), U).addInput(ABYSSUM.get(), U).save(consumer, alloyId("imperomite"));
        alloy(SOLARIUM, 2).addInput(VALYRIUM.get(), 2 * U).addInput(URU.get(), 2 * U).addInput(NUCLEUM.get(), U).save(consumer, alloyId("solarium"));
        alloy(ADAMANT, 3).addInput(VIBRANIUM.get(), U).addInput(SOLARIUM.get(), U).addInput(IOX.get(), 3 * U).save(consumer, alloyId("adamant"));
        alloy(NIHILITE, 1).addInput(VIBRANIUM.get(), U).addInput(SOLARIUM.get(), U).addInput(EEZO.get(), U).save(consumer, alloyId("nihilite"));
        alloy(SEISMUM, 4).addInput(obsidian, 4 * U).addInput(TRIBERIUM.get(), 2 * U).addInput(EEZO.get(), U).save(consumer, alloyId("seismum"));
        alloy(ASTRIUM, 2).addInput(TERRAX.get(), 3 * U).addInput(AURORIUM.get(), 2 * U).save(consumer, alloyId("astrium"));
        alloy(NIOB, 3).addInput(PALLADIUM.get(), 3 * U).addInput(DURANITE.get(), U).addInput(OSRAM.get(), U).save(consumer, alloyId("niob"));
        alloy(YRDEEN, 3).addInput(URU.get(), 3 * U).addInput(VALYRIUM.get(), 3 * U).addInput(OSRAM.get(), U).save(consumer, alloyId("yrdeen_from_osram"));
        alloy(YRDEEN, 3).addInput(URU.get(), 3 * U).addInput(VALYRIUM.get(), 3 * U).addInput(EEZO.get(), U).save(consumer, alloyId("yrdeen_from_eezo"));
        alloy(YRDEEN, 3).addInput(URU.get(), 3 * U).addInput(VALYRIUM.get(), 3 * U).addInput(ABYSSUM.get(), U).save(consumer, alloyId("yrdeen_from_abyssum"));
        alloy(IOX, 1).addInput(EEZO.get(), 2 * U).addInput(ABYSSUM.get(), 2 * U).addInput(OSRAM.get(), 2 * U).addInput(OBSIDIORITE.get(), 9 * U).save(consumer, alloyId("iox_from_obsidiorite"));
        alloy(IOX, 1).addInput(EEZO.get(), 2 * U).addInput(ABYSSUM.get(), 2 * U).addInput(OSRAM.get(), 2 * U).addInput(obsidian, 9 * U).save(consumer, alloyId("iox_from_obsidian"));
        alloy(LUMIX, 1).addInput(PALLADIUM.get(), U).addInput(TERRAX.get(), U).save(consumer, alloyId("lumix"));
        alloy(OBSIDIORITE, 1).addInput(METEORITE.get(), U).addInput(obsidian, U).save(consumer, alloyId("obsidiorite"));
        alloy(NUCLEUM, 3).addInput(PROXII.get(), 3 * U).addInput(ABYSSUM.get(), U).addInput(OSRAM.get(), U).save(consumer, alloyId("nucleum_from_proxii"));
        alloy(NUCLEUM, 3).addInput(IMPEROMITE.get(), 3 * U).addInput(OSRAM.get(), U).addInput(EEZO.get(), U).save(consumer, alloyId("nucleum_from_imperomite"));
        alloy(NUCLEUM, 3).addInput(NIOB.get(), 3 * U).addInput(EEZO.get(), U).addInput(ABYSSUM.get(), U).save(consumer, alloyId("nucleum_from_niob"));
        alloy(DYONITE, 3).addInput(TRIBERIUM.get(), 3 * U).addInput(FRACTUM.get(), U).addInput(SEISMUM.get(), U).addInput(OSRAM.get(), U).save(consumer, alloyId("dyonite_from_triberium"));
        alloy(DYONITE, 3).addInput(TIBERIUM.get(), 12 * U).addInput(FRACTUM.get(), U).addInput(SEISMUM.get(), U).addInput(OSRAM.get(), U).save(consumer, alloyId("dyonite_from_tiberium"));
        alloy(NITRONITE, 6).addInput(magma, 6 * U).addInput(OSRAM.get(), U).save(consumer, alloyId("nitronite"));
    }

    private static AlloyRecipeBuilder alloy(FluidObject<?> output, int units) {
        return AlloyRecipeBuilder.alloy(output, units * U);
    }

    private ResourceLocation alloyId(String name) {
        return location("smeltery/alloys/" + name);
    }
}
