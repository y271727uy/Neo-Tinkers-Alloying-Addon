package com.y271727uy.neotaiga.common.modifier;

import net.minecraft.world.entity.player.Player;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.entity.living.LivingExperienceDropEvent;

/** 80% chance to remove mob experience, otherwise doubles to quadruples it */
public class DissolvingModifier extends TaigaModifier {
    public DissolvingModifier() {
        MinecraftForge.EVENT_BUS.addListener(this::onExpDrop);
    }

    private void onExpDrop(LivingExperienceDropEvent event) {
        Player player = event.getAttackingPlayer();
        if (event.getEntity().level().isClientSide || player == null || !has(player.getMainHandItem())) {
            return;
        }
        if (RAND.nextFloat() <= 0.8f) {
            event.setDroppedExperience(0);
        } else {
            event.setDroppedExperience(event.getDroppedExperience() * (RAND.nextInt(3) + 2));
        }
    }
}
