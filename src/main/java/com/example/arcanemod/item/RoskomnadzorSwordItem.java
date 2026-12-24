package com.example.arcanemod.item;

import net.minecraft.world.item.Items;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.crafting.Ingredient;

public class RoskomnadzorSwordItem extends SwordItem {

    public static final Tier INFINITE_TIER = new Tier() {
        @Override public int getUses() { return Integer.MAX_VALUE; }
        @Override public float getSpeed() { return 100.0f; }
        @Override public float getAttackDamageBonus() { return Float.MAX_VALUE; }
        @Override public int getLevel() { return 10; }
        @Override public int getEnchantmentValue() { return 30; }
        @Override public Ingredient getRepairIngredient() { return Ingredient.of(Items.NETHERITE_INGOT); }
    };

    public RoskomnadzorSwordItem(Properties properties) {
        super(INFINITE_TIER, 0, Float.MAX_VALUE, properties);
    }
}
