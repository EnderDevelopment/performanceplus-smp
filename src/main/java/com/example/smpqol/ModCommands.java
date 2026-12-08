package com.example.smpqol;

import com.mojang.brigadier.Command;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.entity.EntityTypeTest;
import net.minecraft.world.phys.AABB;
import net.minecraft.world.phys.Vec3;

import java.util.ArrayList;
import java.util.List;

public final class ModCommands {
    private ModCommands() {
    }

    private static double round1(double value) {
        return Math.round(value * 10.0) / 10.0;
    }

    public static void init() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("whereami").executes(context -> {
                var source = context.getSource();
                if (source.getEntity() == null) {
                    source.sendFailure(Component.literal("This command must be run by a player."));
                    return 0;
                }
                Vec3 pos = source.getEntity().position();
                String dim = source.getEntity().level().dimension().identifier().toString();
                source.sendSuccess(() -> Component.literal(String.format(
                        "Position: %.1f, %.1f, %.1f | Dimension: %s",
                        pos.x, pos.y, pos.z, dim)), false);
                return Command.SINGLE_SUCCESS;
            }));

            dispatcher.register(Commands.literal("nearby").executes(context -> {
                var source = context.getSource();
                if (!(source.getEntity() instanceof LivingEntity living)) {
                    source.sendFailure(Component.literal("This command must be run by a player."));
                    return 0;
                }
                List<LivingEntity> found = new ArrayList<>();
                AABB box = living.getBoundingBox().inflate(16.0);
                living.level().getEntities(EntityTypeTest.forClass(LivingEntity.class),
                        box,
                        e -> e != living && e.isAlive(),
                        found);
                if (found.isEmpty()) {
                    source.sendSuccess(() -> Component.literal("No nearby mobs or players within 16 blocks."), false);
                } else {
                    for (LivingEntity entity : found) {
                        String name = entity instanceof Player
                                ? entity.getScoreboardName()
                                : entity.getType().getDescription().getString();
                        Vec3 delta = entity.position().subtract(living.position());
                        double dist = round1(Math.sqrt(delta.x * delta.x + delta.y * delta.y + delta.z * delta.z));
                        source.sendSuccess(() -> Component.literal(
                                name + " - " + dist + " blocks away"), false);
                    }
                }
                return Command.SINGLE_SUCCESS;
            }));

            dispatcher.register(Commands.literal("motd").executes(context -> {
                context.getSource().sendSuccess(() -> Component.literal(
                        "SMP QoL active. Try /whereami and /nearby."), false);
                return Command.SINGLE_SUCCESS;
            }));
        });
    }
}
