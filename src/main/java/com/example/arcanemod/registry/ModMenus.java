package com.example.arcanemod.registry;

import com.example.arcanemod.ArcaneMod;
import com.example.arcanemod.menu.ArcaneWorkbenchMenu;
import net.minecraft.world.inventory.MenuType;
import net.minecraftforge.common.extensions.IForgeMenuType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModMenus {
    public static final DeferredRegister<MenuType<?>> MENUS =
            DeferredRegister.create(ForgeRegistries.MENU_TYPES, ArcaneMod.MODID);

    public static final RegistryObject<MenuType<ArcaneWorkbenchMenu>> ARCANE_WORKBENCH =
            MENUS.register("arcane_workbench",
                    () -> IForgeMenuType.create((id, inv, data) -> new ArcaneWorkbenchMenu(id, inv)));
}
