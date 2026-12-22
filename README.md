# BadlionForge — Minecraft 1.8.9 Forge port

This repository is a Forge 1.8.9 mod project. It does **not** launch the standalone Badlion client or package a second copy of Minecraft.

## Port status

This branch expands the existing Forge implementation using original Forge-side code and the Badlion-specific visual resources already present in this project. The standalone client repository is not copied wholesale: it contains a complete Minecraft runtime, third-party libraries, launcher/tweaker code, and BAC/native integrations that cannot be loaded as an ordinary Forge mod.

Implemented in this branch:
- Badlion-style main menu (toggleable in settings).
- Right Shift module menu.
- FPS and XYZ HUD.
- WASD and mouse keystrokes.
- Left/right CPS counters.
- Hold-C zoom.
- Toggle sprint.
- Hide scoreboard toggle.
- Existing Badlion menu textures and supplied bed textures.

## Build

The project targets Minecraft 1.8.9, Forge 11.15.1.2318, Java 8, and ForgeGradle 2.1.
Run `gradle setupCIWorkspace build`. The JAR is generated in `build/libs/`.

This is a staged port, not a claim that every feature from the standalone client has been migrated. The original client’s launcher, Minecraft classes, transformer, and BAC native calls are intentionally not included in the Forge mod.
