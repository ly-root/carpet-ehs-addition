package com.ly.ehs.carpet.mixin;

import net.minecraft.server.level.DistanceManager;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import static com.ly.ehs.carpet.EhsSettings.highPearlOptimization;

@Mixin(DistanceManager.class)
public class DistanceManagerMixin {
    @Inject(method = "inEntityTickingRange", at = @At("HEAD"), cancellable = true)
    private void onInEntityTickingRange(long l, CallbackInfoReturnable<Boolean> cir) {
        if (!highPearlOptimization) {
            return;
        }
        if (l == Long.MIN_VALUE) {
            cir.cancel();
            cir.setReturnValue(true);
        }
    }

}
