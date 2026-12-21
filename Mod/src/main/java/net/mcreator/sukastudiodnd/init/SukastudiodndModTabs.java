/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sukastudiodnd.init;

import net.minecraft.world.item.CreativeModeTabs;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;

public class SukastudiodndModTabs {
	public static void load() {
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.NATURAL_BLOCKS).register(tabData -> {
			tabData.accept(SukastudiodndModBlocks.DEEPLSATE_DRACONIUM_ORE.asItem());
			tabData.accept(SukastudiodndModBlocks.DEEPSLATE_FROST_ORE.asItem());
			tabData.accept(SukastudiodndModBlocks.DIVINE_GOLD_ORE.asItem());
			tabData.accept(SukastudiodndModBlocks.FROST_ORE.asItem());
			tabData.accept(SukastudiodndModBlocks.VOIDLITE_ORE.asItem());
		});
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(tabData -> {
			tabData.accept(SukastudiodndModItems.FROST_ESSENCE);
			tabData.accept(SukastudiodndModItems.FROST_INGOT);
			tabData.accept(SukastudiodndModItems.RAW_FROST_ORE);
			tabData.accept(SukastudiodndModItems.VOIDLITE_CRYSTAL);
			tabData.accept(SukastudiodndModItems.VOIDLITE_INGOT);
		});
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.COMBAT).register(tabData -> {
			tabData.accept(SukastudiodndModItems.TEST_BOOTS);
		});
	}
}