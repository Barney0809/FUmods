package com.barneyq.fu.creatureplus.mixin;

import com.barneyq.fu.creatureplus.ai.PillagerRetreatGoal;
import net.minecraft.world.entity.monster.illager.Pillager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Pillager.class)
public abstract class PillagerMixin {
    @Inject(method = "registerGoals", at = @At("TAIL"))
    private void cp$addRetreat(CallbackInfo ci) {
        Pillager self = (Pillager) (Object) this;
        self.getGoalSelector().addGoal(1, new PillagerRetreatGoal(self));
    }
}
