package com.remake.badlion;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

public class HudRenderer {
    private int leftClicks, rightClicks;
    private long leftTime, rightTime;
    @SubscribeEvent
    public void render(RenderGameOverlayEvent.Text event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null || mc.theWorld == null) return;
        ScaledResolution sr = new ScaledResolution(mc);
        int y = 4;
        if (BadlionRemake.SETTINGS.fps) { mc.fontRendererObj.drawString("FPS: " + Minecraft.getDebugFPS(), 4, y, 0xFFFFFF); y += 11; }
        if (BadlionRemake.SETTINGS.coords) {
            String s = String.format("XYZ: %.1f / %.1f / %.1f", mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ);
            mc.fontRendererObj.drawString(s, 4, y, 0xFFFFFF);
        }
        if (BadlionRemake.SETTINGS.keystrokes) {
            int x = sr.getScaledWidth() - 72, ky = sr.getScaledHeight() - 52;
            key(mc, x+24, ky, "W", Keyboard.isKeyDown(Keyboard.KEY_W));
            key(mc, x, ky+18, "A", Keyboard.isKeyDown(Keyboard.KEY_A));
            key(mc, x+24, ky+18, "S", Keyboard.isKeyDown(Keyboard.KEY_S));
            key(mc, x+48, ky+18, "D", Keyboard.isKeyDown(Keyboard.KEY_D));
            key(mc, x, ky+36, "LMB", Mouse.isButtonDown(0));
            key(mc, x+36, ky+36, "RMB", Mouse.isButtonDown(1));
        }
        if (BadlionRemake.SETTINGS.toggleSprint && Keyboard.isKeyDown(mc.gameSettings.keyBindSprint.getKeyCode())) mc.thePlayer.setSprinting(true);
    }
    private void key(Minecraft mc,int x,int y,String text,boolean down) {
        Gui.drawRect(x,y,x+32,y+16,down?0xCC268BCB:0xAA171B25);
        mc.fontRendererObj.drawString(text,x+16-mc.fontRendererObj.getStringWidth(text)/2,y+4,0xFFFFFF);
    }
}
