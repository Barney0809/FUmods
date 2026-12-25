execute store result score #roll cp.t run random value 1..3
execute if score #roll cp.t matches 1 run effect give @s minecraft:speed 60 0
execute if score #roll cp.t matches 2 run effect give @s minecraft:resistance 60 0
execute if score #roll cp.t matches 3 run effect give @s minecraft:regeneration 60 0
