package com.slink.client;

import com.slink.client.gui.SlinkGui;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.keybinding.v1.KeyBindingHelper;
import net.minecraft.client.option.KeyBinding;
import net.minecraft.client.util.InputUtil;
import org.lwjgl.glfw.GLFW;

public class SlinkClientMod implements ClientModInitializer {
    public static KeyBinding openGuiKey;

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

            if (client.player == null || client.world == null) return;

            // Auto Sprint
            if (SlinkConfig.autoSprint && client.options != null) {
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
        });

        System.out.println("[SlinkClient] Loaded!");
    }
}
