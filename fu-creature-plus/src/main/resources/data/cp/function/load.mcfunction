# 初始化计分板（重复加载不会中断）
scoreboard objectives add cp.t dummy
scoreboard objectives add cp.cfg dummy
scoreboard objectives add cp.discovered dummy
scoreboard objectives add cp.total minecraft.custom:minecraft.mob_kills
scoreboard objectives add cp.gui trigger
scoreboard players set #enabled cp.cfg 1
scoreboard players set #hints cp.cfg 1
scoreboard players set #m4_enabled cp.cfg 1
scoreboard players set #tier_scale cp.cfg 0
scoreboard players set #t1 cp.t 0
scoreboard players set #t5 cp.t 0
scoreboard players enable @a cp.gui
