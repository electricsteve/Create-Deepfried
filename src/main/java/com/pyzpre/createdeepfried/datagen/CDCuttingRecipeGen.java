package com.pyzpre.createdeepfried.datagen;

import com.pyzpre.createbitterballen.CreateBitterballen;
import com.pyzpre.createdeepfried.CDItems;
import com.simibubi.create.api.data.recipe.BaseRecipeProvider;
import com.simibubi.create.foundation.data.recipe.Mods;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.conditions.ModLoadedCondition;

import java.util.concurrent.CompletableFuture;

import vectorwing.farmersdelight.common.tag.CommonTags;
import vectorwing.farmersdelight.data.builder.CuttingBoardRecipeBuilder;

public class CDCuttingRecipeGen extends BaseRecipeProvider {
    public CDCuttingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateBitterballen.MOD_ID);

        create("apple_slices", c(Items.APPLE, CommonTags.Items.TOOLS_KNIFE, CDItems.APPLE_SLICES, 2));
    }

    protected GeneratedRecipe create(String name, CuttingBoardRecipeBuilder builder) {
        GeneratedRecipe generatedRecipe =
            c -> builder
                .build(c.withConditions(new ModLoadedCondition(Mods.FD.getId())), asResource("cutting/" + name));
        all.add(generatedRecipe);
        return generatedRecipe;
    }

    protected CuttingBoardRecipeBuilder c(ItemLike input, TagKey<Item> tool, ItemLike output, int outputAmount) {
        return c(Ingredient.of(input), Ingredient.of(tool), output, outputAmount);
    }

    protected CuttingBoardRecipeBuilder c(Ingredient ingredient, Ingredient tool, ItemLike mainResult, int count) {
        return new CuttingBoardRecipeBuilder(ingredient, tool, mainResult, count, 1.0F);
    }
}
