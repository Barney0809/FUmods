package com.barneyq.fu.bows.mixin;

import net.minecraft.world.entity.monster.skeleton.AbstractSkeleton;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * The skeleton's weapon-goal reassessment and pickup check use the exact
 * minecraft:bow item. Keep their behavior while accepting BowItem subclasses.
 */
@Mixin(AbstractSkeleton.class)
public final class AbstractSkeletonBowMixin {
    @Redirect(
            method = "reassessWeaponGoal",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/ItemStack;is(Ljava/lang/Object;)Z"
            )
    )
    private boolean cp$isBowForGoal(ItemStack stack, Object item) {
        if (!(item instanceof Item itemType)) {
            return false;
        }
        return stack.is(itemType) || (itemType == Items.BOW && stack.getItem() instanceof BowItem);
    }

    @Inject(
            method = "canUseNonMeleeWeapon(Lnet/minecraft/world/item/ItemStack;)Z",
            at = @At("HEAD"),
            cancellable = true
    )
    private void cp$canUseCustomBow(ItemStack stack, CallbackInfoReturnable<Boolean> cir) {
        if (stack.getItem() instanceof BowItem) {
            cir.setReturnValue(true);
        }
    }
}
