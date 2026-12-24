package dev.meowmeowz2.lumenite.registry;

import dev.meowmeowz2.lumenite.LumeniteMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModItems {
    public static final Item LUMENITE_SHARD = register("lumenite_shard");
    public static final Item LUMENITE_INGOT = register("lumenite_ingot");

    public static final Item LUMENITE_PICKAXE = register("lumenite_pickaxe",
            new Item.Settings().pickaxe(ModToolMaterials.LUMENITE, 1.0f, -2.8f));
    public static final Item LUMENITE_SHOVEL = register("lumenite_shovel",
            new Item.Settings().shovel(ModToolMaterials.LUMENITE, 1.5f, -3.0f));
    public static final Item LUMENITE_HOE = register("lumenite_hoe",
            new Item.Settings().hoe(ModToolMaterials.LUMENITE, 0.0f, -3.0f));
    public static final Item LUMENITE_AXE = register("lumenite_axe",
            new Item.Settings().axe(ModToolMaterials.LUMENITE, 5.0f, -3.0f));
    public static final Item LUMENITE_SWORD = register("lumenite_sword",
            new Item.Settings().sword(ModToolMaterials.LUMENITE, 3.0f, -2.4f));

    public static final Item LUMENITE_HELMET = registerArmor("lumenite_helmet", EquipmentType.HELMET);
    public static final Item LUMENITE_CHESTPLATE = registerArmor("lumenite_chestplate", EquipmentType.CHESTPLATE);
    public static final Item LUMENITE_LEGGINGS = registerArmor("lumenite_leggings", EquipmentType.LEGGINGS);
    public static final Item LUMENITE_BOOTS = registerArmor("lumenite_boots", EquipmentType.BOOTS);

    private ModItems() {}

    private static Item register(String name) {
        return register(name, new Item.Settings());
    }

    private static Item register(String name, Item.Settings settings) {
        Identifier id = Identifier.of(LumeniteMod.MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        return Items.register(key, Item::new, settings);
    }

    private static Item registerArmor(String name, EquipmentType type) {
        Item.Settings settings = new Item.Settings()
                .armor(ModArmorMaterials.LUMENITE, type)
                .maxDamage(type.getMaxDamage(ModArmorMaterials.BASE_DURABILITY));
        return register(name, settings);
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS).register(entries -> {
            entries.add(LUMENITE_SHARD);
            entries.add(LUMENITE_INGOT);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.TOOLS).register(entries -> {
            entries.add(LUMENITE_PICKAXE);
            entries.add(LUMENITE_SHOVEL);
            entries.add(LUMENITE_HOE);
            entries.add(LUMENITE_AXE);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT).register(entries -> {
            entries.add(LUMENITE_SWORD);
            entries.add(LUMENITE_HELMET);
            entries.add(LUMENITE_CHESTPLATE);
            entries.add(LUMENITE_LEGGINGS);
            entries.add(LUMENITE_BOOTS);
        });
    }
}
