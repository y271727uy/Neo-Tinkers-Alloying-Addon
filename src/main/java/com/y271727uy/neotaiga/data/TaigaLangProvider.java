package com.y271727uy.neotaiga.data;

import com.y271727uy.neotaiga.NeoTaiga;
import com.y271727uy.neotaiga.common.registry.TaigaFluids;
import com.y271727uy.neotaiga.common.registry.TaigaItems;
import com.y271727uy.neotaiga.data.material.TaigaMaterials;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.common.data.LanguageProvider;
import net.minecraftforge.registries.RegistryObject;
import slimeknights.mantle.registration.object.FlowingFluidObject;

import java.util.Map;

/**
 * English names for everything, plus trait flavor texts and descriptions.
 * Flavor texts are TAIGA 1.12.2's own; crushing and mutate had none there. Descriptions follow this port's behavior.
 */
public class TaigaLangProvider extends LanguageProvider {
    public TaigaLangProvider(PackOutput output) {
        super(output, NeoTaiga.MODID, "en_us");
    }

    @Override
    protected void addTranslations() {
        add("itemGroup.taiga.blocks", "TAIGA Blocks");
        add("itemGroup.taiga.items", "TAIGA Items");

        for (RegistryObject<Item> entry : TaigaItems.ITEMS.getEntries()) {
            Item item = entry.get();
            String name = titleCase(entry.getId().getPath());
            if (item instanceof BlockItem blockItem) {
                add(blockItem.getBlock(), name);
            } else {
                add(item, name);
            }
        }
        for (Map.Entry<String, FlowingFluidObject<net.minecraftforge.fluids.ForgeFlowingFluid>> entry : TaigaFluids.MOLTEN.entrySet()) {
            FlowingFluidObject<?> fluid = entry.getValue();
            String name = "Molten " + titleCase(entry.getKey());
            add(fluid.getType().getDescriptionId(), name);
            add(fluid.getBlock(), name);
            add(fluid.getBucket(), name + " Bucket");
        }
        for (TaigaMaterials.Mat mat : TaigaMaterials.ALL) {
            add("material.taiga." + mat.name(), titleCase(mat.name()));
        }

        modifier("analysing", "Analysing", "I know what you are!",
            "Randomises dropped experience, and sometimes destroys block and mob drops.");
        modifier("arcane", "Arcane", "Let's go out! It's dark!",
            "Slowly repairs itself at night.");
        modifier("berserk", "Berserk", "Become the Hulk!",
            "Right click to toggle a frenzy that quadruples mining speed and damage while eating away durability.");
        modifier("blind", "Blind", "It's a dark night, I can't even see!",
            "Small chance to blind or weaken you, higher at night.");
        modifier("bright", "Bright", "It's a bright day, I feel strong!",
            "Stronger during the day, weaker at night. Mining sometimes makes you glow.");
        modifier("cascade", "Cascade", "Through the walls!",
            "Sometimes also breaks a trail of identical neighbouring blocks.");
        modifier("catcher", "Catcher", "Gotta catch 'em all!",
            "Killing a weak creature in melee may capture it inside the tool instead. Right click to release it.");
        modifier("congenial", "Congenial", "You are my rival!",
            "The first kill binds the tool to that kind of creature: far more damage against it, much less against everything else.");
        modifier("crushing", "Crushing", "Pebbles everywhere",
            "Mined stone is crushed into sand, gravel or cobblestone.");
        modifier("cursed", "Cursed", "I don't feel well!",
            "Carrying the tool slowly builds a curse that hurts you at random, more often as it grows.");
        modifier("curvature", "Curvature", "It pulls me!",
            "Sometimes moves the mined block up to 10 blocks away and takes you with it, swaps places with your target, and makes mobs drop ender pearls.");
        modifier("dark", "Dark", "It's dark outside, let's fight!",
            "Stronger at night, weaker during the day. Mining may blind or weaken you.");
        modifier("decay", "Decay", "Radioactive!",
            "No effect yet, as in TAIGA 1.16.5.");
        modifier("diffuse", "Diffuse", "There is much to learn!",
            "Creatures drop nothing, blocks often drop nothing, and block experience becomes random.");
        modifier("dissolving", "Dissolving", "This seems a lot.",
            "Experience usually vanishes, but sometimes is doubled to quadrupled.");
        modifier("fracture", "Fracture", "Rupture!",
            "Often breaks a line of blocks straight into the mined face, more likely while the tool is in good shape.");
        modifier("fragile", "Fragile", "Earthquake",
            "Randomly damages or repairs itself, and may shatter nearby stone into cobble and gravel.");
        modifier("garishly", "Garishly", "It's so hot.",
            "Mobs drop blaze powder, blaze rods or coal. Blocks often drop nothing, but stone may drop extra.");
        modifier("glimmer", "Glimmer", "No darkness for me!",
            "Makes you glow while held and sometimes grants night vision.");
        modifier("heroic", "Heroic", "Until you'll die.",
            "Deals bonus damage when the tool or you are close to breaking, otherwise slightly less.");
        modifier("hollow", "Hollow", "Braindead!",
            "May hollow out mobs, removing their mind but healing them. Mobs killed rarely drop anything.");
        modifier("melting", "Melting", "So damn hot!",
            "Mined stone, cobblestone, netherrack or obsidian sometimes melts into lava.");
        modifier("mutate", "Mutate", "Not what it seems",
            "Common blocks sometimes turn into a different common block instead of breaking.");
        modifier("naturebound", "Naturebound", "You are one with your surrounding!",
            "Material repairs are much weaker, but standing on grass or leaves heals the tool. Elsewhere it wears down.");
        modifier("ported", "Ported", "Beam me up!",
            "Right click to teleport upwards at the cost of half the remaining durability.");
        modifier("pulverizing", "Pulverizing", "Smash it!",
            "Mines faster the more damaged the tool is, but blocks often drop nothing.");
        modifier("resonance", "Resonance", "Feel the vibrations!",
            "Sometimes makes the target lunge towards you.");
        modifier("reviving", "Reviving", "Please kill it already!",
            "No effect yet, as in TAIGA 1.16.5.");
        modifier("slaughtering", "Slaughtering", "Yum yum!",
            "Killed creatures drop extra copies of their loot.");
        modifier("softy", "Softy", "I love dirt!",
            "Mines soft blocks faster, but hard blocks sometimes refuse to break.");
        modifier("souleater", "Souleater", "Kill a lot, be a veteran",
            "Every kill permanently raises the tool's damage.");
        modifier("superheavy", "Superheavy", "It weighs over 9000!",
            "Every broken block slows the tool down; the weight wears off over time.");
        modifier("tantrum", "Tantrum", "Cast an explosion!",
            "Mining tiberium ore charges the tool instead of dropping crystals. Right click to release an explosion.");
        modifier("unstable", "Unstable", "Can you feel this?",
            "Sometimes explodes when mining or hitting. Mobs may drop gunpowder.");
        modifier("whirl", "Whirl", "Like a sponge!",
            "Slowly charges a whirl. Right click to drain all water within its radius.");

        // labels of the values some traits show after their name
        add("modifier.taiga.catcher.captured", "Captured");
        add("modifier.taiga.congenial.bound", "Bound to");
        add("modifier.taiga.congenial.unbound", "Unbound");
        add("modifier.taiga.cursed.curse", "Curse");
        add("modifier.taiga.souleater.killed", "Killed");
        add("modifier.taiga.souleater.bonus", "Bonus");
        add("modifier.taiga.superheavy.broken_blocks", "Broken Blocks");
        add("modifier.taiga.tantrum.charge", "Charge");
        add("modifier.taiga.whirl.radius", "Actual Radius");
        add("message.taiga.curvature.teleported", "Teleported to: %s %s %s");
    }

    private void modifier(String id, String name, String flavor, String description) {
        String key = "modifier.taiga." + id;
        add(key, name);
        add(key + ".flavor", flavor);
        add(key + ".description", description);
    }

    private static String titleCase(String path) {
        StringBuilder builder = new StringBuilder();
        for (String word : path.split("_")) {
            if (!builder.isEmpty()) {
                builder.append(' ');
            }
            builder.append(Character.toUpperCase(word.charAt(0))).append(word.substring(1));
        }
        return builder.toString();
    }
}
