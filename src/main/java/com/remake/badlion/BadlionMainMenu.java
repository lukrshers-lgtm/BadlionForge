package com.remake.badlion;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.client.resources.I18n;
import net.minecraft.util.ResourceLocation;
import java.io.IOException;

/** Badlion-inspired title screen using the supplied Badlion UI textures. */
public class BadlionMainMenu extends GuiScreen {
    private static final int PANEL = 0x66000000;
    private static final int BORDER = 0x887F8791;
    private static final int WHITE = 0xFFF5F5F5;
    private static final ResourceLocation MENU_BACKGROUND =
            new ResourceLocation("badlionremake", "textures/gui/Background.png");
    private static final ResourceLocation BADLION_LOGO =
            new ResourceLocation("badlionremake", "textures/gui/badlion-client-logo.png");
    private static final ResourceLocation BUTTON =
            new ResourceLocation("badlionremake", "textures/menu/home/regular-button.png");
    private static final ResourceLocation BUTTON_HOVER =
            new ResourceLocation("badlionremake", "textures/menu/home/hoverstate-button.png");
    private static final ResourceLocation SINGLEPLAYER_ICON =
            new ResourceLocation("badlionremake", "textures/menu/home/singleplayer-icon.png");
    private static final ResourceLocation MULTIPLAYER_ICON =
            new ResourceLocation("badlionremake", "textures/menu/home/multiplayer-icon.png");
    private int menuX, menuY, wide, half;

    @Override
    public void initGui() {
        buttonList.clear();
        wide = Math.min(432, width - 32);
        half = (wide - 15) / 2;
        menuX = width / 2 - wide / 2;
        menuY = Math.round(height * 0.372f);

        buttonList.add(new BadlionButton(0, menuX, menuY, wide, 45, I18n.format("menu.singleplayer"), SINGLEPLAYER_ICON));
        buttonList.add(new BadlionButton(1, menuX, menuY + 60, wide, 45, I18n.format("menu.multiplayer"), MULTIPLAYER_ICON));
        buttonList.add(new BadlionButton(2, menuX, menuY + 120, half, 45, "BLC Options"));
        buttonList.add(new BadlionButton(3, menuX + half + 15, menuY + 120, half, 45, "Cosmetics"));
        buttonList.add(new BadlionButton(4, menuX, menuY + 180, half, 45, I18n.format("menu.options")));
        buttonList.add(new BadlionButton(5, menuX + half + 15, menuY + 180, half, 45, "Quit Game"));
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        switch (button.id) {
            case 0: mc.displayGuiScreen(new GuiSelectWorld(this)); break;
            case 1: mc.displayGuiScreen(new GuiMultiplayer(this)); break;
            case 2: mc.displayGuiScreen(new ModuleMenu()); break;
            case 3: mc.displayGuiScreen(new ModuleMenu()); break;
            case 4: mc.displayGuiScreen(new GuiOptions(this, mc.gameSettings)); break;
            case 5: mc.shutdown(); break;
        }
    }

    private static class BadlionButton extends GuiButton {
        private final ResourceLocation icon;

        BadlionButton(int id, int x, int y, int width, int height, String text) {
            this(id, x, y, width, height, text, null);
        }

        BadlionButton(int id, int x, int y, int width, int height, String text, ResourceLocation icon) {
            super(id, x, y, width, height, text);
            this.icon = icon;
        }

        @Override
        public void drawButton(Minecraft minecraft, int mouseX, int mouseY) {
            if (!visible) return;
            boolean over = mouseX >= xPosition && mouseY >= yPosition
                    && mouseX < xPosition + width && mouseY < yPosition + height;
            minecraft.getTextureManager().bindTexture(over ? BUTTON_HOVER : BUTTON);
            Gui.drawModalRectWithCustomSizedTexture(xPosition, yPosition, 0, 0,
                    width, height, 400, 100);
            int color = enabled ? 0xFFFFFFFF : 0xFF999999;
            int textX = xPosition + width / 2 - minecraft.fontRendererObj.getStringWidth(displayString) / 2;
            if (icon != null) {
                minecraft.getTextureManager().bindTexture(icon);
                Gui.drawModalRectWithCustomSizedTexture(xPosition + 13, yPosition + 10,
                        0, 0, 24, 24, 32, 32);
                textX += 12;
            }
            minecraft.fontRendererObj.drawStringWithShadow(displayString, textX,
                    yPosition + (height - 8) / 2, color);
        }
    }

    private void outlinedPanel(int x, int y, int w, int h) {
        drawRect(x, y, x + w, y + h, PANEL);
        drawHorizontalLine(x, x + w, y, BORDER);
        drawHorizontalLine(x, x + w, y + h, BORDER);
        drawVerticalLine(x, y, y + h, BORDER);
        drawVerticalLine(x + w, y, y + h, BORDER);
    }

    private void drawOfficialLionLogo(int cx, int top) {
        mc.getTextureManager().bindTexture(BADLION_LOGO);
        Gui.drawModalRectWithCustomSizedTexture(cx - 130, top, 0, 0, 260, 140, 260, 140);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        mc.getTextureManager().bindTexture(MENU_BACKGROUND);
        Gui.drawModalRectWithCustomSizedTexture(0, 0, 0, 0, width, height, 240, 210);
        drawRect(0, 0, width, height, 0x22000000);

        int cx = width / 2;
        int logoTop = Math.max(12, Math.round(height * 0.073f));
        drawOfficialLionLogo(cx, logoTop);

        String[] icons = {"⚒", "◉", "◎", "▤", "?"};
        for (int i = 0; i < icons.length; i++) {
            int x = 16 + i * 51;
            outlinedPanel(x, 16, 36, 36);
            drawCenteredString(fontRendererObj, icons[i], x + 18, 27, WHITE);
        }

        outlinedPanel(width - 260, 16, 244, 44);
        drawRect(width - 254, 20, width - 214, 56, 0xFF343943);
        drawString(fontRendererObj, mc.getSession().getUsername(), width - 202, 32, WHITE);
        drawString(fontRendererObj, "⌄", width - 31, 32, WHITE);

        super.drawScreen(mouseX, mouseY, partialTicks);

        int sx = width - 190, sy = height - 147;
        outlinedPanel(sx, sy, 174, 112);
        drawCenteredString(fontRendererObj, "Badlion Store", sx + 87, sy + 14, WHITE);
        drawString(fontRendererObj, "Badlion Client 1.8.9", 22, height - 27, WHITE);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
