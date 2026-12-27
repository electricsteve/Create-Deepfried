package com.pyzpre.createdeepfried.index;

import static com.pyzpre.createdeepfried.CreateDeepfried.MOD_ID;
import static com.pyzpre.createdeepfried.CreateDeepfried.REGISTRATE;
import static com.pyzpre.createdeepfried.index.CDItems.Origin.ASIA;
import static com.pyzpre.createdeepfried.index.CDItems.Origin.CANADA;
import static com.pyzpre.createdeepfried.index.CDItems.Origin.EUROPE;
import static com.pyzpre.createdeepfried.index.CDItems.Origin.GERMANY;
import static com.pyzpre.createdeepfried.index.CDItems.Origin.GREECE;
import static com.pyzpre.createdeepfried.index.CDItems.Origin.ITALY;
import static com.pyzpre.createdeepfried.index.CDItems.Origin.JAPAN;
import static com.pyzpre.createdeepfried.index.CDItems.Origin.MINECRAFT;
import static com.pyzpre.createdeepfried.index.CDItems.Origin.NORTH_AMERICA;
import static com.pyzpre.createdeepfried.index.CDItems.Origin.SOUTH_AMERICA;
import static com.pyzpre.createdeepfried.index.CDItems.Origin.UNITED_KINGDOM;

import com.google.common.collect.ImmutableList;
import com.mojang.serialization.Codec;
import com.simibubi.create.foundation.data.CreateRegistrate;
import com.tterrag.registrate.builders.ItemBuilder;
import com.tterrag.registrate.util.entry.ItemEntry;
import com.tterrag.registrate.util.nullness.NonNullFunction;

import net.minecraft.core.Holder;
import net.minecraft.core.component.DataComponentType;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.food.FoodConstants;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.Locale;
import java.util.Optional;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.experimental.Accessors;

public class CDItems {
    public static void register(IEventBus modBus) {
        DATA_COMPONENT_REGISTRAR.register(modBus);
    }

    public static final DeferredRegister.DataComponents DATA_COMPONENT_REGISTRAR = DeferredRegister.createDataComponents(Registries.DATA_COMPONENT_TYPE, MOD_ID);

    public static final DeferredHolder<DataComponentType<?>, DataComponentType<String>> FOOD_ORIGIN = DATA_COMPONENT_REGISTRAR.registerComponentType(
        "food_origin",
        builder -> builder
            .persistent(Codec.STRING)
    );

    public static final ItemEntry<Item> NONE = null,
        RAW_CORN_DOG = i("raw_corn_dog", NORTH_AMERICA).food(4, 0.2f)
            .effect(MobEffects.HUNGER, 600, 0, 0.3f).register(),
        CORN_DOG = i("corn_dog", NORTH_AMERICA).food(8, 0.5f).register(),
        RAW_CHICKEN_NUGGETS = i("raw_chicken_nuggets", NORTH_AMERICA).food(2, 0.2f)
            .eatSeconds(0.8f).effect(MobEffects.HUNGER, 600, 0, 0.3f).register(),
        CHICKEN_NUGGETS = i("chicken_nuggets", NORTH_AMERICA).food(4, 0.5f).register(),
        YUCA = i("yuca", SOUTH_AMERICA).food(1, 0.2f).register(),
        YUCA_FRIES = i("yuca_fries", SOUTH_AMERICA).food(5, 0.4f).register(),
        RAW_SPRINGROLL = i("raw_springroll", ASIA).food(4, 0.2f).register(),
        SPRINGROLL = i("springroll", ASIA).food(10, 0.5f).register(),
        RAW_TEMPURA = i("raw_tempura", JAPAN).food(4, 0.2f).register(),
        TEMPURA = i("tempura", JAPAN).food(12, 0.4f).register(),
        CALAMARI = i("calamari", GREECE).food(5, 0.5f).register(),
        APPLE_SLICES = i("apple_slices", EUROPE).food(2, 0.3f).eatSeconds(0.8f).register(),
        APFELKUCHLE = i("apfelkuchle", GERMANY).food(4, 0.3f).eatSeconds(0.8f).register(),
        BERLINER = i("berliner", GERMANY).food(8, 0.2f).register(),
        COATED_BERLINER = i("coated_berliner", GERMANY).food(9, 0.3f).register(),
        COATED_HONEY_BERLINER = i("coated_honey_berliner", GERMANY).food(11, 0.6f).register(),
        COATED_CHOCOLATE_BERLINER = i("coated_honey_berliner", GERMANY).food(13, 0.9f).register(),
        HONEY_BERLINER = i("honey_filled_berliner", GERMANY).food(10, 0.5f).register(),
        CHOCOLATE_BERLINER = i("chocolate_filled_berliner", GERMANY).food(12, 0.8f).register(),
        DEEPFRIED_CHOCOLATE_BAR = i("deepfried_chocolate_bar", UNITED_KINGDOM).food(10, 0.8f).register(),
        FISH_AND_CHIPS = i("fish_and_chips", UNITED_KINGDOM).food(12, 0.8f).register(),
        FRIED_CHICKEN = i("fried_chicken", UNITED_KINGDOM).food(8, 0.8f).register(),
        CHEESE_CURD = i("cheese_curd", CANADA).food(8, 0.7f).register(),
        RAW_DONUT = i("raw_donut", NORTH_AMERICA).food(2, 0.2f)
            .effect(MobEffects.HUNGER, 600, 0, 0.3f).register(),
        DONUT = i("donut", NORTH_AMERICA).food(7, 0.2f).register(),
        COATED_DONUT = i("coated_donut", NORTH_AMERICA).food(8, 0.3f).register(),
        HONEY_GLAZED_DONUT = i("honey_glazed_donut", NORTH_AMERICA).food(9, 0.5f).register(),
        CHOCOLATE_GLAZED_DONUT = i("chocolate_glazed_donut", NORTH_AMERICA).food(11, 0.8f).register(),
        SWEET_BERRY_HONEY_GLAZED_DONUT = i("sweet_berry_honey_glazed_donut", NORTH_AMERICA).food(13, 0.8f).register(),
        SWEET_BERRY_CHOCOLATE_GLAZED_DONUT = i("sweet_berry_chocolate_glazed_donut", NORTH_AMERICA).food(15, 0.8f).register(),
        GLOW_BERRY_HONEY_GLAZED_DONUT = i("glow_berry_honey_glazed_donut", NORTH_AMERICA).food(13, 0.8f)
            .effect(MobEffects.GLOWING, 100, 0, 1f).register(),
        GLOW_BERRY_CHOCOLATE_GLAZED_DONUT = i("glow_berry_chocolate_glazed_donut", NORTH_AMERICA).food(15, 0.8f)
            .effect(MobEffects.GLOWING, 100, 0, 1f).register(),
        LAVA_CHICKEN = i("lava_chicken", MINECRAFT).food(8, 0.8f)
            .effect(MobEffects.FIRE_RESISTANCE, 3600, 0, 1f).register(),

    FARMERS_DELIGHT = null,
        RAW_PANZEROTTO = i("raw_panzerotto", ITALY).food(4, 0.4f).register(),
        PANZEROTTO = i("panzerotto", ITALY).food(12, 0.8f).register(),
        RAW_ONION_RINGS = i("raw_onion_rings", UNITED_KINGDOM).food(2, 0.4f).register(),
        ONION_RINGS = i("onion_rings", UNITED_KINGDOM).food(4, 0.8f).register(),
        BLOOMING_ONION = i("blooming_onion", NORTH_AMERICA).food(7, 0.8f).register(),
        RAW_ARANCINI = i("raw_arancini", ITALY).food(2, 0.2f).register(),
        ARANCINI = i("arancini", ITALY).food(10, 0.8f).register();

    private static Builder<Item> i(String id, Origin origin) {
        return new Builder<>(id, Item::new).origin(origin);
    }

    @Setter
    @Getter
    @Accessors(fluent = true)
    @RequiredArgsConstructor
    private static class Builder<T extends Item> {
        private final String id;
        private final NonNullFunction<Item.Properties, T> itemConstructor;

        private boolean notFood;
        private int nutrition;
        private float saturationModifier;
        private float eatSeconds = 1.6f; // fast = 0.8f
        private boolean canAlwaysEat;
        private ItemStack usingConvertsTo;
        private ImmutableList.Builder<FoodProperties.PossibleEffect> effects = ImmutableList.builder();

        private String lang;
        private Origin origin;

        public Builder<T> food(int nutrition, float saturationModifier) {
            this.nutrition = nutrition;
            this.saturationModifier = saturationModifier;
            return this;
        }

        public Builder<T> effect(Holder<MobEffect> effect, int duration, int amplifier, float probability) {
            this.effects.add(new FoodProperties.PossibleEffect(() -> new MobEffectInstance(effect, duration, amplifier),
                probability));
            return this;
        }

        public ItemEntry<T> register() {
            ItemBuilder<T, CreateRegistrate> builder = REGISTRATE.item(id, itemConstructor)
                .properties(p -> {
                    if (!this.notFood) {
                        FoodProperties foodProperties = new FoodProperties(
                            this.nutrition, FoodConstants.saturationByModifier(this.nutrition, this.saturationModifier),
                            this.canAlwaysEat, this.eatSeconds, this.usingConvertsTo != null ?
                            Optional.of(usingConvertsTo) : Optional.empty(), this.effects.build()
                        );
                        p.food(foodProperties);
                    }
                    if (origin != null) p.component(FOOD_ORIGIN, origin.name);
                    return p;
                });
            if (lang != null) builder.lang(lang);
            return builder.register();
        }
    }

    enum Origin {
        NORTH_AMERICA,
        SOUTH_AMERICA,
        ASIA,
        JAPAN,
        GREECE,
        EUROPE,
        GERMANY,
        UNITED_KINGDOM,
        ITALY,
        CANADA,
        OCEANIA,
        AFRICA,
        MINECRAFT;

        private final String name;

        Origin() {
            this.name = this.name().toLowerCase(Locale.ROOT);
        }
    }
}