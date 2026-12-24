package com.example.arcanemod.registry;

import com.example.arcanemod.ArcaneMod;
import com.example.arcanemod.item.RoskomnadzorSwordItem;
import com.example.arcanemod.item.ZloibniyZayatsItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, ArcaneMod.MODID);

    public static final RegistryObject<Item> WHITE_BLOCK_ITEM = ITEMS.register("white_block",
            () -> new BlockItem(ModBlocks.WHITE_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> ORANGE_BLOCK_ITEM = ITEMS.register("orange_block",
            () -> new BlockItem(ModBlocks.ORANGE_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> MAGENTA_BLOCK_ITEM = ITEMS.register("magenta_block",
            () -> new BlockItem(ModBlocks.MAGENTA_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> LIGHT_BLUE_BLOCK_ITEM = ITEMS.register("light_blue_block",
            () -> new BlockItem(ModBlocks.LIGHT_BLUE_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> YELLOW_BLOCK_ITEM = ITEMS.register("yellow_block",
            () -> new BlockItem(ModBlocks.YELLOW_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> LIME_BLOCK_ITEM = ITEMS.register("lime_block",
            () -> new BlockItem(ModBlocks.LIME_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> PINK_BLOCK_ITEM = ITEMS.register("pink_block",
            () -> new BlockItem(ModBlocks.PINK_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> GRAY_BLOCK_ITEM = ITEMS.register("gray_block",
            () -> new BlockItem(ModBlocks.GRAY_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> LIGHT_GRAY_BLOCK_ITEM = ITEMS.register("light_gray_block",
            () -> new BlockItem(ModBlocks.LIGHT_GRAY_BLOCK.get(), new Item.Properties()));
    public static final RegistryObject<Item> CYAN_BLOCK_ITEM = ITEMS.register("cyan_block",
            () -> new BlockItem(ModBlocks.CYAN_BLOCK.get(), new Item.Properties()));

    public static final RegistryObject<Item> ARCANE_WORKBENCH_ITEM = ITEMS.register("arcane_workbench",
            () -> new BlockItem(ModBlocks.ARCANE_WORKBENCH.get(), new Item.Properties()));

    public static final RegistryObject<Item> ROSKOMNADZOR_SWORD = ITEMS.register("roskomnadzor_sword",
            () -> new RoskomnadzorSwordItem(new Item.Properties().stacksTo(1).fireResistant()));

    public static final RegistryObject<Item> ZLOIBNIY_ZAYATS = ITEMS.register("zloibniy_zayats",
            () -> new ZloibniyZayatsItem(new Item.Properties()
                    .stacksTo(16)
                    .food(ZloibniyZayatsItem.FOOD)));
}
