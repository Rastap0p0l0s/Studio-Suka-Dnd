package net.mcreator.sukastudiodnd.mixin;

import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.entity.LightningBolt;
import net.minecraft.world.entity.Entity;
import net.minecraft.server.level.ServerLevel;

import net.mcreator.sukastudiodnd.trigger.SukastudiodndModTriggers;

@Mixin(Entity.class)
public class EntityThunderMixin {
	@Inject(method = "thunderHit", at = @At("HEAD"))
	private void onThunderHit(ServerLevel level, LightningBolt bolt, CallbackInfo callback) {
		SukastudiodndModTriggers.fireStruckByLightning((Entity) (Object) this, bolt);
	}
}