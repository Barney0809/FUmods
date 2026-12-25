# 8% 重弓手（Power III / Punch II）；其余 25% 普通附魔弓（Power II）
execute if predicate cp:chance/heavy_archer run function cp:mob/skeleton_heavy
execute if predicate cp:chance/skeleton_bow unless entity @s[tag=cp.heavy] run item replace entity @s weapon.mainhand with minecraft:bow[minecraft:enchantments={"minecraft:power":2}]
