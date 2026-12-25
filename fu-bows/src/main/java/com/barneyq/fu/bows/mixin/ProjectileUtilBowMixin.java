package com.barneyq.fu.bows.mixin;

import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.projectile.ProjectileUtil;
import net.minecraft.world.item.BowItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Vanilla's bow lookup only recognizes the exact minecraft:bow item. Treat
 * BowItem subclasses (our material bows) as bows for the same lookup.
 */
@Mixin(ProjectileUtil.class)
public final class ProjectileUtilBowMixin {
    @Inject(
            method = "getWeaponHoldingHand(Lnet/minecraft/world/entity/LivingEntity;Lnet/minecraft/world/item/Item;)Lnet/minecraft/world/InteractionHand;",
            at = @At("HEAD"),
            cancellable = true
    )
    private static void cp$findCustomBowHand(
            LivingEntity entity,
            Item item,
            CallbackInfoReturnable<InteractionHand> cir
    ) {
        if (item != Items.BOW) {
            return;
        }
        if (entity.getMainHandItem().getItem() instanceof BowItem) {
            cir.setReturnValue(InteractionHand.MAIN_HAND);
        } else if (entity.getOffhandItem().getItem() instanceof BowItem) {
            cir.setReturnValue(InteractionHand.OFF_HAND);
        }
    }
}
