package com.pyzpre.createdeepfried.events;

import com.pyzpre.createdeepfried.index.CDItems;

import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.LootTableLoadEvent;

public class LootTables {
    public static void register() {
        NeoForge.EVENT_BUS.addListener(com.pyzpre.createdeepfried.events.LootTables::onLootTableLoad);
    }

    public static void onLootTableLoad(LootTableLoadEvent event) {
        if (event.getKey().equals(Blocks.DEAD_BUSH.getLootTable())) {
            LootPool.Builder poolBuilder = LootPool.lootPool()
                .name("yuca_drop")
                .add(LootItem.lootTableItem(CDItems.YUCA.get()))
                .when(LootItemRandomChanceCondition.randomChance(0.1f));

            event.getTable().addPool(poolBuilder.build());
        }
    }
}
