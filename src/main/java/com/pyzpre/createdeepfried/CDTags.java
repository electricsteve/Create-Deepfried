package com.pyzpre.createdeepfried;

import static com.pyzpre.createdeepfried.CDTags.NameSpace.COMMON;
import static com.pyzpre.createdeepfried.CDTags.NameSpace.MOD;

import net.createmod.catnip.lang.Lang;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;

import org.jetbrains.annotations.Nullable;

public class CDTags {
    public enum NameSpace {
        MOD(CreateDeepfried.MOD_ID),
        COMMON("c");

        public final String id;

        NameSpace(String id) {
            this.id = id;
        }

        public ResourceLocation id(String path) {
            return ResourceLocation.fromNamespaceAndPath(this.id, path);
        }

        public ResourceLocation id(Enum<?> entry, @Nullable String pathOverride) {
            return this.id(pathOverride != null ? pathOverride : Lang.asId(entry.name()));
        }
    }

    public enum Items {
        SPRINGROLL_INGREDIENT,
        VEGETABLES,
        INK_SACKS(COMMON);

        public final TagKey<Item> tag;

        Items() {
            this(MOD);
        }

        Items(NameSpace namespace) {
            this(namespace, null);
        }

        Items(NameSpace namespace, @Nullable String pathOverride) {
            this.tag = TagKey.create(Registries.ITEM, namespace.id(this, pathOverride));
        }
    }
}
