# 兼容性与迁移说明

## 支持环境

| 项目 | 版本 |
|---|---|
| Minecraft Java | 26.4 |
| Fabric Loader | 0.20.0 或更高，开发验证使用 0.20.1 |
| Java | 25 |
| Fabric Loom | 1.19.7 |
| Gradle | 9.8.0（使用仓库内 Gradle Wrapper） |
| Fabric API | 0.169.4+26.4（仅 FU Creature Plus 需要） |

Minecraft 26.4 使用非重映射 Loom，不需要 Yarn 或 Mojang mappings。

## 依赖矩阵

| 模组 | Mod ID | 必需依赖 | 可选兼容 | 客户端 | 服务端 |
|---|---|---|---|---|---|
| FU Creature Plus | `fu_creature_plus` | Fabric API | FU Bows | 需要 | 需要 |
| FU Bows | `fu_bows` | 无 | FU Creature Plus | 需要 | 需要 |
| FU Enchant Preview | `fu_enchant_preview` | 无 | 无 | 完整功能需要 | 完整功能需要 |

FU Bows 和 FU Enchant Preview 都不是 FU Creature Plus 的必需前置。反过来，FU Creature Plus 也不依赖另外两个模组。

## 安装组合

### 只安装 FU Bows

可以独立运行。五把材质弓、合成配方、附魔标签和骷髅装备替换都由 FU Bows 自己提供。

### FU Bows + FU Creature Plus

可以同时安装，不需要额外配置。可选联动包括：

- FU Creature Plus 的武器熟练度会把 FU Bows 的弓识别为弓类武器（基于 `BowItem` 子类）
- FU Creature Plus 的骷髅连射和拉弓逻辑接受 `BowItem` 子类
- FU Bows 将材质弓加入 `#minecraft:skeleton_preferred_weapons`
- 两个模组的骷髅装备逻辑都可能参与初次生成

已知限制：

- FU Creature Plus 内嵌的 Living World 数据仍保留原有的骷髅装备生成逻辑，可能在生成时覆盖 FU Bows 给骷髅的材质弓。这是当前已知的兼容性问题，不会被文档描述成“自动解决”。
- 这个问题不影响物品本身、配方、附魔和玩家使用；只影响部分骷髅初次生成时的装备结果。

### 只安装 FU Enchant Preview 的客户端

附魔台会保留原版单个提示。要显示服务端实际计算的完整结果，客户端和服务端都要安装。

### FU Enchant Preview + 其他模组

没有已知的硬冲突。它只读取服务端计算出的附魔列表并通过菜单 DataSlot 显示，不改变附魔结果。

## 命名与旧版迁移

FU 1.0.0 是第一次 FU 品牌发布，三个 Mod ID 都发生了变化：

| 旧项目 | 旧 Mod ID | FU 1.0.0 Mod ID | 旧内容是否自动迁移 |
|---|---|---|---|
| Creature Plus AI 1.2.0 | `creature_plus_ai` | `fu_creature_plus` | 否 |
| Creature Plus Bows 1.1.0 | `creature_plus_bows` | `fu_bows` | 否 |
| Creature Plus Enchant Preview 1.1.0 | `creature_plus_enchant` | `fu_enchant_preview` | 无持久物品数据 |

具体影响：

- 旧 `creature_plus_ai` 的武器熟练度不会自动转为 `fu_creature_plus` 的熟练度。
- 旧 `creature_plus_bows` 的物品不会自动转换为 `fu_bows` 的物品。
- 旧 `creature_plus_enchant` 没有需要迁移的物品内容。
- 旧 `creature_plus-v0.9.0.zip` 数据包应移除，避免与内嵌数据重复或产生旧精英系统残留。

### 数据命名空间 `cp`

FU Creature Plus 的 Mod ID 已改为 `fu_creature_plus`，但内嵌数据仍使用 `cp` 命名空间：

- 数据函数入口仍为 `/cp ...`
- `cp:config/...`、`cp:m10/stats` 等命令保持原样
- 触发器和计分板命名空间保持 `cp`

这是有意保留的：数据内容、命令入口和已有文档都以 `cp` 为基础，改名没有额外收益，反而会破坏大量内嵌函数和触发器。

## 旧版数据包

FU Creature Plus 已内嵌 Living World 数据内容，因此**不需要**再安装：

- `creature_plus-v0.9.0.zip`
- 独立的 `creature_plus` 数据包目录

请先从世界或服务端的 `datapacks/` 中移除旧数据包，再启动世界。

## 已知问题

详细信息分别见：

- [FU Creature Plus README](../fu-creature-plus/README.md)
- [FU Bows README](../fu-bows/README.md)
- [FU Enchant Preview README](../fu-enchant-preview/README.md)

当前特别需要知道的是：

1. FU Creature Plus 的骷髅装备数据逻辑可能覆盖 FU Bows 的骷髅材质弓。
2. FU 1.0.0 更换了 Mod ID，旧存档内容不自动迁移。
3. FU Bows 的弓是注册在 `fu_bows` 命名空间下的物品；旧世界中的旧弓不会保留。
