# Changelog

## 1.0.0 — 2026-12-25

FU 品牌的第一个正式版本，统一三个模组的名称、Mod ID、包名和构建结构。

### FU Creature Plus

- 新显示名：**FU Creature Plus**
- Mod ID：`fu_creature_plus`
- 包名：`com.barneyq.fu.creatureplus`
- 保留 Creature Plus AI 1.2.0 的全部内容和功能：AI 行为、Living World 内嵌数据、武器熟练度
- 保留数据命名空间 `cp`，命令入口仍为 `/cp ...`
- 使用 Fabric API 运行期依赖，改为通过 Fabric Maven 解析

### FU Bows

- 新显示名：**FU Bows**
- Mod ID：`fu_bows`
- 包名：`com.barneyq.fu.bows`
- 资源命名空间、物品 ID、配方、成就、标签和语言键全部从 `creature_plus_bows` 迁移到 `fu_bows`
- 明确为独立模组，不再把自身描述为 Creature Plus 的组成部分
- 与 FU Creature Plus 的骷髅 AI 和武器熟练度兼容保持为可选联动
- 不依赖 Fabric API

### FU Enchant Preview

- 新显示名：**FU Enchant Preview**
- Mod ID：`fu_enchant_preview`
- 包名：`com.barneyq.fu.enchantpreview`
- 保持服务端权威的完整附魔结果预览实现
- 不依赖 Fabric API

### 仓库与文档

- 项目统一移动到 `FUmods/`
- 根工程改为 Gradle 多项目，加入 Gradle Wrapper
- 移除仓库中的本地第三方 JAR 依赖，改用标准 Maven 依赖
- 新增根 README、三个模组 README、发布说明、兼容性说明和开发说明
- 新增 MIT License 和 `.gitignore`

### 旧版本对应关系

| 旧版本 | 新版本 |
|---|---|
| Creature Plus AI 1.2.0 | FU Creature Plus 1.0.0 |
| Creature Plus Bows 1.1.0 | FU Bows 1.0.0 |
| Creature Plus Enchant Preview 1.1.0 | FU Enchant Preview 1.0.0 |

由于 Mod ID 变化，旧存档中的物品、武器熟练度和进度不会自动迁移到 FU 版本。
