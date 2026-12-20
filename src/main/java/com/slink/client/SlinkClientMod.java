package com.slink.client;

import com.slink.client.gui.SlinkGui;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.CloudRenderMode;
import net.minecraft.client.option.GraphicsMode;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.option.ParticlesMode;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class SlinkClientMod implements ClientModInitializer {
    public static KeyBinding openGuiKey;
    private static int potatoCooldown = 0;

    @Override
    public void onInitializeClient() {
        SlinkHud.register();

        openGuiKey = KeyBindingHelper.registerKeyBinding(new KeyBinding(
            "key.slinkclient.gui",
            InputUtil.Type.KEYSYM,
            GLFW.GLFW_KEY_RIGHT_SHIFT,
            "category.slinkclient"
        ));

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            while (openGuiKey.wasPressed()) {
                if (client.currentScreen == null) {
                    client.setScreen(new SlinkGui());
                }
            }

            if (client.player == null || client.world == null || client.options == null) return;

            // Auto Sprint
            if (SlinkConfig.autoSprint) {
                if (client.options.forwardKey.isPressed() && !client.player.isSneaking()) {
                    client.player.setSprinting(true);
                }
            }

            // DeathInfo
            DeathInfo.tick(client);

            // Auto GG
            if (SlinkConfig.autoGG) {
                AutoGG.tick(client);
            }

            // Potato Mode (FPS Boost otomatis)
            if (SlinkConfig.potatoMode) {
                if (potatoCooldown <= 0) {
                    potatoCooldown = 40; // cek tiap 2 detik
                    int fps = client.getCurrentFps();

                    if (fps < 45) {
                        // Turunin beban biar nggak ngefrezee
                        client.options.getParticles().setValue(ParticlesMode.MINIMAL);
                        client.options.getClouds().setValue(CloudRenderMode.OFF);
                        client.options.getGraphicsMode().setValue(GraphicsMode.FAST);
                    } else {
                        // Balikin normal kalau FPS udah aman
                        client.options.getParticles().setValue(ParticlesMode.DECREASED);
                        client.options.getClouds().setValue(CloudRenderMode.FAST);
                        client.options.getGraphicsMode().setValue(GraphicsMode.FANCY);
                    }
                } else {
                    potatoCooldown--;
                }
            }
        });

        System.out.println("[SlinkClient] Loaded! FPS Boost aktif.");
    }
}
