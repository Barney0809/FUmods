package com.barneyq.fu.creatureplus.mixin;

import net.minecraft.world.entity.monster.skeleton.AbstractSkeleton;
import net.minecraft.world.entity.projectile.arrow.AbstractArrow;
import net.minecraft.world.item.ItemStack;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(AbstractSkeleton.class)
public interface AbstractSkeletonInvoker {
    @Invoker("getArrow")
    AbstractArrow cp$getArrow(ItemStack projectile, float power, ItemStack weapon);
}
