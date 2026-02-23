package com.ly.ehs.carpet.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Invoker;

import java.util.UUID;

@Mixin(ThrownEnderpearl.class)
public interface ThrownEnderpearlAccessor {
    @Invoker("findOwnerIncludingDeadPlayer")
    Entity callFindOwnerIncludingDeadPlayer(ServerLevel serverLevel, UUID uUID);
}
