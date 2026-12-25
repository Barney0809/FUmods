package com.barneyq.fu.enchantpreview.mixin;

import java.util.ArrayList;
import java.util.List;

import com.barneyq.fu.enchantpreview.preview.EnchantmentPreviewAccess;
import net.minecraft.ChatFormatting;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.inventory.EnchantmentScreen;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.CommonComponents;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.inventory.EnchantmentMenu;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/**
 * Uses the server-computed preview sent through the menu DataSlots instead of
 * recomputing the result on the client. The client and server must expose the
 * same enchantment registry for the displayed names, but the list and levels
 * themselves are authoritative.
 */
@Mixin(EnchantmentScreen.class)
public abstract class EnchantmentScreenMixin {
    @Inject(
            method = "getClue(I)Lnet/minecraft/network/chat/Component;",
            at = @At("HEAD"),
            cancellable = true
    )
    private void cp$showAllActualEnchantments(
            int option,
            CallbackInfoReturnable<Component> cir
    ) {
        Minecraft minecraft = Minecraft.getInstance();
        if (minecraft.level == null) {
            return;
        }

        EnchantmentMenu menu = ((EnchantmentScreen) (Object) this).getMenu();
        EnchantmentPreviewAccess preview = (EnchantmentPreviewAccess) (Object) menu;
        int count = preview.cp$previewCount(option);
        if (count <= 0) {
            // 0: matching server mod not present / not synchronized yet.
            // -1: server computed the preview and this option is empty.
            return;
        }

        var enchantmentRegistry = minecraft.level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
        List<Component> lines = new ArrayList<>(count);
        for (int i = 0; i < count; i++) {
            int packed = preview.cp$previewData(option, i);
            int enchantmentId = packed >>> 8;
            int level = packed & 0xFF;
            var holder = enchantmentRegistry.get(enchantmentId);
            if (holder.isEmpty()) {
                continue;
            }
            lines.add(
                    Enchantment.getFullname(holder.get(), level)
                            .copy()
                            .withStyle(ChatFormatting.WHITE)
            );
        }

        if (lines.isEmpty()) {
            return;
        }
        cir.setReturnValue(CommonComponents.joinLines(lines));
    }
}
