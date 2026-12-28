package com.pyzpre.createdeepfried.datagen;

import com.pyzpre.createdeepfried.CDTags;
import com.pyzpre.createdeepfried.CreateDeepfried;
import com.simibubi.create.compat.Mods;

import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.ItemTagsProvider;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.Items;
import net.minecraft.world.level.block.Block;
import net.neoforged.neoforge.common.data.ExistingFileHelper;

import org.jetbrains.annotations.Nullable;

import java.util.concurrent.CompletableFuture;

public class CDItemTagsProvider extends ItemTagsProvider {
    public CDItemTagsProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> lookupProvider, CompletableFuture<TagLookup<Block>> blockTags, @Nullable ExistingFileHelper existingFileHelper) {
        super(output, lookupProvider, blockTags, CreateDeepfried.MOD_ID, existingFileHelper);
    }

    @Override
    protected void addTags(HolderLookup.Provider provider) {
        this.tag(CDTags.Items.INK_SACKS.tag)
            .add(Items.INK_SAC)
            .add(Items.GLOW_INK_SAC);
        this.tag(CDTags.Items.SPRINGROLL_INGREDIENT.tag)
            .add(Items.CARROT)
            .addOptional(fd("cabbage_leaf"));
        this.tag(CDTags.Items.VEGETABLES.tag)
            .add(Items.CARROT)
            .add(Items.BEETROOT)
            .add(Items.POTATO)
            .addOptional(fd("cabbage"))
            .addOptional(fd("cabbage_leaf"))
            .addOptional(fd("tomato"))
            .addOptional(fd("onion"));
    }

    private static ResourceLocation fd(String name) {
        return ResourceLocation.fromNamespaceAndPath(Mods.FARMERSDELIGHT.id(), name);
    }
}
