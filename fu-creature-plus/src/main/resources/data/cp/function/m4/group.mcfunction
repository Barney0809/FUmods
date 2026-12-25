# M4 族群协同：同族 2 只以上在 12 格内，获得 Resistance I 5s
execute as @e[type=#cp:group_zombie_piglin,tag=cp.ready] at @s if entity @e[type=#cp:group_zombie_piglin,distance=0.1..12] run effect give @s minecraft:resistance 5 0 true
execute as @e[type=#cp:group_piglin,tag=cp.ready] at @s if entity @e[type=#cp:group_piglin,distance=0.1..12] run effect give @s minecraft:resistance 5 0 true
execute as @e[type=#cp:group_illager,tag=cp.ready] at @s if entity @e[type=#cp:group_illager,distance=0.1..12] run effect give @s minecraft:resistance 5 0 true
execute as @e[type=#cp:group_guardian,tag=cp.ready] at @s if entity @e[type=#cp:group_guardian,distance=0.1..12] run effect give @s minecraft:resistance 5 0 true
