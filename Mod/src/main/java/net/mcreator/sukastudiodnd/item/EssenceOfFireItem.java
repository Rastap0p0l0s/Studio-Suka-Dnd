package net.mcreator.sukastudiodnd.item;

import net.minecraft.world.item.Rarity;
import net.minecraft.world.item.Item;

public class EssenceOfFireItem extends Item {
	public EssenceOfFireItem() {
		super(new Item.Properties().fireResistant().rarity(Rarity.EPIC));
	}
}