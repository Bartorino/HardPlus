package com.hardplus.mixin;

import net.minecraft.world.food.FoodData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyArg;

@Mixin(FoodData.class)
public class FoodDataMixin {

    //? if >=26.4 {
    /*@ModifyArg(
        method = "tick",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/server/level/ServerPlayer;healNaturally(F)V"
        ),
        index = 0
    )
    *///?} else {
    @ModifyArg(
            method = "tick",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/server/level/ServerPlayer;heal(F)V"
            ),
            index = 0
    )
    //?}
    private float halveNaturalRegen(float healAmount) {
        return healAmount * 0.5f;
    }
}
