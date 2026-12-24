package dev.meowmeowz2.lumenite.registry;

import dev.meowmeowz2.lumenite.LumeniteMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModItems {
    public static final Item LUMENITE_SHARD = register("lumenite_shard");
    public static final Item LUMENITE_INGOT = register("lumenite_ingot");

    private ModItems() {}

    private static Item register(String name) {
        Identifier id = Identifier.of(LumeniteMod.MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        return Items.register(key, Item::new, new Item.Settings());
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(LUMENITE_SHARD);
            entries.add(LUMENITE_INGOT);
        });
    }
}
