# 开发说明

## 环境要求

| 项目 | 版本 |
|---|---|
| JDK | 25 |
| Gradle | 9.8.0（通过仓库 Wrapper） |
| Fabric Loom | 1.19.7 |
| Minecraft | 26.4 |
| Fabric Loader | 0.20.1（最低 0.20.0） |
| Fabric API | 0.169.4+26.4（仅 FU Creature Plus） |

Minecraft 26.4 使用非重映射 Loom。构建脚本中不要加入 `mappings` 行。

## 目录结构

```text
FUmods/
├─ README.md
├─ LICENSE
├─ CHANGELOG.md
├─ .gitignore
├─ settings.gradle
├─ build.gradle
├─ gradle.properties
├─ gradlew
├─ gradlew.bat
├─ gradle/wrapper/
├─ docs/
├─ fu-creature-plus/
├─ fu-bows/
└─ fu-enchant-preview/
```

根工程负责公共的 Minecraft、Fabric Loader、Java 版本和子项目配置。每个模组独立维护自己的 `build.gradle`、`fabric.mod.json`、源码和资源。

## 构建

所有模组：

```bash
./gradlew build
```

Windows：

```bat
gradlew.bat build
```

单个模组：

```bash
./gradlew :fu-creature-plus:build
./gradlew :fu-bows:build
./gradlew :fu-enchant-preview:build
```

清理后重新构建：

```bash
./gradlew clean build
```

Linux/macOS 首次使用如果提示没有执行权限，先运行：

```bash
chmod +x gradlew
```

输出路径：

```text
fu-creature-plus/build/libs/fu_creature_plus-1.0.0.jar
fu-bows/build/libs/fu_bows-1.0.0.jar
fu-enchant-preview/build/libs/fu_enchant_preview-1.0.0.jar
```

## 版本位置

当前三份模组统一为 `1.0.0`。修改版本号时需要同时修改：

- `gradle.properties` 中的 `mod_version`
- 三个 `src/main/resources/fabric.mod.json` 中的 `version`
- 需要时更新本文件和 `CHANGELOG.md`

FU Creature Plus 的数据命令版本函数：

- `fu-creature-plus/src/main/resources/data/cp/function/version.mcfunction`

这个文件和包内的 `cp` 数据命名空间保持兼容，不随 Mod ID 变化。

## 依赖说明

- FU Creature Plus：Fabric API 通过 Fabric Maven 解析，并写入 `fabric.mod.json` 的 `depends`。
- FU Bows：不依赖 Fabric API。
- FU Enchant Preview：不依赖 Fabric API。

仓库不提交第三方 JAR。以前的本地 `libs/` 目录已移除，请不要把 Fabric API、Carpet 或 Minecraft 的二进制文件加入仓库。

如果本地需要测试 Carpet 或其它开发工具，可以自行添加到本地 Gradle 配置，但不要提交到仓库。

## 模组结构

### FU Creature Plus

- 包名：`com.barneyq.fu.creatureplus`
- 主入口：`FUCreaturePlus`
- 客户端入口：`FUCreaturePlusClient`
- Mixin 配置：`fu_creature_plus.mixins.json`
- 数据命名空间：`cp`（有意保留）

主要目录：

- `src/main/java/.../ai/`：AI 目标和延迟补偿
- `src/main/java/.../mixin/`：Mixin
- `src/main/java/.../weapons/`：武器熟练度
- `src/main/resources/data/cp/`：内嵌 Living World 数据

### FU Bows

- 包名：`com.barneyq.fu.bows`
- 主入口：`FUBows`
- Mixin 配置：`fu_bows.mixins.json`
- 物品命名空间：`fu_bows`
- `loom { serverOnlyMinecraftJar() }`：项目不需要客户端类编译，但仍包含完整的客户端资源和模型

### FU Enchant Preview

- 包名：`com.barneyq.fu.enchantpreview`
- Mixin 配置：`fu_enchant_preview.mixins.json`
- 服务端 Mixin 负责计算并通过菜单同步，客户端 Mixin 只负责显示

## 发布前检查

1. 执行 `./gradlew clean build`。
2. 确认三个 `fabric.mod.json` 的 ID、名称和版本正确。
3. 确认没有旧名称残留：`creature_plus_bows`、`creature_plus_enchant`、`creature_plus_ai`。
4. 确认仓库没有 `build/`、`run/`、`.gradle/`、`libs/`、日志或第三方 JAR。
5. 更新 `CHANGELOG.md`。
6. 在客户端和独立服务端分别验证安装组合。
7. 不要把 `dist/` 或测试存档提交到仓库。

## 许可证

MIT License。详见根目录 [LICENSE](../LICENSE)。
