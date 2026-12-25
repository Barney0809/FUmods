# FU Bows（Fabric 模组 v1.0.0）

FU Bows 是一个独立的材质弓模组。它不依赖 FU Creature Plus，也不依赖 Fabric API。

新增 5 种可合成的弓：铜弓、铁弓、金弓、钻石弓、下界合金弓。

## 弓

| 弓 | 耐久 | 箭矢基础伤害 | 满蓄力普通伤害 | 附魔能力 | 修复材料 |
|---|---:|---:|---:|---:|---|
| 铜弓 | 512 | 2.2 | 7 | 13 | 铜锭 |
| 铁弓 | 768 | 2.4 | 8 | 14 | 铁锭 |
| 金弓 | 256 | 2.3 | 7 | 22 | 金锭 |
| 钻石弓 | 1536 | 2.7 | 9 | 10 | 钻石 |
| 下界合金弓 | 2300 | 3.1 | 10 | 15 | 下界合金锭 |

说明：

- 满蓄力普通伤害是 `ceil(箭矢基础伤害 × 箭速)` 的基准值，不含暴击和 Power
- 自定义基础伤害在生成箭矢时设置，不新增箭实体
- 金弓是低耐久、高附魔能力的定位
- 下界合金弓防火

## 合成

所有材质弓都使用原版弓的形状：3 个材料 + 3 根线。

以铁弓为例：

```text
. I S
I . S
. I S
```

- `I` = 铁锭，位置 2 / 4 / 8
- `S` = 线，位置 3 / 6 / 9

其他配方：

- 铜弓：3 铜锭 + 3 线
- 金弓：3 金锭 + 3 线
- 钻石弓：3 钻石 + 3 线
- 下界合金弓：3 下界合金锭 + 3 线

每个配方同时带有 recipe unlock advancement，配方书会在获得对应材料后解锁。

## 附魔

### 弓附魔

所有材质弓都支持弓附魔：

- Power
- Punch
- Flame
- Infinity
- Unbreaking
- Mending

并加入耐久附魔标签，支持用对应材料铁砧修复。

### 下界合金弓的弩附魔

只有**下界合金弓**额外加入了 `#minecraft:enchantable/crossbow`，可以正常获得：

- Quick Charge I–III
- Multishot
- Piercing I–IV

这些附魔会实际生效：

- Quick Charge：按弩的 `crossbow_charge_time` 规则缩短实际蓄力时间，每级 -25%
- Multishot：一次射击 3 支箭
- Piercing：箭矢穿透目标

Quick Charge 只缩短实际蓄力时间；拉弓动画仍使用原版 bow 的 `use_duration` 指示，因此满蓄力时动画可能还没走到最后一帧。

## 贴图

第一版使用 16×16 的原版像素风贴图，保留原版弓的轮廓和 0/1/2 拉弓帧，避免模型和拉弓动画错位。

- 弓臂按材质重新配色，并加深色皮革握把
- 铜弓：铜橙色弓臂 + 青绿色铜锈端部
- 铁弓：冷灰色钢制弓臂 + 亮钢端部
- 金弓：金黄色弓臂 + 红宝石点缀
- 钻石弓：青色弓臂 + 白色高光端部
- 下界合金弓：深紫黑色弓臂 + 紫色高光端部
- 弓弦、箭矢保留原版材质

预览图见本项目根目录的 `bow_textures_preview.png`。

## 骷髅系列

骷髅、流浪者、沼骸、焦骸初次生成时有 **50%** 概率把原版弓替换为以下三把中的随机一把：

- 铜弓
- 金弓
- 铁弓

钻石弓和下界合金弓不会出现在骷髅的随机装备中，但仍可被命令或其它模组装到骷髅手上使用。凋灵骷髅保持原版石剑，不受影响。

只在骷髅**初次生成**时决定装备；已经存在的骷髅不会因为模组更新而重新随机。

为了让这些弓被骷髅 AI 识别，模组做了以下兼容：

- 骷髅的弓攻击目标和拉弓逻辑接受 `BowItem` 子类
- 骷髅仍然能用这些弓射击
- 这些弓加入 `#minecraft:skeleton_preferred_weapons`
- 与 FU Creature Plus 同时安装时，主模组的骷髅连射逻辑也会识别这些弓

## 与 FU Creature Plus 的关系

FU Bows 是独立模组，不是 FU Creature Plus 的附属模块。

- 单独安装 FU Bows：材质弓、配方、附魔和骷髅装备替换都可以使用
- 同时安装 FU Creature Plus：主模组的武器熟练度会把材质弓识别为弓类武器，骷髅 AI 也接受 `BowItem` 子类
- FU Creature Plus 不是 FU Bows 的必需依赖
- FU Bows 不依赖 Fabric API

已知兼容性限制：

- FU Creature Plus 内嵌的 Living World 数据仍保留原有的骷髅装备生成逻辑，可能在生成时覆盖 FU Bows 给骷髅的材质弓。这是当前已知问题，不影响物品本身和玩家使用。

## 其他

- 没有新增创造模式物品页；可以用创造模式 `/give` 或生存合成获取
- 物品命名空间为 `fu_bows`，例如 `fu_bows:copper_bow`
- 1.0.0 更换了 Mod ID，旧 `creature_plus_bows` 物品不会自动转换

## 安装

需要：

- Minecraft Java 26.4
- Fabric Loader 0.20.0 或更高
- Java 25

不需要 Fabric API。把 `fu_bows-1.0.0.jar` 放进客户端和服务端的 `mods/` 目录即可。

## 构建

在 FUmods 根目录执行：

```bash
./gradlew :fu-bows:build
```

输出：

```text
fu-bows/build/libs/fu_bows-1.0.0.jar
```

环境要求见 [docs/DEVELOPMENT.md](../docs/DEVELOPMENT.md)。

## 许可证

MIT License。详见 [LICENSE](../LICENSE)。
