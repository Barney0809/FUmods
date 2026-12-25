package com.barneyq.fu.bows.mixin;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * RangedBowAttackGoal uses LivingEntity#isHolding(Items.BOW). Without this,
 * a skeleton holding one of our bows never enters its bow attack goal.
 */
@Mixin(LivingEntity.class)
public final class LivingEntityBowMixin {
    @Inject(
            method = "isHolding(Lnet/minecraft/world/item/Item;)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    private void cp$isHoldingCustomBow(Item item, CallbackInfoReturnable<Boolean> cir) {
        if (item != Items.BOW) {
            return;
        }
        LivingEntity self = (LivingEntity) (Object) this;
        if (self.getMainHandItem().getItem() instanceof BowItem
                || self.getOffhandItem().getItem() instanceof BowItem) {
            cir.setReturnValue(true);
        }
    }
}
