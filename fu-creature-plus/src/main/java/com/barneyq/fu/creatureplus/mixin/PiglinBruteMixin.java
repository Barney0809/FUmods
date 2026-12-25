package com.barneyq.fu.creatureplus.mixin;

import com.barneyq.fu.creatureplus.ai.ChargeAttackGoal;
import net.minecraft.world.entity.monster.piglin.PiglinBrute;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(PiglinBrute.class)
public abstract class PiglinBruteMixin {
    @Inject(method = "<init>", at = @At("RETURN"))
    private void cp$addCharge(CallbackInfo ci) {
        PiglinBrute self = (PiglinBrute) (Object) this;
        self.getGoalSelector().addGoal(1, new ChargeAttackGoal(self));
    }
}
