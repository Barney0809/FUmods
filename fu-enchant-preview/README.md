# FU Enchant Preview（Fabric 模组 v1.0.0）

附魔台选项的悬停提示会列出该选项**实际会赋予的全部附魔**，而不是原版随机挑出来显示的一个提示。

FU Enchant Preview 是独立模组，不依赖 Fabric API，也不依赖 FU 系列的其它模组。

## 行为

- 原版：鼠标悬停在附魔台某个选项上时，只显示一个随机附魔名，例如 `Sharpness V . . . ?`
- 本模组：显示这个选项真正会应用的全部附魔，每行一个，例如：

```text
Sharpness V
Unbreaking III
Efficiency IV
```

- 不改变附魔结果、消耗或随机种子
- 附魔书仍然遵循原版的“多个候选里移除一个”规则
- 客户端和服务端都需要安装；单人游戏会自动在集成服务端加载
- 客户端只负责显示，服务端负责计算和同步

## 服务端权威结算

完整预览使用服务端权威方式：

- 服务端在 `EnchantmentMenu#slotsChanged` 后调用与点击附魔时相同的 `getEnchantmentList` 方法
- 把完整附魔列表通过菜单 DataSlot 同步给客户端
- 客户端只负责显示，不再自行推算
- 如果服务端没有安装本模组，客户端会退回原版的单个提示，不会显示不可靠的本地推算结果

## 实现

- `EnchantmentMenuMixin`：在服务端计算每个选项的完整结果，并通过菜单 DataSlot 同步
- `EnchantmentScreenMixin`：读取同步结果，替换原版 `getClue` 返回的单条提示
- `AbstractContainerMenuInvoker`：访问继承自父类的 `addDataSlot`

每个附魔条目打包为 `(注册表 id << 8) | 等级`，当前版本每个选项最多显示 8 条。

## 安装

需要：

- Minecraft Java 26.4
- Fabric Loader 0.20.0 或更高
- Java 25

**客户端和服务器都需要放入同一个 JAR**。单人游戏不需要额外操作。

只安装客户端时，附魔台会保持原版的单条提示。服务端没有安装本模组时，不建议只装客户端后期待完整预览。

不需要 Fabric API。把 `fu_enchant_preview-1.0.0.jar` 放进客户端/服务端的 `mods/` 目录即可。

## 构建

在 FUmods 根目录执行：

```bash
./gradlew :fu-enchant-preview:build
```

输出：

```text
fu-enchant-preview/build/libs/fu_enchant_preview-1.0.0.jar
```

环境要求见 [docs/DEVELOPMENT.md](../docs/DEVELOPMENT.md)。

## 许可证

MIT License。详见 [LICENSE](../LICENSE)。
