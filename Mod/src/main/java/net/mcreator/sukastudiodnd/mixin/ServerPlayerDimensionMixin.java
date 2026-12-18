package net.mcreator.sukastudiodnd.mixin;

import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.level.portal.DimensionTransition;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerPlayer;

import net.mcreator.sukastudiodnd.trigger.SukastudiodndModTriggers;

@Mixin(ServerPlayer.class)
public class ServerPlayerDimensionMixin {
	@Inject(method = "changeDimension", at = @At("HEAD"), cancellable = true)
	private void onChangeDimension(DimensionTransition transition, CallbackInfoReturnable<Entity> callback) {
		if (!SukastudiodndModTriggers.fireDimensionTravel((Entity) (Object) this))
			callback.setReturnValue((Entity) (Object) this);
	}
}