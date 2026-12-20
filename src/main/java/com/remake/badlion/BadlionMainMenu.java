package com.remake.badlion;

import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiLanguage;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;
import java.io.IOException;

/** Original Badlion-inspired title screen for Minecraft 1.8.9. */
public class BadlionMainMenu extends GuiScreen {
    private static final int ACCENT = 0xFFEF3434;
    private static final ResourceLocation PANORAMA =
            new ResourceLocation("textures/gui/title/background/panorama_0.png");

    @Override
    public void initGui() {
        buttonList.clear();
        int center = width / 2;
        int y = height / 2 - 8;
        int buttonWidth = Math.min(190, width / 3);
        int x = center - buttonWidth / 2;

        buttonList.add(new GuiButton(0, x, y, buttonWidth, 25, I18n.format("menu.singleplayer")));
        buttonList.add(new GuiButton(1, x, y + 31, buttonWidth, 25, I18n.format("menu.multiplayer")));
        buttonList.add(new GuiButton(2, x, y + 62, buttonWidth, 25, I18n.format("menu.options")));
        buttonList.add(new GuiButton(3, x, y + 93, buttonWidth, 25, I18n.format("menu.quit")));
        buttonList.add(new GuiButton(4, width - 28, 8, 20, 20, "…"));
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        switch (button.id) {
            case 0: mc.displayGuiScreen(new GuiSelectWorld(this)); break;
            case 1: mc.displayGuiScreen(new GuiMultiplayer(this)); break;
            case 2: mc.displayGuiScreen(new GuiOptions(this, mc.gameSettings)); break;
            case 3: mc.shutdown(); break;
            case 4: mc.displayGuiScreen(new GuiLanguage(this, mc.gameSettings, mc.getLanguageManager())); break;
            default: break;
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();

        // Dark translucent center panel and restrained red brand accents.
        int panelWidth = Math.min(330, width - 24);
        int left = width / 2 - panelWidth / 2;
        int top = height / 2 - 111;
        drawRect(0, 0, width, height, 0x55000000);
        drawRect(left, top, left + panelWidth, top + 238, 0xC9101218);
        drawRect(left, top, left + panelWidth, top + 3, ACCENT);
        drawRect(left + 18, top + 48, left + panelWidth - 18, top + 49, 0x55FFFFFF);

        // Original crest mark: a simple red shield with a bold B monogram.
        int cx = width / 2;
        drawRect(cx - 23, top + 13, cx + 23, top + 43, ACCENT);
        drawRect(cx - 18, top + 18, cx + 18, top + 38, 0xFF171A22);
        drawCenteredString(fontRendererObj, "B", cx, top + 23, 0xFFFFFFFF);
        drawCenteredString(fontRendererObj, "BADLION", cx, top + 57, 0xFFFFFFFF);
        drawCenteredString(fontRendererObj, "FORGE EDITION  •  1.8.9", cx, top + 72, 0xFFB7BBC5);

        super.drawScreen(mouseX, mouseY, partialTicks);
        drawString(fontRendererObj, "BadlionForge", 8, height - 18, 0xFFB9BBC2);
        drawString(fontRendererObj, "Original community remake", width - fontRendererObj.getStringWidth("Original community remake") - 8, height - 18, 0xFF777D89);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
