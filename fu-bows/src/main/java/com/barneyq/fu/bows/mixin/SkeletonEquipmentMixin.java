package com.barneyq.fu.bows.mixin;

import com.barneyq.fu.bows.ModItems;
import net.minecraft.util.RandomSource;
import net.minecraft.world.DifficultyInstance;
import net.minecraft.world.entity.EquipmentSlot;
import net.minecraft.world.entity.monster.skeleton.AbstractSkeleton;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Ranged skeleton family (skeleton, stray, bogged, parched): on initial
 * spawning, replace the vanilla bow with a random iron-or-lower material bow
 * half of the time. Wither skeletons override their equipment with a sword,
 * so they are unaffected.
 */
@Mixin(AbstractSkeleton.class)
public final class SkeletonEquipmentMixin {
    private static final float CUSTOM_BOW_CHANCE = 0.5F;

    @Inject(
            method = "populateDefaultEquipmentSlots(Lnet/minecraft/util/RandomSource;Lnet/minecraft/world/DifficultyInstance;)V",
            at = @At("TAIL")
    )
    private void cp$giveMaterialBow(
            RandomSource random,
            DifficultyInstance difficulty,
            CallbackInfo ci
    ) {
        AbstractSkeleton self = (AbstractSkeleton) (Object) this;
        ItemStack current = self.getMainHandItem();
        if (current.getItem() != Items.BOW || random.nextFloat() >= CUSTOM_BOW_CHANCE) {
            return;
        }

        Item[] candidates = {
                ModItems.COPPER_BOW,
                ModItems.GOLDEN_BOW,
                ModItems.IRON_BOW
        };
        self.setItemSlot(EquipmentSlot.MAINHAND, new ItemStack(candidates[random.nextInt(candidates.length)]));
    }
}
