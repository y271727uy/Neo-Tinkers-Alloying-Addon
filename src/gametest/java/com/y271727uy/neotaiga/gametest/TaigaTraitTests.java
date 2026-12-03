package com.y271727uy.neotaiga.gametest;

import com.y271727uy.neotaiga.NeoTaiga;
import com.y271727uy.neotaiga.common.modifier.TaigaModifier;
import com.y271727uy.neotaiga.common.registry.TaigaBlocks;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTest;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.monster.Zombie;
import net.minecraft.world.entity.animal.Chicken;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.AABB;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.gametest.GameTestHolder;
import net.minecraftforge.gametest.PrefixGameTestTemplate;
import slimeknights.tconstruct.library.tools.item.IModifiable;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;

import java.util.List;

import static com.y271727uy.neotaiga.gametest.TaigaTestUtil.MINE;
import static com.y271727uy.neotaiga.gametest.TaigaTestUtil.PLATFORM;
import static com.y271727uy.neotaiga.gametest.TaigaTestUtil.check;
import static com.y271727uy.neotaiga.gametest.TaigaTestUtil.displayName;
import static com.y271727uy.neotaiga.gametest.TaigaTestUtil.holder;
import static com.y271727uy.neotaiga.gametest.TaigaTestUtil.kill;
import static com.y271727uy.neotaiga.gametest.TaigaTestUtil.mine;
import static com.y271727uy.neotaiga.gametest.TaigaTestUtil.pickaxe;
import static com.y271727uy.neotaiga.gametest.TaigaTestUtil.spawn;
import static com.y271727uy.neotaiga.gametest.TaigaTestUtil.tool;

/** Runs TAIGA traits through the same Tinkers code paths a player triggers, one test per kind of hook */
@GameTestHolder(NeoTaiga.MODID)
@PrefixGameTestTemplate(false)
public class TaigaTraitTests {
    /** Mining through Tinkers' harvest logic removes the block and costs durability */
    @GameTest(template = PLATFORM)
    public static void harvestDamagesTool(GameTestHelper helper) {
        FakePlayer player = holder(helper, "harvest", pickaxe("solarium"));
        int before = tool(player).getDamage();
        mine(helper, player, MINE, Blocks.STONE);
        helper.assertBlockPresent(Blocks.AIR, MINE);
        check(tool(player).getDamage() > before, "mining did not damage the tool, damage " + before + " -> " + tool(player).getDamage());
        helper.succeed();
    }

    /** PROCESS_LOOT: crushing turns stone drops into cobble, gravel or sand (solarium) */
    @GameTest(template = PLATFORM)
    public static void crushingLoot(GameTestHelper helper) {
        FakePlayer player = holder(helper, "crushing", pickaxe("solarium"));
        BlockPos pos = helper.absolutePos(MINE);
        int sand = 0, gravel = 0;
        for (int i = 0; i < 200; i++) {
            helper.setBlock(MINE, Blocks.STONE);
            BlockState state = helper.getLevel().getBlockState(pos);
            for (ItemStack drop : Block.getDrops(state, helper.getLevel(), pos, null, player, player.getMainHandItem())) {
                if (drop.is(Items.SAND)) sand++;
                else if (drop.is(Items.GRAVEL)) gravel++;
            }
        }
        check(sand > 0 && gravel > 0, "crushing gave sand " + sand + ", gravel " + gravel + " over 200 stone");
        helper.succeed();
    }

    /** PROCESS_LOOT + BLOCK_BREAK: garishly voids about half the drops and charges durability for bonus stone (ignitz) */
    @GameTest(template = PLATFORM)
    public static void garishlyLootAndCost(GameTestHelper helper) {
        FakePlayer player = holder(helper, "garishly", pickaxe("ignitz"));
        BlockPos pos = helper.absolutePos(MINE);
        int empty = 0;
        for (int i = 0; i < 200; i++) {
            helper.setBlock(MINE, Blocks.STONE);
            List<ItemStack> drops = Block.getDrops(helper.getLevel().getBlockState(pos), helper.getLevel(), pos, null, player, player.getMainHandItem());
            if (drops.isEmpty()) empty++;
        }
        check(empty > 60 && empty < 140, "garishly voided " + empty + "/200 drops, expected about half");

        // a mined block costs 1, bonus stone drops add 1-6 more
        int mined = 100;
        int before = tool(player).getDamage();
        for (int i = 0; i < mined; i++) {
            mine(helper, player, MINE, Blocks.STONE);
        }
        int cost = tool(player).getDamage() - before;
        check(cost > mined + 5, "garishly bonus drops cost nothing: " + cost + " damage for " + mined + " blocks");
        helper.succeed();
    }

    /** REMOVE_BLOCK: melting turns about 2.5% of mined stone into lava (ignitz) */
    @GameTest(template = PLATFORM)
    public static void meltingMakesLava(GameTestHelper helper) {
        FakePlayer player = holder(helper, "melting", pickaxe("ignitz"));
        int lava = 0;
        for (int i = 0; i < 400 && !tool(player).isBroken(); i++) {
            mine(helper, player, MINE, Blocks.STONE);
            if (helper.getBlockState(MINE).is(Blocks.LAVA)) lava++;
        }
        helper.setBlock(MINE, Blocks.AIR);
        check(lava > 0 && lava < 40, "melting turned " + lava + "/400 stone into lava");
        helper.succeed();
    }

    /** BLOCK_BREAK: superheavy counts broken blocks and shows them in its name (solarium) */
    @GameTest(template = PLATFORM)
    public static void superheavyCounts(GameTestHelper helper) {
        FakePlayer player = holder(helper, "superheavy", pickaxe("solarium"));
        for (int i = 0; i < 5; i++) {
            mine(helper, player, MINE, Blocks.STONE);
        }
        ToolStack tool = tool(player);
        int broken = tool.getPersistentData().getInt(TaigaModifier.BROKEN_BLOCKS);
        check(broken == 5, "superheavy counted " + broken + " of 5 blocks");
        String name = displayName(helper, tool, "superheavy");
        check(name.contains("Broken Blocks: 5"), "superheavy name: " + name);
        helper.succeed();
    }

    /** BLOCK_BREAK + extra harvests: fracture breaks a line of blocks into the mined face (fractum) */
    @GameTest(template = PLATFORM)
    public static void fractureBreaksLine(GameTestHelper helper) {
        FakePlayer player = holder(helper, "fracture", pickaxe("fractum"));
        BlockPos top = new BlockPos(3, 4, 3);
        boolean fractured = false;
        // a player who never clicked a face counts as hitting the top, so the line goes down
        for (int attempt = 0; attempt < 10 && !fractured; attempt++) {
            for (int y = 1; y < 4; y++) {
                helper.setBlock(new BlockPos(3, y, 3), Blocks.STONE);
            }
            mine(helper, player, top, Blocks.STONE);
            fractured = helper.getBlockState(new BlockPos(3, 3, 3)).isAir();
        }
        check(fractured, "fracture never broke the block below in 10 tries");
        helper.succeed();
    }

    /** Block side: meteorite rock usually crumbles into its cobble instead of breaking */
    @GameTest(template = PLATFORM)
    public static void meteoriteCrumbles(GameTestHelper helper) {
        FakePlayer player = holder(helper, "meteorite", pickaxe("vibranium"));
        int cobble = 0;
        for (int i = 0; i < 100; i++) {
            mine(helper, player, MINE, TaigaBlocks.METEORITE_BLOCK.get());
            if (helper.getBlockState(MINE).is(TaigaBlocks.METEORITE_COBBLE_BLOCK.get())) cobble++;
        }
        helper.setBlock(MINE, Blocks.AIR);
        check(cobble > 55 && cobble < 95, "meteorite crumbled " + cobble + "/100 times, expected about 75");
        helper.succeed();
    }

    /** GENERAL_INTERACT + VOLATILE_DATA: berserk toggles on right click, costs durability and glints (adamant) */
    @GameTest(template = PLATFORM)
    public static void berserkToggles(GameTestHelper helper) {
        FakePlayer player = holder(helper, "berserk", pickaxe("adamant"));
        player.getMainHandItem().use(helper.getLevel(), player, InteractionHand.MAIN_HAND);
        ToolStack tool = tool(player);
        check(tool.getPersistentData().getBoolean(TaigaModifier.ACTIVE), "berserk not active after right click");
        check(tool.getVolatileData().getBoolean(IModifiable.SHINY) && player.getMainHandItem().hasFoil(), "active berserk does not glint");
        check(tool.getDamage() >= 10, "activating berserk cost " + tool.getDamage() + " durability, expected 10");
        player.getMainHandItem().use(helper.getLevel(), player, InteractionHand.MAIN_HAND);
        check(!tool(player).getPersistentData().getBoolean(TaigaModifier.ACTIVE), "berserk still active after second click");
        check(!player.getMainHandItem().hasFoil(), "inactive berserk still glints");
        helper.succeed();
    }

    /** INVENTORY_TICK + DISPLAY_NAME + GENERAL_INTERACT: whirl charges a radius while carried, then drains water (tritonite) */
    @GameTest(template = PLATFORM)
    public static void whirlChargesAndDrains(GameTestHelper helper) {
        // whirl ignores fake players while charging (no free charge from machines), so a zombie carries it
        Zombie zombie = spawn(helper, EntityType.ZOMBIE);
        ItemStack stack = pickaxe("tritonite");
        zombie.setItemSlot(EquipmentSlot.MAINHAND, stack);
        for (int i = 1; i <= 10; i++) {
            zombie.tickCount = i * 36; // whirl charges once every 36 ticks
            stack.inventoryTick(helper.getLevel(), zombie, 0, true);
        }
        zombie.discard();
        ToolStack tool = ToolStack.from(stack);
        float radius = tool.getPersistentData().getFloat(TaigaModifier.RADIUS);
        check(radius >= 1, "whirl radius after 10 charges: " + radius);
        check(stack.hasFoil(), "charged whirl does not glint");
        String name = displayName(helper, tool, "whirl");
        check(name.contains("Actual Radius"), "whirl name: " + name);

        FakePlayer player = holder(helper, "whirl", stack);
        BlockPos water = new BlockPos(3, 1, 2);
        helper.setBlock(water, Blocks.WATER);
        player.getMainHandItem().use(helper.getLevel(), player, InteractionHand.MAIN_HAND);
        check(!helper.getBlockState(water).is(Blocks.WATER), "whirl did not drain the water next to the player");
        helper.succeed();
    }

    /** Melee kills: souleater counts them and shows the count in its name (nihilite) */
    @GameTest(template = PLATFORM)
    public static void souleaterCountsKills(GameTestHelper helper) {
        FakePlayer player = holder(helper, "souleater", pickaxe("nihilite"));
        for (int i = 0; i < 3; i++) {
            kill(player, spawn(helper, EntityType.ZOMBIE));
        }
        ToolStack tool = tool(player);
        int kills = tool.getPersistentData().getInt(TaigaModifier.KILLCOUNT);
        check(kills == 3, "souleater counted " + kills + " of 3 kills");
        check(tool.getPersistentData().getFloat(TaigaModifier.BONUS) > 0, "souleater gained no bonus");
        String name = displayName(helper, tool, "souleater");
        check(name.contains("Killed: 3"), "souleater name: " + name);
        helper.succeed();
    }

    /** Melee kills: congenial binds to the first kind of mob it kills (valyrium) */
    @GameTest(template = PLATFORM)
    public static void congenialBinds(GameTestHelper helper) {
        FakePlayer player = holder(helper, "congenial", pickaxe("valyrium"));
        kill(player, spawn(helper, EntityType.PIG));
        ToolStack tool = tool(player);
        String bound = tool.getPersistentData().getString(TaigaModifier.NAME);
        check(bound.equals("Pig"), "congenial bound to '" + bound + "'");
        String name = displayName(helper, tool, "congenial");
        check(name.contains("Bound to: Pig"), "congenial name: " + name);
        helper.succeed();
    }

    /** Forge death event + GENERAL_INTERACT: catcher captures a killed mob and releases it on right click (prometheum) */
    @GameTest(template = PLATFORM)
    public static void catcherCapturesAndReleases(GameTestHelper helper) {
        FakePlayer player = holder(helper, "catcher", pickaxe("prometheum"));
        Chicken chicken = spawn(helper, EntityType.CHICKEN);
        kill(player, chicken);
        ToolStack tool = tool(player);
        check(chicken.isRemoved() && tool.getPersistentData().contains(TaigaModifier.CAPTURED), "catcher did not capture the chicken");
        check(player.getMainHandItem().hasFoil(), "catcher holding a mob does not glint");
        check(displayName(helper, tool, "catcher").contains("Captured: Chicken"), "catcher name: " + displayName(helper, tool, "catcher"));

        AABB area = new AABB(player.blockPosition()).inflate(8);
        int before = helper.getLevel().getEntities(EntityType.CHICKEN, area, e -> true).size();
        player.getMainHandItem().use(helper.getLevel(), player, InteractionHand.MAIN_HAND);
        int after = helper.getLevel().getEntities(EntityType.CHICKEN, area, e -> true).size();
        check(after == before + 1, "catcher released " + (after - before) + " chickens, expected 1");
        check(!tool(player).getPersistentData().contains(TaigaModifier.CAPTURED), "catcher still holds a mob after releasing it");
        helper.getLevel().getEntities(EntityType.CHICKEN, area, e -> true).forEach(Chicken::discard);
        helper.succeed();
    }
}
