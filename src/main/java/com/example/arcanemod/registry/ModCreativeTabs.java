package com.example.arcanemod.registry;

import com.example.arcanemod.ArcaneMod;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.RegistryObject;

public class ModCreativeTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, ArcaneMod.MODID);

    public static final RegistryObject<CreativeModeTab> ARCANE_TAB = TABS.register("arcane_tab",
            () -> CreativeModeTab.builder()
                    .title(Component.translatable("itemGroup.arcanemod.arcane_tab"))
                    .icon(() -> new ItemStack(ModItems.ROSKOMNADZOR_SWORD.get()))
                    .displayItems((params, output) -> {
                        output.accept(ModItems.WHITE_BLOCK_ITEM.get());
                        output.accept(ModItems.ORANGE_BLOCK_ITEM.get());
                        output.accept(ModItems.MAGENTA_BLOCK_ITEM.get());
                        output.accept(ModItems.LIGHT_BLUE_BLOCK_ITEM.get());
                        output.accept(ModItems.YELLOW_BLOCK_ITEM.get());
                        output.accept(ModItems.LIME_BLOCK_ITEM.get());
                        output.accept(ModItems.PINK_BLOCK_ITEM.get());
                        output.accept(ModItems.GRAY_BLOCK_ITEM.get());
                        output.accept(ModItems.LIGHT_GRAY_BLOCK_ITEM.get());
                        output.accept(ModItems.CYAN_BLOCK_ITEM.get());
                        output.accept(ModItems.ARCANE_WORKBENCH_ITEM.get());
                        output.accept(ModItems.ROSKOMNADZOR_SWORD.get());
                        output.accept(ModItems.ZLOIBNIY_ZAYATS.get());
                    })
                    .build());
}
