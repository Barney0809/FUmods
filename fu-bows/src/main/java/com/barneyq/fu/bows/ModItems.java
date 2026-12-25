package com.barneyq.fu.bows;

import java.util.function.Function;

import com.barneyq.fu.bows.item.MaterialBowItem;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Item;

public final class ModItems {
    public static final Item COPPER_BOW = register(
            "copper_bow",
            properties -> new MaterialBowItem(
                    properties
                            .stacksTo(1)
                            .durability(512)
                            .enchantable(13)
                            .repairable(ItemTags.COPPER_TOOL_MATERIALS),
                    2.2D
            )
    );

    public static final Item IRON_BOW = register(
            "iron_bow",
            properties -> new MaterialBowItem(
                    properties
                            .stacksTo(1)
                            .durability(768)
                            .enchantable(14)
                            .repairable(ItemTags.IRON_TOOL_MATERIALS),
                    2.4D
            )
    );

    public static final Item GOLDEN_BOW = register(
            "golden_bow",
            properties -> new MaterialBowItem(
                    properties
                            .stacksTo(1)
                            .durability(256)
                            .enchantable(22)
                            .repairable(ItemTags.GOLD_TOOL_MATERIALS),
                    2.3D
            )
    );

    public static final Item DIAMOND_BOW = register(
            "diamond_bow",
            properties -> new MaterialBowItem(
                    properties
                            .stacksTo(1)
                            .durability(1536)
                            .enchantable(10)
                            .repairable(ItemTags.DIAMOND_TOOL_MATERIALS),
                    2.7D
            )
    );

    public static final Item NETHERITE_BOW = register(
            "netherite_bow",
            properties -> new MaterialBowItem(
                    properties
                            .stacksTo(1)
                            .durability(2300)
                            .enchantable(15)
                            .repairable(ItemTags.NETHERITE_TOOL_MATERIALS)
                            .fireResistant(),
                    3.1D
            )
    );

    private ModItems() {
    }

    public static void init() {
        // Class-loading this class registers all items.
    }

    private static Item register(String path, Function<Item.Properties, Item> factory) {
        Identifier id = Identifier.fromNamespaceAndPath(FUBows.MOD_ID, path);
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, id);
        return Registry.register(
                BuiltInRegistries.ITEM,
                key,
                factory.apply(new Item.Properties().setId(key))
        );
    }
}
