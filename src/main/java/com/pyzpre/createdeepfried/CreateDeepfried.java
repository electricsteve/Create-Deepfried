package com.pyzpre.createdeepfried;

import com.pyzpre.createdeepfried.datagen.CDItemTagsProvider;
import com.pyzpre.createdeepfried.datagen.CDRecipeProvider;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.simibubi.create.foundation.item.ItemDescription;
import com.simibubi.create.foundation.item.KineticStats;
import com.simibubi.create.foundation.item.TooltipModifier;
import com.tterrag.registrate.providers.ProviderType;
import com.tterrag.registrate.providers.RegistrateLangProvider;

import net.createmod.catnip.lang.FontHelper;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.component.DataComponents;
import net.minecraft.data.DataGenerator;
import net.minecraft.data.PackOutput;
import net.minecraft.data.tags.TagsProvider;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffectUtil;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.common.data.BlockTagsProvider;
import net.neoforged.neoforge.common.data.ExistingFileHelper;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import net.neoforged.neoforge.event.LootTableLoadEvent;
import net.neoforged.neoforge.event.entity.player.ItemTooltipEvent;

import java.util.concurrent.CompletableFuture;

@Mod(CreateDeepfried.MOD_ID)
public class CreateDeepfried {
    public static final String MOD_ID = "create_deepfried";
    public static final CreateRegistrate REGISTRATE = CreateRegistrate.create(CreateDeepfried.MOD_ID)
        .defaultCreativeTab((ResourceKey<CreativeModeTab>) null)
        .setTooltipModifierFactory(item ->
            new ItemDescription.Modifier(item, FontHelper.Palette.STANDARD_CREATE)
                .andThen(TooltipModifier.mapNull(KineticStats.create(item)))
                .andThen(CreateDeepfried::effectsTooltip)
                .andThen(CreateDeepfried::originTooltip)
        );

    public CreateDeepfried(IEventBus eventBus) {
        REGISTRATE.registerEventListeners(eventBus);
        REGISTRATE.addDataGenerator(ProviderType.LANG, CreateDeepfried::lang);
        CDItems.register(eventBus);
        CreateDeepfriedTabs.register(eventBus);
        eventBus.addListener(CreateDeepfried::dataGen);
        NeoForge.EVENT_BUS.addListener(CreateDeepfried::lootTableModifications);
    }

    private static void dataGen(GatherDataEvent event) {
        DataGenerator generator = event.getGenerator();
        PackOutput output = generator.getPackOutput();
        ExistingFileHelper existingFileHelper = event.getExistingFileHelper();
        CompletableFuture<HolderLookup.Provider> lookupProvider = event.getLookupProvider();
        TagsProvider<Block> blockTagsProvider = generator.addProvider(event.includeServer(), new BlockTagsProvider(output, lookupProvider, MOD_ID, existingFileHelper) {
            @Override
            protected void addTags(HolderLookup.Provider provider) {
            }
        });
        generator.addProvider(event.includeServer(), new CDItemTagsProvider(output, lookupProvider, blockTagsProvider.contentsGetter(), existingFileHelper));
        generator.addProvider(event.includeServer(), new CDRecipeProvider(output, lookupProvider));
        CDRecipeProvider.registerAllProcessing(generator, output, lookupProvider);
    }

    public static void lootTableModifications(LootTableLoadEvent event) {
        if (event.getKey().equals(Blocks.DEAD_BUSH.getLootTable())) {
            LootPool.Builder poolBuilder = LootPool.lootPool()
                .name("yuca_drop")
                .add(LootItem.lootTableItem(CDItems.YUCA.get()))
                .when(LootItemRandomChanceCondition.randomChance(0.1f));

            event.getTable().addPool(poolBuilder.build());
        }
    }

    public static void originTooltip(ItemTooltipEvent event) {
        ItemStack stack = event.getItemStack();
        if (stack.has(CDItems.FOOD_ORIGIN)) {
            String origin = stack.get(CDItems.FOOD_ORIGIN);
            event.getToolTip().add(1, Component.translatable("origin.create_deepfried." + origin));
        }
    }

    public static void effectsTooltip(ItemTooltipEvent event) {
        Item item = event.getItemStack().getItem();
        FoodProperties foodProperties = item.components().get(DataComponents.FOOD);
        if (foodProperties == null) return;
        for (FoodProperties.PossibleEffect effect : foodProperties.effects()) {
            if (effect.probability() < 1) continue;
            MobEffectInstance effectInstance = effect.effect();
            MutableComponent effectText = Component.translatable(effectInstance.getDescriptionId());
            if (effectInstance.getDuration() > 20) {
                //noinspection resource
                Level level = event.getContext().level();
                effectText = Component.translatable("potion.withDuration", effectText,
                    MobEffectUtil.formatDuration(effectInstance, 1, level == null ? 20 : level.tickRateManager().tickrate()));
            }
            event.getToolTip().add(1, effectText.withStyle(effectInstance.getEffect().value().getCategory().getTooltipFormatting()));
        }
    }

    private static void lang(RegistrateLangProvider provider) {
        provider.add("itemGroup.create_deepfried", "Create: Deepfried");
        provider.add("item.create_deepfried.yuca.tooltip.summary", "Can be harvested from breaking _Dead Bushes_.");
        provider.add("origin.create_deepfried.africa", "§7African §f");
        provider.add("origin.create_deepfried.asia", "§7Asian §f");
        provider.add("origin.create_deepfried.canada", "§7North American §f");
        provider.add("origin.create_deepfried.europe", "§7European §f");
        provider.add("origin.create_deepfried.germany", "§7European §f");
        provider.add("origin.create_deepfried.greece", "§7European §f");
        provider.add("origin.create_deepfried.italy", "§7European §f");
        provider.add("origin.create_deepfried.japan", "§7Asian §f");
        provider.add("origin.create_deepfried.minecraft", "§7Minecraft §f");
        provider.add("origin.create_deepfried.north_america", "§7North American §f");
        provider.add("origin.create_deepfried.oceania", "§7Oceanian §f");
        provider.add("origin.create_deepfried.south_america", "§7South American §f");
        provider.add("origin.create_deepfried.united_kingdom", "§7European §f");
    }

    public static ResourceLocation asResource(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }
}
