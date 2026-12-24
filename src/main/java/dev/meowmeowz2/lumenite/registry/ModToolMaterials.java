package dev.meowmeowz2.lumenite.registry;

import dev.meowmeowz2.lumenite.LumeniteMod;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.block.Block;
import net.minecraft.item.Item;
import net.minecraft.util.Identifier;

public final class ModToolMaterials {
    public static final TagKey<Block> INCORRECT_BLOCKS = TagKey.of(
            RegistryKeys.BLOCK, Identifier.of("minecraft", "incorrect_for_diamond_tool"));
    public static final TagKey<Item> REPAIR_ITEMS = TagKey.of(
            RegistryKeys.ITEM, Identifier.of(LumeniteMod.MOD_ID, "repairs_lumenite"));

    public static final ToolMaterial LUMENITE = new ToolMaterial(
            INCORRECT_BLOCKS, 1080, 8.5f, 2.0f, 18, REPAIR_ITEMS);

    private ModToolMaterials() {}
}
