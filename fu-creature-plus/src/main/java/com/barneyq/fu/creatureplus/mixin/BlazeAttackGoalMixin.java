package com.barneyq.fu.creatureplus.mixin;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.Constant;
import org.spongepowered.asm.mixin.injection.ModifyConstant;

@Mixin(targets = "net.minecraft.world.entity.monster.Blaze$BlazeAttackGoal")
public abstract class BlazeAttackGoalMixin {
    /**
     * Vanilla fires at attackStep 2..4 (3 fireballs).
     * Raising the continuation threshold to 6 makes it fire at 2..6 (5 fireballs).
     */
    @ModifyConstant(
            method = "tick",
            constant = @Constant(intValue = 4)
    )
    private int cp$fiveFireballBurst(int original) {
        return 6;
    }
}
