package com.barneyq.fu.creatureplus.mixin;

import com.barneyq.fu.creatureplus.ai.SpiderPounceGoal;
import net.minecraft.world.entity.ai.goal.LeapAtTargetGoal;
import net.minecraft.world.entity.monster.spider.Spider;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Spider.class)
public abstract class SpiderMixin {
    @Inject(method = "registerGoals", at = @At("TAIL"))
    private void cp$addPounce(CallbackInfo ci) {
        Spider self = (Spider) (Object) this;
        self.getGoalSelector().removeAllGoals(goal -> goal instanceof LeapAtTargetGoal);
        self.getGoalSelector().addGoal(3, new SpiderPounceGoal(self));
    }
}
