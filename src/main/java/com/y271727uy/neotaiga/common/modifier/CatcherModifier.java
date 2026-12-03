package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.ChatFormatting;
import net.minecraft.core.BlockPos;
import net.minecraft.core.RegistryAccess;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.ClipContext;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.HitResult;
import net.minecraft.world.phys.Vec3;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingDeathEvent;
import slimeknights.tconstruct.library.modifiers.ModifierEntry;
import slimeknights.tconstruct.library.modifiers.ModifierHooks;
import slimeknights.tconstruct.library.modifiers.hook.build.VolatileDataModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.display.DisplayNameModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.interaction.GeneralInteractionModifierHook;
import slimeknights.tconstruct.library.modifiers.hook.interaction.InteractionSource;
import slimeknights.tconstruct.library.module.ModuleHookMap.Builder;
import slimeknights.tconstruct.library.tools.helper.ToolDamageUtil;
import slimeknights.tconstruct.library.tools.item.IModifiable;
import slimeknights.tconstruct.library.tools.nbt.IToolContext;
import slimeknights.tconstruct.library.tools.nbt.IToolStackView;
import slimeknights.tconstruct.library.tools.nbt.ModDataNBT;
import slimeknights.tconstruct.library.tools.nbt.ToolDataNBT;
import slimeknights.tconstruct.library.tools.nbt.ToolStack;

import javax.annotation.Nullable;

/**
 * Killing a weak creature in melee may capture it inside the tool instead; right click releases it.
 * The capture has to cancel the death before loot drops, which only the Forge death event allows.
 * TAIGA 1.16.5 stored the entity id, which is invalid once the entity is gone, so the entity NBT is stored instead.
 */
public class CatcherModifier extends TaigaModifier implements GeneralInteractionModifierHook, VolatileDataModifierHook, DisplayNameModifierHook {
    private static final int CHANCE = 3;
    private static final float COST_MULTIPLIER = 0.25f;

    public CatcherModifier() {
        MinecraftForge.EVENT_BUS.addListener(this::onLivingDeath);
    }

    @Override
    protected void registerHooks(Builder hookBuilder) {
        hookBuilder.addHook(this, ModifierHooks.GENERAL_INTERACT, ModifierHooks.VOLATILE_DATA, ModifierHooks.DISPLAY_NAME);
    }

    @Override
    public void addVolatileData(IToolContext context, ModifierEntry modifier, ToolDataNBT volatileData) {
        if (context.getPersistentData().contains(CAPTURED)) {
            volatileData.putBoolean(IModifiable.SHINY, true);
        }
    }

    private void onLivingDeath(LivingDeathEvent event) {
        LivingEntity target = event.getEntity();
        DamageSource source = event.getSource();
        // only melee kills made with the tool itself
        if (target.level().isClientSide || target instanceof Player || !(source.getEntity() instanceof Player player) || source.getDirectEntity() != player) {
            return;
        }
        ItemStack stack = player.getMainHandItem();
        if (!has(stack)) {
            return;
        }
        ToolStack tool = ToolStack.from(stack);
        ModDataNBT data = tool.getPersistentData();
        if (tool.isBroken() || data.contains(CAPTURED) || RAND.nextInt(Math.max((int) target.getMaxHealth(), 1)) > CHANCE) {
            return;
        }
        CompoundTag entityTag = new CompoundTag();
        if (!target.saveAsPassenger(entityTag)) {
            return;
        }
        // riders stay in the world when the target is discarded, so storing them would duplicate them on release;
        // a fresh UUID avoids a clash if the tool was copied (creative) and the same entity is released twice
        entityTag.remove("Passengers");
        entityTag.remove("UUID");
        event.setCanceled(true);
        data.put(CAPTURED, entityTag);
        data.putString(NAME, target.getDisplayName().getString());
        refresh(tool);
        player.playSound(SoundEvents.ENDERMAN_TELEPORT, 1.0F, 1.0F);
        target.discard();
    }

    @Override
    public InteractionResult onToolUse(IToolStackView tool, ModifierEntry modifier, Player player, InteractionHand hand, InteractionSource source) {
        if (source != InteractionSource.RIGHT_CLICK || tool.isBroken() || !tool.getPersistentData().contains(CAPTURED)) {
            return InteractionResult.PASS;
        }
        if (player.level() instanceof ServerLevel level) {
            release(tool, player, level, player.getItemInHand(hand));
        }
        return InteractionResult.sidedSuccess(player.level().isClientSide);
    }

    private void release(IToolStackView tool, Player player, ServerLevel level, ItemStack stack) {
        ModDataNBT data = tool.getPersistentData();
        Entity entity = EntityType.loadEntityRecursive(data.getCompound(CAPTURED), level, e -> e);
        if (entity != null) {
            Vec3 spawn = findSpawnPos(level, player);
            entity.moveTo(spawn.x, spawn.y, spawn.z, player.getYRot() + 180, 0);
            if (entity instanceof LivingEntity living) {
                living.setHealth(living.getMaxHealth());
                living.deathTime = 0;
            }
            if (!level.addFreshEntity(entity)) {
                return;
            }
            level.playSound(null, BlockPos.containing(spawn), SoundEvents.ENDERMAN_TELEPORT, SoundSource.AMBIENT, 1.0F, 1.0F);
            int cost = (int) (tool.getCurrentDurability() * COST_MULTIPLIER);
            if (cost > 0) {
                ToolDamageUtil.damage(tool, RAND.nextInt(cost), player, stack);
            }
        }
        // an entity that can no longer load (removed mod) is dropped from the tool
        data.remove(CAPTURED);
        data.remove(NAME);
        refresh(tool);
    }

    private static Vec3 findSpawnPos(Level level, Player player) {
        Vec3 eye = player.getEyePosition();
        Vec3 end = eye.add(player.getLookAngle().scale(5));
        BlockHitResult hit = level.clip(new ClipContext(eye, end, ClipContext.Block.COLLIDER, ClipContext.Fluid.NONE, player));
        if (hit.getType() == HitResult.Type.BLOCK) {
            return Vec3.atBottomCenterOf(hit.getBlockPos().relative(hit.getDirection()));
        }
        return end;
    }

    @Override
    public Component getDisplayName(IToolStackView tool, ModifierEntry entry, Component name, @Nullable RegistryAccess access) {
        if (tool.getPersistentData().contains(CAPTURED)) {
            return withSuffix(name, ChatFormatting.DARK_PURPLE, "catcher.captured", ChatFormatting.LIGHT_PURPLE, tool.getPersistentData().getString(NAME));
        }
        return name;
    }
}
