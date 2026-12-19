# Depth Rod

**English** | [简体中文](doc/README.zh-CN.md)

Depth Rod is a Fabric mod for **Minecraft Java Edition 1.21** that adds a craftable tool for measuring water depth in blocks. Measure from the surface down or from the bottom up.

## How to use it

Hold the Depth Rod in your **main hand** and hold **Ctrl** (**Command** on macOS) while scrolling to switch modes. The mode change appears only in your chat and does not scroll the hotbar. The selected mode is saved with the item stack.

| Mode | Where to aim and right-click |
| --- | --- |
| **Surface-down** (default) | Aim at the water surface. The rod counts consecutive water blocks down from the block you hit. |
| **Bottom-up** | Aim at a block beneath the water. The rod counts upward from the block above it, so the bottom block itself is not counted. |

The result appears only in your chat. The rod measures one vertical column at a time. In bottom-up mode, the block you aim at must be within normal interaction range.

## Crafting

In a crafting table, place **one string and two sticks** in the same column: string on top, then a stick in each of the two slots below it. Picking up string unlocks the recipe in the recipe book. In Creative mode, the rod is in the **Tools & Utilities** tab.

## Installation

- **Requirements:** Minecraft Java Edition 1.21, Java 21, Fabric Loader 0.15.11 or newer, and Fabric API for Minecraft 1.21.
- Place the regular `depth-rod-*.jar` in the `mods` folder. Do not use the `-sources.jar`.
- **Multiplayer:** Install Depth Rod and Fabric API on both the Fabric server and the clients that connect to it.

## Build from source

With JDK 21 installed, run one of the following from the project root:

- **Windows:** `.\gradlew.bat build`
- **Linux/macOS:** `./gradlew build`

The installable JAR is generated in `build/libs/` with a name such as `depth-rod-v0.1.0-fabric+mc1.21.jar`.

## License

Depth Rod is licensed under the [MIT License](LICENSE). The project started from the [Fabric 1.21 example mod](https://github.com/FabricMC/fabric-example-mod/tree/4f46d427ec951cd0ccbd7fbe7e09fd03afbd1802), whose [CC0 1.0 license](LICENSE.fabric-example) is included separately.
