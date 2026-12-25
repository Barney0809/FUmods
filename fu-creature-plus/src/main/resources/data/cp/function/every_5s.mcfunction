execute as @e[type=minecraft:frostbite,tag=cp.ready] unless items entity @s weapon.mainhand minecraft:ice_ball run item replace entity @s weapon.mainhand with minecraft:ice_ball
execute as @e[type=minecraft:zombified_piglin,tag=cp.ready] at @s if entity @p[distance=..32] run function cp:mob/zombified_piglin_anger
scoreboard players enable @a cp.gui
execute if score #m4_enabled cp.cfg matches 1 run function cp:m4/group
