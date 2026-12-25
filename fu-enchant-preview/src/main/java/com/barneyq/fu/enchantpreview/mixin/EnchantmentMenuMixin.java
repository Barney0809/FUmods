package com.barneyq.fu.enchantpreview.mixin;

import java.util.List;

import com.barneyq.fu.enchantpreview.preview.EnchantmentPreviewAccess;
import net.minecraft.core.HolderGetter;
import net.minecraft.core.registries.Registries;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.Container;
import net.minecraft.world.inventory.ContainerLevelAccess;
import net.minecraft.world.inventory.DataSlot;
import net.minecraft.world.inventory.EnchantmentMenu;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.world.item.enchantment.EnchantmentInstance;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

/**
 * Computes the full per-option enchantment list on the server and exposes it
 * through synchronized DataSlots. This is authoritative: it is produced by the
 * same EnchantmentMenu#getEnchantmentList method that the actual
 * clickMenuButton path uses, so it cannot disagree with the applied result.
 */
@Mixin(EnchantmentMenu.class)
public abstract class EnchantmentMenuMixin implements EnchantmentPreviewAccess {
    @Unique
    private static final int CP$MAX_PREVIEW_ENTRIES = 8;

    @Unique
    private final int[] cp$previewCounts = new int[3];

    // packed (enchantment registry id << 8) | level
    @Unique
    private final int[] cp$previewData = new int[3 * CP$MAX_PREVIEW_ENTRIES];

    @Shadow
    @Final
    private Container enchantSlots;

    @Shadow
    @Final
    private ContainerLevelAccess access;

    @Shadow
    @Final
    public int[] costs;

    @Shadow
    private List<EnchantmentInstance> getEnchantmentList(HolderGetter.Provider registryProvider, ItemStack stack, int option, int cost) {
        throw new AssertionError();
    }

    @Inject(
            method = "<init>(ILnet/minecraft/world/entity/player/Inventory;Lnet/minecraft/world/inventory/ContainerLevelAccess;)V",
            at = @At("RETURN")
    )
    private void cp$registerPreviewDataSlots(
            int containerId,
            net.minecraft.world.entity.player.Inventory inventory,
            ContainerLevelAccess access,
            CallbackInfo ci
    ) {
        AbstractContainerMenuInvoker invoker = (AbstractContainerMenuInvoker) (Object) this;
        for (int i = 0; i < cp$previewCounts.length; i++) {
            invoker.cp$addDataSlot(DataSlot.shared(cp$previewCounts, i));
        }
        for (int i = 0; i < cp$previewData.length; i++) {
            invoker.cp$addDataSlot(DataSlot.shared(cp$previewData, i));
        }
    }

    @Inject(method = "slotsChanged", at = @At("TAIL"))
    private void cp$refreshPreview(Container container, CallbackInfo ci) {
        if (container != this.enchantSlots) {
            return;
        }

        ItemStack stack = this.enchantSlots.getItem(0);
        this.access.execute((level, pos) -> {
            if (level instanceof ServerLevel serverLevel) {
                this.cp$buildPreview(serverLevel, stack);
            }
        });
    }

    @Unique
    private void cp$buildPreview(ServerLevel level, ItemStack stack) {
        boolean validItem = !stack.isEmpty() && stack.isEnchantable();
        var enchantmentRegistry = level.registryAccess().lookupOrThrow(Registries.ENCHANTMENT);
        var holderIds = enchantmentRegistry.asHolderIdMap();

        for (int option = 0; option < 3; option++) {
            // -1: the server answered; count 0 is reserved for "no server mod".
            this.cp$previewCounts[option] = -1;
            if (!validItem || this.costs[option] <= 0) {
                continue;
            }

            List<EnchantmentInstance> result = this.getEnchantmentList(
                    level.registryAccess(),
                    stack,
                    option,
                    this.costs[option]
            );
            int count = Math.min(result.size(), CP$MAX_PREVIEW_ENTRIES);
            if (count == 0) {
                continue;
            }

            this.cp$previewCounts[option] = count;
            int base = option * CP$MAX_PREVIEW_ENTRIES;
            for (int i = 0; i < count; i++) {
                EnchantmentInstance instance = result.get(i);
                int id = holderIds.getId(instance.enchantment());
                this.cp$previewData[base + i] = (id << 8) | (instance.level() & 0xFF);
            }
        }
    }

    @Override
    public int cp$previewCount(int option) {
        if (option < 0 || option >= this.cp$previewCounts.length) {
            return 0;
        }
        return this.cp$previewCounts[option];
    }

    @Override
    public int cp$previewData(int option, int index) {
        if (option < 0 || option >= 3 || index < 0 || index >= CP$MAX_PREVIEW_ENTRIES) {
            return 0;
        }
        return this.cp$previewData[option * CP$MAX_PREVIEW_ENTRIES + index];
    }
}
