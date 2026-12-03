package com.y271727uy.neotaiga.gametest;

import com.y271727uy.neotaiga.NeoTaiga;
import com.y271727uy.neotaiga.common.TaigaTiers;
import com.y271727uy.neotaiga.common.modifier.TaigaModifier;
import com.y271727uy.neotaiga.common.registry.TaigaFluids;
import com.y271727uy.neotaiga.common.registry.TaigaItems;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraftforge.fluids.FluidStack;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;
import net.minecraftforge.registries.ForgeRegistries;
import slimeknights.tconstruct.library.materials.MaterialRegistry;
import slimeknights.tconstruct.library.materials.definition.IMaterial;
import slimeknights.tconstruct.library.materials.definition.MaterialId;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierId;
import slimeknights.tconstruct.library.modifiers.fluid.FluidEffectManager;
import slimeknights.tconstruct.library.modifiers.fluid.FluidEffects;
import slimeknights.tconstruct.library.recipe.TinkerRecipeTypes;
import slimeknights.tconstruct.library.recipe.melting.IMeltingContainer;
import slimeknights.tconstruct.library.recipe.melting.IMeltingRecipe;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;
import slimeknights.tconstruct.tools.stats.HeadMaterialStats;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import static com.y271727uy.neotaiga.gametest.TaigaTestUtil.PLATFORM;
import static com.y271727uy.neotaiga.gametest.TaigaTestUtil.check;

/** Checks that TAIGA's data is picked up by Tinkers: materials, recipes, fluids */
@GameTestHolder(NeoTaiga.MODID)
@PrefixGameTestTemplate(false)
public class TaigaIntegrationTests {
    /** Metals that have no trait in TAIGA, so their fluids only burn and have no block effects */
    private static final Set<String> TRAITLESS = Set.of("abyssum", "iox", "jauxum", "karmesine", "obsidiorite", "osram", "ovium");

    @GameTest(template = PLATFORM)
    public static void materialsLoad(GameTestHelper helper) {
        List<String> problems = new ArrayList<>();
        int count = 0;
        for (IMaterial material : MaterialRegistry.getInstance().getAllMaterials()) {
            MaterialId id = material.getIdentifier();
            if (!id.getNamespace().equals(NeoTaiga.MODID)) {
                continue;
            }
            count++;
            if (MaterialRegistry.getInstance().getMaterialStats(id, HeadMaterialStats.ID).isEmpty()) {
                problems.add(id + " has no head stats");
            }
            List<ModifierEntry> traits = MaterialRegistry.getInstance().getDefaultTraits(id);
            if (traits.isEmpty() != TRAITLESS.contains(id.getPath())) {
                problems.add(id + " traits " + traits);
            }
            for (ModifierEntry trait : traits) {
                if (!(trait.getModifier() instanceof TaigaModifier)) {
                    problems.add(id + " trait " + trait.getId() + " is " + trait.getModifier().getClass().getName());
                }
            }
        }
        check(count == 37, "expected 37 TAIGA materials, found " + count);
        check(problems.isEmpty(), String.join("; ", problems));
        var duranite = MaterialRegistry.getInstance().<HeadMaterialStats>getMaterialStats(new MaterialId(NeoTaiga.MODID, "duranite"), HeadMaterialStats.ID);
        check(duranite.map(stats -> stats.tier() == TaigaTiers.DURANITE).orElse(false), "duranite head tier is " + duranite.map(HeadMaterialStats::tier).orElse(null));
        helper.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void recipesLoad(GameTestHelper helper) {
        Map<String, Integer> counts = new TreeMap<>();
        for (Recipe<?> recipe : helper.getLevel().getRecipeManager().getRecipes()) {
            if (recipe.getId().getNamespace().equals(NeoTaiga.MODID)) {
                counts.merge(recipe.getId().getPath().split("/")[0], 1, Integer::sum);
            }
        }
        int total = counts.values().stream().mapToInt(Integer::intValue).sum();
        check(total == 717, "expected 717 TAIGA recipes, found " + total + " " + counts);
        helper.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void ingotsMelt(GameTestHelper helper) {
        List<IMeltingRecipe> melting = helper.getLevel().getRecipeManager().getAllRecipesFor(TinkerRecipeTypes.MELTING.get());
        List<String> problems = new ArrayList<>();
        for (String metal : TaigaItems.METALS) {
            ItemStack ingot = new ItemStack(TaigaItems.ingot(metal));
            IMeltingContainer container = new IMeltingContainer() {
                @Override
                public ItemStack getStack() {
                    return ingot;
                }

                @Override
                public IOreRate getOreRate() {
                    return (type, amount) -> amount;
                }
            };
            IMeltingRecipe recipe = melting.stream().filter(r -> r.matches(container, helper.getLevel())).findFirst().orElse(null);
            if (recipe == null) {
                problems.add(metal + ": no melting recipe");
                continue;
            }
            FluidStack output = recipe.getOutput(container);
            String fluid = String.valueOf(ForgeRegistries.FLUIDS.getKey(output.getFluid()));
            if (!fluid.equals(NeoTaiga.MODID + ":molten_" + metal) || output.getAmount() != 90) {
                problems.add(metal + ": melts into " + output.getAmount() + " mB " + fluid);
            }
            // blaze fuel, the hottest Tinkers ships, burns at 1500
            if (recipe.getTemperature(container) > 1500) {
                problems.add(metal + ": needs " + recipe.getTemperature(container) + " degrees");
            }
        }
        check(problems.isEmpty(), String.join("; ", problems));
        helper.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void fluidEffectsLoad(GameTestHelper helper) {
        List<String> problems = new ArrayList<>();
        TaigaFluids.MOLTEN.forEach((metal, fluid) -> {
            FluidEffects effects = FluidEffectManager.INSTANCE.find(fluid.get());
            if (!effects.hasEntityEffects()) {
                problems.add(metal + " has no entity effects");
            }
            if (effects.hasBlockEffects() == TRAITLESS.contains(metal)) {
                problems.add(metal + (TRAITLESS.contains(metal) ? " should only burn" : " has no block effects"));
            }
            if (!FluidEffectManager.INSTANCE.find(fluid.getFlowing()).hasEntityEffects()) {
                problems.add("flowing " + metal + " has no effects");
            }
        });
        check(TaigaFluids.MOLTEN.size() == 38, "expected 38 molten fluids, found " + TaigaFluids.MOLTEN.size());
        check(problems.isEmpty(), String.join("; ", problems));
        helper.succeed();
    }

    @GameTest(template = PLATFORM)
    public static void toolsCarryTraits(GameTestHelper helper) {
        ToolStack tool = ToolStack.from(TaigaTestUtil.pickaxe("solarium"));
        check(tool.getModifierLevel(new ModifierId(NeoTaiga.id("crushing"))) > 0, "solarium pickaxe lacks crushing: " + tool.getModifierList());
        check(tool.getModifierLevel(new ModifierId(NeoTaiga.id("superheavy"))) > 0, "solarium pickaxe lacks superheavy: " + tool.getModifierList());
        check(tool.getCurrentDurability() > 0 && !tool.isBroken(), "solarium pickaxe has no durability");
        helper.succeed();
    }
}
