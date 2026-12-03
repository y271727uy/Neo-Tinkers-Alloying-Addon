package com.y271727uy.neotaiga.gametest;

import com.mojang.authlib.GameProfile;
import com.y271727uy.neotaiga.NeoTaiga;
import net.minecraft.core.BlockPos;
import net.minecraft.gametest.framework.GameTestAssertException;
import net.minecraft.gametest.framework.GameTestHelper;
import net.minecraft.network.chat.Component;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.Mob;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.common.util.FakePlayer;
import net.minecraftforge.common.util.FakePlayerFactory;
import slimeknights.tconstruct.library.materials.MaterialRegistry;
import slimeknights.tconstruct.library.materials.definition.MaterialId;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.tools.helper.ToolAttackUtil;
import slimeknights.tconstruct.library.tools.helper.ToolBuildHandler;
import slimeknights.tconstruct.library.tools.nbt.MaterialNBT;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;
import slimeknights.tconstruct.tools.TinkerTools;

import java.nio.charset.StandardCharsets;
import java.util.UUID;

/** Shared setup for the TAIGA game tests: real Tinkers tools, held by a fake server player */
final class TaigaTestUtil {
    /** The test structure: a 7x7 floor at y 0 with 4 blocks of air above it */
    static final String PLATFORM = "platform";
    /** Where blocks get mined, in the middle of the platform */
    static final BlockPos MINE = new BlockPos(3, 1, 3);

    private TaigaTestUtil() {}

    static void check(boolean ok, String message) {
        if (!ok) {
            throw new GameTestAssertException(message);
        }
    }

    /** A pickaxe made entirely of the given TAIGA material, built the way the tool station builds it */
    static ItemStack pickaxe(String material) {
        var mat = MaterialRegistry.getMaterial(new MaterialId(NeoTaiga.MODID, material));
        return ToolBuildHandler.buildItemFromMaterials(TinkerTools.pickaxe.get(), MaterialNBT.of(mat, mat, mat));
    }

    /**
     * A fake player of its own per test, standing on the platform and holding the stack.
     * Being a server player it mines through vanilla -> Forge -> Tinkers harvest logic like a real one.
     */
    static FakePlayer holder(GameTestHelper helper, String name, ItemStack stack) {
        String user = "taiga_" + name;
        GameProfile profile = new GameProfile(UUID.nameUUIDFromBytes(user.getBytes(StandardCharsets.UTF_8)), user);
        FakePlayer player = FakePlayerFactory.get(helper.getLevel(), profile);
        BlockPos stand = helper.absolutePos(new BlockPos(3, 1, 1));
        player.moveTo(stand.getX() + 0.5, stand.getY(), stand.getZ() + 0.5, 0, 0);
        player.getInventory().clearContent();
        player.setItemInHand(InteractionHand.MAIN_HAND, stack);
        return player;
    }

    static ToolStack tool(FakePlayer player) {
        return ToolStack.from(player.getMainHandItem());
    }

    /** Places the block at a relative position and mines it as the player would */
    static void mine(GameTestHelper helper, FakePlayer player, BlockPos relative, Block block) {
        helper.setBlock(relative, block);
        player.gameMode.destroyBlock(helper.absolutePos(relative));
    }

    static <T extends Mob> T spawn(GameTestHelper helper, EntityType<T> type) {
        T mob = helper.spawn(type, new BlockPos(3, 1, 4));
        mob.setNoAi(true);
        return mob;
    }

    /** A killing blow through Tinkers' melee logic */
    static void kill(FakePlayer player, LivingEntity target) {
        target.setHealth(0.01f);
        ToolAttackUtil.attackEntity(player.getMainHandItem(), player, target);
    }

    /** The modifier name as the tooltip shows it, DISPLAY_NAME hook included */
    static String displayName(GameTestHelper helper, ToolStack tool, String modifier) {
        for (ModifierEntry entry : tool.getModifierList()) {
            if (entry.getId().equals(NeoTaiga.id(modifier))) {
                Component name = entry.getModifier().getDisplayName(tool, entry, helper.getLevel().registryAccess());
                return name.getString();
            }
        }
        throw new GameTestAssertException(tool.getItem() + " has no modifier " + modifier);
    }
}
