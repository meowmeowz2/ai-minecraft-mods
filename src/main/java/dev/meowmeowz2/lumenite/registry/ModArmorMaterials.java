package dev.meowmeowz2.lumenite.registry;

import dev.meowmeowz2.lumenite.LumeniteMod;
import net.minecraft.item.Item;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

import java.util.Map;

public final class ModArmorMaterials {
    public static final int BASE_DURABILITY = 38;
    public static final TagKey<Item> REPAIR_ITEMS = TagKey.of(
            RegistryKeys.ITEM, Identifier.of(LumeniteMod.MOD_ID, "repairs_lumenite"));
    public static final RegistryKey<net.minecraft.item.equipment.EquipmentAsset> LUMENITE_ASSET =
            RegistryKey.of(EquipmentAssetKeys.REGISTRY_KEY, Identifier.of(LumeniteMod.MOD_ID, "lumenite"));

    public static final ArmorMaterial LUMENITE = new ArmorMaterial(
            BASE_DURABILITY,
            Map.of(
                    EquipmentType.HELMET, 4,
                    EquipmentType.CHESTPLATE, 9,
                    EquipmentType.LEGGINGS, 7,
                    EquipmentType.BOOTS, 4
            ),
            18,
            SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND,
            2.5f,
            0.1f,
            REPAIR_ITEMS,
            LUMENITE_ASSET
    );

    private ModArmorMaterials() {}
}
