package com.ly.ehs.carpet.entity;

import com.ly.ehs.carpet.mixin.ProjectileAccessor;
import com.ly.ehs.carpet.mixin.ThrowableProjectileAccessor;
import com.ly.ehs.carpet.mixin.ThrownEnderpearlAccessor;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.util.ProblemReporter;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.projectile.throwableitemprojectile.ThrownEnderpearl;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gamerules.GameRules;
import net.minecraft.world.level.storage.TagValueInput;
import net.minecraft.world.level.storage.TagValueOutput;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.phys.Vec3;
import org.jetbrains.annotations.NotNull;

public class HighEnderPearlEntity extends ThrownEnderpearl {
    public static int topY = Integer.MIN_VALUE;

    public HighEnderPearlEntity(ThrownEnderpearl src) {
        super(EntityType.ENDER_PEARL, src.level());
        ServerLevel serverLevel = (ServerLevel) src.level();
        TagValueOutput out = TagValueOutput.createWithoutContext(ProblemReporter.DISCARDING);
        src.saveWithoutId(out);
        CompoundTag tag = out.buildResult();
        tag.remove("UUID");
        ValueInput in = TagValueInput.create(ProblemReporter.DISCARDING, serverLevel.registryAccess(), tag);
        this.load(in);
        this.setDeltaMovement(src.getDeltaMovement());
    }

    @Override
    public boolean shouldBeSaved() {
        return false;
    }

    @Override
    public boolean isAlwaysTicking() {
        return true;
    }

    @Override
    public @NotNull ChunkPos chunkPosition() {
        return new ChunkPos(Long.MIN_VALUE);
    }

    @Override
    public void tick() {
        if (this.level() instanceof ServerLevel serverLevel) {
            Entity entity = this.owner != null ? ((ThrownEnderpearlAccessor) this).callFindOwnerIncludingDeadPlayer(serverLevel, this.owner.getUUID()) : null;
            if (entity instanceof ServerPlayer serverPlayer
                    && !entity.isAlive()
                    && !serverPlayer.wonGame
                    && serverPlayer.level().getGameRules().get(GameRules.ENDER_PEARLS_VANISH_ON_DEATH)) {
                this.discard();
            } else {
                otherTick();
            }
        }
    }

    private void otherTick() {
        if (this.getY() < topY) {
            ServerLevel level = (ServerLevel) this.level();
            ThrownEnderpearl pearl = new ThrownEnderpearl(EntityType.ENDER_PEARL, this.level());
            TagValueOutput out = TagValueOutput.createWithoutContext(ProblemReporter.DISCARDING);
            this.saveWithoutId(out);
            CompoundTag tag = out.buildResult();
            tag.remove("UUID");
            ValueInput in = TagValueInput.create(ProblemReporter.DISCARDING, level.registryAccess(), tag);
            pearl.load(in);
            pearl.setDeltaMovement(this.getDeltaMovement());
            level.addFreshEntity(pearl);
            pearl.tick();
            this.discard();
            return;
        }
        applyGravity();
        ((ThrowableProjectileAccessor) this).callApplyInertia();
        Vec3 pos;
        pos = this.position().add(this.getDeltaMovement());
        this.setPos(pos);
        this.updateRotation();
        if (!((ProjectileAccessor) this).getHasBeenShot()) {
            this.gameEvent(GameEvent.PROJECTILE_SHOOT, this.getOwner());
            ((ProjectileAccessor) this).setHasBeenShot(true);
        }
        this.checkLeftOwner();
        this.computeSpeed();
        ((ProjectileAccessor) this).setLeftOwnerChecked(false);
    }
}
