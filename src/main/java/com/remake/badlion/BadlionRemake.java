package com.remake.badlion;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.event.GuiOpenEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import org.lwjgl.input.Keyboard;

@Mod(modid = BadlionRemake.MODID, name = "BadlionForge", version = "1.1.0", acceptedMinecraftVersions = "[1.8.9]")
public class BadlionRemake {
    public static final String MODID = "badlionremake";
    public static final Minecraft MC = Minecraft.getMinecraft();
    public static final ModuleSettings SETTINGS = new ModuleSettings();
    public static KeyBinding menuKey;
    public static KeyBinding zoomKey;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        menuKey = new KeyBinding("Open BadlionForge menu", Keyboard.KEY_RSHIFT, "BadlionForge");
        zoomKey = new KeyBinding("BadlionForge Zoom", Keyboard.KEY_C, "BadlionForge");
        ClientRegistry.registerKeyBinding(menuKey);
        ClientRegistry.registerKeyBinding(zoomKey);
        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.register(new HudRenderer());
    }

    @SubscribeEvent
    public void onGuiOpen(GuiOpenEvent event) {
        if (SETTINGS.customMainMenu && event.gui != null
                && event.gui.getClass().getName().equals("net.minecraft.client.gui.GuiMainMenu")) {
            event.gui = new BadlionMainMenu();
        }
    }

    @SubscribeEvent
    public void onKey(InputEvent.KeyInputEvent event) {
        if (menuKey != null && menuKey.isPressed()) {
            MC.displayGuiScreen(new ModuleMenu());
        }
    }
}
