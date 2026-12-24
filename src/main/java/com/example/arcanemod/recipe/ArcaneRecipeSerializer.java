package com.example.arcanemod.recipe;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import net.minecraft.core.NonNullList;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.util.GsonHelper;

public class ArcaneRecipeSerializer implements RecipeSerializer<ArcaneRecipe> {
    @Override
    public ArcaneRecipe fromJson(ResourceLocation id, JsonObject json) {
        JsonArray pattern = GsonHelper.getAsJsonArray(json, "pattern");
        JsonObject key = GsonHelper.getAsJsonObject(json, "key");
        NonNullList<Ingredient> ingredients = NonNullList.withSize(25, Ingredient.EMPTY);
        for (int r = 0; r < 5; r++) {
            String row = pattern.get(r).getAsString();
            for (int c = 0; c < 5; c++) {
                char ch = row.charAt(c);
                JsonElement el = key.get(String.valueOf(ch));
                ingredients.set(r * 5 + c, Ingredient.fromJson(el));
            }
        }
        JsonObject res = GsonHelper.getAsJsonObject(json, "result");
        ItemStack result = new ItemStack(
                net.minecraft.core.registries.BuiltInRegistries.ITEM.get(new ResourceLocation(GsonHelper.getAsString(res, "item"))),
                GsonHelper.getAsInt(res, "count", 1)
        );
        return new ArcaneRecipe(id, ingredients, result);
    }

    @Override
    public ArcaneRecipe fromNetwork(ResourceLocation id, FriendlyByteBuf buf) {
        NonNullList<Ingredient> ingredients = NonNullList.withSize(25, Ingredient.EMPTY);
        for (int i = 0; i < 25; i++) ingredients.set(i, Ingredient.fromNetwork(buf));
        ItemStack result = buf.readItem();
        return new ArcaneRecipe(id, ingredients, result);
    }

    @Override
    public void toNetwork(FriendlyByteBuf buf, ArcaneRecipe recipe) {
        for (Ingredient ing : recipe.getIngredients()) ing.toNetwork(buf);
        buf.writeItem(recipe.getResultItem(null));
    }
}
