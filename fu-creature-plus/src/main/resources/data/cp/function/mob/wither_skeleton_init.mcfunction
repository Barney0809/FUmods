# 20% 铁剑（Sharpness I）；10% 抗性 I
execute if predicate cp:chance/wither_sword run item replace entity @s weapon.mainhand with minecraft:iron_sword[minecraft:enchantments={"minecraft:sharpness":1}]
execute if predicate cp:chance/wither_resistance run effect give @s minecraft:resistance infinite 0 true
