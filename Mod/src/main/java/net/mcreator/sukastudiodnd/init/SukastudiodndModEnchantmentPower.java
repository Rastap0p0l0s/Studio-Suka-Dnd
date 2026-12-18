package net.mcreator.sukastudiodnd.init;

import net.minecraft.world.level.block.Block;

import java.util.Map;
import java.util.HashMap;

public class SukastudiodndModEnchantmentPower {
	private static final Map<Block, Integer> POWER = new HashMap<>();

	public static void register(Block block, int power) {
		POWER.put(block, power);
	}

	public static int get(Block block) {
		return POWER.getOrDefault(block, 1);
	}
}