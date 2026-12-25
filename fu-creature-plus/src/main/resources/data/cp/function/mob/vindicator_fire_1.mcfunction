execute store result score #difficulty cp.t run difficulty
execute if score #difficulty cp.t matches 3 run item replace entity @s weapon.mainhand with minecraft:iron_axe[minecraft:enchantments={"minecraft:sharpness":1,"minecraft:fire_aspect":1}]
