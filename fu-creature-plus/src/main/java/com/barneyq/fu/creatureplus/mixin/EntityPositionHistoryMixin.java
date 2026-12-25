package com.barneyq.fu.creatureplus.mixin;

import com.barneyq.fu.creatureplus.ai.SpearLagCompensation;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Entity.class)
public abstract class EntityPositionHistoryMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void cp$recordSpearPositionHistory(CallbackInfo ci) {
        SpearLagCompensation.recordPosition((Entity) (Object) this);
    }
}
