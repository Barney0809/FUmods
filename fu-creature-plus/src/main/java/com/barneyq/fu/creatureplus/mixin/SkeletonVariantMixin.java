package com.barneyq.fu.creatureplus.mixin;

import com.barneyq.fu.creatureplus.ai.SkeletonVariants;
import net.minecraft.world.entity.Entity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Variants must be assigned after NBT is loaded (so loaded skeletons keep their
 * saved tag), but before the first real attack. The end of the first tick is a
 * safe point and also covers /summon and spawn-egg skeletons.
 */
@Mixin(Entity.class)
public abstract class SkeletonVariantMixin {
    @Inject(method = "tick", at = @At("TAIL"))
    private void cp$assignSkeletonVariant(CallbackInfo ci) {
        SkeletonVariants.ensureVariant((Entity) (Object) this);
    }
}
