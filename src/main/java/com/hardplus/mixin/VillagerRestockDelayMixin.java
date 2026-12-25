package com.hardplus.mixin;

import net.minecraft.world.entity.npc.villager.Villager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Villager.class)
public abstract class VillagerRestockDelayMixin {

    // Example: require at least 72,000 ticks (60 minutes) between restocks
    @Unique
    private static final long EXTRA_COOLDOWN_TICKS = 72000L;

    @Unique
    private long hard_plus$lastAllowedRestockTick = Long.MIN_VALUE;

    @Inject(method = "restock", at = @At("HEAD"), cancellable = true)
    private void hard_plus$delayRestock(CallbackInfo ci) {
        Villager villager = (Villager) (Object) this;
        if (villager.level().isClientSide()) {
            return;
        }

        long currentTick = villager.level().getGameTime();
        if (currentTick - hard_plus$lastAllowedRestockTick < EXTRA_COOLDOWN_TICKS) {
            ci.cancel();
            return;
        }

        hard_plus$lastAllowedRestockTick = currentTick;
    }
}
