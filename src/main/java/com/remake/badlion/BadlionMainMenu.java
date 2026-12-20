package com.remake.badlion;

import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.GuiLanguage;
import net.minecraft.client.gui.GuiMultiplayer;
import net.minecraft.client.gui.GuiOptions;
import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiSelectWorld;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.renderer.ThreadDownloadImageData;
import net.minecraft.util.ResourceLocation;
import org.lwjgl.opengl.GL11;
import java.io.IOException;
import java.io.File;

/** Badlion-inspired title screen, styled after the supplied reference screenshot. */
public class BadlionMainMenu extends GuiScreen {
    private static final int PANEL = 0x66000000;
    private static final int BORDER = 0x887F8791;
    private static final int WHITE = 0xFFF5F5F5;
    private static final ResourceLocation BADLION_LOGO = new ResourceLocation("badlionremake", "badlion_official_logo");
    private static final String BADLION_LOGO_URL = "https://assets.badlion.net/site/assets/badlion-logo.png";
    private static boolean logoRequested = false;
    private int menuX, menuY, wide, half;

    @Override
    public void initGui() {
        buttonList.clear();
        wide = Math.min(432, width - 32);
        half = (wide - 15) / 2;
        menuX = width / 2 - wide / 2;
        menuY = Math.round(height * 0.372f);

        buttonList.add(new GuiButton(0, menuX, menuY, wide, 45, I18n.format("menu.singleplayer")));
        buttonList.add(new GuiButton(1, menuX, menuY + 60, wide, 45, I18n.format("menu.multiplayer")));
        buttonList.add(new GuiButton(2, menuX, menuY + 120, half, 45, "BLC Options"));
        buttonList.add(new GuiButton(3, menuX + half + 15, menuY + 120, half, 45, "Cosmetics"));
        buttonList.add(new GuiButton(4, menuX, menuY + 180, half, 45, I18n.format("menu.options")));
        buttonList.add(new GuiButton(5, menuX + half + 15, menuY + 180, half, 45, "Quit Game"));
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

    private void outlinedPanel(int x, int y, int w, int h) {
        drawRect(x, y, x + w, y + h, PANEL);
        drawHorizontalLine(x, x + w, y, BORDER);
        drawHorizontalLine(x, x + w, y + h, BORDER);
        drawVerticalLine(x, y, y + h, BORDER);
        drawVerticalLine(x + w, y, y + h, BORDER);
    }

    private void circle(float x, float y, float radius, int color) {
        GL11.glDisable(GL11.GL_TEXTURE_2D);
        GL11.glColor4f(((color >> 16) & 255) / 255f, ((color >> 8) & 255) / 255f,
                (color & 255) / 255f, ((color >>> 24) & 255) / 255f);
        GL11.glBegin(GL11.GL_TRIANGLE_FAN);
        GL11.glVertex2f(x, y);
        for (int i = 0; i <= 32; i++) {
            double a = Math.PI * 2 * i / 32.0;
            GL11.glVertex2f(x + (float)Math.cos(a) * radius, y + (float)Math.sin(a) * radius);
        }
        GL11.glEnd();
        GL11.glColor4f(1, 1, 1, 1);
        GL11.glEnable(GL11.GL_TEXTURE_2D);
    }

    private void drawOfficialLionLogo(int cx, int top) {
        if (!logoRequested) {
            logoRequested = true;
            mc.getTextureManager().loadTexture(BADLION_LOGO,
                    new ThreadDownloadImageData((File)null, BADLION_LOGO_URL, (ResourceLocation)null, null));
        }
        mc.getTextureManager().bindTexture(BADLION_LOGO);
        Gui.drawModalRectWithCustomSizedTexture(cx - 64, top, 0, 0, 128, 147, 128, 147);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawRect(0, 0, width, height, 0x22000000);

        int cx = width / 2;
        int logoTop = Math.max(12, Math.round(height * 0.073f));
        drawOfficialLionLogo(cx, logoTop);
        drawCenteredString(fontRendererObj, "BADLION CLIENT", cx, logoTop + 169, WHITE);

        // Small utility tiles along the upper-left, matching the reference's icon strip.
        String[] icons = {"⚒", "◉", "◎", "▤", "?"};
        for (int i = 0; i < icons.length; i++) {
            int x = 16 + i * 51;
            outlinedPanel(x, 16, 36, 36);
            drawCenteredString(fontRendererObj, icons[i], x + 18, 27, WHITE);
        }

        // Account selector in the upper-right.
        outlinedPanel(width - 260, 16, 244, 44);
        drawRect(width - 254, 20, width - 214, 56, 0xFF343943);
        drawString(fontRendererObj, mc.getSession().getUsername(), width - 202, 32, WHITE);
        drawString(fontRendererObj, "⌄", width - 31, 32, WHITE);

        super.drawScreen(mouseX, mouseY, partialTicks);

        // Store tile and version label.
        int sx = width - 190, sy = height - 147;
        outlinedPanel(sx, sy, 174, 112);
        drawCenteredString(fontRendererObj, "Badlion Store", sx + 87, sy + 14, WHITE);
        drawCenteredString(fontRendererObj, "🛒", sx + 87, sy + 48, WHITE);
        drawString(fontRendererObj, "Badlion Client 1.8.9", 22, height - 27, WHITE);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
