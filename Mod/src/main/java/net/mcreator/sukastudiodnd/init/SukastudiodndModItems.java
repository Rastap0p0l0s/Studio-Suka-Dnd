/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sukastudiodnd.init;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import net.mcreator.sukastudiodnd.item.*;
import net.mcreator.sukastudiodnd.SukastudiodndMod;

import java.util.function.Supplier;

public class SukastudiodndModItems {
	public static final Item DEEPLSATE_DRACONIUM_ORE = block(SukastudiodndModBlocks.DEEPLSATE_DRACONIUM_ORE);
	public static final Item DEEPSLATE_FROST_ORE = block(SukastudiodndModBlocks.DEEPSLATE_FROST_ORE);
	public static final Item DIVINE_GOLD_ORE = block(SukastudiodndModBlocks.DIVINE_GOLD_ORE);
	public static final Item FROST_ESSENCE = register("frost_essence", FrostEssenceItem::new);
	public static final Item FROST_INGOT = register("frost_ingot", FrostIngotItem::new);
	public static final Item FROST_ORE = block(SukastudiodndModBlocks.FROST_ORE);
	public static final Item RAW_FROST_ORE = register("raw_frost_ore", RawFrostOreItem::new);
	public static final Item VOIDLITE_CRYSTAL = register("voidlite_crystal", VoidliteCrystalItem::new);
	public static final Item VOIDLITE_INGOT = register("voidlite_ingot", VoidliteIngotItem::new);
	public static final Item VOIDLITE_ORE = block(SukastudiodndModBlocks.VOIDLITE_ORE);
	public static final Item DEEPSLATE_DIVINE_GOLD_ORE = block(SukastudiodndModBlocks.DEEPSLATE_DIVINE_GOLD_ORE);
	public static final Item FLAMESTEEL_ORE = block(SukastudiodndModBlocks.FLAMESTEEL_ORE, new Item.Properties().fireResistant());
	public static final Item DIVINE_GOLD_INGOT = register("divine_gold_ingot", DivineGoldIngotItem::new);
	public static final Item RAW_DIVINE_GOLD_ORE = register("raw_divine_gold_ore", RawDivineGoldOreItem::new);
	public static final Item FIRE_DUST = register("fire_dust", FireDustItem::new);
	public static final Item ESSENCE_OF_FIRE = register("essence_of_fire", EssenceOfFireItem::new);
	public static final Item DEEPSLATE_GHOST_IRON_ORE = block(SukastudiodndModBlocks.DEEPSLATE_GHOST_IRON_ORE);
	public static final Item GHOST_IRON_ORE = block(SukastudiodndModBlocks.GHOST_IRON_ORE);
	public static final Item FROST_ORE_BLOCK = block(SukastudiodndModBlocks.FROST_ORE_BLOCK);
	public static final Item VOID_ESSENCE = register("void_essence", VoidEssenceItem::new);
	public static final Item DRACONIUM = register("draconium", DraconiumItem::new);
	public static final Item RAW_DRACONIUM = register("raw_draconium", RawDraconiumItem::new);

	/**
	* Forces the initialization of this class, which performs the actual item registration.
	*/
	public static void load() {
	}

	// Start of user code block custom items
	// End of user code block custom items
	private static Item register(String name, Supplier<Item> supplier) {
		return Registry.register(BuiltInRegistries.ITEM, ResourceLocation.fromNamespaceAndPath(SukastudiodndMod.MODID, name), supplier.get());
	}

	private static Item block(Block block) {
		return block(block, new Item.Properties());
	}

	private static Item block(Block block, Item.Properties properties) {
		return register(BuiltInRegistries.BLOCK.getKey(block).getPath(), () -> new BlockItem(block, properties));
	}
}