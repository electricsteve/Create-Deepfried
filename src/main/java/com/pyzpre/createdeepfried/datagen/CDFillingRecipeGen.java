package com.pyzpre.createdeepfried.datagen;

import com.pyzpre.createdeepfried.CDItems;
import com.pyzpre.createdeepfried.CreateDeepfried;
import com.simibubi.create.AllFluids;
import com.simibubi.create.api.data.recipe.FillingRecipeGen;

import net.createmod.catnip.registry.RegisteredObjectsHelper;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.level.ItemLike;
import net.neoforged.neoforge.common.Tags;

import java.util.concurrent.CompletableFuture;

public class CDFillingRecipeGen extends FillingRecipeGen {
    public CDFillingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateDeepfried.MOD_ID);

        chocolate(CDItems.BERLINER, CDItems.CHOCOLATE_BERLINER);
        chocolate(CDItems.DONUT, CDItems.CHOCOLATE_GLAZED_DONUT);
        chocolate(CDItems.COATED_BERLINER, CDItems.COATED_CHOCOLATE_BERLINER);
        honey(CDItems.COATED_BERLINER, CDItems.COATED_HONEY_BERLINER);
        honey(CDItems.BERLINER, CDItems.HONEY_BERLINER);
        honey(CDItems.DONUT, CDItems.HONEY_GLAZED_DONUT);
    }

    private void chocolate(ItemLike input, ItemLike output) {
        create(RegisteredObjectsHelper.getKeyOrThrow(output.asItem()).getPath(), b -> b
            .require(input)
            .require(AllFluids.CHOCOLATE.get(), 250)
            .output(output));
    }

    private void honey(ItemLike input, ItemLike output) {
        create(RegisteredObjectsHelper.getKeyOrThrow(output.asItem()).getPath(), b -> b
            .require(input)
            .require(Tags.Fluids.HONEY, 250)
            .output(output));
    }
}
