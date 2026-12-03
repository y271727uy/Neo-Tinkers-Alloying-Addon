package com.y271727uy.neotaiga.common.util;

import com.y271727uy.neotaiga.NeoTaiga;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.level.Level;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.event.server.ServerStoppedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

import java.util.ArrayDeque;
import java.util.Queue;

/** Delays explosions to the next level tick, so chained tiberium explosions do not recurse */
@Mod.EventBusSubscriber(modid = NeoTaiga.MODID)
public final class ExplosionManager {
    private record Pending(ResourceKey<Level> dimension, BlockPos pos) {}

    private static final Queue<Pending> QUEUE = new ArrayDeque<>();

    private ExplosionManager() {}

    public static void addExplosion(Level level, BlockPos pos) {
        synchronized (QUEUE) {
            QUEUE.add(new Pending(level.dimension(), pos.immutable()));
        }
    }

    /** Pending positions belong to the world that queued them, so drop them when that world closes */
    @SubscribeEvent
    public static void onServerStopped(ServerStoppedEvent event) {
        synchronized (QUEUE) {
            QUEUE.clear();
        }
    }

    @SubscribeEvent
    public static void handleExplosions(TickEvent.LevelTickEvent event) {
        if (event.phase != TickEvent.Phase.START || !(event.level instanceof ServerLevel level)) {
            return;
        }
        Pending pending;
        synchronized (QUEUE) {
            pending = QUEUE.peek();
            if (pending == null || pending.dimension() != level.dimension()) {
                return;
            }
            QUEUE.poll();
        }
        BlockPos pos = pending.pos();
        if (level.random.nextBoolean()) {
            level.explode(null, pos.getX(), pos.getY(), pos.getZ(), level.random.nextFloat() * 2f + 1.5f, true, Level.ExplosionInteraction.BLOCK);
        } else {
            level.explode(null, pos.getX(), pos.getY() + 1 / 16f, pos.getZ(), 1.5f, true, Level.ExplosionInteraction.BLOCK);
        }
    }
}
