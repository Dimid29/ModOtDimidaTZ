package com.example.arcanemod.registry;

import com.example.arcanemod.ArcaneMod;
import com.example.arcanemod.recipe.ArcaneRecipe;
import com.example.arcanemod.recipe.ArcaneRecipeSerializer;
import net.minecraft.world.item.crafting.RecipeSerializer;
import net.minecraft.world.item.crafting.RecipeType;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModRecipes {
    public static final DeferredRegister<RecipeSerializer<?>> SERIALIZERS =
            DeferredRegister.create(ForgeRegistries.RECIPE_SERIALIZERS, ArcaneMod.MODID);
    public static final DeferredRegister<RecipeType<?>> TYPES =
            DeferredRegister.create(ForgeRegistries.RECIPE_TYPES, ArcaneMod.MODID);

    public static final RegistryObject<RecipeSerializer<ArcaneRecipe>> ARCANE_SERIALIZER =
            SERIALIZERS.register("arcane_crafting", ArcaneRecipeSerializer::new);

    public static final RegistryObject<RecipeType<ArcaneRecipe>> ARCANE_TYPE =
            TYPES.register("arcane_crafting", () -> new RecipeType<ArcaneRecipe>() {
                @Override public String toString() { return "arcanemod:arcane_crafting"; }
            });
}
