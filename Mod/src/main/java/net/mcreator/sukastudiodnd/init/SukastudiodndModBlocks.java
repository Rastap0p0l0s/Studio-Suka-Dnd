/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sukastudiodnd.init;

import net.minecraft.world.level.block.Block;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import net.mcreator.sukastudiodnd.block.*;
import net.mcreator.sukastudiodnd.SukastudiodndMod;

import java.util.function.Supplier;

public class SukastudiodndModBlocks {
	public static final Block DEEPLSATE_DRACONIUM_ORE = register("deeplsate_draconium_ore", DeeplsateDraconiumOreBlock::new);
	public static final Block DEEPSLATE_FROST_ORE = register("deepslate_frost_ore", DeepslateFrostOreBlock::new);
	public static final Block DIVINE_GOLD_ORE = register("divine_gold_ore", DivineGoldOreBlock::new);
	public static final Block FROST_ORE = register("frost_ore", FrostOreBlock::new);
	public static final Block VOIDLITE_ORE = register("voidlite_ore", VoidliteOreBlock::new);
	public static final Block DEEPSLATE_DIVINE_GOLD_ORE = register("deepslate_divine_gold_ore", DeepslateDivineGoldOreBlock::new);
	public static final Block FLAMESTEEL_ORE = register("flamesteel_ore", FlamesteelOreBlock::new);
	public static final Block DEEPSLATE_GHOST_IRON_ORE = register("deepslate_ghost_iron_ore", DeepslateGhostIronOreBlock::new);
	public static final Block GHOST_IRON_ORE = register("ghost_iron_ore", GhostIronOreBlock::new);
	public static final Block FROST_ORE_BLOCK = register("frost_ore_block", FrostOreBlockBlock::new);

	/**
	* Forces the initialization of this class, which performs the actual block registration, and applies
	* the block based registry entries that have to be created after the registration itself.
	*/
	public static void load() {
	}

	// Start of user code block custom blocks
	// End of user code block custom blocks
	private static Block register(String name, Supplier<Block> supplier) {
		return Registry.register(BuiltInRegistries.BLOCK, ResourceLocation.fromNamespaceAndPath(SukastudiodndMod.MODID, name), supplier.get());
	}
}