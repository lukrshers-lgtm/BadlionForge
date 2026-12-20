package com.remake.badlion;

import net.minecraft.client.Minecraft;
import net.minecraft.client.settings.KeyBinding;
import net.minecraftforge.client.ClientCommandHandler;
import net.minecraftforge.client.event.RenderGameOverlayEvent;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.fml.client.registry.ClientRegistry;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.event.FMLInitializationEvent;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import net.minecraftforge.fml.common.gameevent.InputEvent;
import org.lwjgl.input.Keyboard;

@Mod(modid = BadlionRemake.MODID, name = "Badlion-style Forge Remake", version = "1.0.0", acceptedMinecraftVersions = "[1.8.9]")
public class BadlionRemake {
    public static final String MODID = "badlionremake";
    public static final Minecraft MC = Minecraft.getMinecraft();
    public static final ModuleSettings SETTINGS = new ModuleSettings();
    private KeyBinding menuKey;

    @Mod.EventHandler
    public void init(FMLInitializationEvent event) {
        menuKey = new KeyBinding("Open Badlion-style menu", Keyboard.KEY_RSHIFT, "Badlion Remake");
        ClientRegistry.registerKeyBinding(menuKey);
        MinecraftForge.EVENT_BUS.register(this);
        MinecraftForge.EVENT_BUS.register(new HudRenderer());
    }

    @SubscribeEvent
    public void onKey(InputEvent.KeyInputEvent event) {
        if (menuKey.isPressed()) MC.displayGuiScreen(new ModuleMenu());
    }
}
