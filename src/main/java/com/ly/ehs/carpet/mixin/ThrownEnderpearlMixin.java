package com.ly.ehs.carpet.mixin;

import com.ly.ehs.carpet.entity.HighEnderPearlEntity;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.level.Level;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import static com.ly.ehs.carpet.EhsSettings.highPearlOptimization;

@Mixin(ThrownEnderpearl.class)
public abstract class ThrownEnderpearlMixin {

    @Unique
    private static final int maxSpeed = 3;

    @Inject(method = "tick", at = @At("HEAD"), cancellable = true)
    private void onTick(CallbackInfo ci) {
        if (!highPearlOptimization) {
            return;
        }
        ThrownEnderpearl pearl = (ThrownEnderpearl) (Object) this;
        if (pearl.level() instanceof ServerLevel serverLevel) {
            if (serverLevel.dimension() != Level.NETHER) {
                return;
            }
            if (HighEnderPearlEntity.topY == Integer.MIN_VALUE) {
                HighEnderPearlEntity.topY = serverLevel.getMaxY() + maxSpeed * 4;
            }
            if (pearl.getY() > HighEnderPearlEntity.topY) {
                ci.cancel();
                HighEnderPearlEntity highEnderPearlEntity = new HighEnderPearlEntity(pearl);
                serverLevel.addFreshEntity(highEnderPearlEntity);
                pearl.discard();
                highEnderPearlEntity.tick();
            }
        }
    }
}
