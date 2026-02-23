package com.ly.ehs.carpet.mixin;

import net.minecraft.world.entity.projectile.Projectile;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;

@Mixin(Projectile.class)
public interface ProjectileAccessor {
    @Accessor("hasBeenShot")
    boolean getHasBeenShot();

    @Accessor("hasBeenShot")
    void setHasBeenShot(boolean value);

    @Accessor("leftOwnerChecked")
    void setLeftOwnerChecked(boolean value);
}
