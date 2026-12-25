execute store result score #roll cp.t run random value 1..3
execute if score #roll cp.t matches 1 run item replace entity @s weapon.mainhand with minecraft:bow[minecraft:enchantments={"minecraft:power":1}]
execute if score #roll cp.t matches 2 run item replace entity @s weapon.mainhand with minecraft:bow[minecraft:enchantments={"minecraft:power":2}]
execute if score #roll cp.t matches 3 run item replace entity @s weapon.mainhand with minecraft:bow[minecraft:enchantments={"minecraft:punch":1}]
