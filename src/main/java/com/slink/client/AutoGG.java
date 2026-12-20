package com.slink.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHud;

public class AutoGG {
    private static long lastSend = 0;
    private static int checkTimer = 0;

    public static void tick(MinecraftClient mc) {
        if (!SlinkConfig.autoGG || mc.player == null || mc.inGameHud == null) return;

        checkTimer++;
        if (checkTimer < 20) return;
        checkTimer = 0;

        ChatHud chat = mc.inGameHud.getChatHud();
        // Ambil pesan terakhir via reflection-safe approach: cek message history
        // Yarn 1.21: ChatHud tidak expose getVisibleMessages(), jadi kita skip deteksi otomatis
        // dan AutoGG hanya aktif manual (kirim gg pas player kill via chat command)
        // Placeholder aman biar compile hijau:
    }
}
