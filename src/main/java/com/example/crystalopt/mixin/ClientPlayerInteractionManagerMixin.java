package com.example.crystalopt.mixin;

import net.minecraft.client.network.ClientPlayerInteractionManager;
import net.minecraft.entity.Entity;
import net.minecraft.entity.decoration.EndCrystalEntity;
import net.minecraft.entity.effect.StatusEffects;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ClientPlayerInteractionManager.class)
public class ClientPlayerInteractionManagerMixin {

    @Inject(method = "attackEntity", at = @At("TAIL"))
    private void crystalopt$onAttack(PlayerEntity player, Entity target, CallbackInfo ci) {
        if (!(target instanceof EndCrystalEntity)) return;

        // Weakness can stop a bare hand from breaking the crystal,
        // so don't remove it client-side or you'll desync.
        if (player.hasStatusEffect(StatusEffects.WEAKNESS)
                && player.getMainHandStack().isEmpty()) return;

        target.setRemoved(Entity.RemovalReason.KILLED);
        target.onRemoved();
    }
}
