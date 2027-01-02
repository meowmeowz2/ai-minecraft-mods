package dev.meowmeowz2.lumenite.registry;

import dev.meowmeowz2.lumenite.LumeniteMod;
import dev.meowmeowz2.lumenite.block.LumeniteGlassPaneBlock;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.minecraft.block.AbstractBlock;
import net.minecraft.block.Block;
import net.minecraft.block.Blocks;
import net.minecraft.block.PaneBlock;
import net.minecraft.block.SlabBlock;
import net.minecraft.block.StairsBlock;
import net.minecraft.block.WallBlock;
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
    public static final Block LUMENITE_BRICK_WALL = register("lumenite_brick_wall", WallBlock::new,
            AbstractBlock.Settings.create().strength(4.0f).requiresTool());

    public static final Block CRACKED_LUMENITE_BRICKS = register("cracked_lumenite_bricks", AbstractBlock.Settings.create().strength(4.0f).requiresTool());
    public static final Block CHISELED_LUMENITE = register("chiseled_lumenite", AbstractBlock.Settings.create().strength(4.0f).requiresTool());
    public static final Block LUMENITE_PILLAR = register("lumenite_pillar", net.minecraft.block.PillarBlock::new, AbstractBlock.Settings.create().strength(4.0f).requiresTool());
    public static final Block LUMENITE_TILES = register("lumenite_tiles", AbstractBlock.Settings.create().strength(4.0f).requiresTool());
    public static final Block LUMENITE_GLASS = register("lumenite_glass", AbstractBlock.Settings.create().strength(0.3f).nonOpaque());
    public static final Block LUMENITE_GLASS_PANE = register("lumenite_glass_pane", LumeniteGlassPaneBlock::new,
            AbstractBlock.Settings.create().strength(0.3f).nonOpaque());
    public static final Block LUMENITE_LAMP = register("lumenite_lamp", AbstractBlock.Settings.create().strength(2.0f).luminance(state -> 15));
    public static final Block LUMENITE_CLUSTER = register("lumenite_cluster", AbstractBlock.Settings.create().noCollision().nonOpaque().breakInstantly());

    private ModBlocks() {}

    private static Block register(String name, AbstractBlock.Settings settings) {
        return register(name, Block::new, settings);
    }

    private static Block register(String name, Function<AbstractBlock.Settings, Block> factory,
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
            entries.add(LUMENITE_BRICK_WALL);
            entries.add(CRACKED_LUMENITE_BRICKS);
            entries.add(CHISELED_LUMENITE);
            entries.add(LUMENITE_PILLAR);
            entries.add(LUMENITE_TILES);
            entries.add(LUMENITE_GLASS);
            entries.add(LUMENITE_GLASS_PANE);
            entries.add(LUMENITE_LAMP);
            entries.add(LUMENITE_CLUSTER);
        });
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL).register(entries -> {
            entries.add(LUMENITE_ORE);
            entries.add(DEEPSLATE_LUMENITE_ORE);
        });
    }
}
