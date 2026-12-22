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

/**
 * Clean, responsive Badlion-style title screen.
 * Avoids the oversized logo and decorative overlays that obscured the buttons.
 */
public class BadlionMainMenu extends GuiScreen {
    private static final int WHITE = 0xFFFFFFFF;
    private static final ResourceLocation MENU_BACKGROUND =
            new ResourceLocation("badlionremake", "textures/gui/Background.png");
    private static final ResourceLocation BUTTON =
            new ResourceLocation("badlionremake", "textures/menu/home/regular-button.png");
    private static final ResourceLocation BUTTON_HOVER =
            new ResourceLocation("badlionremake", "textures/menu/home/hoverstate-button.png");
    private static final ResourceLocation SINGLEPLAYER_ICON =
            new ResourceLocation("badlionremake", "textures/menu/home/singleplayer-icon.png");
    private static final ResourceLocation MULTIPLAYER_ICON =
            new ResourceLocation("badlionremake", "textures/menu/home/multiplayer-icon.png");

    private int menuX;
    private int menuY;
    private int menuWidth;
    private int halfWidth;

    @Override
    public void initGui() {
        buttonList.clear();

        menuWidth = Math.min(432, width - 40);
        halfWidth = (menuWidth - 12) / 2;
        menuX = (width - menuWidth) / 2;

        // Keep the complete menu centered and inside the available screen area.
        int totalHeight = 90 + 12 + 90 + 18 + 48;
        menuY = Math.max(24, (height - totalHeight) / 2 + 12);

        buttonList.add(new BadlionButton(0, menuX, menuY, menuWidth, 90,
                I18n.format("menu.singleplayer"), SINGLEPLAYER_ICON));
        buttonList.add(new BadlionButton(1, menuX, menuY + 102, menuWidth, 90,
                I18n.format("menu.multiplayer"), MULTIPLAYER_ICON));
        buttonList.add(new BadlionButton(2, menuX, menuY + 210, halfWidth, 48, "BLC Options"));
        buttonList.add(new BadlionButton(3, menuX + halfWidth + 12, menuY + 210,
                halfWidth, 48, "Cosmetics"));
    }

    @Override
    protected void actionPerformed(GuiButton button) throws IOException {
        switch (button.id) {
            case 0:
                mc.displayGuiScreen(new GuiSelectWorld(this));
                break;
            case 1:
                mc.displayGuiScreen(new GuiMultiplayer(this));
                break;
            case 2:
            case 3:
                mc.displayGuiScreen(new ModuleMenu());
                break;
            default:
                break;
        }
    }

    private static class BadlionButton extends GuiButton {
        private final ResourceLocation icon;

        BadlionButton(int id, int x, int y, int width, int height, String text) {
            this(id, x, y, width, height, text, null);
        }

        BadlionButton(int id, int x, int y, int width, int height,
                      String text, ResourceLocation icon) {
            super(id, x, y, width, height, text);
            this.icon = icon;
        }

        @Override
        public void drawButton(Minecraft minecraft, int mouseX, int mouseY) {
            if (!visible) return;

            boolean hovered = mouseX >= xPosition && mouseY >= yPosition
                    && mouseX < xPosition + width && mouseY < yPosition + height;
            minecraft.getTextureManager().bindTexture(hovered ? BUTTON_HOVER : BUTTON);
            Gui.drawModalRectWithCustomSizedTexture(xPosition, yPosition, 0, 0,
                    width, height, 400, 100);

            int textWidth = minecraft.fontRendererObj.getStringWidth(displayString);
            int iconSpace = icon == null ? 0 : 38;
            int textX = xPosition + iconSpace + (width - iconSpace - textWidth) / 2;

            if (icon != null) {
                minecraft.getTextureManager().bindTexture(icon);
                Gui.drawModalRectWithCustomSizedTexture(xPosition + 18,
                        yPosition + (height - 28) / 2, 0, 0, 28, 28, 32, 32);
            }

            minecraft.fontRendererObj.drawStringWithShadow(displayString, textX,
                    yPosition + (height - 8) / 2, enabled ? WHITE : 0xFF999999);
        }
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        mc.getTextureManager().bindTexture(MENU_BACKGROUND);
        Gui.drawModalRectWithCustomSizedTexture(0, 0, 0, 0,
                width, height, 240, 210);
        drawRect(0, 0, width, height, 0x18000000);

        // Simple title instead of stretching the unrelated full-size logo image.
        drawCenteredString(fontRendererObj, "BADLION CLIENT",
                width / 2, Math.max(12, menuY - 30), WHITE);
        drawCenteredString(fontRendererObj, "1.8.9",
                width / 2, Math.max(24, menuY - 17), 0xFFCCCCCC);

        super.drawScreen(mouseX, mouseY, partialTicks);
        drawString(fontRendererObj, "Logged in as " + mc.getSession().getUsername(),
                8, height - 16, 0xFFE0E0E0);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
