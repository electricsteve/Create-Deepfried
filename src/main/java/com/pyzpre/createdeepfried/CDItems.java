package com.pyzpre.createdeepfried;

import static com.pyzpre.createdeepfried.CDItems.Origin.ASIA;
import static com.pyzpre.createdeepfried.CDItems.Origin.CANADA;
import static com.pyzpre.createdeepfried.CDItems.Origin.EUROPE;
import static com.pyzpre.createdeepfried.CDItems.Origin.GERMANY;
import static com.pyzpre.createdeepfried.CDItems.Origin.GREECE;
import static com.pyzpre.createdeepfried.CDItems.Origin.ITALY;
import static com.pyzpre.createdeepfried.CDItems.Origin.JAPAN;
import static com.pyzpre.createdeepfried.CDItems.Origin.MINECRAFT;
import static com.pyzpre.createdeepfried.CDItems.Origin.NORTH_AMERICA;
import static com.pyzpre.createdeepfried.CDItems.Origin.SOUTH_AMERICA;
import static com.pyzpre.createdeepfried.CDItems.Origin.UNITED_KINGDOM;
import static com.pyzpre.createdeepfried.CreateDeepfried.MOD_ID;
import static com.pyzpre.createdeepfried.CreateDeepfried.REGISTRATE;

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

    @SuppressWarnings("unused")
    public static final ItemEntry<Item> NONE = null,
        RAW_CORN_DOG = f("raw_corn_dog", NORTH_AMERICA, 4, 0.2f)
            .effect(MobEffects.HUNGER, 600, 0, 0.3f).register(),
        CORN_DOG = f("corn_dog", NORTH_AMERICA, 8, 0.5f).register(),
        RAW_CHICKEN_NUGGETS = f("raw_chicken_nuggets", NORTH_AMERICA, 2, 0.2f)
            .eatSeconds(0.8f).effect(MobEffects.HUNGER, 600, 0, 0.3f).register(),
        CHICKEN_NUGGETS = f("chicken_nuggets", NORTH_AMERICA, 4, 0.5f).register(),
        YUCA = f("yuca", SOUTH_AMERICA, 1, 0.2f).register(),
        YUCA_FRIES = f("yuca_fries", SOUTH_AMERICA, 5, 0.4f).register(),
        RAW_SPRINGROLL = f("raw_springroll", ASIA, 4, 0.2f).register(),
        SPRINGROLL = f("springroll", ASIA, 10, 0.5f).register(),
        RAW_TEMPURA = f("raw_tempura", JAPAN, 4, 0.2f).register(),
        TEMPURA = f("tempura", JAPAN, 12, 0.4f).register(),
        CALAMARI = f("calamari", GREECE, 5, 0.5f).register(),
        APPLE_SLICES = f("apple_slices", EUROPE, 2, 0.3f).eatSeconds(0.8f)
            .lang("Apple Slice").register(),
        APFELKUCHLE = f("apfelkuchle", GERMANY, 4, 0.3f).eatSeconds(0.8f)
            .lang("Apfelküchle").register(),
        BERLINER = f("berliner", GERMANY, 8, 0.2f).register(),
        COATED_BERLINER = f("coated_berliner", GERMANY, 9, 0.3f)
            .lang("Sugar Coated Berliner").register(),
        COATED_HONEY_BERLINER = f("coated_honey_berliner", GERMANY, 11, 0.6f)
            .lang("Sugar Coated Honey Filled Berliner").register(),
        COATED_CHOCOLATE_BERLINER = f("coated_chocolate_berliner", GERMANY, 13, 0.9f)
            .lang("Sugar Coated Chocolate Filled Berliner").register(),
        HONEY_BERLINER = f("honey_filled_berliner", GERMANY, 10, 0.5f).register(),
        CHOCOLATE_BERLINER = f("chocolate_filled_berliner", GERMANY, 12, 0.8f).register(),
        DEEPFRIED_CHOCOLATE_BAR = f("deepfried_chocolate_bar", UNITED_KINGDOM, 10, 0.8f)
            .lang("Deepfried Bar of Chocolate").register(),
        FISH_AND_CHIPS = f("fish_and_chips", UNITED_KINGDOM, 12, 0.8f).register(),
        FRIED_CHICKEN = f("fried_chicken", UNITED_KINGDOM, 8, 0.8f).register(),
        CHEESE_CURD = f("cheese_curd", CANADA, 8, 0.7f).register(),
        RAW_DONUT = f("raw_donut", NORTH_AMERICA, 2, 0.2f)
            .effect(MobEffects.HUNGER, 600, 0, 0.3f).register(),
        DONUT = f("donut", NORTH_AMERICA, 7, 0.2f).register(),
        COATED_DONUT = f("coated_donut", NORTH_AMERICA, 8, 0.3f)
            .lang("Sugar Coated Donut").register(),
        HONEY_GLAZED_DONUT = f("honey_glazed_donut", NORTH_AMERICA, 9, 0.5f).register(),
        CHOCOLATE_GLAZED_DONUT = f("chocolate_glazed_donut", NORTH_AMERICA, 11, 0.8f).register(),
        SWEET_BERRY_HONEY_GLAZED_DONUT = f("sweet_berry_honey_glazed_donut", NORTH_AMERICA, 13, 0.8f)
            .lang("Sweet Berry Topped Honey Glazed Donut").register(),
        SWEET_BERRY_CHOCOLATE_GLAZED_DONUT = f("sweet_berry_chocolate_glazed_donut", NORTH_AMERICA, 15, 0.8f)
            .lang("Sweet Berry Topped Chocolate Glazed Donut").register(),
        GLOW_BERRY_HONEY_GLAZED_DONUT = f("glow_berry_honey_glazed_donut", NORTH_AMERICA, 13, 0.8f)
            .effect(MobEffects.GLOWING, 100, 0, 1f)
            .lang("Glow Berry Topped Honey Glazed Donut").register(),
        GLOW_BERRY_CHOCOLATE_GLAZED_DONUT = f("glow_berry_chocolate_glazed_donut", NORTH_AMERICA, 15, 0.8f)
            .effect(MobEffects.GLOWING, 100, 0, 1f)
            .lang("Glow Berry Topped Chocolate Glazed Donut").register(),
        LAVA_CHICKEN = f("lava_chicken", MINECRAFT, 8, 0.8f)
            .effect(MobEffects.FIRE_RESISTANCE, 3600, 0, 1f).register(),

    FARMERS_DELIGHT = null,
        RAW_PANZEROTTO = f("raw_panzerotto", ITALY, 4, 0.4f).register(),
        PANZEROTTO = f("panzerotto", ITALY, 12, 0.8f).register(),
        RAW_ONION_RINGS = f("raw_onion_rings", UNITED_KINGDOM, 2, 0.4f).register(),
        ONION_RINGS = f("onion_rings", UNITED_KINGDOM, 4, 0.8f).register(),
        BLOOMING_ONION = f("blooming_onion", NORTH_AMERICA, 7, 0.8f).register(),
        RAW_ARANCINI = f("raw_arancini", ITALY, 2, 0.2f).register(),
        ARANCINI = f("arancini", ITALY, 10, 0.8f).register();

    private static Builder<Item> f(String id, Origin origin, int nutrition, float saturationModifier) {
        return new Builder<>(id, Item::new).origin(origin).food(nutrition, saturationModifier);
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