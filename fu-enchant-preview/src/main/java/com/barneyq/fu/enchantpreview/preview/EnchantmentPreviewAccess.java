package com.barneyq.fu.enchantpreview.preview;

/**
 * Server-synchronized data exposed by the modified EnchantmentMenu.
 * A count of 0 means that no server-side preview is available (for example a
 * client without the matching server mod). -1 means the server computed the
 * preview and the option has no enchantments.
 */
public interface EnchantmentPreviewAccess {
    int cp$previewCount(int option);

    /**
     * @return packed {@code (enchantment registry id << 8) | level}
     */
    int cp$previewData(int option, int index);
}
