execute store result score #roll cp.t run random value 1..2
execute if score #roll cp.t matches 1 run function cp:mob/vindicator_axe_1
execute if score #roll cp.t matches 2 run function cp:mob/vindicator_axe_2
