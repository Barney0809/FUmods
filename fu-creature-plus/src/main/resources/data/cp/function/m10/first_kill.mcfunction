scoreboard players add @s cp.discovered 1
execute if score #hints cp.cfg matches 1 run title @s actionbar {"text":"图鉴 +1（","color":"gold","extra":[{"score":{"name":"@s","objective":"cp.discovered"}},{"text":"/44）"}]}
