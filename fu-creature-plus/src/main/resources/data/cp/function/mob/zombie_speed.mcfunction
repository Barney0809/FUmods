# 僵尸类步行变种：成年 → 0.345（Java 小僵尸速度）；小僵尸保持原版
# 冻尸基础 0.21，其余 0.23，补偿量不同；僵尸猪灵再 +0.015（0.36）
execute unless entity @s[nbt={IsBaby:1b}] if entity @s[type=minecraft:frostbite] run attribute @s minecraft:movement_speed modifier add cp:zombie_speed 0.135 add_value
execute unless entity @s[nbt={IsBaby:1b}] unless entity @s[type=minecraft:frostbite] unless entity @s[type=minecraft:zombified_piglin] run attribute @s minecraft:movement_speed modifier add cp:zombie_speed 0.115 add_value
execute unless entity @s[nbt={IsBaby:1b}] if entity @s[type=minecraft:zombified_piglin] run attribute @s minecraft:movement_speed modifier add cp:zombie_speed 0.130 add_value
