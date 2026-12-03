package com.y271727uy.neotaiga.data.material;

import com.y271727uy.neotaiga.NeoTaiga;
import com.y271727uy.neotaiga.common.TaigaTiers;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.Tiers;
import slimeknights.tconstruct.library.materials.definition.MaterialId;
import slimeknights.tconstruct.library.modifiers.util.LazyModifier;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

import static com.y271727uy.neotaiga.common.registry.TaigaModifiers.*;
import static slimeknights.tconstruct.library.data.material.AbstractMaterialDataProvider.ORDER_END;
import static slimeknights.tconstruct.library.data.material.AbstractMaterialDataProvider.ORDER_GENERAL;
import static slimeknights.tconstruct.library.data.material.AbstractMaterialDataProvider.ORDER_NETHER;
import static slimeknights.tconstruct.library.data.material.AbstractMaterialDataProvider.ORDER_SPECIAL;

/** Every TAIGA tool material with its stats and traits, values taken from TAIGA 1.16.5 */
public final class TaigaMaterials {
    /**
     * @param name           metal name, also the material id path, fluid name and tag name
     * @param tier           material tier
     * @param order          sort order
     * @param craftable      if true, the material can be used in the part builder
     * @param durability     head durability
     * @param speed          head mining speed
     * @param harvestTier    head harvest tier
     * @param attack         head attack damage
     * @param handleDurability handle durability multiplier
     * @param traits         default traits
     */
    public record Mat(String name, int tier, int order, boolean craftable, int durability, float speed, Tier harvestTier,
                      float attack, float handleDurability, List<LazyModifier> traits) {
        public MaterialId id() {
            return new MaterialId(NeoTaiga.MODID, name);
        }
    }

    public static final List<Mat> ALL;

    static {
        List<Mat> list = new ArrayList<>();
        list.add(mat("basalt", 2, ORDER_GENERAL, true, 200, 3f, Tiers.STONE, 2.5f, 0.5f, SOFTY));
        list.add(mat("tiberium", 4, ORDER_NETHER, true, 80, 3.3f, Tiers.DIAMOND, 4f, 0.7f, UNSTABLE));
        list.add(mat("aurorium", 5, ORDER_END, false, 750, 3.6f, Tiers.NETHERITE, 3.78f, 1.2f, ARCANE));
        list.add(mat("prometheum", 4, ORDER_NETHER, false, 844, 4.75f, TaigaTiers.DURANITE, 6.6f, 1.2f, BLIND, CATCHER));
        list.add(mat("duranite", 2, ORDER_SPECIAL, false, 1550, 3.2f, TaigaTiers.DURANITE, 3.2f, 1.16f, ANALYSING));
        list.add(mat("valyrium", 4, ORDER_NETHER, false, 1111, 5.37f, TaigaTiers.VALYRIUM, 4.8f, 1.3f, CONGENIAL));
        list.add(mat("vibranium", 2, ORDER_SPECIAL, false, 1235, 7.62f, TaigaTiers.VIBRANIUM, 8.1f, 1.3f, RESONANCE, HEROIC));
        list.add(mat("terrax", 3, ORDER_SPECIAL, true, 444, 4.77f, Tiers.NETHERITE, 2.9f, 0.8f, SLAUGHTERING));
        list.add(mat("palladium", 5, ORDER_END, false, 797, 4.35f, TaigaTiers.DURANITE, 6.8f, 1.3f, DARK, CURSED));
        list.add(mat("uru", 5, ORDER_END, false, 877, 2f, TaigaTiers.VALYRIUM, 7.2f, 0.5f, DIFFUSE));
        list.add(mat("eezo", 2, ORDER_SPECIAL, true, 50, 23f, Tiers.NETHERITE, 3.5f, 0.1f, DISSOLVING, SUPERHEAVY));
        list.add(mat("triberium", 4, ORDER_SPECIAL, true, 223, 6.2f, Tiers.DIAMOND, 8.35f, 0.63f, FRAGILE));
        list.add(mat("fractum", 4, ORDER_SPECIAL, false, 538, 5.71f, Tiers.DIAMOND, 6.93f, 0.88f, FRACTURE));
        list.add(mat("violium", 2, ORDER_GENERAL, false, 925, 3.8f, Tiers.NETHERITE, 3.75f, 0.9f, ARCANE));
        list.add(mat("proxii", 5, ORDER_END, false, 625, 6.8f, TaigaTiers.DURANITE, 4.21f, 1.25f, CURVATURE));
        list.add(mat("tritonite", 4, ORDER_NETHER, false, 200, 3f, Tiers.NETHERITE, 2.5f, 0.55f, WHIRL));
        list.add(mat("ignitz", 4, ORDER_NETHER, false, 350, 2f, Tiers.NETHERITE, 6.66f, 0.85f, MELTING, GARISHLY));
        list.add(mat("imperomite", 5, ORDER_END, false, 1350, 4.65f, TaigaTiers.DURANITE, 5.9f, 0.85f, HOLLOW));
        list.add(mat("solarium", 4, ORDER_END, false, 1100, 24f, TaigaTiers.VIBRANIUM, 7f, 1.25f, SUPERHEAVY, CRUSHING));
        list.add(mat("nihilite", 5, ORDER_END, false, 400, 2.8f, TaigaTiers.VALYRIUM, 4.5f, 0.77f, SOULEATER));
        list.add(mat("adamant", 5, ORDER_SPECIAL, false, 1750, 6f, TaigaTiers.VIBRANIUM, 6f, 2f, BERSERK));
        list.add(mat("dyonite", 5, ORDER_END, false, 900, 6.45f, TaigaTiers.DURANITE, 5f, 0.66f, TANTRUM));
        list.add(mat("nucleum", 5, ORDER_END, false, 505, 17.5f, TaigaTiers.VALYRIUM, 9.5f, 1.05f, DECAY, MUTATE));
        list.add(mat("lumix", 3, ORDER_SPECIAL, false, 666, 3.84f, Tiers.NETHERITE, 3.92f, 0.85f, BRIGHT, GLIMMER));
        list.add(mat("seismum", 4, ORDER_NETHER, false, 780, 3.66f, Tiers.NETHERITE, 6.05f, 0.95f, CASCADE));
        list.add(mat("astrium", 5, ORDER_SPECIAL, false, 750, 8.35f, Tiers.NETHERITE, 5.4f, 0.95f, PORTED));
        list.add(mat("niob", 4, ORDER_NETHER, false, 700, 4.5f, Tiers.NETHERITE, 4.5f, 2f, REVIVING));
        list.add(mat("yrdeen", 4, ORDER_NETHER, false, 999, 9.1f, Tiers.NETHERITE, 3f, 1.35f, NATUREBOUND));
        list.add(mat("meteorite", 5, ORDER_END, false, 1500, 1.5f, Tiers.DIAMOND, 1.5f, 0.5f, PULVERIZING));
        list.add(mat("obsidiorite", 4, ORDER_END, false, 1500, 0.5f, Tiers.NETHERITE, 0.5f, 1f));
        list.add(mat("karmesine", 2, ORDER_GENERAL, false, 50, 2f, Tiers.DIAMOND, 1.5f, 1f));
        list.add(mat("jauxum", 2, ORDER_GENERAL, false, 50, 2f, Tiers.DIAMOND, 1.5f, 1f));
        list.add(mat("ovium", 2, ORDER_GENERAL, false, 50, 2f, Tiers.DIAMOND, 1.5f, 1f));
        list.add(mat("osram", 4, ORDER_GENERAL, false, 100, 1.5f, Tiers.STONE, 1.5f, 1f));
        list.add(mat("dilithium", 2, ORDER_GENERAL, false, 50, 2f, Tiers.DIAMOND, 1.5f, 1f, ARCANE));
        list.add(mat("abyssum", 5, ORDER_GENERAL, false, 100, 1.5f, Tiers.DIAMOND, 1.5f, 1f));
        list.add(mat("iox", 4, ORDER_GENERAL, false, 200, 3f, Tiers.DIAMOND, 3f, 1f));
        ALL = Collections.unmodifiableList(list);
    }

    private static Mat mat(String name, int tier, int order, boolean craftable, int durability, float speed, Tier harvestTier,
                           float attack, float handleDurability, LazyModifier... traits) {
        return new Mat(name, tier, order, craftable, durability, speed, harvestTier, attack, handleDurability, List.of(traits));
    }

    private TaigaMaterials() {}
}
