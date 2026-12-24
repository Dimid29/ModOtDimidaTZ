package com.example.arcanemod.registry;

import com.example.arcanemod.ArcaneMod;
import com.example.arcanemod.block.ArcaneWorkbenchBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, ArcaneMod.MODID);

    public static final RegistryObject<Block> WHITE_BLOCK = BLOCKS.register("white_block",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.SNOW).strength(2.0f)));
    public static final RegistryObject<Block> ORANGE_BLOCK = BLOCKS.register("orange_block",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE).strength(2.0f)));
    public static final RegistryObject<Block> MAGENTA_BLOCK = BLOCKS.register("magenta_block",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_MAGENTA).strength(2.0f)));
    public static final RegistryObject<Block> LIGHT_BLUE_BLOCK = BLOCKS.register("light_blue_block",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_BLUE).strength(2.0f)));
    public static final RegistryObject<Block> YELLOW_BLOCK = BLOCKS.register("yellow_block",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_YELLOW).strength(2.0f)));
    public static final RegistryObject<Block> LIME_BLOCK = BLOCKS.register("lime_block",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GREEN).strength(2.0f)));
    public static final RegistryObject<Block> PINK_BLOCK = BLOCKS.register("pink_block",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_PINK).strength(2.0f)));
    public static final RegistryObject<Block> GRAY_BLOCK = BLOCKS.register("gray_block",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_GRAY).strength(2.0f)));
    public static final RegistryObject<Block> LIGHT_GRAY_BLOCK = BLOCKS.register("light_gray_block",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_LIGHT_GRAY).strength(2.0f)));
    public static final RegistryObject<Block> CYAN_BLOCK = BLOCKS.register("cyan_block",
            () -> new Block(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_CYAN).strength(2.0f)));

    public static final RegistryObject<Block> ARCANE_WORKBENCH = BLOCKS.register("arcane_workbench",
            () -> new ArcaneWorkbenchBlock(BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).strength(2.5f)));
}
