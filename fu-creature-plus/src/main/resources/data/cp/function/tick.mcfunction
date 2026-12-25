# 主调度
execute unless score #enabled cp.cfg matches 1 run return 0
execute if entity @a[scores={cp.gui=1..}] run function cp:gui/process
execute as @a[tag=!cp.gui.hint] run function cp:gui/hint

scoreboard players add #t1 cp.t 1
execute if score #t1 cp.t matches 10.. run function cp:sweep
execute if score #t1 cp.t matches 10.. run scoreboard players set #t1 cp.t 0

scoreboard players add #t5 cp.t 1
execute if score #t5 cp.t matches 100.. run function cp:every_5s
execute if score #t5 cp.t matches 100.. run scoreboard players set #t5 cp.t 0
