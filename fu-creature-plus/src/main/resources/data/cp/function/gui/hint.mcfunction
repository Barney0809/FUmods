tellraw @s [{"text":"冒险图鉴已启用：","color":"gold"},{"text":"[点击打开]","color":"green","click_event":{"action":"show_dialog","dialog":"cp:bestiary"}},{"text":"  或按 Esc 打开暂停菜单。","color":"gray"}]
tag @s add cp.gui.hint
scoreboard players enable @s cp.gui
