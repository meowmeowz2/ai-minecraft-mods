package dev.meowmeowz2.lumenite.registry;

import dev.meowmeowz2.lumenite.LumeniteMod;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.SlabBlock;
import net.minecraft.block.StairsBlock;
import java.util.function.Function;
import net.minecraft.item.ItemGroups;
import net.minecraft.item.Items;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.util.Identifier;

public final class ModBlocks {
    public static final Block LUMENITE_ORE = register("lumenite_ore",
            AbstractBlock.Settings.create().strength(3.0f).requiresTool());
    public static final Block DEEPSLATE_LUMENITE_ORE = register("deepslate_lumenite_ore",
            AbstractBlock.Settings.create().strength(4.5f).requiresTool());
    public static final Block LUMENITE_BLOCK = register("lumenite_block",
            AbstractBlock.Settings.create().strength(5.0f).requiresTool());
    public static final Block LUMENITE_BRICKS = register("lumenite_bricks",
            AbstractBlock.Settings.create().strength(4.0f).requiresTool());
    public static final Block LUMENITE_BRICK_SLAB = register("lumenite_brick_slab", SlabBlock::new,
            AbstractBlock.Settings.create().strength(4.0f).requiresTool());
    public static final Block LUMENITE_BRICK_STAIRS = register("lumenite_brick_stairs",
            settings -> new StairsBlock(LUMENITE_BRICKS.getDefaultState(), settings),
            AbstractBlock.Settings.create().strength(4.0f).requiresTool());

    private ModBlocks() {}

    private static Block register(String name, AbstractBlock.Settings settings) {
        return register(name, Block::new, settings);
    }

    private static Block register(String name, Function<AbstractBlock.Settings, ? extends Block> factory,
                                  AbstractBlock.Settings settings) {
        Identifier id = Identifier.of(LumeniteMod.MOD_ID, name);
        RegistryKey<Block> key = RegistryKey.of(RegistryKeys.BLOCK, id);
        Block block = Blocks.register(key, factory, settings);
        Items.register(block);
        return block;
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.BUILDING_BLOCKS).register(entries -> {
            entries.add(LUMENITE_BLOCK);
            entries.add(LUMENITE_BRICKS);
            entries.add(LUMENITE_BRICK_SLAB);
            entries.add(LUMENITE_BRICK_STAIRS);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
            entries.add(LUMENITE_ORE);
            entries.add(DEEPSLATE_LUMENITE_ORE);
        });
    }
}
