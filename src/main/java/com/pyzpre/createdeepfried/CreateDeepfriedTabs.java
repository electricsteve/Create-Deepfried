package com.pyzpre.createdeepfried;

import com.pyzpre.createbitterballen.index.CBFluids;
import com.pyzpre.createdeepfried.index.CDItems;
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
        output.accept(CDItems.RAW_CORN_DOG);
        output.accept(CDItems.CORN_DOG);
        output.accept(CDItems.RAW_CHICKEN_NUGGETS);
        output.accept(CDItems.CHICKEN_NUGGETS);
        output.accept(CDItems.YUCA);
        output.accept(CDItems.YUCA_FRIES);
        output.accept(CDItems.CHEESE_CURD);
        output.accept(CDItems.RAW_SPRINGROLL);
        output.accept(CDItems.SPRINGROLL);
        output.accept(CDItems.RAW_TEMPURA);
        output.accept(CDItems.TEMPURA);
        output.accept(CDItems.CALAMARI);
        output.accept(CDItems.RAW_DONUT);
        output.accept(CDItems.DONUT);
        output.accept(CDItems.COATED_DONUT);
        output.accept(CDItems.HONEY_GLAZED_DONUT);
        output.accept(CDItems.CHOCOLATE_GLAZED_DONUT);
        output.accept(CDItems.SWEET_BERRY_HONEY_GLAZED_DONUT);
        output.accept(CDItems.SWEET_BERRY_CHOCOLATE_GLAZED_DONUT);
        output.accept(CDItems.GLOW_BERRY_HONEY_GLAZED_DONUT);
        output.accept(CDItems.GLOW_BERRY_CHOCOLATE_GLAZED_DONUT);
        output.accept(CDItems.BERLINER);
        output.accept(CDItems.HONEY_BERLINER);
        output.accept(CDItems.CHOCOLATE_BERLINER);
        output.accept(CDItems.COATED_BERLINER);
        output.accept(CDItems.COATED_HONEY_BERLINER);
        output.accept(CDItems.COATED_CHOCOLATE_BERLINER);
        output.accept(CDItems.APPLE_SLICES);
        output.accept(CDItems.APFELKUCHLE);
        output.accept(CDItems.DEEPFRIED_CHOCOLATE_BAR);
        output.accept(CDItems.FISH_AND_CHIPS);
        output.accept(CDItems.FRIED_CHICKEN);
        output.accept(CDItems.LAVA_CHICKEN);
        // Check if Farmer's Delight is loaded before adding these foods
        if (ModList.get().isLoaded(Mods.FARMERSDELIGHT.id())) {
            output.accept(CDItems.RAW_ONION_RINGS);
            output.accept(CDItems.ONION_RINGS);
            output.accept(CDItems.BLOOMING_ONION);
            output.accept(CDItems.RAW_PANZEROTTO);
            output.accept(CDItems.PANZEROTTO);
            output.accept(CDItems.RAW_ARANCINI);
            output.accept(CDItems.ARANCINI);
        }
    }
}