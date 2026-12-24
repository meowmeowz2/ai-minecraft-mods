package dev.meowmeowz2.lumenite.registry;

import dev.meowmeowz2.lumenite.LumeniteMod;
import net.minecraft.item.Item;
import net.minecraft.item.equipment.ArmorMaterial;
import net.minecraft.item.equipment.EquipmentAssetKeys;
import net.minecraft.item.equipment.EquipmentType;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.sound.SoundEvents;
import net.minecraft.util.Identifier;

import java.util.Map;

public final class ModArmorMaterials {
    public static final int BASE_DURABILITY = 28;
    public static final TagKey<Item> REPAIR_ITEMS = TagKey.of(
            RegistryKeys.ITEM, Identifier.of(LumeniteMod.MOD_ID, "repairs_lumenite"));

    public static final ArmorMaterial LUMENITE = new ArmorMaterial(
            BASE_DURABILITY,
            Map.of(
                    EquipmentType.HELMET, 3,
                    EquipmentType.CHESTPLATE, 6,
                    EquipmentType.LEGGINGS, 5,
                    EquipmentType.BOOTS, 2
            ),
            18,
            SoundEvents.ITEM_ARMOR_EQUIP_DIAMOND,
            1.0f,
            0.0f,
            REPAIR_ITEMS,
            EquipmentAssetKeys.register(LumeniteMod.MOD_ID)
    );

    private ModArmorMaterials() {}
}
