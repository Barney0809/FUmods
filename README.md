# FUmods

**FU** 是项目维护者 BarneyQ 的个人品牌前缀。本仓库收录三个相互独立、可单独安装的 Fabric 模组，统一使用 FU 命名、同一套 Minecraft 版本和同一套构建环境。

当前发布版本：**1.0.0**  
Minecraft：**Java 26.4**  
Fabric Loader：**0.20.0 或更高**（开发使用 0.20.1）  
Java：**25**

## 模组一览

| 模组 | Mod ID | 主要作用 | 必需依赖 | 安装位置 |
|---|---|---|---|---|
| [FU Creature Plus](fu-creature-plus/README.md) | `fu_creature_plus` | 生物 AI 增强、内嵌 Living World 数据、武器熟练度 | [Fabric API](https://modrinth.com/mod/fabric-api) | 客户端 + 服务端 |
| [FU Bows](fu-bows/README.md) | `fu_bows` | 5 种材质弓、骷髅弓装备、附魔支持 | 无 | 客户端 + 服务端体验完整 |
| [FU Enchant Preview](fu-enchant-preview/README.md) | `fu_enchant_preview` | 附魔台结果完整预览 | 无 | 完整功能需要客户端 + 服务端 |

三个模组都是独立项目，不存在强制的安装顺序：

- FU Bows 不依赖 FU Creature Plus，也不依赖 Fabric API。
- FU Enchant Preview 不依赖前两个模组。
- FU Creature Plus 不依赖 FU Bows 或 FU Enchant Preview；FU Bows 只是可选的兼容对象。
- 将 FU Bows 与 FU Creature Plus 同时安装只是“可选兼容”，不是模块依赖关系。

## 安装

1. 安装 Fabric Loader 0.20.0 或更高版本。
2. 把需要的模组 JAR 放进客户端的 `mods/` 目录。
3. 如果是独立服务端，把服务端需要启用的模组 JAR 放进服务端的 `mods/` 目录。
4. FU Creature Plus 需要额外安装 Fabric API；FU Bows 和 FU Enchant Preview 不需要。
5. 单人游戏不需要额外配置。

完整安装要求：

- FU Creature Plus：客户端 + 服务端都需要安装，并且两端都要安装 Fabric API。武器 tooltip 依赖客户端渲染，进度由服务端保存并同步。
- FU Bows：客户端和服务端都安装才能获得完整内容（物品、模型、贴图和骷髅 AI 兼容）。
- FU Enchant Preview：完整预览需要客户端和服务端都安装。只安装客户端时，附魔台会退回原版的单个提示，不会显示不可靠的本地推算。

## 从旧版迁移到 FU 1.0.0

FU 1.0.0 是三个模组的第一个 FU 品牌版本，内部 ID 已统一更换：

| 旧项目 | 旧 Mod ID | FU 1.0.0 Mod ID |
|---|---|---|
| Creature Plus AI 1.2.0 | `creature_plus_ai` | `fu_creature_plus` |
| Creature Plus Bows 1.1.0 | `creature_plus_bows` | `fu_bows` |
| Creature Plus Enchant Preview 1.1.0 | `creature_plus_enchant` | `fu_enchant_preview` |

注意：

- 先移除旧 JAR，再放入新 JAR，避免同时加载新旧模组。
- 旧 `creature_plus-v0.9.0.zip` 独立数据包不应再放入世界；FU Creature Plus 已内嵌数据内容。
- 由于主模组 Mod ID 已改变，旧 `creature_plus_ai` 的武器熟练度不会自动迁移到 `fu_creature_plus`。
- 由于弓的 Mod ID 已改变，旧存档中的 `creature_plus_bows:*` 物品不会转换成 `fu_bows:*` 物品。
- FU Creature Plus 的数据命名空间仍为 `cp`，所以历史数据命令入口 `/cp ...` 保持一致；这是有意保留的兼容设计。

完整说明见 [docs/COMPATIBILITY.md](docs/COMPATIBILITY.md)。

## 构建

仓库使用根目录 Gradle 多项目构建，包含 Gradle Wrapper。需要 JDK 25。

Linux/macOS：

```bash
./gradlew build
```

Windows：

```bat
gradlew.bat build
```

单独构建某个模组：

```bash
./gradlew :fu-creature-plus:build
./gradlew :fu-bows:build
./gradlew :fu-enchant-preview:build
```

Linux/macOS 首次使用如果提示没有执行权限，先运行：

```bash
chmod +x gradlew
```

输出文件分别位于：

```text
fu-creature-plus/build/libs/fu_creature_plus-1.0.0.jar
fu-bows/build/libs/fu_bows-1.0.0.jar
fu-enchant-preview/build/libs/fu_enchant_preview-1.0.0.jar
```

项目使用 Fabric Loom 1.19.7。Minecraft 26.4 不提供 Yarn/官方 mappings，因此构建脚本没有 `mappings` 行。开发环境详细说明见 [docs/DEVELOPMENT.md](docs/DEVELOPMENT.md)。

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
│  ├─ MOD_DESCRIPTIONS.md
│  ├─ COMPATIBILITY.md
│  └─ DEVELOPMENT.md
├─ fu-creature-plus/
│  ├─ README.md
│  └─ src/
├─ fu-bows/
│  ├─ README.md
│  └─ src/
└─ fu-enchant-preview/
   ├─ README.md
   └─ src/
```

## 文档

- [FU Creature Plus 详细说明](fu-creature-plus/README.md)
  - AI 行为
  - Living World 内嵌数据
  - 武器熟练度
  - 安装与已知问题
- [FU Bows 详细说明](fu-bows/README.md)
  - 材质弓数值
  - 合成配方
  - 附魔支持
  - 与 FU Creature Plus 的可选兼容
- [FU Enchant Preview 详细说明](fu-enchant-preview/README.md)
  - 附魔结果预览行为
  - 服务端权威同步
- [模组发布说明](docs/MOD_DESCRIPTIONS.md)
  - 适合发布到 GitHub Release、Modrinth、CurseForge 的中文短描述和长描述
- [兼容性与迁移说明](docs/COMPATIBILITY.md)
  - 依赖矩阵、客户端/服务端安装要求、旧版迁移、已知兼容性问题
- [开发说明](docs/DEVELOPMENT.md)
  - 环境、目录、构建、发布流程

## 许可证

本仓库采用 MIT License，详见 [LICENSE](LICENSE)。

## 署名

- 作者、维护者：BarneyQ
- FU 品牌与项目命名：BarneyQ
- FU Creature Plus 内嵌的 Living World / `creature_plus` 数据内容由本仓库整理并维护
- 依赖项目：Fabric Loader、Fabric API（仅 FU Creature Plus 需要）
