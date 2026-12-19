# Depth Rod · 测深杆

[English](../README.md) | **简体中文**

测深杆是一个适用于 **Minecraft Java 版 1.21** 的 Fabric 模组。它添加了一件可合成的工具，可以从水面向下或从水底向上测量水深，结果以格为单位。

## 使用方法

**主手**持测深杆，按住 **Ctrl**（macOS 上为 **Command**）并滚动鼠标滚轮即可切换模式。切换时不会滚动快捷栏，模式提示只会显示在你自己的聊天栏中。选中的模式会随物品堆栈保存。

| 模式 | 瞄准哪里右键 |
| --- | --- |
| **水面向下**（默认） | 瞄准水面。测深杆从命中的那一格开始，向下数连续的水格。 |
| **水底向上** | 瞄准水下的底部方块。测深杆从该方块上面一格开始往上数，底部方块本身不计入水深。 |

每次只测量一列水，结果也只有你自己能在聊天栏里看到。使用水底向上模式时，目标方块必须在玩家的正常交互距离内。

## 合成

在工作台的同一列从上到下放置 **一根线和两根木棍**：第一格放线，下面两格各放一根木棍。捡到线后会解锁配方书中的测深杆配方。创造模式下，可以在「工具与实用物品」栏找到测深杆。

## 安装

- **运行要求：** Minecraft Java 版 1.21、Java 21、Fabric Loader 0.15.11 或更新版本，以及适用于 Minecraft 1.21 的 Fabric API。
- 将普通的 `depth-rod-*.jar` 放入游戏实例的 `mods` 文件夹，不要安装 `-sources.jar`。
- **多人游玩：** Fabric 服务器和连接它的客户端都需要安装测深杆和 Fabric API。

## 从源码构建

安装 JDK 21 后，在项目根目录运行：

- **Windows：** `.\gradlew.bat build`
- **Linux/macOS：** `./gradlew build`

生成的安装包位于 `build/libs/`，例如 `depth-rod-v0.1.0-fabric+mc1.21.jar`。

## 许可证

测深杆采用 [MIT 许可证](../LICENSE)。项目基于 [Fabric 1.21 官方示例模组](https://github.com/FabricMC/fabric-example-mod/tree/4f46d427ec951cd0ccbd7fbe7e09fd03afbd1802) 搭建，示例模组的 [CC0 1.0 许可证](../LICENSE.fabric-example) 单独保留。
