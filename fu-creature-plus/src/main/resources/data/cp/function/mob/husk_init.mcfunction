execute store result score #roll cp.t run random value 1..2
execute if score #roll cp.t matches 1 run item replace entity @s weapon.mainhand with minecraft:iron_sword
execute if score #roll cp.t matches 2 run item replace entity @s weapon.mainhand with minecraft:iron_axe
execute if predicate cp:chance/husk_sharpness run function cp:mob/husk_sharpness
