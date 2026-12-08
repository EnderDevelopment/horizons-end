package com.enderdevelopment.distancehorizon;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientLifecycleEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;

public final class DistanceHorizonClient implements ModInitializer, ClientModInitializer {
    private static final int HORIZON_DISTANCE = 32;

    @Override
    public void onInitialize() {
    }

    @Override
    public void onInitializeClient() {
        ClientLifecycleEvents.CLIENT_STARTED.register(this::applyHorizon);
        ClientTickEvents.END_CLIENT_TICK.register(this::applyWhenWorldChanges);
    }

    private void applyHorizon(Minecraft client) {
        if (client.level != null && client.options.renderDistance().get() != HORIZON_DISTANCE) {
            client.options.renderDistance().set(HORIZON_DISTANCE);
        }
    }

    private void applyWhenWorldChanges(Minecraft client) {
        if (client.level != null && client.options.renderDistance().get() < HORIZON_DISTANCE) {
            client.options.renderDistance().set(HORIZON_DISTANCE);
        }
    }
}
