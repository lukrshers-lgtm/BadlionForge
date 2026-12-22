package com.remake.badlion;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiButton;
import java.io.IOException;

public class ModuleMenu extends GuiScreen {
    private final String[] names = {
            "FPS Display", "Coordinates", "Keystrokes", "CPS Display",
            "Toggle Sprint", "Hold C to Zoom", "Hide Scoreboard", "Custom Main Menu"
    };
    private boolean[] value;
    private int panelX, panelY;

    @Override
    public void initGui() {
        ModuleSettings s = BadlionRemake.SETTINGS;
        value = new boolean[] {s.fps, s.coords, s.keystrokes, s.cps,
                s.toggleSprint, s.zoom, s.hideScoreboard, s.customMainMenu};
        panelX = width / 2 - 150;
        panelY = height / 2 - 145;
        buttonList.clear();
        for (int i = 0; i < names.length; i++) {
            buttonList.add(new GuiButton(i, panelX + 18, panelY + 42 + i * 25, 264, 20, label(i)));
        }
        buttonList.add(new GuiButton(99, panelX + 18, panelY + 252, 264, 20, "Close"));
    }

    private String label(int i) {
        return names[i] + "  :  " + (value[i] ? "ON" : "OFF");
    }

    @Override
    protected void actionPerformed(GuiButton b) throws IOException {
        if (b.id == 99) {
            mc.displayGuiScreen(null);
            return;
        }
        if (b.id < 0 || b.id >= value.length) return;
        value[b.id] = !value[b.id];
        ModuleSettings s = BadlionRemake.SETTINGS;
        switch (b.id) {
            case 0: s.fps = value[0]; break;
            case 1: s.coords = value[1]; break;
            case 2: s.keystrokes = value[2]; break;
            case 3: s.cps = value[3]; break;
            case 4: s.toggleSprint = value[4]; break;
            case 5: s.zoom = value[5]; break;
            case 6: s.hideScoreboard = value[6]; break;
            case 7: s.customMainMenu = value[7]; break;
        }
        b.displayString = label(b.id);
    }

    @Override
    public void drawScreen(int mouseX, int mouseY, float partialTicks) {
        drawDefaultBackground();
        drawRect(panelX, panelY, panelX + 300, panelY + 280, 0xE8171B25);
        drawRect(panelX, panelY, panelX + 300, panelY + 3, 0xFF36A9E1);
        drawCenteredString(fontRendererObj, "BADLIONFORGE MODULES", width / 2, panelY + 16, 0xFFFFFFFF);
        super.drawScreen(mouseX, mouseY, partialTicks);
    }

    @Override
    public boolean doesGuiPauseGame() {
        return false;
    }
}
