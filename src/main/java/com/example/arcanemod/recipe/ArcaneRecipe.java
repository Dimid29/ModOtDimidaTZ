package com.example.arcanemod.recipe;

import com.google.gson.JsonObject;
import net.minecraft.core.NonNullList;
import net.minecraft.core.RegistryAccess;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.util.GsonHelper;
import net.minecraft.world.inventory.CraftingContainer;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraft.world.level.Level;
import com.example.arcanemod.registry.ModRecipes;

public class ArcaneRecipe implements Recipe<CraftingContainer> {
    private final ResourceLocation id;
    private final NonNullList<Ingredient> ingredients;
    private final ItemStack result;

    public ArcaneRecipe(ResourceLocation id, NonNullList<Ingredient> ingredients, ItemStack result) {
        this.id = id;
        this.ingredients = ingredients;
        this.result = result;
    }

    @Override
    public boolean matches(CraftingContainer container, Level level) {
        if (container.getWidth() != 5 || container.getHeight() != 5) return false;
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                Ingredient ing = ingredients.get(r * 5 + c);
                ItemStack stack = container.getItem(c + r * 5);
                if (!ing.test(stack)) return false;
            }
        }
        return true;
    }

    @Override
    public ItemStack assemble(CraftingContainer container, RegistryAccess access) {
        return result.copy();
    }

    @Override public boolean canCraftInDimensions(int w, int h) { return w == 5 && h == 5; }
    @Override public ItemStack getResultItem(RegistryAccess access) { return result; }
    @Override public ResourceLocation getId() { return id; }
    @Override public RecipeSerializer<?> getSerializer() { return ModRecipes.ARCANE_SERIALIZER.get(); }
    @Override public RecipeType<?> getType() { return ModRecipes.ARCANE_TYPE.get(); }
    @Override public boolean isSpecial() { return true; }
    @Override public NonNullList<Ingredient> getIngredients() { return ingredients; }
}
