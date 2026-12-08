package com.example.smpqol;

import net.fabricmc.fabric.api.event.lifecycle.v1.ServerTickEvents;
import net.fabricmc.fabric.api.networking.v1.ServerPlayConnectionEvents;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerLevel;

import java.util.ArrayList;
import java.util.List;

public final class ModEvents {
    private ModEvents() {
    }

    public static void init() {
        ServerPlayConnectionEvents.JOIN.register((handler, sender, server) -> {
            String name = handler.getPlayer().getScoreboardName();
            for (var player : server.getPlayerList().getPlayers()) {
                player.sendSystemMessage(Component.literal("Welcome to the SMP, " + name + "!"));
            }
        });

        // Lightweight performance guard: unload-level sanity is handled by vanilla,
        // here we only log entity count once per minute to help spot lag sources.
        ServerTickEvents.END_SERVER_TICK.register(server -> {
            if (server.getTickCount() % 1200 == 0) {
                int entities = 0;
                for (var level : server.getAllLevels()) {
                    List<net.minecraft.world.entity.Entity> all = new ArrayList<>();
                    level.getEntities(net.minecraft.world.level.entity.EntityTypeTest.forClass(
                            net.minecraft.world.entity.Entity.class), e -> true, all);
                    entities += all.size();
                }
                if (entities > 10000) {
                    ModLog.warn("High entity count on server: " + entities
                            + " (check farms / mob spawning)");
                }
            }
        });
    }
}
