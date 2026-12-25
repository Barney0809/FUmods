package com.barneyq.fu.creatureplus.mixin;

import com.barneyq.fu.creatureplus.ai.ChargeAttackGoal;
import net.minecraft.world.entity.monster.Ravager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Ravager.class)
public abstract class RavagerMixin {
    @Inject(method = "registerGoals", at = @At("TAIL"))
    private void cp$addCharge(CallbackInfo ci) {
        Ravager self = (Ravager) (Object) this;
        self.getGoalSelector().addGoal(1, new ChargeAttackGoal(self));
    }
}
