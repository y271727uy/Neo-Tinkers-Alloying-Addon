package com.y271727uy.neotaiga.common.registry;

import com.y271727uy.neotaiga.NeoTaiga;
import net.minecraft.Util;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.pathfinder.BlockPathTypes;
import net.minecraftforge.common.SoundActions;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import slimeknights.mantle.registration.object.FlowingFluidObject;
import slimeknights.tconstruct.common.registration.FluidDeferredRegisterExtension;

import java.util.LinkedHashMap;
import java.util.Map;

public final class TaigaFluids {
    public static final FluidDeferredRegisterExtension FLUIDS = new FluidDeferredRegisterExtension(NeoTaiga.MODID);

    /**
     * Highest fluid temperature we register. Tinkers melts at (temperature - 300) and its hottest fuel,
     * blazing blood, burns at 1500, so anything hotter than 1800 could never be melted.
     */
    public static final int MAX_TEMPERATURE = 1800;

    /** Molten fluids by metal name */
    public static final Map<String, FlowingFluidObject<ForgeFlowingFluid>> MOLTEN = new LinkedHashMap<>();
    /** Fluid color (ARGB) by metal name, used for fluid textures and tool part palettes */
    public static final Map<String, Integer> COLORS = new LinkedHashMap<>();
    /** Fluid temperature by metal name, already clamped to {@link #MAX_TEMPERATURE} */
    public static final Map<String, Integer> TEMPERATURES = new LinkedHashMap<>();

    public static final FlowingFluidObject<ForgeFlowingFluid> BASALT = molten("basalt", 0xFFe4ddc3, 550, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> TIBERIUM = molten("tiberium", 0xFFd4ff00, 400, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> AURORIUM = molten("aurorium", 0xFFefae94, 750, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> PROMETHEUM = molten("prometheum", 0xFF372c49, 850, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> DURANITE = molten("duranite", 0xFFacddeb, 1400, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> VALYRIUM = molten("valyrium", 0xFFe85c31, 1915, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> VIBRANIUM = molten("vibranium", 0xFFbad2d9, 3050, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> KARMESINE = molten("karmesine", 0xFFeb484a, 750, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> JAUXUM = molten("jauxum", 0xFF68c663, 750, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> OVIUM = molten("ovium", 0xFF7d77c3, 750, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> TERRAX = molten("terrax", 0xFFa5978e, 850, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> PALLADIUM = molten("palladium", 0xFFee8736, 690, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> URU = molten("uru", 0xFFbfb9f0, 1200, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> OSRAM = molten("osram", 0xFFffbc90, 800, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> ABYSSUM = molten("abyssum", 0xFF21bcc2, 700, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> EEZO = molten("eezo", 0xFF58798a, 450, 0);
    public static final FlowingFluidObject<ForgeFlowingFluid> TRIBERIUM = molten("triberium", 0xFF66f136, 550, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> FRACTUM = molten("fractum", 0xFFd2c583, 750, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> VIOLIUM = molten("violium", 0xFFbfb0e2, 850, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> PROXII = molten("proxii", 0xFFcefde1, 750, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> TRITONITE = molten("tritonite", 0xFF8edeff, 550, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> IGNITZ = molten("ignitz", 0xFFff284b, 950, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> IMPEROMITE = molten("imperomite", 0xFF7fefa0, 900, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> SOLARIUM = molten("solarium", 0xFFfef864, 1500, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> NIHILITE = molten("nihilite", 0xFF6645ba, 580, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> ADAMANT = molten("adamant", 0xFFff8efe, 1650, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> DYONITE = molten("dyonite", 0xFFffbd3f, 660, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> NUCLEUM = molten("nucleum", 0xFFe6ff40, 490, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> LUMIX = molten("lumix", 0xFFf9f3cc, 450, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> SEISMUM = molten("seismum", 0xFFecbca8, 720, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> ASTRIUM = molten("astrium", 0xFF8f385f, 680, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> NIOB = molten("niob", 0xFF7398b9, 550, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> YRDEEN = molten("yrdeen", 0xFF8f385f, 710, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> IOX = molten("iox", 0xFF99323c, 900, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> METEORITE = molten("meteorite", 0xFF374f3d, 950, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> OBSIDIORITE = molten("obsidiorite", 0xFF224853, 1050, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> NITRONITE = molten("nitronite", 0xFFCCFF00, 3100, 10);
    public static final FlowingFluidObject<ForgeFlowingFluid> DILITHIUM = molten("dilithium", 0xFF79aea6, 1500, 10);

    private TaigaFluids() {}

    private static FlowingFluidObject<ForgeFlowingFluid> molten(String metal, int color, int temperature, int light) {
        String name = "molten_" + metal;
        int temp = Math.min(temperature, MAX_TEMPERATURE);
        int lightLevel = Math.min(light, 15);
        FlowingFluidObject<ForgeFlowingFluid> fluid = FLUIDS.registerMetal(name)
            .type(hot(name).temperature(temp).lightLevel(lightLevel))
            .bucket()
            .commonTag()
            .burningBlock(MapColor.FIRE, lightLevel, 10, 5f)
            .flowing();
        MOLTEN.put(metal, fluid);
        COLORS.put(metal, color);
        TEMPERATURES.put(metal, temp);
        return fluid;
    }

    private static FluidType.Properties hot(String name) {
        return FluidType.Properties.create().density(2000).viscosity(10000).temperature(1000)
            .descriptionId(Util.makeDescriptionId("fluid", NeoTaiga.id(name)))
            .sound(SoundActions.BUCKET_FILL, SoundEvents.BUCKET_FILL_LAVA)
            .sound(SoundActions.BUCKET_EMPTY, SoundEvents.BUCKET_EMPTY_LAVA)
            .motionScale(0.0023333333333333335D)
            .canSwim(false).canDrown(false)
            .pathType(BlockPathTypes.LAVA).adjacentPathType(null);
    }
}
