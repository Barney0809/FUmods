# 生物初始化入口（只跑一次，结束后打 cp.ready）
# M1 威胁档
execute if entity @s[type=#cp:tier/t0] run tag @s add cp.tier.t0
execute if entity @s[type=#cp:tier/t1] run tag @s add cp.tier.t1
execute if entity @s[type=#cp:tier/t2] run tag @s add cp.tier.t2
execute if entity @s[type=#cp:tier/t3] run tag @s add cp.tier.t3
execute if entity @s[type=#cp:tier/t4] run tag @s add cp.tier.t4
# v0.2 单点改动
execute if entity @s[type=#cp:zombie_variants] run function cp:mob/zombie_speed
execute if entity @s[type=minecraft:cave_spider] run function cp:mob/cave_spider_init
execute if entity @s[type=minecraft:spider] run function cp:mob/spider_init
execute if entity @s[type=minecraft:drowned] run function cp:mob/drowned_init
execute if entity @s[type=minecraft:husk] run function cp:mob/husk_init
execute if entity @s[type=minecraft:frostbite] run function cp:mob/frostbite_init
execute if entity @s[type=minecraft:piglin] run function cp:mob/piglin_init
execute if entity @s[type=minecraft:bogged] run function cp:mob/bogged_init
execute if entity @s[type=minecraft:evoker] run function cp:mob/evoker_init
execute if entity @s[type=minecraft:hoglin] run function cp:mob/hoglin_init
execute if entity @s[type=minecraft:parched] run function cp:mob/parched_init
execute if entity @s[type=minecraft:pillager] run function cp:mob/pillager_init
execute if entity @s[type=minecraft:stray] run function cp:mob/stray_init
execute if entity @s[type=minecraft:vex] run function cp:mob/vex_init
execute if entity @s[type=minecraft:vindicator] run function cp:mob/vindicator_init
execute if entity @s[type=minecraft:skeleton] run function cp:mob/skeleton_init
execute if entity @s[type=minecraft:wither_skeleton] run function cp:mob/wither_skeleton_init
execute if entity @s[type=minecraft:skeleton] run attribute @s minecraft:movement_speed modifier add cp:mob_skeleton_speed 0.05 add_value
execute if entity @s[type=minecraft:creeper] run attribute @s minecraft:movement_speed modifier add cp:mob_creeper_speed 0.05 add_value
execute if entity @s[type=minecraft:ghast] run attribute @s minecraft:movement_speed modifier add cp:mob_ghast_speed 0.1 add_value
execute if entity @s[type=minecraft:ravager] run attribute @s minecraft:movement_speed modifier add cp:mob_ravager_speed 0.03 add_value
execute if entity @s[type=minecraft:piglin_brute] run attribute @s minecraft:movement_speed modifier add cp:mob_piglin_brute_speed 0.03 add_value
execute if entity @s[type=minecraft:witch] run attribute @s minecraft:movement_speed modifier add cp:mob_witch_speed 0.05 add_value
execute if entity @s[type=minecraft:vex] run attribute @s minecraft:armor modifier add cp:mob_vex_armor 2 add_value
execute if entity @s[type=minecraft:enderman] run attribute @s minecraft:attack_damage modifier add cp:mob_enderman_attack 2 add_value
execute if entity @s[type=minecraft:phantom] run attribute @s minecraft:movement_speed modifier add cp:mob_phantom_speed 0.1 add_value
execute if entity @s[type=minecraft:silverfish] run attribute @s minecraft:movement_speed modifier add cp:mob_silverfish_speed 0.05 add_value
execute if entity @s[type=minecraft:endermite] run attribute @s minecraft:movement_speed modifier add cp:mob_endermite_speed 0.05 add_value
execute if entity @s[type=minecraft:slime] run attribute @s minecraft:movement_speed modifier add cp:mob_slime_speed 0.03 add_value
execute if entity @s[type=minecraft:magma_cube] run attribute @s minecraft:movement_speed modifier add cp:mob_magma_cube_speed 0.03 add_value
execute if entity @s[type=minecraft:zoglin] run attribute @s minecraft:movement_speed modifier add cp:mob_zoglin_speed 0.03 add_value
tag @s add cp.ready
