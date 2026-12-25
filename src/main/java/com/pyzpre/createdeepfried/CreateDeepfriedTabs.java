package com.pyzpre.createdeepfried;

import com.pyzpre.createbitterballen.index.CBFluids;
import com.pyzpre.createdeepfried.index.ItemRegistry;
import com.simibubi.create.compat.Mods;

import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.item.CreativeModeTab;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModList;
import net.neoforged.neoforge.registries.DeferredRegister;

public class CreateDeepfriedTabs {

    private static final DeferredRegister<CreativeModeTab> TAB_REGISTER = DeferredRegister
        .create(Registries.CREATIVE_MODE_TAB, CreateDeepfried.MOD_ID);
    @SuppressWarnings("unused")
    public static final Holder<CreativeModeTab> BASE = TAB_REGISTER.register("base", CreateDeepfriedTabs::base);

    public static void register(IEventBus modBus) {
        TAB_REGISTER.register(modBus);
    }

    private static CreativeModeTab base(ResourceLocation id) {
        return CreativeModeTab.builder()
            .title(Component.translatable("itemGroup.create_deepfried"))
            .icon(() -> CBFluids.FRYING_OIL.getBucket().orElseThrow().getDefaultInstance())
            .displayItems(CreateDeepfriedTabs::buildBaseContents)
            .build();
    }

    private static void buildBaseContents(CreativeModeTab.ItemDisplayParameters parameters, CreativeModeTab.Output output) {
        output.accept(ItemRegistry.RAW_CORN_DOG);
        output.accept(ItemRegistry.CORN_DOG);
        output.accept(ItemRegistry.RAW_CHICKEN_NUGGETS);
        output.accept(ItemRegistry.CHICKEN_NUGGETS);
        output.accept(ItemRegistry.YUCA);
        output.accept(ItemRegistry.YUCA_FRIES);
        output.accept(ItemRegistry.CHEESE_CURD);
        output.accept(ItemRegistry.RAW_SPRINGROLL);
        output.accept(ItemRegistry.SPRINGROLL);
        output.accept(ItemRegistry.RAW_TEMPURA);
        output.accept(ItemRegistry.TEMPURA);
        output.accept(ItemRegistry.CALAMARI);
        output.accept(ItemRegistry.RAW_DONUT);
        output.accept(ItemRegistry.DONUT);
        output.accept(ItemRegistry.COATED_DONUT);
        output.accept(ItemRegistry.HONEY_GLAZED_DONUT);
        output.accept(ItemRegistry.CHOCOLATE_GLAZED_DONUT);
        output.accept(ItemRegistry.SWEET_BERRY_HONEY_GLAZED_DONUT);
        output.accept(ItemRegistry.SWEET_BERRY_CHOCOLATE_GLAZED_DONUT);
        output.accept(ItemRegistry.GLOW_BERRY_HONEY_GLAZED_DONUT);
        output.accept(ItemRegistry.GLOW_BERRY_CHOCOLATE_GLAZED_DONUT);
        output.accept(ItemRegistry.BERLINER);
        output.accept(ItemRegistry.HONEY_BERLINER);
        output.accept(ItemRegistry.CHOCOLATE_BERLINER);
        output.accept(ItemRegistry.COATED_BERLINER);
        output.accept(ItemRegistry.COATED_HONEY_BERLINER);
        output.accept(ItemRegistry.COATED_CHOCOLATE_BERLINER);
        output.accept(ItemRegistry.APPLE_SLICES);
        output.accept(ItemRegistry.APFELKUCHLE);
        output.accept(ItemRegistry.DEEPFRIED_CHOCOLATE_BAR);
        output.accept(ItemRegistry.FISH_AND_CHIPS);
        output.accept(ItemRegistry.FRIED_CHICKEN);
        output.accept(ItemRegistry.LAVA_CHICKEN);
        // Check if Farmer's Delight is loaded before adding these foods
        if (ModList.get().isLoaded(Mods.FARMERSDELIGHT.id())) {
            output.accept(ItemRegistry.RAW_ONION_RINGS);
            output.accept(ItemRegistry.ONION_RINGS);
            output.accept(ItemRegistry.BLOOMING_ONION);
            output.accept(ItemRegistry.RAW_PANZEROTTO);
            output.accept(ItemRegistry.PANZEROTTO);
            output.accept(ItemRegistry.RAW_ARANCINI);
            output.accept(ItemRegistry.ARANCINI);
        }
    }
}