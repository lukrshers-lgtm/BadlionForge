package com.remake.badlion;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Gui;
import net.minecraft.client.gui.ScaledResolution;
import net.minecraftforge.client.event.FOVUpdateEvent;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.TickEvent;
import org.lwjgl.input.Keyboard;
import org.lwjgl.input.Mouse;

import java.util.ArrayDeque;
import java.util.Deque;

public class HudRenderer {
    private final Deque<Long> leftClicks = new ArrayDeque<Long>();
    private final Deque<Long> rightClicks = new ArrayDeque<Long>();
    private boolean sprintWasPressed;

    @SubscribeEvent
    public void onMouse(net.minecraftforge.client.event.MouseEvent event) {
        if (event.button < 0 || !event.buttonstate) return;
        long now = System.currentTimeMillis();
        if (event.button == 0) leftClicks.addLast(now);
        if (event.button == 1) rightClicks.addLast(now);
    }

    private int cps(Deque<Long> clicks, long now) {
        while (!clicks.isEmpty() && now - clicks.peekFirst() > 1000L) clicks.removeFirst();
        return clicks.size();
    }

    @SubscribeEvent
    public void onFov(FOVUpdateEvent event) {
        if (BadlionRemake.SETTINGS.zoom && BadlionRemake.zoomKey != null
                && BadlionRemake.zoomKey.isKeyDown()) {
            event.newfov = event.newfov * 0.25F;
        }
    }

    @SubscribeEvent
    public void onOverlay(RenderGameOverlayEvent.Pre event) {
        if (event.type == RenderGameOverlayEvent.ElementType.SCOREBOARD
                && BadlionRemake.SETTINGS.hideScoreboard) {
            event.setCanceled(true);
        }
    }

    @SubscribeEvent
    public void onTick(TickEvent.ClientTickEvent event) {
        if (event.phase != TickEvent.Phase.END) return;
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null) return;
        if (BadlionRemake.SETTINGS.toggleSprint) {
            boolean pressed = mc.gameSettings.keyBindSprint.isKeyDown();
            if (pressed && !sprintWasPressed) mc.thePlayer.setSprinting(!mc.thePlayer.isSprinting());
            sprintWasPressed = pressed;
        } else {
            sprintWasPressed = false;
        }
    }

    @SubscribeEvent
    public void render(RenderGameOverlayEvent.Text event) {
        Minecraft mc = Minecraft.getMinecraft();
        if (mc.thePlayer == null || mc.theWorld == null) return;
        ScaledResolution sr = new ScaledResolution(mc);
        int y = 4;
        if (BadlionRemake.SETTINGS.fps) {
            mc.fontRendererObj.drawString("FPS: " + Minecraft.getDebugFPS(), 4, y, 0xFFFFFF);
            y += 11;
        }
        if (BadlionRemake.SETTINGS.coords) {
            String s = String.format("XYZ: %.1f / %.1f / %.1f",
                    mc.thePlayer.posX, mc.thePlayer.posY, mc.thePlayer.posZ);
            mc.fontRendererObj.drawString(s, 4, y, 0xFFFFFF);
            y += 11;
        }
        if (BadlionRemake.SETTINGS.cps) {
            long now = System.currentTimeMillis();
            String s = "CPS: " + cps(leftClicks, now) + " | " + cps(rightClicks, now);
            mc.fontRendererObj.drawString(s, 4, y, 0xFFFFFF);
        }
        if (BadlionRemake.SETTINGS.keystrokes) {
            int x = sr.getScaledWidth() - 72, ky = sr.getScaledHeight() - 52;
            key(mc, x + 24, ky, "W", Keyboard.isKeyDown(Keyboard.KEY_W));
            key(mc, x, ky + 18, "A", Keyboard.isKeyDown(Keyboard.KEY_A));
            key(mc, x + 24, ky + 18, "S", Keyboard.isKeyDown(Keyboard.KEY_S));
            key(mc, x + 48, ky + 18, "D", Keyboard.isKeyDown(Keyboard.KEY_D));
            key(mc, x, ky + 36, "LMB", Mouse.isButtonDown(0));
            key(mc, x + 36, ky + 36, "RMB", Mouse.isButtonDown(1));
        }
    }

    private void key(Minecraft mc, int x, int y, String text, boolean down) {
        Gui.drawRect(x, y, x + 32, y + 16, down ? 0xCC268BCB : 0xAA171B25);
        mc.fontRendererObj.drawString(text,
                x + 16 - mc.fontRendererObj.getStringWidth(text) / 2, y + 4, 0xFFFFFF);
    }
}
