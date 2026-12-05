package com.syal.syalmod;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;

public class SyalMod implements ModInitializer {
    public static final String MOD_ID = "syalmod";

    public static final ResourceKey<Item> RECALL_STONE_KEY = ResourceKey.create(
        Registries.ITEM,
        Identifier.fromNamespaceAndPath(MOD_ID, "recall_stone")
    );

    public static final Item RECALL_STONE = Registry.register(
        BuiltInRegistries.ITEM,
        RECALL_STONE_KEY,
        new RecallStoneItem(new Item.Properties().setId(RECALL_STONE_KEY).durability(5))
    );

    @Override
    public void onInitialize() {
        ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.TOOLS_AND_UTILITIES)
            .register(entries -> entries.accept(RECALL_STONE));
    }
}