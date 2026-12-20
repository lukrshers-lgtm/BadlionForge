# Badlion-style Forge Remake (Minecraft 1.8.9)

This is a new client-side Forge mod project. It does not load, embed, or execute the standalone Badlion client JAR.

## Included in this starter implementation
- Right Shift opens the module menu.
- Toggleable FPS and coordinates HUD.
- Toggleable WASD/mouse keystrokes display.
- Toggle Sprint option (basic key-driven sprint behavior).
- Java 8 / Forge 1.8.9 Gradle setup.
- Extracted non-vanilla bed texture resources from the supplied `BLClient.jar` under `assets.minencraft`.

## Build
Use JDK 8 and run `gradlew build` (or `gradle build` if Gradle is installed). The output JAR will be in `build/libs/`.

This is an initial foundation, not a complete Badlion feature clone. More modules can be implemented incrementally.
