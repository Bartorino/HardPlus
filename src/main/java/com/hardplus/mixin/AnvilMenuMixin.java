package com.hardplus.mixin;

import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.*;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.enchantment.EnchantmentHelper;
import net.minecraft.world.item.enchantment.Enchantments;
import net.minecraft.world.item.enchantment.ItemEnchantments;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(AnvilMenu.class)
public abstract class AnvilMenuMixin extends ItemCombinerMenu {

    public AnvilMenuMixin(MenuType<?> type, int containerId, Inventory playerInventory, ContainerLevelAccess access, ItemCombinerMenuSlotDefinition slotDefinition) {
        super(type, containerId, playerInventory, access, slotDefinition);
    }

    @Inject(method = "createResult", at = @At("TAIL"))
    private void blockMendingOnElytra(CallbackInfo ci) {
        ItemStack result = this.resultSlots.getItem(0);
        if (result.is(Items.ELYTRA)) {
            ItemEnchantments enchantments = EnchantmentHelper.getEnchantmentsForCrafting(result);
            boolean hasMending = enchantments.keySet().stream()
                    .anyMatch(holder -> holder.is(Enchantments.MENDING));

            if (hasMending) {
                // If the player was ONLY trying to apply Mending (no rename), clear the result
                if (this.inputSlots.getItem(0).getHoverName().equals(result.getHoverName())
                        && enchantments.size() == 1) {
                    this.resultSlots.setItem(0, ItemStack.EMPTY);
                } else {
                    // Otherwise, allow the rename/other enchants, but strip Mending off the result
                    EnchantmentHelper.updateEnchantments(result, mutable ->
                            mutable.removeIf(holder -> holder.is(Enchantments.MENDING))
                    );
                }
            }
        }
    }
}