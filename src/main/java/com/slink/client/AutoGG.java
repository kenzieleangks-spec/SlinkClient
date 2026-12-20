package com.slink.client;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.gui.hud.ChatHud;
import net.minecraft.client.gui.hud.ChatHudLine;

public class AutoGG {
    private static long lastSend = 0;
    private static int lastMsgCount = 0;
    private static int checkTimer = 0;

    public static void tick(MinecraftClient mc) {
        if (!SlinkConfig.autoGG || mc.player == null || mc.inGameHud == null) return;

        checkTimer++;
        if (checkTimer < 20) return; // cek 1x per detik
        checkTimer = 0;

        ChatHud chat = mc.inGameHud.getChatHud();
        var msgs = chat.getVisibleMessages();
        int count = msgs.size();
        if (count <= lastMsgCount) return;
        lastMsgCount = count;

        if (msgs.isEmpty()) return;
        ChatHudLine line = msgs.get(msgs.size() - 1);
        String last = line.content().getString().toLowerCase();

        String myName = mc.getSession().getUsername().toLowerCase();
        boolean killed = last.contains(myName) &&
                (last.contains("killed") || last.contains("slain") || last.contains("defeated"));

        if (killed) {
            long now = System.currentTimeMillis();
            if (now - lastSend > 3000) {
                lastSend = now;
                if (mc.player.networkHandler != null) {
                    mc.player.networkHandler.sendChatMessage("gg");
                }
            }
        }
    }
}
