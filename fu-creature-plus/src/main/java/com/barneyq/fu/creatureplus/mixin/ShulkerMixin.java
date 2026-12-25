package com.barneyq.fu.creatureplus.mixin;

import net.minecraft.world.entity.monster.Shulker;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(Shulker.class)
public abstract class ShulkerMixin {
    /**
     * Vanilla: when health is below 50%, each damage event has a 1-in-4 (25%) chance
     * to teleport away. Change that to 1-in-10 (10%).
     *
     * This only affects the below-half-health escape teleport. The above-half
     * shulker-bullet teleport/duplication path is intentionally unchanged.
     */
    @ModifyConstant(
            method = "hurtServer(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/damagesource/DamageSource;F)Z",
            constant = @Constant(intValue = 4)
    )
    private int cp$reduceLowHealthTeleportChance(int original) {
        return 10;
    }
}
