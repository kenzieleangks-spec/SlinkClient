package com.slink.client.gui;

import com.slink.client.SlinkConfig;
import net.minecraft.client.gui.DrawContext;
import net.minecraft.client.gui.screen.Screen;
import net.minecraft.text.Text;

public class SlinkGui extends Screen {
    private static final String[] TABS = {
        "Style", "Utility", "Combat", "World", "Blocks", "Items", "Aim & Hand", "HUD", "General"
    };

    private static final String[] SKY_NAMES = {"Clear Blue", "Sunset Orange", "Night Purple", "Pink Dream"};
    private static final int[] SKY_COLORS = {0xFF00BFFF, 0xFFFF8C42, 0xFF6A0DAD, 0xFFFF69B4};

    private int selectedTab = 0;
    private int skyIdx = 0;

    // area sidebar
    private final int SIDEBAR_X = 6;
    private final int SIDEBAR_W = 98;
    private final int SIDEBAR_Y = 42;
    private final int TAB_H = 22;

    // area panel kanan
    private final int PANEL_X = 112;
    private final int PANEL_Y = 40;
    private final int CARD_H = 32;
    private final int CARD_GAP = 4;

    public SlinkGui() {
        super(Text.literal("SlinkClient"));
    }

    @Override
    public void render(DrawContext ctx, int mouseX, int mouseY, float delta) {
        // Background gelap ungu
        ctx.fill(0, 0, width, height, 0xEE1A1424);

        // Header
        ctx.fill(0, 0, width, 32, 0xFF120E1A);
        ctx.drawText(textRenderer, "✦ SlinkClient 1.0.0", 12, 11, 0xFFFF8C42, true);
        ctx.drawText(textRenderer, "Right Shift = Tutup", width - 135, 11, 0xFF888888, true);

        // Kotak search dummy
        int sx = width - 250, sy = 6, sw = 130, sh = 20;
        ctx.fill(sx, sy, sx + sw, sy + sh, 0xFF231B30);
        ctx.drawText(textRenderer, "Search...", sx + 6, sy + 6, 0xFF776688, false);

        // Sidebar kiri
        ctx.fill(0, 32, 108, height, 0xCC120E1A);
        int ty = SIDEBAR_Y;
        for (int i = 0; i < TABS.length; i++) {
            boolean active = i == selectedTab;
            int bg = active ? 0xFF4B2E5E : 0xFF1E1729;
            ctx.fill(SIDEBAR_X, ty, SIDEBAR_X + SIDEBAR_W, ty + 18, bg);
            ctx.drawText(textRenderer, TABS[i], SIDEBAR_X + 6, ty + 5,
                    active ? 0xFFFFB366 : 0xFFAAAAAA, false);
            ty += TAB_H;
        }

        // Footer kiri (Done)
        int doneY = height - 34;
        ctx.fill(SIDEBAR_X, doneY, SIDEBAR_X + SIDEBAR_W, doneY + 22, 0xFFE0762C);
        ctx.drawText(textRenderer, "✔ Done", SIDEBAR_X + 20, doneY + 7, 0xFFFFFFFF, true);

        // Panel kanan
        int pw = width - PANEL_X - 10;
        int ph = height - PANEL_Y - 14;
        ctx.fill(PANEL_X, PANEL_Y, PANEL_X + pw, PANEL_Y + ph, 0xCC171221);
        ctx.fill(PANEL_X, PANEL_Y, PANEL_X + pw, PANEL_Y + 1, 0xFF6B3D82);
        ctx.fill(PANEL_X, PANEL_Y + ph - 1, PANEL_X + pw, PANEL_Y + ph, 0xFF6B3D82);

        // Judul panel
        ctx.drawText(textRenderer, TABS[selectedTab], PANEL_X + 10, PANEL_Y + 6, 0xFFFFB366, true);

        // Isi kartu per tab
        drawTabContent(ctx, mouseX, mouseY);

        super.render(ctx, mouseX, mouseY, delta);
    }

    private void drawTabContent(DrawContext ctx, int mouseX, int mouseY) {
        int cardY = PANEL_Y + 22;

        switch (selectedTab) {
            case 0 -> { // Style
                cardY = drawCard(ctx, cardY, "Biome & Time HUD", "Tampilkan biome & jam di layar",
                        SlinkConfig.biomeHud, mouseX, mouseY);
                cardY = drawCard(ctx, cardY, "Pickup Toast", "Notifikasi item di pojok",
                        SlinkConfig.pickupToast, mouseX, mouseY);
                cardY = drawCard(ctx, cardY, "Custom Sky", "Ganti warna langit",
                        SlinkConfig.customSky, mouseX, mouseY);
                drawCycle(ctx, cardY, "Sky Preset", SKY_NAMES[skyIdx], mouseX, mouseY);
            }
            case 1 -> { // Utility
                cardY = drawCard(ctx, cardY, "Light Overlay", "Tampilkan level cahaya",
                        SlinkConfig.lightOverlay, mouseX, mouseY);
                cardY = drawCard(ctx, cardY, "DeathInfo", "Koordinat saat mati",
                        SlinkConfig.deathInfo, mouseX, mouseY);
            }
            case 2 -> { // Combat
                cardY = drawCard(ctx, cardY, "Auto Sprint", "Sprint otomatis",
                        SlinkConfig.autoSprint, mouseX, mouseY);
                cardY = drawCard(ctx, cardY, "Auto GG", "Kirim GG saat kill",
                        SlinkConfig.autoGG, mouseX, mouseY);
                cardY = drawCard(ctx, cardY, "Health Bar", "Bar HP di atas entitas",
                        SlinkConfig.healthBar, mouseX, mouseY);
            }
            case 3 -> { // World
                cardY = drawCard(ctx, cardY, "Fullbright", "Gamma maksimal",
                        SlinkConfig.fullbright, mouseX, mouseY);
                cardY = drawCard(ctx, cardY, "Custom Sky", "Langit custom",
                        SlinkConfig.customSky, mouseX, mouseY);
            }
            case 4 -> { // Blocks
                cardY = drawCard(ctx, cardY, "Block Outline", "Garis blok biru muda",
                        SlinkConfig.blockOutline, mouseX, mouseY);
            }
            case 5 -> { // Items
                cardY = drawCard(ctx, cardY, "Pickup Toast", "Toast item",
                        SlinkConfig.pickupToast, mouseX, mouseY);
            }
            case 6 -> { // Aim & Hand
                drawCard(ctx, cardY, "Custom Crosshair", "Crosshair cyan",
                        SlinkConfig.customCrosshair, mouseX, mouseY);
            }
            case 7 -> { // HUD
                cardY = drawCard(ctx, cardY, "Self Nametag F3", "Tampilkan nama kamu",
                        SlinkConfig.selfNametagF3, mouseX, mouseY);
                drawCard(ctx, cardY, "Potato Mode", "Kurangi partikel saat FPS drop",
                        SlinkConfig.potatoMode, mouseX, mouseY);
            }
            case 8 -> { // General
                drawCard(ctx, cardY, "Potato Mode", "Auto kurangi partikel",
                        SlinkConfig.potatoMode, mouseX, mouseY);
            }
        }
    }

    private int drawCard(DrawContext ctx, int y, String title, String desc, boolean value,
                         int mouseX, int mouseY) {
        int x = PANEL_X + 8;
        int w = width - x - 18;
        int h = CARD_H;
        boolean hovered = mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h;

        ctx.fill(x, y, x + w, y + h, hovered ? 0xCC2A1F3A : 0xCC20182E);
        ctx.fill(x, y, x + 1, y + h, 0xFF6B3D82);

        ctx.drawText(textRenderer, title, x + 8, y + 5, 0xFFFFFFFF, true);
        ctx.drawText(textRenderer, desc, x + 8, y + 17, 0xFF9988AA, false);

        int sw = 30, sh = 14;
        int sx = x + w - sw - 8;
        int sy = y + (h - sh) / 2;
        ctx.fill(sx, sy, sx + sw, sy + sh, value ? 0xFFE0762C : 0xFF3A2E50);
        int knobX = value ? sx + sw - 12 : sx + 2;
        ctx.fill(knobX, sy + 2, knobX + 10, sy + sh - 2, 0xFFFFFFFF);

        return y + h + CARD_GAP;
    }

    private void drawCycle(DrawContext ctx, int y, String title, String current,
                           int mouseX, int mouseY) {
        int x = PANEL_X + 8;
        int w = width - x - 18;
        int h = CARD_H;
        boolean hovered = mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + h;

        ctx.fill(x, y, x + w, y + h, hovered ? 0xCC2A1F3A : 0xCC20182E);
        ctx.fill(x, y, x + 1, y + h, 0xFF6B3D82);

        ctx.drawText(textRenderer, title, x + 8, y + 5, 0xFFFFFFFF, true);
        ctx.drawText(textRenderer, "Klik untuk ganti", x + 8, y + 17, 0xFF9988AA, false);

        int bx = x + w - 110, by = y + 7, bw = 100, bh = 18;
        ctx.fill(bx, by, bx + bw, by + bh, 0xFF2A1F3A);
        ctx.drawText(textRenderer, "< " + current + " >", bx + 8, by + 5, 0xFFFFB366, false);
    }

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        if (button != 0) return super.mouseClicked(mouseX, mouseY, button);

        // Klik Done
        int doneY = height - 34;
        if (mouseX >= SIDEBAR_X && mouseX <= SIDEBAR_X + SIDEBAR_W
                && mouseY >= doneY && mouseY <= doneY + 22) {
            close();
            return true;
        }

        // Klik tab sidebar
        int ty = SIDEBAR_Y;
        for (int i = 0; i < TABS.length; i++) {
            if (mouseX >= SIDEBAR_X && mouseX <= SIDEBAR_X + SIDEBAR_W
                    && mouseY >= ty && mouseY <= ty + 18) {
                selectedTab = i;
                return true;
            }
            ty += TAB_H;
        }

        // Klik kartu (sesuai tab)
        int x = PANEL_X + 8;
        int w = width - x - 18;
        int y = PANEL_Y + 22;

        for (int i = 0; i < 8; i++) {
            if (mouseX >= x && mouseX <= x + w && mouseY >= y && mouseY <= y + CARD_H) {
                handleCardClick(i);
                return true;
            }
            y += CARD_H + CARD_GAP;
            if (y > height - 30) break;
        }

        return super.mouseClicked(mouseX, mouseY, button);
    }

    private void handleCardClick(int idx) {
        switch (selectedTab) {
            case 0 -> { // Style
                if (idx == 0) SlinkConfig.biomeHud = !SlinkConfig.biomeHud;
                else if (idx == 1) SlinkConfig.pickupToast = !SlinkConfig.pickupToast;
                else if (idx == 2) SlinkConfig.customSky = !SlinkConfig.customSky;
                else if (idx == 3) {
                    skyIdx = (skyIdx + 1) % SKY_NAMES.length;
                    SlinkConfig.skyColor = SKY_COLORS[skyIdx];
                }
            }
            case 1 -> { // Utility
                if (idx == 0) SlinkConfig.lightOverlay = !SlinkConfig.lightOverlay;
                else if (idx == 1) SlinkConfig.deathInfo = !SlinkConfig.deathInfo;
            }
            case 2 -> { // Combat
                if (idx == 0) SlinkConfig.autoSprint = !SlinkConfig.autoSprint;
                else if (idx == 1) SlinkConfig.autoGG = !SlinkConfig.autoGG;
                else if (idx == 2) SlinkConfig.healthBar = !SlinkConfig.healthBar;
            }
            case 3 -> { // World
                if (idx == 0) SlinkConfig.fullbright = !SlinkConfig.fullbright;
                else if (idx == 1) SlinkConfig.customSky = !SlinkConfig.customSky;
            }
            case 4 -> { // Blocks
                if (idx == 0) SlinkConfig.blockOutline = !SlinkConfig.blockOutline;
            }
            case 5 -> { // Items
                if (idx == 0) SlinkConfig.pickupToast = !SlinkConfig.pickupToast;
            }
            case 6 -> { // Aim & Hand
                if (idx == 0) SlinkConfig.customCrosshair = !SlinkConfig.customCrosshair;
            }
            case 7 -> { // HUD
                if (idx == 0) SlinkConfig.selfNametagF3 = !SlinkConfig.selfNametagF3;
                else if (idx == 1) SlinkConfig.potatoMode = !SlinkConfig.potatoMode;
            }
            case 8 -> { // General
                if (idx == 0) SlinkConfig.potatoMode = !SlinkConfig.potatoMode;
            }
        }
    }

    @Override
    public boolean shouldPause() {
        return false;
    }
}
