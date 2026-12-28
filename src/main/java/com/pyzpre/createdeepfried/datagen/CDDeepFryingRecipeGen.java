package com.pyzpre.createdeepfried.datagen;

import com.pyzpre.createbitterballen.datagen.api.DeepFryingRecipeGen;
import com.pyzpre.createbitterballen.index.CBFluids;
import com.pyzpre.createbitterballen.index.CBItems;
import com.pyzpre.createbitterballen.index.CBTags;
import com.pyzpre.createdeepfried.CDItems;
import com.pyzpre.createdeepfried.CDTags;
import com.pyzpre.createdeepfried.CreateDeepfried;
import com.simibubi.create.AllItems;
import com.simibubi.create.compat.Mods;
import com.simibubi.create.content.processing.recipe.HeatCondition;

import net.createmod.catnip.registry.RegisteredObjectsHelper;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.material.FlowingFluid;
import net.minecraft.world.level.material.Fluids;

import java.util.concurrent.CompletableFuture;

import vectorwing.farmersdelight.common.registry.ModItems;

public class CDDeepFryingRecipeGen extends DeepFryingRecipeGen {
    public CDDeepFryingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateDeepfried.MOD_ID);

        heated(CDItems.APPLE_SLICES, CDItems.APFELKUCHLE);
        heated(CBItems.SWEET_DOUGH, CDItems.BERLINER);
        heated(CDTags.Items.INK_SACKS.tag, CDItems.CALAMARI);
        heated(CBTags.Items.CHEESE.tag, CDItems.CHEESE_CURD);
        heated(CDItems.RAW_CHICKEN_NUGGETS, CDItems.CHICKEN_NUGGETS);
        heated(CDItems.RAW_CORN_DOG, CDItems.CORN_DOG);
        heated(AllItems.BAR_OF_CHOCOLATE, CDItems.DEEPFRIED_CHOCOLATE_BAR);
        heated(CDItems.RAW_DONUT, CDItems.DONUT);
        heated(Items.CHICKEN, CDItems.FRIED_CHICKEN);
        heated(Items.CHICKEN, CDItems.LAVA_CHICKEN, Fluids.LAVA);
        heated(CDItems.RAW_SPRINGROLL, CDItems.SPRINGROLL);
        heated(CDItems.RAW_TEMPURA, CDItems.TEMPURA);
        heated(CDItems.YUCA, CDItems.YUCA_FRIES);

        heatedFd(CDItems.RAW_ARANCINI, CDItems.ARANCINI);
        heatedFd(ModItems.ONION.get(), CDItems.BLOOMING_ONION);
        heatedFd(CDItems.RAW_ONION_RINGS, CDItems.ONION_RINGS);
        heatedFd(CDItems.RAW_PANZEROTTO, CDItems.PANZEROTTO);
    }

    private void heated(ItemLike raw, ItemLike fried, FlowingFluid fluid) {
        create(RegisteredObjectsHelper.getKeyOrThrow(fried.asItem()).getPath(), b -> b
            .requiresHeat(HeatCondition.HEATED)
            .require(raw)
            .require(fluid, 125)
            .output(fried));
    }

    private void heatedFd(ItemLike raw, ItemLike fried) {
        create(RegisteredObjectsHelper.getKeyOrThrow(fried.asItem()).getPath(), b -> b
            .requiresHeat(HeatCondition.HEATED)
            .require(raw)
            .require(CBFluids.FRYING_OIL.get(), 125)
            .output(fried)
            .whenModLoaded(Mods.FARMERSDELIGHT.id()));
    }

    private void heated(ItemLike raw, ItemLike fried) {
        heated(raw, fried, CBFluids.FRYING_OIL.get());
    }

    private void heated(TagKey<Item> raw, ItemLike fried) {
        create(RegisteredObjectsHelper.getKeyOrThrow(fried.asItem()).getPath(), b -> b
            .requiresHeat(HeatCondition.HEATED)
            .require(raw)
            .require(CBFluids.FRYING_OIL.get(), 125)
            .output(fried));
    }
}
