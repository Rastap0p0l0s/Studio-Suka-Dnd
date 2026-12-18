package net.mcreator.sukastudiodnd.mixin;

import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.Mixin;

import net.minecraft.world.entity.Mob;
import net.minecraft.world.entity.LivingEntity;

import net.mcreator.sukastudiodnd.trigger.SukastudiodndModTriggers;

@Mixin(Mob.class)
public class MobMixin {
	@Inject(method = "setTarget", at = @At("HEAD"))
	private void onSetTarget(LivingEntity target, CallbackInfo callback) {
		Mob mob = (Mob) (Object) this;
		SukastudiodndModTriggers.fireTargetChange(mob, mob.getTarget(), target);
	}
}