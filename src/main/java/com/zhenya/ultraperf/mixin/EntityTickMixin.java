package com.zhenya.ultraperf.mixin;

import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ServerLevel.class)
public abstract class EntityTickMixin {

    @Inject(method = "tickNonPassenger", at = @At("HEAD"), cancellable = true)
    private void ultraperf$throttleDistantEntities(Entity entity, CallbackInfo ci) {
        if (entity instanceof Player || entity instanceof EnderDragon || entity instanceof WitherBoss) {
            return;
        }
        if (entity.isAlwaysTicking() || entity.isPassenger() || entity.isVehicle()) {
            return;
        }

        ServerLevel level = (ServerLevel) (Object) this;
        Player nearestPlayer = level.getNearestPlayer(entity, 48.0D);

        if (nearestPlayer == null) {
            if ((entity.tickCount + entity.getId()) % 4 != 0) {
                ci.cancel();
            }
        }
    }
}
