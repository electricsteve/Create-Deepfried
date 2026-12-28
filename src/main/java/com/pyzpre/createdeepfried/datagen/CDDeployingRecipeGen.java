package com.pyzpre.createdeepfried.datagen;

import static com.pyzpre.createbitterballen.CreateBitterballen.path;

import com.pyzpre.createdeepfried.CDItems;
import com.pyzpre.createdeepfried.CreateDeepfried;
import com.simibubi.create.AllItems;
import com.simibubi.create.api.data.recipe.DeployingRecipeGen;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.ItemLike;

import java.util.concurrent.CompletableFuture;

public class CDDeployingRecipeGen extends DeployingRecipeGen {
    public CDDeployingRecipeGen(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries, CreateDeepfried.MOD_ID);

        simple(CDItems.BERLINER, Items.SUGAR, CDItems.COATED_BERLINER);
        simple(CDItems.CHOCOLATE_BERLINER, Items.SUGAR, CDItems.COATED_CHOCOLATE_BERLINER);
        simple(CDItems.DONUT, Items.SUGAR, CDItems.COATED_DONUT);
        simple(CDItems.HONEY_BERLINER, Items.SUGAR, CDItems.COATED_HONEY_BERLINER);
        simple(CDItems.CHOCOLATE_GLAZED_DONUT, Items.GLOW_BERRIES, CDItems.GLOW_BERRY_CHOCOLATE_GLAZED_DONUT);
        simple(CDItems.HONEY_GLAZED_DONUT, Items.GLOW_BERRIES, CDItems.GLOW_BERRY_HONEY_GLAZED_DONUT);
        simple(CDItems.CHOCOLATE_GLAZED_DONUT, Items.SWEET_BERRIES, CDItems.SWEET_BERRY_CHOCOLATE_GLAZED_DONUT);
        simple(CDItems.HONEY_GLAZED_DONUT, Items.SWEET_BERRIES, CDItems.SWEET_BERRY_HONEY_GLAZED_DONUT);
        create(path(CDItems.RAW_DONUT), b -> b
            .require(AllItems.DOUGH).require(Items.STICK).output(CDItems.RAW_DONUT).toolNotConsumed());
    }

    private void simple(ItemLike input, ItemLike deployed, ItemLike output) {
        create(path(output), b -> b.require(input).require(deployed).output(output));
    }
}
