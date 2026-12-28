package com.pyzpre.createdeepfried.datagen;

import static com.pyzpre.createbitterballen.CreateBitterballen.fluidPath;
import static com.pyzpre.createbitterballen.CreateBitterballen.path;

import com.pyzpre.createbitterballen.datagen.api.ProcessingRecipeIngredient;
import com.pyzpre.createbitterballen.datagen.api.ProcessingRecipeOutput;
import com.pyzpre.createbitterballen.index.CBTags;
import com.pyzpre.createdeepfried.CDItems;
import com.pyzpre.createdeepfried.CDTags;
import com.pyzpre.createdeepfried.CreateDeepfried;
import com.simibubi.create.AllTags;
import com.simibubi.create.api.data.recipe.MixingRecipeGen;
import com.simibubi.create.compat.Mods;
import com.simibubi.create.content.processing.recipe.HeatCondition;

import net.minecraft.core.Holder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.ItemTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.Fluid;
import net.neoforged.neoforge.common.Tags;

import java.util.concurrent.CompletableFuture;

import vectorwing.farmersdelight.common.registry.ModItems;

@SuppressWarnings({"unused", "SameParameterValue"})
public class CDMixingRecipeGen extends MixingRecipeGen {
    public CDMixingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateDeepfried.MOD_ID);

        create(false, itemOutput(CDItems.APPLE_SLICES, 2), itemInput(Items.APPLE));
        create(false, itemOutput(CDItems.RAW_CHICKEN_NUGGETS, 2),
            itemInput(AllTags.AllItemTags.WHEAT_FLOURS.tag), itemInput(Items.CHICKEN));
        create(false, itemOutput(CDItems.RAW_CORN_DOG), itemInput(Tags.Items.FOODS_RAW_MEAT),
            itemInput(AllTags.AllItemTags.WHEAT_FLOURS.tag), itemInput(Items.STICK), fluidInput(Tags.Fluids.MILK, 250));
        create(false, itemOutput(CDItems.RAW_SPRINGROLL, 2), itemInput(AllTags.AllItemTags.FOODS_DOUGH_WHEAT.tag),
            itemInput(CDTags.Items.SPRINGROLL_INGREDIENT.tag), itemInput(Items.PORKCHOP));
        create(false, itemOutput(CDItems.RAW_TEMPURA), itemInput(AllTags.AllItemTags.FOODS_DOUGH_WHEAT.tag),
            itemInput(ItemTags.FISHES), itemInput(CDTags.Items.VEGETABLES.tag));

        create("raw_arancini", b -> b.output(CDItems.RAW_ARANCINI)
            .require(ModItems.RICE.get()).require(CBTags.Items.CHEESE.tag)
            .whenModLoaded(Mods.FARMERSDELIGHT.id()));
        create("raw_onion_rings", b -> b.output(CDItems.RAW_ONION_RINGS, 2)
            .require(AllTags.AllItemTags.FOODS_DOUGH_WHEAT.tag).require(AllTags.AllItemTags.WHEAT_FLOURS.tag)
            .require(ModItems.ONION.get()).whenModLoaded(Mods.FARMERSDELIGHT.id()));
        create("raw_onion_rings2", b -> b.output(CDItems.RAW_ONION_RINGS, 2)
            .require(ModItems.WHEAT_DOUGH.get()).require(ModItems.ONION.get())
            .whenModLoaded(Mods.FARMERSDELIGHT.id()));
        create("raw_panzerotto", b -> b.output(CDItems.RAW_PANZEROTTO)
            .require(AllTags.AllItemTags.FOODS_DOUGH_WHEAT.tag).require(ModItems.TOMATO_SAUCE.get())
            .require(CBTags.Items.CHEESE.tag).whenModLoaded(Mods.FARMERSDELIGHT.id()));
    }

    // copied from bitterballen
    private void create(boolean heated, ProcessingRecipeOutput output, ProcessingRecipeIngredient... ingredients) {
        create(output.isFluid() ? fluidPath(output.getFluid()) : path(output.getItem()), b -> {
            if (heated) b.requiresHeat(HeatCondition.HEATED);
            for (ProcessingRecipeIngredient ingredient : ingredients) ingredient.apply(b);
            output.apply(b);
            return b;
        });
    }

    private void create(boolean heated, ProcessingRecipeOutput output, ProcessingRecipeOutput output2, ProcessingRecipeIngredient... ingredients) {
        create(output.isFluid() ? fluidPath(output.getFluid()) : path(output.getItem()), b -> {
            if (heated) b.requiresHeat(HeatCondition.HEATED);
            for (ProcessingRecipeIngredient ingredient : ingredients) ingredient.apply(b);
            output.apply(b);
            output2.apply(b);
            return b;
        });
    }

    private ProcessingRecipeIngredient itemInput(ItemLike item) {
        return ProcessingRecipeIngredient.item(item);
    }

    private ProcessingRecipeIngredient itemInput(TagKey<Item> item) {
        return ProcessingRecipeIngredient.itemTag(item);
    }

    private ProcessingRecipeIngredient fluidInput(TagKey<Fluid> fluid, int amount) {
        return ProcessingRecipeIngredient.fluidTag(fluid, amount);
    }

    private ProcessingRecipeOutput itemOutput(ItemLike item) {
        return ProcessingRecipeOutput.item(item);
    }

    private ProcessingRecipeOutput itemOutput(ItemLike item, int amount) {
        return ProcessingRecipeOutput.item(item, amount);
    }

    private ProcessingRecipeOutput itemOutput(ItemLike item, int amount, float chance) {
        return ProcessingRecipeOutput.item(item, amount, chance);
    }

    private ProcessingRecipeOutput fluidOutput(Holder<Fluid> fluid, int amount) {
        return ProcessingRecipeOutput.fluid(fluid, amount);
    }
}
