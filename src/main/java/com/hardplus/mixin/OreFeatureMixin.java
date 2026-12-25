package com.hardplus.mixin;

import net.minecraft.util.RandomSource;
import net.minecraft.world.level.levelgen.feature.OreFeature;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

//? if >=26.3 {
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.chunk.ChunkGenerator;
//?} else {
/*import net.minecraft.world.level.levelgen.feature.FeaturePlaceContext;
import net.minecraft.world.level.levelgen.feature.configurations.OreConfiguration;
*///?}

@Mixin(OreFeature.class)
public class OreFeatureMixin {

    //? if >=26.3 {
    @Inject(method = "place", at = @At("HEAD"), cancellable = true)
    private void reduceOreSpawnRate(WorldGenLevel level, ChunkGenerator chunkGenerator, RandomSource random, BlockPos origin, CallbackInfoReturnable<Boolean> cir) {
        // 20% chance to cancel the entire ore vein generation
        if (random.nextFloat() < 0.2f) {
            cir.setReturnValue(false);
        }
    }
    //?} else {
    /*@Inject(method = "place", at = @At("HEAD"), cancellable = true)
    private void reduceOreSpawnRate(FeaturePlaceContext<OreConfiguration> context, CallbackInfoReturnable<Boolean> cir) {
        RandomSource random = context.random();
        // 20% chance to cancel the entire ore vein generation
        if (random.nextFloat() < 0.2f) {
            cir.setReturnValue(false);
        }
    }
    *///?}
}
