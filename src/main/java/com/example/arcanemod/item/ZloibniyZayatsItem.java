package com.example.arcanemod.item;

import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;

public class ZloibniyZayatsItem extends Item {
    public static final FoodProperties FOOD = new FoodProperties.Builder()
            .nutrition(6)
            .saturationMod(0.6f)
            .alwaysEat()
            .build();

    public ZloibniyZayatsItem(Properties properties) {
        super(properties);
    }
}
