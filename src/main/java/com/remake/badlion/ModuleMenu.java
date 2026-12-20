package com.remake.badlion;

import net.minecraft.client.gui.GuiScreen;
import net.minecraft.client.gui.GuiButton;
import net.minecraft.client.gui.ScaledResolution;
import java.io.IOException;

public class ModuleMenu extends GuiScreen {
    private final String[] names = {"FPS Display", "Coordinates", "Keystrokes", "CPS Display", "Toggle Sprint", "Zoom", "Hide Scoreboard"};
    private boolean[] value;
    private int panelX, panelY;

    @Override public void initGui() {
        value = new boolean[] {BadlionRemake.SETTINGS.fps, BadlionRemake.SETTINGS.coords, BadlionRemake.SETTINGS.keystrokes, BadlionRemake.SETTINGS.cps, BadlionRemake.SETTINGS.toggleSprint, BadlionRemake.SETTINGS.zoom, BadlionRemake.SETTINGS.hideScoreboard};
        panelX = width / 2 - 150; panelY = height / 2 - 125;
        buttonList.clear();
        for (int i=0;i<names.length;i++) buttonList.add(new GuiButton(i, panelX+18, panelY+42+i*27, 264, 22, label(i)));
        buttonList.add(new GuiButton(99, panelX+18, panelY+244, 264, 22, "Close"));
    }
    private String label(int i) { return names[i] + "  :  " + (value[i] ? "ON" : "OFF"); }
    @Override protected void actionPerformed(GuiButton b) throws IOException {
        if (b.id == 99) { mc.displayGuiScreen(null); return; }
        if (b.id >= 0 && b.id < value.length) {
            value[b.id] = !value[b.id];
            switch(b.id) {
                case 0: BadlionRemake.SETTINGS.fps=value[0]; break;
                case 1: BadlionRemake.SETTINGS.coords=value[1]; break;
                case 2: BadlionRemake.SETTINGS.keystrokes=value[2]; break;
                case 3: BadlionRemake.SETTINGS.cps=value[3]; break;
                case 4: BadlionRemake.SETTINGS.toggleSprint=value[4]; break;
                case 5: BadlionRemake.SETTINGS.zoom=value[5]; break;
                case 6: BadlionRemake.SETTINGS.hideScoreboard=value[6]; break;
            }
            b.displayString = label(b.id);
        }
    }
    @Override public void drawScreen(int mouseX,int mouseY,float partialTicks) {
        drawDefaultBackground();
        drawRect(panelX,panelY,panelX+300,panelY+280,0xE8171B25);
        drawRect(panelX,panelY,panelX+300,panelY+3,0xFF36A9E1);
        drawCenteredString(fontRendererObj,"BADLION-STYLE CLIENT",width/2,panelY+16,0xFFFFFFFF);
        super.drawScreen(mouseX,mouseY,partialTicks);
    }
    @Override public boolean doesGuiPauseGame() { return false; }
}
