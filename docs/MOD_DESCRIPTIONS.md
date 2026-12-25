# FU 模组说明

本文档提供三个模组的中文短描述和长描述，可直接用于 GitHub Release、Modrinth、CurseForge 或其他发布页面。

## FU Creature Plus

**短描述：**

> FU Creature Plus 是一个以生物增强为核心的 Fabric 模组：加入更有压迫感的骷髅、烈焰人、蜘蛛、劫掠兽和猪灵蛮兵行为，内嵌 Living World 的威胁分级、装备增强、族群协同和图鉴内容，并提供七类武器的玩家级熟练度系统。

**长描述：**

FU Creature Plus 是 FU 系列的主模组，适用于 Minecraft Java 26.4 和 Fabric。它把 AI 行为增强、原先的 Living World / `creature_plus` 数据内容和武器熟练度合并到同一个 JAR 中，不再需要安装外部数据包。

主要内容：

- 骷髅变种：五连发、三连发加 50% 攻速、三连发加双倍生命
- 烈焰人单轮五连发火球
- 蜘蛛扑跳、劫掠兽和猪灵蛮兵冲锋、掠夺者后撤走位
- 潜影贝半血瞬移概率降低
- 七种矛的攻击力和冲锋倍率调整
- 矛命中延迟补偿（针对 MC-310857）
- 威胁分级 T1–T4、单体属性和装备增强、族群协同、44 个生物图鉴
- 七类武器熟练度：剑、斧、矛、弓、弩、三叉戟、重锤
- 熟练度阈值 100 / 300 / 600 / 1500，主要猎物双倍点数
- 熟练度显示在武器 tooltip、actionbar、升级 title 和 `/cp mastery` 命令中
- II/IV 级武器特长，包括横扫、护甲穿透、破盾、冲锋伤害、拉弓速度、箭矢速度、装填速度、弩箭穿透、投掷伤害、投掷速度和重锤冲击范围

依赖：

- Fabric API 必需
- Minecraft 26.4、Fabric Loader 0.20.0+、Java 25
- 客户端和服务端都需要安装

兼容性：

- 与 FU Bows 可选兼容，但不是必需依赖
- FU Enchant Preview 完全独立
- 保留 `/cp` 数据命令命名空间
- 1.0.0 使用新 Mod ID `fu_creature_plus`，旧存档进度不会自动迁移

## FU Bows

**短描述：**

> FU Bows 是一个独立的材质弓模组，加入铜、铁、金、钻石和下界合金五种可合成的弓；它不依赖 Creature Plus，也不依赖 Fabric API。

**长描述：**

FU Bows 为 Minecraft Java 26.4 和 Fabric 增加五种材质弓。每种弓都使用原版弓的合成形状和拉弓动画，并提供不同的耐久、箭矢基础伤害、附魔能力和修复材料。

内容：

- 铜弓、铁弓、金弓、钻石弓、下界合金弓
- 下界合金弓可以接受 Quick Charge、Multishot、Piercing 等弩附魔
- 全部材质弓支持弓附魔和对应材料修复
- 骷髅、流浪者、沼骸、焦骸初次生成时有 50% 概率换成铜/金/铁弓
- 骷髅 AI、弓攻击目标和拉弓逻辑兼容 `BowItem` 子类
- 这些弓加入 `#minecraft:skeleton_preferred_weapons` 标签

依赖与安装：

- 不依赖 Fabric API
- 不依赖 FU Creature Plus
- 客户端和服务端都安装可获得完整内容
- 需要 Minecraft 26.4、Fabric Loader 0.20.0+、Java 25

可选兼容：

- 与 FU Creature Plus 同时安装时，FU Creature Plus 的骷髅 AI 和武器熟练度可以识别这些弓
- 这只是兼容，不是硬依赖；单独安装 FU Bows 也可以正常使用
- 旧 Mod ID `creature_plus_bows` 的物品不会自动转换为 `fu_bows` 物品

## FU Enchant Preview

**短描述：**

> FU Enchant Preview 会在附魔台选项中直接列出该选项实际会赋予的全部附魔，而不是只显示原版随机抽取的一条提示。

**长描述：**

FU Enchant Preview 是一个独立的附魔台界面增强模组。当鼠标悬停在附魔台选项上时，它会显示该选项真正会应用的全部附魔及等级，每行一个。

行为：

- 不改变附魔结果、经验消耗或随机种子
- 附魔书仍然遵循原版的候选移除规则
- 服务端计算完整附魔结果，通过菜单 DataSlot 同步到客户端
- 客户端只负责显示
- 如果服务端没有安装本模组，客户端退回原版单条提示
- 不依赖 Fabric API
- 完整功能需要客户端和服务端都安装
- 需要 Minecraft 26.4、Fabric Loader 0.20.0+、Java 25
- 1.0.0 使用新 Mod ID `fu_enchant_preview`
