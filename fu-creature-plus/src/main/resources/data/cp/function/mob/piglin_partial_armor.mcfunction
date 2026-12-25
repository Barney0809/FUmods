execute store result score #roll cp.t run random value 1..3
execute if score #roll cp.t matches 1..3 run item replace entity @s armor.head with minecraft:golden_helmet
execute if score #roll cp.t matches 2..3 run item replace entity @s armor.chest with minecraft:golden_chestplate
execute if score #roll cp.t matches 3 run item replace entity @s armor.legs with minecraft:golden_leggings
data modify entity @s drop_chances set value {head:0.0f,chest:0.0f,legs:0.0f,feet:0.0f}
