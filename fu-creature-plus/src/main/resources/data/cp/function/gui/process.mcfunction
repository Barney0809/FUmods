dialog show @a[scores={cp.gui=1}] cp:bestiary
execute as @a[scores={cp.gui=2}] run function cp:m10/stats
scoreboard players enable @a[scores={cp.gui=1..}] cp.gui
scoreboard players set @a[scores={cp.gui=1..}] cp.gui 0
