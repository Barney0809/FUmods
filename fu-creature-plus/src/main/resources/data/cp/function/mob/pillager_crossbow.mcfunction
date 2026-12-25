execute store result score #roll cp.t run random value 1..3
execute if score #roll cp.t matches 1 run item replace entity @s weapon.mainhand with minecraft:crossbow[minecraft:enchantments={"minecraft:quick_charge":1}]
execute if score #roll cp.t matches 2 run item replace entity @s weapon.mainhand with minecraft:crossbow[minecraft:enchantments={"minecraft:quick_charge":2}]
execute if score #roll cp.t matches 3 run item replace entity @s weapon.mainhand with minecraft:crossbow[minecraft:enchantments={"minecraft:piercing":1}]
