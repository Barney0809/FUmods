package com.barneyq.fu.enchantpreview.mixin;

import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.DataSlot;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

/**
 * EnchantmentMenu inherits addDataSlot from AbstractContainerMenu. Mixin's
 * @Shadow does not resolve inherited protected methods, so call it through an
 * invoker accessor instead.
 */
@Mixin(AbstractContainerMenu.class)
public interface AbstractContainerMenuInvoker {
    @Invoker("addDataSlot")
    DataSlot cp$addDataSlot(DataSlot slot);
}
