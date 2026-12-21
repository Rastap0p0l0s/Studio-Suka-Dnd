/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.sukastudiodnd.init;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.network.chat.Component;
import net.minecraft.core.registries.Registries;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.Registry;

import net.mcreator.sukastudiodnd.SukastudiodndMod;

import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.itemgroup.v1.FabricItemGroup;

public class SukastudiodndModTabs {
	public static final ResourceKey<CreativeModeTab> TAB_ONGLET_MOD = ResourceKey.create(Registries.CREATIVE_MODE_TAB, ResourceLocation.fromNamespaceAndPath(SukastudiodndMod.MODID, "onglet_mod"));

	public static void load() {
		Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TAB_ONGLET_MOD,
				FabricItemGroup.builder().title(Component.translatable("item_group.sukastudiodnd.onglet_mod")).icon(() -> new ItemStack(SukastudiodndModItems.VOIDLITE_CRYSTAL)).displayItems((parameters, tabData) -> {
					tabData.accept(SukastudiodndModBlocks.DEEPLSATE_DRACONIUM_ORE.asItem());
					tabData.accept(SukastudiodndModBlocks.DEEPSLATE_FROST_ORE.asItem());
					tabData.accept(SukastudiodndModBlocks.DIVINE_GOLD_ORE.asItem());
					tabData.accept(SukastudiodndModItems.FROST_ESSENCE);
					tabData.accept(SukastudiodndModItems.FROST_INGOT);
					tabData.accept(SukastudiodndModBlocks.FROST_ORE.asItem());
					tabData.accept(SukastudiodndModItems.RAW_FROST_ORE);
					tabData.accept(SukastudiodndModItems.VOIDLITE_CRYSTAL);
					tabData.accept(SukastudiodndModItems.VOIDLITE_INGOT);
					tabData.accept(SukastudiodndModBlocks.VOIDLITE_ORE.asItem());
					tabData.accept(SukastudiodndModBlocks.DEEPSLATE_DIVINE_GOLD_ORE.asItem());
					tabData.accept(SukastudiodndModBlocks.FLAMESTEEL_ORE.asItem());
					tabData.accept(SukastudiodndModItems.DIVINE_GOLD_INGOT);
					tabData.accept(SukastudiodndModItems.RAW_DIVINE_GOLD_ORE);
					tabData.accept(SukastudiodndModItems.FIRE_DUST);
					tabData.accept(SukastudiodndModItems.ESSENCE_OF_FIRE);
					tabData.accept(SukastudiodndModBlocks.DEEPSLATE_GHOST_IRON_ORE.asItem());
					tabData.accept(SukastudiodndModBlocks.GHOST_IRON_ORE.asItem());
					tabData.accept(SukastudiodndModBlocks.FROST_ORE_BLOCK.asItem());
					tabData.accept(SukastudiodndModItems.VOID_ESSENCE);
					tabData.accept(SukastudiodndModItems.DRACONIUM);
					tabData.accept(SukastudiodndModItems.RAW_DRACONIUM);
				}).build());
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.NATURAL_BLOCKS).register(tabData -> {
			tabData.accept(SukastudiodndModBlocks.DEEPLSATE_DRACONIUM_ORE.asItem());
			tabData.accept(SukastudiodndModBlocks.DEEPSLATE_FROST_ORE.asItem());
			tabData.accept(SukastudiodndModBlocks.DIVINE_GOLD_ORE.asItem());
			tabData.accept(SukastudiodndModBlocks.FROST_ORE.asItem());
			tabData.accept(SukastudiodndModBlocks.VOIDLITE_ORE.asItem());
			tabData.accept(SukastudiodndModBlocks.DEEPSLATE_DIVINE_GOLD_ORE.asItem());
			tabData.accept(SukastudiodndModBlocks.FLAMESTEEL_ORE.asItem());
			tabData.accept(SukastudiodndModBlocks.DEEPSLATE_GHOST_IRON_ORE.asItem());
			tabData.accept(SukastudiodndModBlocks.GHOST_IRON_ORE.asItem());
		});
		ItemGroupEvents.modifyEntriesEvent(CreativeModeTabs.INGREDIENTS).register(tabData -> {
			tabData.accept(SukastudiodndModItems.FROST_ESSENCE);
			tabData.accept(SukastudiodndModItems.FROST_INGOT);
			tabData.accept(SukastudiodndModItems.RAW_FROST_ORE);
			tabData.accept(SukastudiodndModItems.VOIDLITE_CRYSTAL);
			tabData.accept(SukastudiodndModItems.VOIDLITE_INGOT);
			tabData.accept(SukastudiodndModItems.DIVINE_GOLD_INGOT);
			tabData.accept(SukastudiodndModItems.RAW_DIVINE_GOLD_ORE);
			tabData.accept(SukastudiodndModItems.FIRE_DUST);
			tabData.accept(SukastudiodndModItems.ESSENCE_OF_FIRE);
			tabData.accept(SukastudiodndModItems.VOID_ESSENCE);
			tabData.accept(SukastudiodndModItems.DRACONIUM);
			tabData.accept(SukastudiodndModItems.RAW_DRACONIUM);
		});
	}
}