package com.example.arcanemod;

import com.example.arcanemod.registry.ModBlocks;
import com.example.arcanemod.registry.ModCreativeTabs;
import com.example.arcanemod.registry.ModItems;
import com.example.arcanemod.registry.ModMenus;
import com.example.arcanemod.registry.ModRecipes;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(ArcaneMod.MODID)
public class ArcaneMod {
    public static final String MODID = "arcanemod";

    public ArcaneMod() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.BLOCKS.register(bus);
        ModItems.ITEMS.register(bus);
        ModCreativeTabs.TABS.register(bus);
        ModMenus.MENUS.register(bus);
        ModRecipes.SERIALIZERS.register(bus);
        ModRecipes.TYPES.register(bus);
    }
}
