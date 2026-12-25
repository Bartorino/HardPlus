package com.hardplus;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.item.v1.EnchantmentEvents;
import net.fabricmc.fabric.api.util.TriState;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.resources.ResourceKey;
import net.fabricmc.fabric.api.loot.v3.LootTableEvents;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.BuiltInLootTables;
import java.util.Set;
import java.util.Iterator;

public class HardPlus implements ModInitializer {

    private static final Set<ResourceKey<LootTable>> TARGET_TABLES = Set.of(
            BuiltInLootTables.SHIPWRECK_TREASURE,
            BuiltInLootTables.SHIPWRECK_MAP,
            BuiltInLootTables.SHIPWRECK_SUPPLY,
            BuiltInLootTables.BURIED_TREASURE,
            BuiltInLootTables.DESERT_PYRAMID,
            BuiltInLootTables.BASTION_TREASURE,
            BuiltInLootTables.BASTION_HOGLIN_STABLE,
            BuiltInLootTables.BASTION_OTHER
    );

    // 0.7f = 70% stack size for multi-item stacks, and 70% chance to keep single-item stacks
    private static final float AMOUNT_MULTIPLIER = 0.7f;

    public static void register() {
        LootTableEvents.MODIFY_DROPS.register((entry, context, drops) -> entry.unwrapKey().ifPresent(key -> {
            if (TARGET_TABLES.contains(key)) {
                Iterator<ItemStack> iterator = drops.iterator();

                while (iterator.hasNext()) {
                    ItemStack stack = iterator.next();

                    // Skip Heart of the Sea and Filled Maps
                    if (stack.is(Items.HEART_OF_THE_SEA) || stack.is(Items.FILLED_MAP)) {
                        continue;
                    }

                    if (stack.getCount() > 0) {
                        // Chance to remove item stacks completely
                        if (context.getRandom().nextFloat() >= AMOUNT_MULTIPLIER) {
                            iterator.remove();
                        }

                    } if (stack.getCount() > 1) {
                        // Scale down multi-item stacks
                        int reducedCount = Math.max(1, Math.round(stack.getCount() * AMOUNT_MULTIPLIER));
                        stack.setCount(reducedCount);
                    }
                }
            }
        }));

        // Excludes Elytra from receiving Mending
        EnchantmentEvents.ALLOW_ENCHANTING.register((enchantment, target, enchantingContext) -> {
            if (enchantment.is(Enchantments.MENDING) && target.is(Items.ELYTRA)) {
                return TriState.FALSE;
            }
            return TriState.DEFAULT;
        });
    }

    @Override
    public void onInitialize() {
        HardPlus.register();
    }
}
