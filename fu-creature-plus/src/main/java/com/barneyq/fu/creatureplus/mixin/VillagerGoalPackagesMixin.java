package com.barneyq.fu.creatureplus.mixin;

import net.minecraft.world.entity.ai.behavior.VillagerGoalPackages;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.ModifyConstant;
import org.spongepowered.asm.mixin.injection.Constant;

/**
 * Raise the villager panic multiplier. Vanilla panic is 1.5x; this mod uses
 * 1.58x, giving a nominal movement value of 0.395 instead of 0.375.
 *
 * This remains above the sped-up zombie movement (0.345) after the former
 * Living World data pack content was merged into this mod.
 *
 * Only the PANIC activity speed is changed; normal villager movement is not.
 */
@Mixin(VillagerGoalPackages.class)
public abstract class VillagerGoalPackagesMixin {
    @ModifyConstant(
            method = "getPanicPackage(F)Lcom/google/common/collect/ImmutableList;",
            constant = @Constant(floatValue = 1.5F)
    )
    private static float cp$raiseVillagerPanicSpeed(float original) {
        return 1.58F;
    }
}
