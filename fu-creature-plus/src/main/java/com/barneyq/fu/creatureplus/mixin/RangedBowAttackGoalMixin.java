package com.barneyq.fu.creatureplus.mixin;

import com.barneyq.fu.creatureplus.ai.SkeletonVariants;
import net.minecraft.world.entity.ai.goal.RangedBowAttackGoal;
import net.minecraft.world.entity.monster.Monster;
import net.minecraft.world.entity.monster.skeleton.AbstractSkeleton;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(RangedBowAttackGoal.class)
public abstract class RangedBowAttackGoalMixin {
    @Shadow
    @Final
    private Monster mob;

    /**
     * The fast skeleton variant has 1.5x attack speed, i.e. its attack interval
     * becomes 2/3 (40 ticks -> 27, 20 ticks -> 13 with normal rounding).
     */
    @ModifyVariable(
            method = "setMinAttackInterval",
            at = @At("HEAD"),
            argsOnly = true,
            index = 1
    )
    private int cp$shortenFastSkeletonAttackInterval(int interval) {
        if (this.mob instanceof AbstractSkeleton skeleton && SkeletonVariants.isFast(skeleton)) {
            return Math.max(1, Math.round(interval * 2.0F / 3.0F));
        }
        return interval;
    }
}
