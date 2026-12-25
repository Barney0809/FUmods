# 关闭并清理：停止调度、移除标签与属性
scoreboard players set #enabled cp.cfg 0
scoreboard players set #m4_enabled cp.cfg 0
tag @e remove cp.ready
tag @e remove cp.heavy
tag @e remove cp.full_armor
tag @e remove cp.tier.t0
tag @e remove cp.tier.t1
tag @e remove cp.tier.t2
tag @e remove cp.tier.t3
tag @e remove cp.tier.t4
tag @e remove cp.gui.hint
scoreboard players set @a cp.gui 0
execute as @e[type=#cp:zombie_variants] run attribute @s minecraft:movement_speed modifier remove cp:zombie_speed
execute as @e[type=minecraft:skeleton] run attribute @s minecraft:movement_speed modifier remove cp:mob_skeleton_speed
execute as @e[type=minecraft:creeper] run attribute @s minecraft:movement_speed modifier remove cp:mob_creeper_speed
execute as @e[type=minecraft:ghast] run attribute @s minecraft:movement_speed modifier remove cp:mob_ghast_speed
execute as @e[type=minecraft:ravager] run attribute @s minecraft:movement_speed modifier remove cp:mob_ravager_speed
execute as @e[type=minecraft:piglin_brute] run attribute @s minecraft:movement_speed modifier remove cp:mob_piglin_brute_speed
execute as @e[type=minecraft:witch] run attribute @s minecraft:movement_speed modifier remove cp:mob_witch_speed
execute as @e[type=minecraft:vex] run attribute @s minecraft:armor modifier remove cp:mob_vex_armor
execute as @e[type=minecraft:enderman] run attribute @s minecraft:attack_damage modifier remove cp:mob_enderman_attack
execute as @e[type=minecraft:phantom] run attribute @s minecraft:movement_speed modifier remove cp:mob_phantom_speed
execute as @e[type=minecraft:silverfish] run attribute @s minecraft:movement_speed modifier remove cp:mob_silverfish_speed
execute as @e[type=minecraft:endermite] run attribute @s minecraft:movement_speed modifier remove cp:mob_endermite_speed
execute as @e[type=minecraft:slime] run attribute @s minecraft:movement_speed modifier remove cp:mob_slime_speed
execute as @e[type=minecraft:magma_cube] run attribute @s minecraft:movement_speed modifier remove cp:mob_magma_cube_speed
execute as @e[type=minecraft:zoglin] run attribute @s minecraft:movement_speed modifier remove cp:mob_zoglin_speed
execute as @e[type=minecraft:evoker] run attribute @s minecraft:max_health modifier remove cp:evoker_hp
execute as @e[type=minecraft:vex] run attribute @s minecraft:max_health modifier remove cp:vex_hp
effect clear @e[type=minecraft:hoglin] minecraft:resistance
