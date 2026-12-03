package com.y271727uy.neotaiga.common.registry;

import com.y271727uy.neotaiga.NeoTaiga;
import com.y271727uy.neotaiga.common.modifier.AnalysingModifier;
import com.y271727uy.neotaiga.common.modifier.ArcaneModifier;
import com.y271727uy.neotaiga.common.modifier.BerserkModifier;
import com.y271727uy.neotaiga.common.modifier.BlindModifier;
import com.y271727uy.neotaiga.common.modifier.BrightModifier;
import com.y271727uy.neotaiga.common.modifier.CascadeModifier;
import com.y271727uy.neotaiga.common.modifier.CatcherModifier;
import com.y271727uy.neotaiga.common.modifier.CongenialModifier;
import com.y271727uy.neotaiga.common.modifier.CrushingModifier;
import com.y271727uy.neotaiga.common.modifier.CursedModifier;
import com.y271727uy.neotaiga.common.modifier.CurvatureModifier;
import com.y271727uy.neotaiga.common.modifier.DarkModifier;
import com.y271727uy.neotaiga.common.modifier.DecayModifier;
import com.y271727uy.neotaiga.common.modifier.DiffuseModifier;
import com.y271727uy.neotaiga.common.modifier.DissolvingModifier;
import com.y271727uy.neotaiga.common.modifier.FractureModifier;
import com.y271727uy.neotaiga.common.modifier.FragileModifier;
import com.y271727uy.neotaiga.common.modifier.GarishlyModifier;
import com.y271727uy.neotaiga.common.modifier.GlimmerModifier;
import com.y271727uy.neotaiga.common.modifier.HeroicModifier;
import com.y271727uy.neotaiga.common.modifier.HollowModifier;
import com.y271727uy.neotaiga.common.modifier.MeltingModifier;
import com.y271727uy.neotaiga.common.modifier.MutateModifier;
import com.y271727uy.neotaiga.common.modifier.NatureBoundModifier;
import com.y271727uy.neotaiga.common.modifier.PortedModifier;
import com.y271727uy.neotaiga.common.modifier.PulverizingModifier;
import com.y271727uy.neotaiga.common.modifier.ResonanceModifier;
import com.y271727uy.neotaiga.common.modifier.RevivingModifier;
import com.y271727uy.neotaiga.common.modifier.SlaughteringModifier;
import com.y271727uy.neotaiga.common.modifier.SoftyModifier;
import com.y271727uy.neotaiga.common.modifier.SoulEaterModifier;
import com.y271727uy.neotaiga.common.modifier.SuperHeavyModifier;
import com.y271727uy.neotaiga.common.modifier.TantrumModifier;
import com.y271727uy.neotaiga.common.modifier.UnstableModifier;
import com.y271727uy.neotaiga.common.modifier.WhirlModifier;
import slimeknights.tconstruct.library.modifiers.util.ModifierDeferredRegister;
import slimeknights.tconstruct.library.modifiers.util.StaticModifier;

/** The TAIGA material traits. Colors live in assets/taiga/mantle/colors.json. */
public final class TaigaModifiers {
    public static final ModifierDeferredRegister MODIFIERS = ModifierDeferredRegister.create(NeoTaiga.MODID);

    public static final StaticModifier<AnalysingModifier> ANALYSING = MODIFIERS.register("analysing", AnalysingModifier::new);
    public static final StaticModifier<ArcaneModifier> ARCANE = MODIFIERS.register("arcane", ArcaneModifier::new);
    public static final StaticModifier<BerserkModifier> BERSERK = MODIFIERS.register("berserk", BerserkModifier::new);
    public static final StaticModifier<BlindModifier> BLIND = MODIFIERS.register("blind", BlindModifier::new);
    public static final StaticModifier<BrightModifier> BRIGHT = MODIFIERS.register("bright", BrightModifier::new);
    public static final StaticModifier<CascadeModifier> CASCADE = MODIFIERS.register("cascade", CascadeModifier::new);
    public static final StaticModifier<CatcherModifier> CATCHER = MODIFIERS.register("catcher", CatcherModifier::new);
    public static final StaticModifier<CongenialModifier> CONGENIAL = MODIFIERS.register("congenial", CongenialModifier::new);
    public static final StaticModifier<CrushingModifier> CRUSHING = MODIFIERS.register("crushing", CrushingModifier::new);
    public static final StaticModifier<CursedModifier> CURSED = MODIFIERS.register("cursed", CursedModifier::new);
    public static final StaticModifier<CurvatureModifier> CURVATURE = MODIFIERS.register("curvature", CurvatureModifier::new);
    public static final StaticModifier<DarkModifier> DARK = MODIFIERS.register("dark", DarkModifier::new);
    public static final StaticModifier<DecayModifier> DECAY = MODIFIERS.register("decay", DecayModifier::new);
    public static final StaticModifier<DiffuseModifier> DIFFUSE = MODIFIERS.register("diffuse", DiffuseModifier::new);
    public static final StaticModifier<DissolvingModifier> DISSOLVING = MODIFIERS.register("dissolving", DissolvingModifier::new);
    public static final StaticModifier<FractureModifier> FRACTURE = MODIFIERS.register("fracture", FractureModifier::new);
    public static final StaticModifier<FragileModifier> FRAGILE = MODIFIERS.register("fragile", FragileModifier::new);
    public static final StaticModifier<GarishlyModifier> GARISHLY = MODIFIERS.register("garishly", GarishlyModifier::new);
    public static final StaticModifier<GlimmerModifier> GLIMMER = MODIFIERS.register("glimmer", GlimmerModifier::new);
    public static final StaticModifier<HeroicModifier> HEROIC = MODIFIERS.register("heroic", HeroicModifier::new);
    public static final StaticModifier<HollowModifier> HOLLOW = MODIFIERS.register("hollow", HollowModifier::new);
    public static final StaticModifier<MeltingModifier> MELTING = MODIFIERS.register("melting", MeltingModifier::new);
    public static final StaticModifier<MutateModifier> MUTATE = MODIFIERS.register("mutate", MutateModifier::new);
    public static final StaticModifier<NatureBoundModifier> NATUREBOUND = MODIFIERS.register("naturebound", NatureBoundModifier::new);
    public static final StaticModifier<PortedModifier> PORTED = MODIFIERS.register("ported", PortedModifier::new);
    public static final StaticModifier<PulverizingModifier> PULVERIZING = MODIFIERS.register("pulverizing", PulverizingModifier::new);
    public static final StaticModifier<ResonanceModifier> RESONANCE = MODIFIERS.register("resonance", ResonanceModifier::new);
    public static final StaticModifier<RevivingModifier> REVIVING = MODIFIERS.register("reviving", RevivingModifier::new);
    public static final StaticModifier<SlaughteringModifier> SLAUGHTERING = MODIFIERS.register("slaughtering", SlaughteringModifier::new);
    public static final StaticModifier<SoftyModifier> SOFTY = MODIFIERS.register("softy", SoftyModifier::new);
    public static final StaticModifier<SoulEaterModifier> SOULEATER = MODIFIERS.register("souleater", SoulEaterModifier::new);
    public static final StaticModifier<SuperHeavyModifier> SUPERHEAVY = MODIFIERS.register("superheavy", SuperHeavyModifier::new);
    public static final StaticModifier<TantrumModifier> TANTRUM = MODIFIERS.register("tantrum", TantrumModifier::new);
    public static final StaticModifier<UnstableModifier> UNSTABLE = MODIFIERS.register("unstable", UnstableModifier::new);
    public static final StaticModifier<WhirlModifier> WHIRL = MODIFIERS.register("whirl", WhirlModifier::new);

    private TaigaModifiers() {}
}
