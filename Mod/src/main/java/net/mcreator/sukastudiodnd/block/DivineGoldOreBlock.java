package net.mcreator.sukastudiodnd.block;

import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.Block;

public class DivineGoldOreBlock extends Block {
	public DivineGoldOreBlock() {
		super(BlockBehaviour.Properties.of().strength(1f, 10f).requiresCorrectToolForDrops());
	}
}