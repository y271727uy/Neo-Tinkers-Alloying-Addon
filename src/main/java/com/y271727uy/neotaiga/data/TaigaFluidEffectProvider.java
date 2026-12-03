package com.y271727uy.neotaiga.data;

import com.y271727uy.neotaiga.NeoTaiga;
import com.y271727uy.neotaiga.common.registry.TaigaFluids;
import net.minecraft.data.PackOutput;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffects;
import slimeknights.tconstruct.library.data.tinkering.AbstractFluidEffectProvider;
import slimeknights.tconstruct.library.modifiers.fluid.FluidMobEffect;
import slimeknights.tconstruct.library.modifiers.fluid.TimeAction;
import slimeknights.tconstruct.library.modifiers.fluid.entity.FireFluidEffect;

import javax.annotation.Nullable;
import java.util.Map;

/**
 * Fluid effects of the molten metals, used by Tinkers' spilling modifier, splashing and fluid cannons.
 * TAIGA 1.16.5 had no such mechanic, so these follow Tinkers' own molten metals: fire damage scaled by
 * temperature, plus a mob effect themed after the material's trait (set on entities, as a cloud on blocks).
 */
public class TaigaFluidEffectProvider extends AbstractFluidEffectProvider {
    /** Effect duration in ticks, the same range Tinkers uses for its metals */
    private static final int TIME = 140;

    /** metal -> themed mob effect; metals missing here (no trait in TAIGA) only burn */
    private static final Map<String, MobEffect> EFFECTS = Map.ofEntries(
        Map.entry("duranite", MobEffects.LUCK),                 // analysing
        Map.entry("aurorium", MobEffects.NIGHT_VISION),         // arcane, works at night
        Map.entry("dilithium", MobEffects.NIGHT_VISION),        // arcane
        Map.entry("violium", MobEffects.NIGHT_VISION),          // arcane
        Map.entry("adamant", MobEffects.DAMAGE_BOOST),          // berserk
        Map.entry("astrium", MobEffects.LEVITATION),            // ported, teleports upwards
        Map.entry("basalt", MobEffects.DIG_SLOWDOWN),           // softy
        Map.entry("dyonite", MobEffects.CONFUSION),             // tantrum
        Map.entry("eezo", MobEffects.SLOW_FALLING),             // dissolving / superheavy, mass effect
        Map.entry("fractum", MobEffects.DIG_SPEED),             // fracture
        Map.entry("seismum", MobEffects.DIG_SPEED),             // cascade
        Map.entry("imperomite", MobEffects.MOVEMENT_SLOWDOWN),  // hollow, freezes the AI
        Map.entry("meteorite", MobEffects.MOVEMENT_SLOWDOWN),   // pulverizing
        Map.entry("lumix", MobEffects.GLOWING),                 // bright / glimmer
        Map.entry("nihilite", MobEffects.WITHER),               // souleater
        Map.entry("niob", MobEffects.HEALTH_BOOST),             // reviving
        Map.entry("yrdeen", MobEffects.REGENERATION),           // naturebound
        Map.entry("nucleum", MobEffects.POISON),                // decay / mutate
        Map.entry("tiberium", MobEffects.POISON),               // unstable, toxic crystal
        Map.entry("palladium", MobEffects.DARKNESS),            // dark / cursed
        Map.entry("prometheum", MobEffects.BLINDNESS),          // blind / catcher
        Map.entry("proxii", MobEffects.CONFUSION),              // curvature, bends space
        Map.entry("terrax", MobEffects.HUNGER),                 // slaughtering
        Map.entry("triberium", MobEffects.WEAKNESS),            // fragile
        Map.entry("tritonite", MobEffects.WATER_BREATHING),     // whirl
        Map.entry("uru", MobEffects.INVISIBILITY),              // diffuse, things vanish
        Map.entry("valyrium", MobEffects.ABSORPTION),           // congenial
        Map.entry("vibranium", MobEffects.DAMAGE_RESISTANCE));  // resonance / heroic

    /** metals whose fluid also sets targets and blocks on fire (fire themed traits) */
    private static final Map<String, Integer> BURNING = Map.of(
        "ignitz", 5,     // melting / garishly
        "solarium", 5,   // the sun
        "nitronite", 3); // made from magma

    public TaigaFluidEffectProvider(PackOutput output) {
        super(output, NeoTaiga.MODID);
    }

    @Override
    protected void addFluids() {
        TaigaFluids.MOLTEN.forEach((metal, fluid) -> {
            Builder builder = addMetal(fluid).fireDamage(damage(TaigaFluids.TEMPERATURES.get(metal)));
            @Nullable MobEffect effect = EFFECTS.get(metal);
            if (effect != null) {
                builder.addEffect(FluidMobEffect.builder().effect(effect, TIME), TimeAction.SET);
            }
            Integer fire = BURNING.get(metal);
            if (fire != null) {
                builder.addEntityEffect(new FireFluidEffect(TimeAction.SET, fire)).placeFire();
            }
        });
    }

    /** 1 to 5 damage like Tinkers' metals (copper 1, iron 2, cobalt 3, manyullyn 4, netherite 5) */
    private static float damage(int temperature) {
        if (temperature <= 600) return 1;
        if (temperature <= 900) return 2;
        if (temperature <= 1200) return 3;
        if (temperature <= 1500) return 4;
        return 5;
    }

    @Override
    public String getName() {
        return "TAIGA Fluid Effects";
    }
}
